package com.yandex.yoctodb.util.mutable.impl;

import com.yandex.yoctodb.util.mutable.ArrayBitSet;
import com.yandex.yoctodb.util.mutable.ArrayBitSetPool;
import net.jcip.annotations.ThreadSafe;
import org.jetbrains.annotations.NotNull;

/**
 * Noncaching {@link ArrayBitSetPool} implementation
 *
 * @author incubos
 */
@ThreadSafe
public final class AllocatingArrayBitSetPool implements ArrayBitSetPool {

    public static final ArrayBitSetPool INSTANCE = new AllocatingArrayBitSetPool();

    private AllocatingArrayBitSetPool() {
        // Do nothing
    }

    @NotNull
    @Override
    public ArrayBitSet borrowSet(final int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnSet(@NotNull final ArrayBitSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
