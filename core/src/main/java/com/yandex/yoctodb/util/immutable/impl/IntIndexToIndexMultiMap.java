/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.immutable.impl;

import com.yandex.yoctodb.util.buf.Buffer;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.yandex.yoctodb.util.immutable.IndexToIndexMultiMap;
import com.yandex.yoctodb.util.immutable.IntToIntArray;
import com.yandex.yoctodb.util.mutable.BitSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * @author svyatoslav
 */
@Immutable
public final class IntIndexToIndexMultiMap implements IndexToIndexMultiMap {

    private final int keysCount;

    @NotNull
    private final Buffer offsets;

    @NotNull
    private final Buffer elements;

    @NotNull
    public static IntIndexToIndexMultiMap from(@NotNull final Buffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private IntIndexToIndexMultiMap(final int keysCount, @NotNull final Buffer offsets, @NotNull final Buffer elements) {
        assert keysCount >= 0 : "Negative keys count";
        this.keysCount = keysCount;
        this.offsets = offsets;
        this.elements = elements;
    }

    @Override
    public boolean get(@NotNull final BitSet dest, final int key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getFrom(@NotNull final BitSet dest, final int fromInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean fill(@NotNull final BitSet dest, final long from, final int count) {
        boolean result = false;
        long current = from;
        int remaining = count;
        while (remaining > 0) {
            int size = elements.getInt(current);
            current += 4L;
            result |= size > 0;
            for (; 0 < size; size--) {
                dest.set(elements.getInt(current));
                current += 4L;
            }
            remaining--;
        }
        return result;
    }

    @Override
    public boolean getTo(@NotNull final BitSet dest, final int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBetween(@NotNull final BitSet dest, final int fromInclusive, final int toExclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getKeysCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private IntToIntArray getFilteredValues(final int key, @NotNull final BitSet valueFilter) {
        assert 0 <= key && key < keysCount;
        final long start = offsets.getLong(((long) key) << 3);
        final int size = elements.getInt(start);
        assert size > 0;
        int[] values = null;
        int count = 0;
        long valueOffset = start + 4L;
        for (int i = 0; i < size; i++) {
            final int value = elements.getInt(valueOffset);
            if (valueFilter.get(value)) {
                // Lazy allocation
                if (values == null) {
                    values = new int[size - i];
                }
                values[count] = value;
                count++;
            }
            valueOffset += 4L;
        }
        if (values == null) {
            return null;
        } else {
            return new IntToIntArray(key, values, count);
        }
    }

    @NotNull
    @Override
    public Iterator<IntToIntArray> ascending(@NotNull final BitSet valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Iterator<IntToIntArray> descending(@NotNull final BitSet valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
