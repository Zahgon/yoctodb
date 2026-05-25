/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.v1.immutable;

import com.google.common.collect.Iterators;
import com.yandex.yoctodb.immutable.*;
import com.yandex.yoctodb.mutable.DocumentBuilder;
import com.yandex.yoctodb.query.DocumentProcessor;
import com.yandex.yoctodb.query.Query;
import com.yandex.yoctodb.query.ScoredDocument;
import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.mutable.ArrayBitSetPool;
import com.yandex.yoctodb.util.mutable.BitSet;
import com.yandex.yoctodb.util.mutable.impl.ReadOnlyOneBitSet;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import static java.util.Collections.unmodifiableMap;

/**
 * Immutable {@link Database} implementation in V1 format
 *
 * @author incubos
 */
@Immutable
public final class V1Database implements IndexedDatabase {

    private final int size;

    @NotNull
    private final Map<String, FilterableIndex> filters;

    @NotNull
    private final Map<String, SortableIndex> sorters;

    @NotNull
    private final Map<String, StoredIndex> storers;

    @NotNull
    private final ArrayBitSetPool bitSetPool;

    public V1Database(final int size, @NotNull final Map<String, FilterableIndex> filters, @NotNull final Map<String, SortableIndex> sorters, @NotNull final Map<String, StoredIndex> storers, @NotNull final ArrayBitSetPool bitSetPool) {
        assert size >= 0;
        this.size = size;
        this.filters = unmodifiableMap(new HashMap<>(filters));
        this.sorters = unmodifiableMap(new HashMap<>(sorters));
        this.storers = unmodifiableMap(new HashMap<>(storers));
        this.bitSetPool = bitSetPool;
    }

    @NotNull
    @Override
    public Buffer getDocument(final int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDocumentCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public FilterableIndex getFilter(@NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public SortableIndex getSorter(@NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Buffer getFieldValue(final int document, @NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getLongValue(final int document, @NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getIntValue(final int document, @NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShortValue(final int document, @NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getCharValue(final int document, @NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getByteValue(final int document, @NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(@NotNull final Query query, @NotNull final DocumentProcessor processor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int executeAndUnlimitedCount(@NotNull final Query query, @NotNull final DocumentProcessor processor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int count(@NotNull final Query query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
