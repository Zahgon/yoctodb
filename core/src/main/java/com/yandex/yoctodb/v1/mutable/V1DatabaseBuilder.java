/*
 * (C) YANDEX LLC, 2014-2016
 *
 * The Source Code called "YoctoDB" available at
 * https://github.com/yandex/yoctodb is subject to the terms of the
 * Mozilla Public License, v. 2.0 (hereinafter referred to as the "License").
 *
 * A copy of the License is also available at http://mozilla.org/MPL/2.0/.
 */
package com.yandex.yoctodb.v1.mutable;

import com.google.common.primitives.Ints;
import com.yandex.yoctodb.DatabaseFormat;
import com.yandex.yoctodb.mutable.DatabaseBuilder;
import com.yandex.yoctodb.mutable.DocumentBuilder;
import com.yandex.yoctodb.util.MessageDigestOutputStreamWrapper;
import com.yandex.yoctodb.util.OutputStreamWritable;
import com.yandex.yoctodb.util.UnsignedByteArray;
import com.yandex.yoctodb.v1.V1DatabaseFormat;
import com.yandex.yoctodb.v1.V1DatabaseFormat.Feature;
import com.yandex.yoctodb.v1.mutable.segment.*;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * {@link DatabaseBuilder} implementation in V1 format
 *
 * @author incubos
 */
@NotThreadSafe
public final class V1DatabaseBuilder extends Freezable implements DatabaseBuilder {

    private int currentDocumentId = 0;

    private final Map<String, IndexSegment> indexes = new HashMap<>();

    @NotNull
    @Override
    public DatabaseBuilder merge(@NotNull final DocumentBuilder document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NotNull
    @Override
    public OutputStreamWritable buildWritable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
