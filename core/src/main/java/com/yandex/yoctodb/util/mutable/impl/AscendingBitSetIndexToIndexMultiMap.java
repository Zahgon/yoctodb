/*
 * (C) YANDEX LLC, 2014-2018
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.util.mutable.impl;

import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.yandex.yoctodb.util.OutputStreamWritable;
import com.yandex.yoctodb.util.mutable.ArrayBitSet;
import com.yandex.yoctodb.util.mutable.IndexToIndexMultiMap;
import com.yandex.yoctodb.v1.V1DatabaseFormat;
import net.jcip.annotations.Immutable;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;

/**
 * {@link IndexToIndexMultiMap} implementation based on grouped {@link LongArrayBitSet}s
 * For more information see {@link com.yandex.yoctodb.util.immutable.impl.AscendingBitSetIndexToIndexMultiMap}
 *
 * @author Andrey Korzinev (ya-goodfella@yandex.com)
 */
@Immutable
@NotThreadSafe
public class AscendingBitSetIndexToIndexMultiMap implements IndexToIndexMultiMap, OutputStreamWritable {

    private final int documentsCount;

    @NotNull
    private final Collection<? extends Collection<Integer>> map;

    public AscendingBitSetIndexToIndexMultiMap(@NotNull final Collection<? extends Collection<Integer>> map, final int documentsCount) {
        if (documentsCount < 0)
            throw new IllegalArgumentException("Negative document count");
        this.map = map;
        this.documentsCount = documentsCount;
    }

    @Override
    public long getSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(@NotNull final OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
