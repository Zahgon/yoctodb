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

import org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/**
 * Wraps {@link OutputStream} and updates {@link MessageDigest} accordingly
 *
 * @author incubos
 */
public final class MessageDigestOutputStreamWrapper extends OutputStream {

    @NotNull
    private final OutputStream delegate;

    @NotNull
    private final MessageDigest digest;

    public MessageDigestOutputStreamWrapper(@NotNull final OutputStream delegate, @NotNull final MessageDigest digest) {
        this.delegate = delegate;
        this.digest = digest;
    }

    @NotNull
    public byte[] digest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(final int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(@NotNull final byte[] b, final int off, final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
