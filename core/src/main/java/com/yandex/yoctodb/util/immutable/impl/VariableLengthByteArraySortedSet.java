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
import com.yandex.yoctodb.util.UnsignedByteArrays;
import com.yandex.yoctodb.util.buf.Buffer;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;

/**
 * {@link com.yandex.yoctodb.util.immutable.ByteArraySortedSet} with variable
 * sized elements
 *
 * @author incubos
 */
@Immutable
public final class VariableLengthByteArraySortedSet extends AbstractByteArraySortedSet {

    private final int size;

    @NotNull
    private final Buffer offsets;

    @NotNull
    private final Buffer elements;

    public static VariableLengthByteArraySortedSet from(@NotNull final Buffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private VariableLengthByteArraySortedSet(final int size, @NotNull final Buffer offsets, @NotNull final Buffer elements) {
        assert size >= 0 : "Negative size";
        this.size = size;
        this.offsets = offsets;
        this.elements = elements;
    }

    @Override
    protected int compare(final int ith, @NotNull final Buffer that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
