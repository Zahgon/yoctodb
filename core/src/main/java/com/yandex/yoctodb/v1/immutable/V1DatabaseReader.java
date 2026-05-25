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

import com.yandex.yoctodb.immutable.*;
import com.yandex.yoctodb.util.buf.Buffer;
import com.yandex.yoctodb.util.mutable.ArrayBitSetPool;
import com.yandex.yoctodb.v1.V1DatabaseFormat;
import com.yandex.yoctodb.v1.V1DatabaseFormat.Feature;
import com.yandex.yoctodb.v1.immutable.segment.Segment;
import com.yandex.yoctodb.v1.immutable.segment.SegmentRegistry;
import java.util.stream.Collectors;
import net.jcip.annotations.ThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * Builds immutable {@link Database}s from bytes in V1 format
 *
 * @author incubos
 */
@ThreadSafe
public class V1DatabaseReader extends DatabaseReader {

    private static final int DIGEST_BUF_SIZE = 4096;

    public static final V1DatabaseFormat.Feature[] SUPPORTED_FEATURES = { Feature.LEGACY, Feature.ASCENDING_BIT_SET_INDEX, Feature.TRIE_BYTE_ARRAY_SORTED_SET };

    private static String supportedFormatsString() {
        return Arrays.stream(SUPPORTED_FEATURES).map(Enum::name).collect(Collectors.joining(", "));
    }

    private static Buffer calculateDigest(@NotNull final Buffer buffer) {
        final Buffer data = buffer.slice();
        final MessageDigest md;
        try {
            md = MessageDigest.getInstance(V1DatabaseFormat.getMessageDigestAlgorithm());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        md.reset();
        final byte[] buf = new byte[DIGEST_BUF_SIZE];
        while (data.remaining() >= buf.length) {
            data.get(buf);
            md.update(buf);
        }
        if (data.hasRemaining()) {
            md.update(data.toByteArray());
        }
        return Buffer.from(md.digest());
    }

    @NotNull
    @Override
    public IndexedDatabase from(@NotNull final Buffer buffer, @NotNull final ArrayBitSetPool bitSetPool, final boolean checksum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public Database composite(@NotNull final Collection<? extends IndexedDatabase> databases, @NotNull final ArrayBitSetPool bitSetPool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
