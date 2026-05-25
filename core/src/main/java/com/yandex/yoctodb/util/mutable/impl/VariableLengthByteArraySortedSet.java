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

import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.yandex.yoctodb.util.OutputStreamWritable;
import com.yandex.yoctodb.util.UnsignedByteArray;
import com.yandex.yoctodb.util.mutable.ByteArraySortedSet;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.OutputStream;
import java.util.SortedSet;

/**
 * {@link ByteArraySortedSet} with variable sized elements
 *
 * @author incubos
 */
@NotThreadSafe
public final class VariableLengthByteArraySortedSet extends AbstractByteArraySortedSet {

    private final long sizeInBytes;

    public VariableLengthByteArraySortedSet(@NotNull final SortedSet<UnsignedByteArray> elements) {
        super(elements);
        long elementSize = 0;
        for (OutputStreamWritable e : elements) elementSize += e.getSizeInBytes();
        this.sizeInBytes = // Element count
        4L + // Element offsets
        8L * (elements.size() + 1) + // Element array size
        elementSize;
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
