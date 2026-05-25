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
import com.yandex.yoctodb.util.mutable.ArrayBitSet;
import com.yandex.yoctodb.util.mutable.impl.LongArrayBitSet;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;
import com.yandex.yoctodb.util.immutable.IndexToIndexMultiMap;
import com.yandex.yoctodb.util.immutable.IntToIntArray;
import com.yandex.yoctodb.util.mutable.BitSet;
import java.util.Iterator;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * @author svyatoslav
 */
@Immutable
public class BitSetIndexToIndexMultiMap implements IndexToIndexMultiMap {

    private final int keysCount;

    @NotNull
    private final Buffer elements;

    private final int bitSetSizeInLongs;

    private final long bitSetSizeInBytes;

    @NotNull
    public static BitSetIndexToIndexMultiMap from(@NotNull final Buffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BitSetIndexToIndexMultiMap(final int keysCount, @NotNull final Buffer elements, final int bitSetSizeInLongs) {
        assert keysCount >= 0 : "Negative keys count";
        this.keysCount = keysCount;
        this.bitSetSizeInLongs = bitSetSizeInLongs;
        this.bitSetSizeInBytes = ((long) bitSetSizeInLongs) << 3;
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

    @NotNull
    private IntToIntArray getIntToIntArray(@NotNull final BitSet valueFilter, final ArrayBitSet dest, final int i) {
        dest.clear();
        get(dest, i);
        dest.and(valueFilter);
        final int count = dest.cardinality();
        return new IntToIntArray(i, IntStream.iterate(dest.nextSetBit(0), b -> dest.nextSetBit(b + 1)).limit(count).toArray(), count);
    }
}
