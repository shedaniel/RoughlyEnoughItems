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

package me.shedaniel.rei;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Set;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.jetbrains.annotations.ApiStatus;

/**
 * Helpers for detecting whether a vanilla text field has focus.
 * <p>
 * The focused chain is not always the screen's focused child (the creative
 * inventory search box focuses its {@link EditBox} directly), so the search
 * walks the focused chain and then the widget tree.
 */
final class VanillaTextFieldFocus {
    private VanillaTextFieldFocus() {
    }

    /**
     * Whether a vanilla text field on the screen currently has focus.
     * <p>
     * Checking {@code screen.getFocused()} alone is not enough: the creative
     * inventory search box calls {@code setFocused(true)} directly on the
     * {@link EditBox} when the search tab is selected, so it is not necessarily
     * the screen's focused child (fixes #58, where R/U/O triggered REI while
     * typing in the creative search field). Walk the focused chain first, then
     * the whole widget tree.
     */
    @ApiStatus.Internal
    public static boolean isVanillaTextFieldFocused(Screen screen) {
        if (screen == null) return false;
        GuiEventListener focused = screen.getFocused();
        while (focused != null) {
            if (isFocusedTextField(focused)) return true;
            focused = focused instanceof ContainerEventHandler handler ? handler.getFocused() : null;
        }
        Set<GuiEventListener> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<GuiEventListener> stack = new ArrayDeque<>();
        stack.add(screen);
        visited.add(screen);
        while (!stack.isEmpty()) {
            GuiEventListener listener = stack.pop();
            if (listener != screen && isFocusedTextField(listener)) return true;
            if (listener instanceof ContainerEventHandler handler) {
                for (GuiEventListener child : handler.children()) {
                    if (child != null && visited.add(child)) {
                        stack.push(child);
                    }
                }
            }
        }
        return false;
    }

    private static boolean isFocusedTextField(GuiEventListener listener) {
        if (listener instanceof EditBox editBox && editBox.isFocused()) return true;
        return listener instanceof RecipeBookComponent book && book.searchBox != null && book.searchBox.isFocused();
    }
}