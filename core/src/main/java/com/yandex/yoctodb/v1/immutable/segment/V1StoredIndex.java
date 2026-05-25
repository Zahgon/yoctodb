package com.yandex.yoctodb.v1.immutable.segment;

import com.yandex.yoctodb.immutable.StoredIndex;
import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.immutable.ByteArrayIndexedList;
import com.yandex.yoctodb.util.immutable.impl.FoldedByteArrayIndexedList;
import com.yandex.yoctodb.util.immutable.impl.VariableLengthByteArrayIndexedList;
import com.yandex.yoctodb.v1.V1DatabaseFormat;
import org.jetbrains.annotations.NotNull;

/**
 * Immutable {@link StoredIndex} implementation
 *
 * @author incubos
 */
public class V1StoredIndex implements StoredIndex, Segment {

    @NotNull
    private final String fieldName;

    @NotNull
    private final ByteArrayIndexedList values;

    V1StoredIndex(@NotNull final String fieldName, @NotNull final ByteArrayIndexedList values) {
        // May be constructed only from SegmentReader
        this.fieldName = fieldName;
        this.values = values;
    }

    @NotNull
    @Override
    public String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Buffer getStoredValue(final int document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLongValue(final int document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIntValue(final int document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShortValue(final int document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getCharValue(final int document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getByteValue(final int document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void registerReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
