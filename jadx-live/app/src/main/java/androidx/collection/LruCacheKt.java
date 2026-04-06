package androidx.collection;

import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LruCacheKt {
    private static final long MAX_SIZE = 2147483647L;

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // s9.e
        public final Integer invoke(Object obj, Object obj2) {
            s.g(obj, "<anonymous parameter 0>");
            s.g(obj2, "<anonymous parameter 1>");
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // s9.c
        public final Object invoke(Object it) {
            s.g(it, "it");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements g {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4);
        }

        public final void invoke(boolean z10, Object obj, Object obj2, Object obj3) {
            s.g(obj, "<anonymous parameter 1>");
            s.g(obj2, "<anonymous parameter 2>");
        }

        @Override // s9.g
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
            return r0.f1833a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        final /* synthetic */ c $create;
        final /* synthetic */ g $onEntryRemoved;
        final /* synthetic */ e $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i10, e eVar, c cVar, g gVar) {
            super(i10);
            this.$sizeOf = eVar;
            this.$create = cVar;
            this.$onEntryRemoved = gVar;
        }

        @Override // androidx.collection.LruCache
        public V create(K key) {
            s.g(key, "key");
            return (V) this.$create.invoke(key);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z10, K key, V oldValue, V v10) {
            s.g(key, "key");
            s.g(oldValue, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(z10), key, oldValue, v10);
        }

        @Override // androidx.collection.LruCache
        public int sizeOf(K key, V value) {
            s.g(key, "key");
            s.g(value, "value");
            return ((Number) this.$sizeOf.invoke(key, value)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i10, e sizeOf, c create, g onEntryRemoved) {
        s.g(sizeOf, "sizeOf");
        s.g(create, "create");
        s.g(onEntryRemoved, "onEntryRemoved");
        return new AnonymousClass4(i10, sizeOf, create, onEntryRemoved);
    }

    public static /* synthetic */ LruCache lruCache$default(int i10, e sizeOf, c create, g onEntryRemoved, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            sizeOf = AnonymousClass1.INSTANCE;
        }
        if ((i11 & 4) != 0) {
            create = AnonymousClass2.INSTANCE;
        }
        if ((i11 & 8) != 0) {
            onEntryRemoved = AnonymousClass3.INSTANCE;
        }
        s.g(sizeOf, "sizeOf");
        s.g(create, "create");
        s.g(onEntryRemoved, "onEntryRemoved");
        return new AnonymousClass4(i10, sizeOf, create, onEntryRemoved);
    }
}
