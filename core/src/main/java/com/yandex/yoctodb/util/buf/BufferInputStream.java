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
import java.io.InputStream;

/**
 * {@link java.io.InputStream} implementation wrapping {@link com.yandex.yoctodb.util.buf.Buffer}
 *
 * @author dimas
 * @author incubos
 */
@NotThreadSafe
public final class BufferInputStream extends InputStream {

    @NotNull
    private final Buffer buf;

    public BufferInputStream(@NotNull final Buffer buf) {
        this.buf = buf;
    }

    public int read() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int read(@NotNull final byte[] bytes, final int off, final int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
