/*
 * This file is licensed under the MIT License, part of Roughly Enough Items.
 * Copyright (c) 2018, 2019, 2020, 2021, 2022, 2023 shedaniel
 * Recipe tag isolation adapted from Just Enough Items (MIT), copyright (c) 2014-2015 mezz.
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

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

/** Resolve local recipes against the connection's elements without rebinding its tags. */
final class LocalRecipeLookup<T> implements HolderLookup.RegistryLookup.Delegate<T> {
    private final Registry<T> registry;
    private final Map<TagKey<T>, HolderSet.Named<T>> localTags = new HashMap<>();

    LocalRecipeLookup(Registry<T> registry, ResourceManager resources) {
        this.registry = registry;
        TagLoader.loadTagsForRegistry(resources, registry.key(), (id, required) -> registry.get(id))
                .forEach((key, values) -> {
                    HolderSet.Named<T> tag = new HolderSet.Named<T>(registry, key) {
                        @Override
                        public boolean contains(Holder<T> holder) {
                            // The holder itself only knows its server-side memberships.
                            return contents().contains(holder);
                        }
                    };
                    tag.bind(values);
                    localTags.put(key, tag);
                });
    }

    @Override
    public HolderLookup.RegistryLookup<T> parent() {
        return registry;
    }

    @Override
    public Optional<HolderSet.Named<T>> get(TagKey<T> key) {
        return Optional.ofNullable(localTags.get(key)).or(() -> registry.get(key));
    }

    @Override
    public Stream<HolderSet.Named<T>> listTags() {
        return Stream.concat(localTags.values().stream(),
                registry.listTags().filter(tag -> !localTags.containsKey(tag.key())));
    }
}
