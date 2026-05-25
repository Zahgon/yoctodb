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

import com.yandex.yoctodb.util.buf.Buffer;
import net.jcip.annotations.ThreadSafe;
import org.jetbrains.annotations.NotNull;
import com.yandex.yoctodb.util.mutable.BitSet;

/**
 * Read-only zero {@link BitSet} implementation
 *
 * @author incubos
 */
@ThreadSafe
public final class ReadOnlyZeroBitSet implements BitSet {

    private final int size;

    public ReadOnlyZeroBitSet(final int size) {
        this.size = size;
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int cardinality() {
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
