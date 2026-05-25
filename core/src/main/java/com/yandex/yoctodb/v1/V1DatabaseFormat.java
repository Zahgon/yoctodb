/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.v1;

import com.yandex.yoctodb.DatabaseFormat;
import com.yandex.yoctodb.immutable.DatabaseReader;
import com.yandex.yoctodb.mutable.DatabaseBuilder;
import com.yandex.yoctodb.mutable.DocumentBuilder;
import com.yandex.yoctodb.v1.immutable.V1DatabaseReader;
import com.yandex.yoctodb.v1.mutable.V1DatabaseBuilder;
import com.yandex.yoctodb.v1.mutable.V1DocumentBuilder;
import net.jcip.annotations.ThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReference;

/**
 * First {@link DatabaseFormat} implementation
 *
 * @author incubos
 */
@ThreadSafe
public final class V1DatabaseFormat extends DatabaseFormat {

    private final static DatabaseReader DATABASE_READER = new V1DatabaseReader();

    private final static AtomicReference<String> messageDigestAlgorithm = new AtomicReference<>("MD5");

    public final static DatabaseFormat INSTANCE = new V1DatabaseFormat();

    private V1DatabaseFormat() {
        // Empty
    }

    @NotNull
    public static String getMessageDigestAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setMessageDigestAlgorithm(@NotNull final String algorithm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final static AtomicReference<Integer> digestSize = // MD5 size
    new AtomicReference<>(16);

    @NotNull
    public static Integer getDigestSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setDigestSizeInBytes(final int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Feature {

        // 0b110
        LEGACY(6),
        ASCENDING_BIT_SET_INDEX(1 << 3),
        TRIE_BYTE_ARRAY_SORTED_SET(1 << 4);

        private final int code;

        Feature(final int code) {
            this.code = code;
        }

        public static int clearSupported(int value, final Feature... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static int intValue(final Feature... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Segment types
    public enum SegmentType {

        // External segments should start from 10E6
        FIXED_LENGTH_FILTER(1000),
        VARIABLE_LENGTH_FILTER(2000),
        FIXED_LENGTH_SORTABLE_INDEX(3000),
        VARIABLE_LENGTH_SORTABLE_INDEX(4000),
        FIXED_LENGTH_FULL_INDEX(5000),
        VARIABLE_LENGTH_FULL_INDEX(6000),
        VARIABLE_LENGTH_FOLDED_INDEX(7000),
        VARIABLE_LENGTH_STORED_INDEX(8000),
        TRIE_FILTER(9000);

        private final int code;

        SegmentType(final int code) {
            this.code = code;
        }

        public int getCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum MultiMapType {

        LIST_BASED(1000), LONG_ARRAY_BIT_SET_BASED(2000), ASCENDING_BIT_SET_BASED(3000);

        private final int code;

        MultiMapType(final int code) {
            this.code = code;
        }

        public int getCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @NotNull
    @Override
    public DocumentBuilder newDocumentBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public DatabaseBuilder newDatabaseBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public DatabaseReader getDatabaseReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
