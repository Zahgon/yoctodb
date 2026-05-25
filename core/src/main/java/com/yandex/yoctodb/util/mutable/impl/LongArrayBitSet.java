/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.mutable.impl;

import com.google.common.primitives.Longs;
import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.mutable.ArrayBitSet;
import com.yandex.yoctodb.util.mutable.BitSet;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.util.Arrays;

/**
 * {@link BitSet} implementation based on {@code long} array.
 *
 * Based on Lucene {@code FixedBitSet}.
 *
 * @author incubos
 */
@NotThreadSafe
public final class LongArrayBitSet implements ArrayBitSet {

    private final int size;

    private final int usedWords;

    @NotNull
    private final long[] words;

    private LongArrayBitSet(final int size, @NotNull final long[] words) {
        assert size >= 0;
        assert words.length >= arraySize(size);
        this.size = size;
        this.usedWords = arraySize(size);
        this.words = words;
    }

    static int arraySize(final int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    static ArrayBitSet zero(final int size, @NotNull final long[] words) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static ArrayBitSet zero(final int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static ArrayBitSet one(final int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int cardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public long[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean get(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean inverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean and(@NotNull final BitSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean or(@NotNull final BitSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean xor(@NotNull BitSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean and(@NotNull Buffer longArrayBitSetInByteBuffer, long startPosition, int bitSetSizeInLongs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean or(@NotNull final Buffer longArrayBitSetInByteBuffer, final long startPosition, final int bitSetSizeInLongs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean xor(@NotNull Buffer longArrayBitSetInByteBuffer, long startPosition, int bitSetSizeInLongs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link java.util.BitSet#nextSetBit(int)}
     */
    @Override
    public int nextSetBit(final int fromIndexInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
