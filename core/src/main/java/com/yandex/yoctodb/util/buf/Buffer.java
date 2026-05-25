/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.buf;

import com.yandex.yoctodb.util.UnsignedByteArrays;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/**
 * Read only {@code long} addressed implementation of {@link java.nio.Buffer}
 *
 * @author incubos
 */
@NotThreadSafe
public abstract class Buffer implements Comparable<Buffer> {

    @NotNull
    public static Buffer from(@NotNull final ByteBuffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Buffer from(@NotNull final byte[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Buffer from(@NotNull final FileChannel file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Buffer mmap(@NotNull final File f, @SuppressWarnings("SameParameterValue") final boolean forceToMemory) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Buffer mmap(@NotNull final File f) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract long position();

    public abstract Buffer position(final long position);

    public abstract Buffer advance(final long bytes);

    public abstract long limit();

    public abstract boolean hasRemaining();

    public abstract long remaining();

    public byte[] toByteArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Buffer get(byte[] dst, int offset, int length);

    public abstract Buffer get(byte[] dst);

    public abstract byte get();

    public abstract byte get(long index);

    public abstract int getInt();

    public abstract int getInt(long index);

    public abstract long getLong();

    public abstract long getLong(long index);

    public abstract char getChar();

    public abstract char getChar(long index);

    public abstract short getShort();

    public abstract short getShort(long index);

    public Buffer slice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Buffer slice(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Buffer slice(long from, long size);

    @Override
    public boolean equals(final Object ob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(@NotNull final Buffer that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
