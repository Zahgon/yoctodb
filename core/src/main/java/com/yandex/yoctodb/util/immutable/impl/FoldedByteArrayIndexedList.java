/*
 * (C) YANDEX LLC, 2014-2019
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.immutable.impl;

import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.immutable.ByteArrayIndexedList;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;
import java.util.function.Function;

/**
 * {@link com.yandex.yoctodb.util.immutable.ByteArrayIndexedList} with fixed size
 * elements
 *
 * @author irenkamalova
 */
@Immutable
public final class FoldedByteArrayIndexedList implements ByteArrayIndexedList {

    private final int elementCount;

    @NotNull
    private final Function<Integer, Integer> getOffsetIndex;

    @NotNull
    private final Buffer elements;

    @NotNull
    private final Buffer offsets;

    @NotNull
    private final Buffer indexes;

    @NotNull
    public static ByteArrayIndexedList from(@NotNull final Buffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FoldedByteArrayIndexedList(final int elementCount, final int sizeOfIndexOffsetValue, @NotNull final Buffer indexes, @NotNull final Buffer offsets, @NotNull final Buffer elements) {
        assert elementCount >= 0 : "Negative element count";
        this.elementCount = elementCount;
        this.indexes = indexes;
        this.elements = elements;
        this.offsets = offsets;
        if (sizeOfIndexOffsetValue == Byte.BYTES) {
            this.getOffsetIndex = this::oneByteToInt;
        } else if (sizeOfIndexOffsetValue == Short.BYTES) {
            this.getOffsetIndex = this::twoBytesToInt;
        } else {
            this.getOffsetIndex = this::fourBytesToInt;
        }
    }

    @NotNull
    @Override
    public Buffer get(final int docId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLongUnsafe(final int docId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIntUnsafe(final int docId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShortUnsafe(final int docId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getCharUnsafe(final int docId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getByteUnsafe(final int docId) {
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

    private int oneByteToInt(int docId) {
        return (Byte.toUnsignedInt(indexes.get(docId)));
    }

    private int twoBytesToInt(int docId) {
        return (Short.toUnsignedInt(indexes.getShort(docId * Short.BYTES)));
    }

    private int fourBytesToInt(int docId) {
        return indexes.getInt(docId * Integer.BYTES);
    }
}
