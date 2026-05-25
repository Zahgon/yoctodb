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

import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.nio.ByteBuffer;

/**
 * {@link ByteBuffer} wrapper implementation of {@link Buffer}
 *
 * @author incubos
 */
@NotThreadSafe
public final class ByteBufferWrapper extends Buffer {

    @NotNull
    private final ByteBuffer delegate;

    public ByteBufferWrapper(@NotNull final ByteBuffer delegate) {
        this.delegate = delegate;
    }

    @Override
    public long position() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer position(final long position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer advance(final long bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long limit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRemaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long remaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer get(byte[] dst, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer get(final byte[] dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte get(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInt(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLong(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getChar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getChar(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort(final long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer slice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer slice(final long length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Buffer slice(final long from, final long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
