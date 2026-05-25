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
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/**
 * Big-endian implementation of {@link Buffer} based on {@link FileChannel}
 *
 * @author incubos
 */
@NotThreadSafe
public final class FileChannelBuffer extends Buffer {

    @NotNull
    private final FileChannel ch;

    private final long offset;

    private final long limit;

    private long position;

    public FileChannelBuffer(@NotNull final FileChannel ch) {
        this.ch = ch;
        this.offset = 0L;
        try {
            this.limit = ch.size();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.position = 0L;
    }

    private FileChannelBuffer(@NotNull final FileChannel ch, final long offset, final long limit) {
        assert 0 <= offset;
        assert 0 <= limit;
        try {
            assert offset + limit <= ch.size();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.ch = ch;
        this.offset = offset;
        this.limit = limit;
        this.position = 0L;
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
    public char getChar(final long index) {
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
    public Buffer slice(final long from, final long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Temporary buffers
    private final ThreadLocal<ByteBuffer> byteBufCache = new ThreadLocal<ByteBuffer>() {

        @Override
        protected ByteBuffer initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private final ThreadLocal<ByteBuffer> shortBufCache = new ThreadLocal<ByteBuffer>() {

        @Override
        protected ByteBuffer initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private final ThreadLocal<ByteBuffer> intBufCache = new ThreadLocal<ByteBuffer>() {

        @Override
        protected ByteBuffer initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private final ThreadLocal<ByteBuffer> longBufCache = new ThreadLocal<ByteBuffer>() {

        @Override
        protected ByteBuffer initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private final ThreadLocal<ByteBuffer> charBufCache = new ThreadLocal<ByteBuffer>() {

        @Override
        protected ByteBuffer initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };
}
