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
import com.yandex.yoctodb.util.UnsignedByteArray;
import com.yandex.yoctodb.util.common.BufferIterator;
import com.yandex.yoctodb.util.common.TrieNodeMetadata;
import com.yandex.yoctodb.util.mutable.ArrayBitSet;
import com.yandex.yoctodb.util.mutable.ByteArraySortedSet;
import com.yandex.yoctodb.v1.mutable.segment.Freezable;
import net.jcip.annotations.NotThreadSafe;
import org.jetbrains.annotations.NotNull;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

/**
 * Trie-based implementation for keys storage.
 * Provides an average complexity O(|key|) for all operations with
 * worst-case performance proportional to the depth of compressed trie.
 *
 * @author Andrey Korzinev (ya-goodfella@yandex.com)
 */
@NotThreadSafe
public class TrieByteArraySortedSet implements ByteArraySortedSet {

    private static class Trie extends Freezable implements OutputStreamWritable {

        private final List<Byte> prefix = new LinkedList<>();

        private SortedMap<Integer, Trie> edges = new TreeMap<>();

        private Integer value = null;

        private long offset;

        void append(UnsignedByteArray key, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void compress() {
            while (edges.size() == 1 && value == null) {
                int key = edges.firstKey();
                prefix.add((byte) key);
                Trie child = edges.get(key);
                prefix.addAll(child.prefix);
                edges = child.edges;
                value = child.value;
            }
            for (Trie edge : edges.values()) {
                edge.compress();
            }
        }

        void markDone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int valueOf(@NotNull BufferIterator bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void append(Iterator<Byte> bytes, int value) {
            if (bytes.hasNext()) {
                final int key = Byte.toUnsignedInt(bytes.next());
                Trie node = edges.get(key);
                if (node == null) {
                    node = new Trie();
                    edges.put(key, node);
                }
                node.append(bytes, value);
            } else {
                assert this.value == null;
                this.value = value;
            }
        }

        private long getNodeSizeInBytes() {
            // metadata
            long size = Byte.BYTES;
            if (prefix.size() > 0) {
                size += // size of prefix
                Integer.BYTES + // prefix elements
                Byte.BYTES * prefix.size();
            }
            if (value != null) {
                // value
                size += Integer.BYTES;
            }
            if (edges.size() == 1) {
                size += // edge key
                Byte.BYTES + // offset to next edge
                Long.BYTES;
            } else if (isCondensed()) {
                size += // min element
                Byte.BYTES + // max element
                Byte.BYTES + // offsets
                Long.BYTES * edges.size();
            } else if (!edges.isEmpty()) {
                size += // min element
                Byte.BYTES + // max element
                Byte.BYTES + // backing bitset
                Long.BYTES * bitSetSizeInLongs() + // elements
                Long.BYTES * edges.size();
            }
            return size;
        }

        private int getMin() {
            return edges.firstKey();
        }

        private int getMax() {
            return edges.lastKey();
        }

        private int bitSetSizeInLongs() {
            return LongArrayBitSet.arraySize(getMax() - getMin() + 1);
        }

        private boolean isCondensed() {
            return !edges.isEmpty() && ((getMax() - getMin()) == (edges.size() - 1));
        }

        @Override
        public long getSizeInBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void writeMetadata(@NotNull OutputStream os) throws IOException {
            int result = 0;
            if (!prefix.isEmpty()) {
                // prefix exists
                result |= TrieNodeMetadata.PREFIX_FLAG;
            }
            if (value != null) {
                // value exists
                result |= TrieNodeMetadata.VALUE_FLAG;
            }
            if (edges.size() == 1) {
                // only one edge
                result |= TrieNodeMetadata.EDGES_SINGLE;
            } else if (isCondensed()) {
                // many condensed edges
                result |= TrieNodeMetadata.EDGES_CONDENSED;
            } else if (!edges.isEmpty()) {
                // many thin edges
                result |= TrieNodeMetadata.EDGES_BITSET;
            }
            os.write(result);
        }

        private void writeNodeTo(@NotNull OutputStream os) throws IOException {
            writeMetadata(os);
            if (prefix.size() > 0) {
                // prefix size
                os.write(Ints.toByteArray(prefix.size()));
                // prefix bytes
                for (byte b : prefix) {
                    os.write(b);
                }
            }
            if (value != null) {
                // value
                os.write(Ints.toByteArray(value));
            }
            if (edges.size() == 1) {
                int key = getMin();
                // edge key
                os.write(key);
                // offset to next edge
                os.write(Longs.toByteArray(edges.get(key).offset));
            } else if (isCondensed()) {
                // min element
                os.write(getMin());
                // max element
                os.write(getMax());
                // offsets
                for (Trie n : edges.values()) {
                    os.write(Longs.toByteArray(n.offset));
                }
            } else if (!edges.isEmpty()) {
                // min element
                os.write(getMin());
                // max element
                os.write(getMax());
                // backing bitset
                for (long bsChunk : edgesToBitSet().toArray()) {
                    os.write(Longs.toByteArray(bsChunk));
                }
                // offsets
                for (Trie n : edges.values()) {
                    os.write(Longs.toByteArray(n.offset));
                }
            }
        }

        private ArrayBitSet edgesToBitSet() {
            int min = getMin();
            ArrayBitSet bs = LongArrayBitSet.zero(getMax() - min + 1);
            for (Integer key : edges.keySet()) {
                bs.set(key - min);
            }
            return bs;
        }

        @Override
        public void writeTo(@NotNull OutputStream os) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final Trie root = new Trie();

    private final int keysCount;

    public TrieByteArraySortedSet(SortedSet<UnsignedByteArray> keys) {
        this.keysCount = keys.size();
        int i = 0;
        for (UnsignedByteArray key : keys) {
            this.root.append(key, i++);
        }
        this.root.markDone();
    }

    @Override
    public int indexOf(@NotNull UnsignedByteArray e) throws NoSuchElementException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSizeInBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(@NotNull OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
