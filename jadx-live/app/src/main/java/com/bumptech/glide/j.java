package com.bumptech.glide;

import a1.f;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p0.d0;
import p0.e0;
import p0.f0;
import p0.g0;
import p0.k0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f1005a;
    public final a1.b b;
    public final a1.f c;
    public final a1.h d;
    public final com.bumptech.glide.load.data.j e;
    public final x0.g f;
    public final a1.c g;
    public final a1.e h = new a1.e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1.d f1006i = new a1.d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g1.d f1007j;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends RuntimeException {
        public a(@NonNull String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c extends a {
        public c(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(@NonNull M m, @NonNull List<d0> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public c(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class d extends a {
        public d(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class e extends a {
        public e(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public j() {
        g1.d dVar = new g1.d(new Pools.SynchronizedPool(20), new g1.a(), new g1.b());
        this.f1007j = dVar;
        this.f1005a = new g0(dVar);
        this.b = new a1.b();
        this.c = new a1.f();
        this.d = new a1.h();
        this.e = new com.bumptech.glide.load.data.j();
        this.f = new x0.g();
        this.g = new a1.c();
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        a1.f fVar = this.c;
        synchronized (fVar) {
            try {
                ArrayList arrayList2 = new ArrayList(fVar.f101a);
                fVar.f101a.clear();
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    fVar.f101a.add((String) obj);
                }
                int size2 = arrayList2.size();
                while (i10 < size2) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    String str = (String) obj2;
                    if (!arrayList.contains(str)) {
                        fVar.f101a.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, j0.c cVar) {
        a1.b bVar = this.b;
        synchronized (bVar) {
            bVar.f97a.add(new a1.a(cls, cVar));
        }
    }

    public final void b(Class cls, j0.m mVar) {
        a1.h hVar = this.d;
        synchronized (hVar) {
            hVar.f104a.add(new a1.g(cls, mVar));
        }
    }

    public final void c(Class cls, Class cls2, e0 e0Var) {
        g0 g0Var = this.f1005a;
        synchronized (g0Var) {
            k0 k0Var = g0Var.f2788a;
            synchronized (k0Var) {
                try {
                    k0.a aVar = new k0.a(cls, cls2, e0Var);
                    ArrayList arrayList = k0Var.f2792a;
                    arrayList.add(arrayList.size(), aVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g0Var.b.f1002a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, j0.l lVar) {
        a1.f fVar = this.c;
        synchronized (fVar) {
            fVar.a(str).add(new f.a(cls, cls2, lVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        a1.c cVar = this.g;
        synchronized (cVar) {
            arrayList = cVar.f98a;
        }
        if (arrayList.isEmpty()) {
            throw new b();
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        g0 g0Var = this.f1005a;
        g0Var.getClass();
        Class<?> cls = obj.getClass();
        synchronized (g0Var) {
            f0 f0Var = (f0) g0Var.b.f1002a.get(cls);
            listUnmodifiableList = f0Var == null ? null : f0Var.f2787a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(g0Var.f2788a.a(cls));
                if (((f0) g0Var.b.f1002a.put(cls, new f0(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new c(obj);
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            d0 d0Var = (d0) listUnmodifiableList.get(i10);
            if (d0Var.a(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i10);
                    z10 = false;
                }
                arrayList.add(d0Var);
            }
        }
        if (arrayList.isEmpty()) {
            throw new c(obj, (List<d0>) listUnmodifiableList);
        }
        return arrayList;
    }

    public final com.bumptech.glide.load.data.g g(Object obj) {
        com.bumptech.glide.load.data.g gVarB;
        com.bumptech.glide.load.data.j jVar = this.e;
        synchronized (jVar) {
            try {
                f1.h.b(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) jVar.f1015a.get(obj.getClass());
                if (fVar == null) {
                    Iterator it = jVar.f1015a.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bumptech.glide.load.data.f fVar2 = (com.bumptech.glide.load.data.f) it.next();
                        if (fVar2.a().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.j.b;
                }
                gVarB = fVar.b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVarB;
    }

    public final void h(com.bumptech.glide.load.data.f fVar) {
        com.bumptech.glide.load.data.j jVar = this.e;
        synchronized (jVar) {
            jVar.f1015a.put(fVar.a(), fVar);
        }
    }

    public final void i(Class cls, Class cls2, x0.e eVar) {
        x0.g gVar = this.f;
        synchronized (gVar) {
            gVar.f3977a.add(new x0.f(cls, cls2, eVar));
        }
    }
}
