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

import com.google.common.primitives.Bytes;
import com.google.common.primitives.UnsignedBytes;
import com.yandex.yoctodb.util.buf.Buffer;
import net.jcip.annotations.Immutable;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;

/**
 * A wrapper for {@code byte[]} providing {@code equals()} and {@code
 * hashCode()} implementations. The array is supposed to be immutable.
 *
 * Bytes in the byte array are treated as unsigned.
 *
 * @author incubos
 */
@Immutable
@NotThreadSafe
public final class UnsignedByteArray implements Comparable<UnsignedByteArray>, Iterable<Byte>, OutputStreamWritable {

    @NotNull
    final byte[] data;

    private int hash;

    UnsignedByteArray(@NotNull final byte[] data) {
        this.data = data;
    }

    @NotNull
    public Buffer toByteBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Byte> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(@NotNull final OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(@NotNull final UnsignedByteArray o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
