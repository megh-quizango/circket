package androidx.compose.foundation.lazy;

import androidx.compose.foundation.ExperimentalFoundationApi;
import d9.e;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@LazyScopeMarker
public interface LazyListScope {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static void item(LazyListScope lazyListScope, Object obj, Object obj2, f fVar) {
            LazyListScope.super.item(obj, obj2, fVar);
        }

        @Deprecated
        public static void items(LazyListScope lazyListScope, int i10, c cVar, c cVar2, g gVar) {
            LazyListScope.super.items(i10, cVar, cVar2, gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListScope$items$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        public final Void invoke(int i10) {
            return null;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListScope$items$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        public final Object invoke(int i10) {
            return null;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }
    }

    static /* synthetic */ void item$default(LazyListScope lazyListScope, Object obj, Object obj2, f fVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        lazyListScope.item(obj, obj2, fVar);
    }

    static /* synthetic */ void items$default(LazyListScope lazyListScope, int i10, c cVar, c cVar2, g gVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            cVar = null;
        }
        if ((i11 & 4) != 0) {
            cVar2 = AnonymousClass1.INSTANCE;
        }
        lazyListScope.items(i10, cVar, cVar2, gVar);
    }

    static /* synthetic */ void stickyHeader$default(LazyListScope lazyListScope, Object obj, Object obj2, f fVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        lazyListScope.stickyHeader(obj, obj2, fVar);
    }

    default void item(Object obj, Object obj2, f fVar) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void items(int i10, c cVar, c cVar2, g gVar) {
        throw new IllegalStateException("The method is not implemented");
    }

    @ExperimentalFoundationApi
    void stickyHeader(Object obj, Object obj2, f fVar);

    static /* synthetic */ void item$default(LazyListScope lazyListScope, Object obj, f fVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        lazyListScope.item(obj, fVar);
    }

    @e
    /* synthetic */ default void item(Object obj, f fVar) {
        item(obj, null, fVar);
    }

    @e
    /* synthetic */ default void items(int i10, c cVar, g gVar) {
        items(i10, cVar, AnonymousClass2.INSTANCE, gVar);
    }

    static /* synthetic */ void items$default(LazyListScope lazyListScope, int i10, c cVar, g gVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            cVar = null;
        }
        lazyListScope.items(i10, cVar, gVar);
    }
}
