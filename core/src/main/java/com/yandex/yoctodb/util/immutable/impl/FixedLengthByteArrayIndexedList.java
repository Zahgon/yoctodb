/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.immutable.impl;

import com.google.common.primitives.Shorts;
import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.immutable.ByteArrayIndexedList;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;

/**
 * Fixed length immutable implementation of {@link ByteArrayIndexedList}
 *
 * @author incubos
 */
@Immutable
public class FixedLengthByteArrayIndexedList implements ByteArrayIndexedList {

    private final int elementSize;

    private final int elementCount;

    private final Buffer elements;

    @NotNull
    public static ByteArrayIndexedList from(@NotNull final Buffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FixedLengthByteArrayIndexedList(final int elementSize, final int elementCount, final Buffer elements) {
        assert elementSize >= 0 : "Negative element size";
        assert elementCount >= 0 : "Negative element count";
        this.elementSize = elementSize;
        this.elementCount = elementCount;
        this.elements = elements;
    }

    @NotNull
    @Override
    public Buffer get(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLongUnsafe(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIntUnsafe(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShortUnsafe(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getCharUnsafe(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getByteUnsafe(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
