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
import com.yandex.yoctodb.immutable.Database;
import com.yandex.yoctodb.immutable.DocumentProvider;
import com.yandex.yoctodb.immutable.IndexedDatabase;
import com.yandex.yoctodb.query.DocumentProcessor;
import com.yandex.yoctodb.query.Query;
import com.yandex.yoctodb.query.ScoredDocument;
import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.mutable.ArrayBitSetPool;
import com.yandex.yoctodb.util.mutable.BitSet;
import com.yandex.yoctodb.util.mutable.impl.ReadOnlyOneBitSet;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;
import java.util.*;

/**
 * Composite database for a set of {@link V1Database}s
 *
 * @author incubos
 */
@Immutable
public final class V1CompositeDatabase implements Database {

    private static final Comparator<ScoredDocument> SCORED_DOCUMENT_COMPARATOR = new Comparator<ScoredDocument>() {

        @SuppressWarnings("unchecked")
        @Override
        public int compare(final ScoredDocument o1, final ScoredDocument o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    @NotNull
    private final List<IndexedDatabase> databases;

    @NotNull
    private final ArrayBitSetPool bitSetPool;

    @NotNull
    private final int[] documentOffsets;

    private final int documentCount;

    public V1CompositeDatabase(@NotNull final Collection<? extends IndexedDatabase> databases, @NotNull final ArrayBitSetPool bitSetPool) {
        this.databases = new ArrayList<>(databases);
        this.documentOffsets = new int[databases.size()];
        int documentCount = 0;
        int i = 0;
        for (DocumentProvider db : this.databases) {
            documentOffsets[i] = documentCount;
            documentCount += db.getDocumentCount();
            i++;
        }
        this.documentCount = documentCount;
        this.bitSetPool = bitSetPool;
    }

    @Override
    public int getDocumentCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int databaseByDocIndex(final int i) {
        assert 0 <= i && i < this.documentCount;
        final int offsetIndex = Arrays.binarySearch(documentOffsets, i);
        return offsetIndex >= 0 ? offsetIndex : -offsetIndex - 2;
    }

    @NotNull
    @Override
    public Buffer getDocument(final int i) {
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
