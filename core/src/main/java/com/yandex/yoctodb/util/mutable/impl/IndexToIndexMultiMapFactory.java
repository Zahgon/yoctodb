/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.mutable.impl;

import com.yandex.yoctodb.util.mutable.IndexToIndexMultiMap;
import com.yandex.yoctodb.v1.V1DatabaseFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;

/**
 * Chooses the optimal {@link IndexToIndexMultiMap} implementation
 *
 * @author svyatoslav
 * @author incubos
 */
public final class IndexToIndexMultiMapFactory {

    private IndexToIndexMultiMapFactory() {
        // Can't instantiate
    }

    // For test coverage
    static {
        new IndexToIndexMultiMapFactory();
    }

    public static boolean hasDocumentsWithMultipleKeys(@NotNull final Collection<? extends Collection<Integer>> valueToDocuments, final int documentsCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IndexToIndexMultiMap buildIndexToIndexMultiMap(@NotNull final Collection<? extends Collection<Integer>> valueToDocuments, final int documentsCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IndexToIndexMultiMap buildIndexToIndexMultiMap(@Nullable final V1DatabaseFormat.MultiMapType type, @NotNull final Collection<? extends Collection<Integer>> valueToDocuments, final int documentsCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
