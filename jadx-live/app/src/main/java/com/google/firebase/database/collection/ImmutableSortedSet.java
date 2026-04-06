package com.google.firebase.database.collection;

import com.google.firebase.database.collection.ImmutableSortedMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class ImmutableSortedSet<T> implements Iterable<T> {
    private final ImmutableSortedMap<T, Void> map;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class WrappedEntryIterator<T> implements Iterator<T> {
        final Iterator<Map.Entry<T, Void>> iterator;

        public WrappedEntryIterator(Iterator<Map.Entry<T, Void>> it) {
            this.iterator = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.iterator.next().getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }
    }

    public ImmutableSortedSet(List<T> list, Comparator<T> comparator) {
        this.map = ImmutableSortedMap.Builder.buildFrom(list, Collections.EMPTY_MAP, ImmutableSortedMap.Builder.identityTranslator(), comparator);
    }

    public boolean contains(T t2) {
        return this.map.containsKey(t2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImmutableSortedSet) {
            return this.map.equals(((ImmutableSortedSet) obj).map);
        }
        return false;
    }

    public T getMaxEntry() {
        return this.map.getMaxKey();
    }

    public T getMinEntry() {
        return this.map.getMinKey();
    }

    public T getPredecessorEntry(T t2) {
        return this.map.getPredecessorKey(t2);
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public int indexOf(T t2) {
        return this.map.indexOf(t2);
    }

    public ImmutableSortedSet<T> insert(T t2) {
        return new ImmutableSortedSet<>(this.map.insert(t2, null));
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new WrappedEntryIterator(this.map.iterator());
    }

    public Iterator<T> iteratorFrom(T t2) {
        return new WrappedEntryIterator(this.map.iteratorFrom(t2));
    }

    public ImmutableSortedSet<T> remove(T t2) {
        ImmutableSortedMap<T, Void> immutableSortedMapRemove = this.map.remove(t2);
        return immutableSortedMapRemove == this.map ? this : new ImmutableSortedSet<>(immutableSortedMapRemove);
    }

    public Iterator<T> reverseIterator() {
        return new WrappedEntryIterator(this.map.reverseIterator());
    }

    public Iterator<T> reverseIteratorFrom(T t2) {
        return new WrappedEntryIterator(this.map.reverseIteratorFrom(t2));
    }

    public int size() {
        return this.map.size();
    }

    public ImmutableSortedSet<T> unionWith(ImmutableSortedSet<T> immutableSortedSet) {
        ImmutableSortedSet<T> immutableSortedSetInsert;
        if (size() < immutableSortedSet.size()) {
            immutableSortedSetInsert = immutableSortedSet;
            immutableSortedSet = this;
        } else {
            immutableSortedSetInsert = this;
        }
        Iterator<T> it = immutableSortedSet.iterator();
        while (it.hasNext()) {
            immutableSortedSetInsert = immutableSortedSetInsert.insert(it.next());
        }
        return immutableSortedSetInsert;
    }

    private ImmutableSortedSet(ImmutableSortedMap<T, Void> immutableSortedMap) {
        this.map = immutableSortedMap;
    }
}
