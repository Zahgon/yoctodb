/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.query;

import com.yandex.yoctodb.query.simple.*;
import com.yandex.yoctodb.util.UnsignedByteArray;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/**
 * Abstract {@link Query} builder
 *
 * @author incubos
 */
@NotThreadSafe
public final class QueryBuilder {

    private QueryBuilder() {
        //
    }

    // For test coverage
    static {
        new QueryBuilder();
    }

    @NotNull
    public static Select select() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition eq(@NotNull final String fieldName, @NotNull final UnsignedByteArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition lt(@NotNull final String fieldName, @NotNull final UnsignedByteArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition lte(@NotNull final String fieldName, @NotNull final UnsignedByteArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition gt(@NotNull final String fieldName, @NotNull final UnsignedByteArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition gte(@NotNull final String fieldName, @NotNull final UnsignedByteArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition in(@NotNull final String fieldName, @NotNull final UnsignedByteArray... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static TermCondition in(@NotNull final String fieldName, @NotNull final UnsignedByteArray from, final boolean fromInclusive, @NotNull final UnsignedByteArray to, final boolean toInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Condition not(@NotNull final Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    private static Collection<Condition> collect(@NotNull final Condition c1, @NotNull final Condition c2, final Condition[] rest) {
        final Collection<Condition> conditions = new ArrayList<>(rest.length + 2);
        conditions.add(c1);
        conditions.add(c2);
        if (rest.length > 0)
            conditions.addAll(Arrays.asList(rest));
        return conditions;
    }

    @NotNull
    public static Condition or(@NotNull final Condition c1, @NotNull final Condition c2, final Condition... rest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Condition and(@NotNull final Condition c1, @NotNull final Condition c2, final Condition... rest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Order asc(@NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    public static Order desc(@NotNull final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
