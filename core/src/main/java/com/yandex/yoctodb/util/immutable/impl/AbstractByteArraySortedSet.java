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

import com.yandex.yoctodb.util.buf.Buffer;
import net.jcip.annotations.Immutable;
import org.jetbrains.annotations.NotNull;
import com.yandex.yoctodb.util.immutable.ByteArraySortedSet;

/**
 * Implementation of common binary search logic in {@link ByteArraySortedSet}
 *
 * @author incubos
 */
@Immutable
abstract class AbstractByteArraySortedSet implements ByteArraySortedSet {

    protected abstract int compare(int ith, @NotNull Buffer that);

    @Override
    public int indexOf(@NotNull final Buffer e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOfGreaterThan(@NotNull final Buffer e, final boolean orEquals, final int upToIndexInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOfLessThan(@NotNull final Buffer e, final boolean orEquals, final int fromIndexInclusive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
