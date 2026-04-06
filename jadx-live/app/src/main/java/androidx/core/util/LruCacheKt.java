package androidx.core.util;

import android.util.LruCache;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class LruCacheKt {

    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // s9.e
        public final Integer invoke(Object obj, Object obj2) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // s9.c
        public final Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements g {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4);
        }

        public final void invoke(boolean z10, Object obj, Object obj2, Object obj3) {
        }

        @Override // s9.g
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
            return r0.f1833a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$4, reason: invalid class name */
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

        @Override // android.util.LruCache
        public V create(K k) {
            return (V) this.$create.invoke(k);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z10, K k, V v10, V v11) {
            this.$onEntryRemoved.invoke(Boolean.valueOf(z10), k, v10, v11);
        }

        @Override // android.util.LruCache
        public int sizeOf(K k, V v10) {
            return ((Number) this.$sizeOf.invoke(k, v10)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i10, e eVar, c cVar, g gVar) {
        return new AnonymousClass4(i10, eVar, cVar, gVar);
    }

    public static /* synthetic */ LruCache lruCache$default(int i10, e eVar, c cVar, g gVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            eVar = AnonymousClass1.INSTANCE;
        }
        if ((i11 & 4) != 0) {
            cVar = AnonymousClass2.INSTANCE;
        }
        if ((i11 & 8) != 0) {
            gVar = AnonymousClass3.INSTANCE;
        }
        return new AnonymousClass4(i10, eVar, cVar, gVar);
    }
}
