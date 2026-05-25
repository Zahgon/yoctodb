/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.query.simple;

import com.yandex.yoctodb.immutable.IndexedDatabase;
import com.yandex.yoctodb.query.*;
import com.yandex.yoctodb.util.mutable.ArrayBitSetPool;
import com.yandex.yoctodb.util.mutable.BitSet;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;

/**
 * Where clause
 *
 * @author incubos
 */
@NotThreadSafe
public final class SimpleWhereClause implements Where {

    @NotNull
    private final SimpleSelect select;

    public SimpleWhereClause(@NotNull final SimpleSelect delegate) {
        this.select = delegate;
    }

    @NotNull
    @Override
    public Where and(@NotNull final Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Delegated
    @Override
    public int getSkip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasSorting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Where where(@NotNull final Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public OrderBy orderBy(@NotNull final Order order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Select skip(final int skip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Select limit(final int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public BitSet filteredUnlimited(@NotNull final IndexedDatabase database, @NotNull final ArrayBitSetPool bitSetPool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Iterator<? extends ScoredDocument<?>> sortedUnlimited(@NotNull final BitSet docs, @NotNull final IndexedDatabase database, @NotNull final ArrayBitSetPool bitSetPool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CloneDoesntCallSuperClone")
    @NotNull
    @Override
    public Where clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
