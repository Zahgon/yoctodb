/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util;

import com.google.common.base.Charsets;
import com.google.common.primitives.*;
import com.yandex.yoctodb.util.buf.Buffer;
import org.jetbrains.annotations.NotNull;
import java.nio.charset.Charset;

/**
 * A utility class containing methods to transform primitive Java types to big
 * endian unsigned comparable byte arrays
 *
 * @author incubos
 */
public class UnsignedByteArrays {

    private UnsignedByteArrays() {
        //
    }

    // For test coverage
    static {
        new UnsignedByteArrays();
    }

    private static final Charset UTF8 = Charsets.UTF_8;

    @NotNull
    public static UnsignedByteArray from(@NotNull final byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(@NotNull final Buffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(@NotNull final String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static String toString(@NotNull final UnsignedByteArray bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(final long l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long toLong(@NotNull final UnsignedByteArray bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(final char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int toInt(@NotNull final UnsignedByteArray bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(final short s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short toShort(@NotNull final UnsignedByteArray bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static UnsignedByteArray from(final byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte toByte(@NotNull final UnsignedByteArray bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final static UnsignedByteArray TRUE = from(new byte[] { 0x1 });

    private final static UnsignedByteArray FALSE = from(new byte[] { 0x0 });

    @NotNull
    public static UnsignedByteArray from(final boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean toBoolean(@NotNull final UnsignedByteArray bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int compare(@NotNull final Buffer left, long leftFrom, final long leftLength, @NotNull final Buffer right, long rightFrom, final long rightLength) {
        if (leftLength == 0 || rightLength == 0) {
            // one of arrays is empty
            return Long.compare(leftLength, rightLength);
        }
        // Adapted from Guava UnsignedBytes
        long length = Math.min(leftLength, rightLength);
        for (; length >= Longs.BYTES; leftFrom += Longs.BYTES, rightFrom += Longs.BYTES, length -= Longs.BYTES) {
            final long lw = left.getLong(leftFrom);
            final long rw = right.getLong(rightFrom);
            if (lw != rw) {
                return UnsignedLongs.compare(lw, rw);
            }
        }
        if (length >= Ints.BYTES) {
            final int lw = left.getInt(leftFrom);
            final int rw = right.getInt(rightFrom);
            if (lw != rw) {
                return UnsignedInts.compare(lw, rw);
            }
            leftFrom += Ints.BYTES;
            rightFrom += Ints.BYTES;
            length -= Ints.BYTES;
        }
        for (; length > 0; leftFrom++, rightFrom++, length--) {
            final int result = UnsignedBytes.compare(left.get(leftFrom), right.get(rightFrom));
            if (result != 0) {
                return result;
            }
        }
        return Long.compare(leftLength, rightLength);
    }

    public static int compare(@NotNull final Buffer left, final long leftFrom, final long leftLength, @NotNull final Buffer right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(@NotNull final Buffer left, @NotNull final Buffer right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
