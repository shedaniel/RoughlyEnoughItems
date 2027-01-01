/*
 * This file is licensed under the MIT License, part of Roughly Enough Items.
 * Copyright (c) 2018, 2019, 2020, 2021, 2022, 2023 shedaniel
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package me.shedaniel.rei.impl.client.registry.display;

import me.shedaniel.rei.api.client.config.ConfigObject;
import me.shedaniel.rei.api.client.gui.config.ForceLocalRecipesMode;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.impl.common.InternalLogger;
import me.shedaniel.rei.impl.common.networking.DisplaySyncPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Optional, passive server recipe catalog. Only receives data already decoded by
 * the existing handlers; does not register network channels or send requests.
 * Server numeric IDs are never compared to local recipe IDs.
 */
public final class HybridRecipeSync {
    private HybridRecipeSync() {}

    private static ClientPacketListener connection;
    private static final Map<RecipeDisplayId, RecipeDisplayEntry> book = new LinkedHashMap<>();
    private static final List<Display> synced = new ArrayList<>();
    private static boolean dirty;

    private record Snapshot(ClientPacketListener connection, List<RecipeDisplayEntry> book, List<Display> synced) {}

    public static boolean isEnabled() {
        Minecraft client = Minecraft.getInstance();
        return ConfigObject.getInstance().getForceLocalRecipes() == ForceLocalRecipesMode.HYBRID
                && client.getConnection() != null && !client.isLocalServer();
    }

    public static synchronized void reset() {
        connection = null;
        book.clear();
        synced.clear();
        dirty = false;
    }

    // Called only while holding this class's monitor.
    private static boolean selectConnection() {
        if (!isEnabled()) return false;
        ClientPacketListener current = Minecraft.getInstance().getConnection();
        if (current == null) return false;
        if (connection != current) {
            reset();
            connection = current;
        }
        return true;
    }

    public static synchronized void acceptBookAdd(Collection<RecipeDisplayEntry> entries) {
        if (!selectConnection()) return;
        for (RecipeDisplayEntry entry : entries) {
            book.put(entry.id(), entry);
        }
        dirty = true;
    }

    public static synchronized void acceptBookRemove(Set<RecipeDisplayId> ids) {
        if (!selectConnection()) return;
        for (RecipeDisplayId id : ids) {
            book.remove(id);
        }
        dirty = true;
    }

    public static synchronized void acceptSync(DisplaySyncPacket packet) {
        if (!selectConnection()) return;
        if (packet.syncType() == DisplaySyncPacket.SyncType.SET) {
            synced.clear();
        }
        synced.addAll(packet.displays());
        dirty = true;
    }

    private static synchronized Snapshot snapshot(boolean force) {
        if (!selectConnection() || (!force && !dirty)) return null;
        dirty = false;
        return new Snapshot(connection, List.copyOf(book.values()), List.copyOf(synced));
    }

    static void refreshIfDirty(DisplayRegistryImpl registry) {
        apply(registry, snapshot(false));
    }

    static void replayAfterReload(DisplayRegistryImpl registry) {
        apply(registry, snapshot(true));
    }

    private static void apply(DisplayRegistryImpl registry, Snapshot data) {
        if (data == null || !isEnabled() || Minecraft.getInstance().getConnection() != data.connection()) return;
        try {
            registry.removeHybridServerRecipes();
            registry.addRecipes(data.book());
            for (Display display : data.synced()) {
                try {
                    registry.add(display, DisplayRegistryImpl.SYNCED);
                } catch (Exception exception) {
                    InternalLogger.getInstance().error("[Hybrid Recipes] Skipped invalid server display", exception);
                }
            }
            InternalLogger.getInstance().debug("[Hybrid Recipes] Restored %d recipe book entries and %d synced displays", data.book().size(), data.synced().size());
        } catch (Exception exception) {
            InternalLogger.getInstance().error("[Hybrid Recipes] Failed to refresh server recipes; local catalog retained", exception);
        }
    }
}
