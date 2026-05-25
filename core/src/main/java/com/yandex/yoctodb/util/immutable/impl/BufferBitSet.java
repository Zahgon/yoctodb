/*
 * (C) YANDEX LLC, 2014-2018
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.immutable.impl;

import com.yandex.yoctodb.util.buf.Buffer;
import org.jetbrains.annotations.NotNull;

public class BufferBitSet {

    public static boolean get(@NotNull final Buffer buf, final long bufferOffset, final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int nextSetBit(@NotNull final Buffer buf, final long bufferOffset, final int sizeHint, final int fromIndexInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param buf buffer with array of long, representing bit set
     * @param bufferOffset offset in buffer where array starts
     * @param bitIndex index of desired bit
     * @return number of set bits from 0 until {@code bitIndex}
     */
    public static int cardinalityTo(@NotNull final Buffer buf, final long bufferOffset, final int bitIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int arraySize(final int bitCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
