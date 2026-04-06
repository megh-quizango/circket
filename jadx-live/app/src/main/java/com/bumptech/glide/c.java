package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l0.u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile c f993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile boolean f994r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m0.d f995j;
    public final n0.l k;
    public final f l;
    public final m0.b m;
    public final y0.o n;
    public final y0.d o;
    public final ArrayList p = new ArrayList();

    public c(Context context, u uVar, n0.l lVar, m0.d dVar, m0.b bVar, y0.o oVar, y0.d dVar2, int i10, b bVar2, Map map, List list, ArrayList arrayList, z0.a aVar, h hVar) {
        this.f995j = dVar;
        this.m = bVar;
        this.k = lVar;
        this.n = oVar;
        this.o = dVar2;
        this.l = new f(context, bVar, new y0.u(this, arrayList, aVar), new c1.f(), bVar2, map, list, uVar, hVar, i10);
    }

    public static c a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f993q == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (InstantiationException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            }
            synchronized (c.class) {
                if (f993q == null) {
                    if (f994r) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f994r = true;
                    try {
                        c(context, generatedAppGlideModule);
                        f994r = false;
                    } catch (Throwable th) {
                        f994r = false;
                        throw th;
                    }
                }
            }
        }
        return f993q;
    }

    public static y0.o b(Context context) {
        f1.h.c(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).n;
    }

    public static void c(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        e eVar = new e();
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        z0.c cVar = new z0.c(applicationContext);
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            Context context2 = cVar.f4065a;
            ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        z0.c.a(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e);
            }
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            new HashSet();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            it3.next().getClass();
            throw new ClassCastException();
        }
        if (eVar.g == null) {
            o0.b bVar = new o0.b();
            if (o0.e.l == 0) {
                o0.e.l = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i10 = o0.e.l;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            eVar.g = new o0.e(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new o0.c(bVar, "source", false)));
        }
        if (eVar.h == null) {
            int i11 = o0.e.l;
            o0.b bVar2 = new o0.b();
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            eVar.h = new o0.e(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new o0.c(bVar2, "disk-cache", true)));
        }
        if (eVar.n == null) {
            if (o0.e.l == 0) {
                o0.e.l = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i12 = o0.e.l >= 4 ? 2 : 1;
            o0.b bVar3 = new o0.b();
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            eVar.n = new o0.e(new ThreadPoolExecutor(i12, i12, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new o0.c(bVar3, "animation", true)));
        }
        if (eVar.f998j == null) {
            eVar.f998j = new n0.n(new n0.m(applicationContext));
        }
        if (eVar.k == null) {
            eVar.k = new y0.d();
        }
        if (eVar.d == null) {
            int i13 = eVar.f998j.f2662a;
            if (i13 > 0) {
                eVar.d = new m0.l(i13);
            } else {
                eVar.d = new m0.e();
            }
        }
        if (eVar.e == null) {
            eVar.e = new m0.k(eVar.f998j.c);
        }
        if (eVar.f == null) {
            eVar.f = new n0.k(eVar.f998j.b);
        }
        if (eVar.f997i == null) {
            eVar.f997i = new n0.j(applicationContext);
        }
        if (eVar.c == null) {
            eVar.c = new u(eVar.f, eVar.f997i, eVar.h, eVar.g, new o0.e(new ThreadPoolExecutor(0, Integer.MAX_VALUE, o0.e.k, TimeUnit.MILLISECONDS, new SynchronousQueue(), new o0.c(new o0.b(), "source-unlimited", false))), eVar.n, false);
        }
        List list2 = eVar.o;
        if (list2 == null) {
            eVar.o = Collections.EMPTY_LIST;
        } else {
            eVar.o = Collections.unmodifiableList(list2);
        }
        g gVar = eVar.b;
        gVar.getClass();
        c cVar2 = new c(applicationContext, eVar.c, eVar.f, eVar.d, eVar.e, new y0.o(null), eVar.k, eVar.l, eVar.m, eVar.f996a, eVar.o, arrayList, generatedAppGlideModule, new h(gVar));
        applicationContext.registerComponentCallbacks(cVar2);
        f993q = cVar2;
    }

    public static p d(Activity activity) {
        return e(activity.getApplicationContext());
    }

    public static p e(Context context) {
        return b(context).b(context);
    }

    public static p f(Fragment fragment) {
        y0.o oVarB = b(fragment.getContext());
        oVarB.getClass();
        f1.h.c(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        char[] cArr = f1.q.f1996a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return oVarB.b(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            oVarB.l.e(fragment.getActivity());
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return oVarB.m.b(context, a(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        f1.q.a();
        ((f1.m) this.k).e(0L);
        this.f995j.d();
        m0.k kVar = (m0.k) this.m;
        synchronized (kVar) {
            kVar.b(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        long j10;
        f1.q.a();
        synchronized (this.p) {
            try {
                ArrayList arrayList = this.p;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ((p) obj).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        n0.k kVar = (n0.k) this.k;
        kVar.getClass();
        if (i10 >= 40) {
            kVar.e(0L);
        } else if (i10 >= 20 || i10 == 15) {
            synchronized (kVar) {
                j10 = kVar.b;
            }
            kVar.e(j10 / 2);
        }
        this.f995j.c(i10);
        m0.k kVar2 = (m0.k) this.m;
        synchronized (kVar2) {
            if (i10 >= 40) {
                synchronized (kVar2) {
                    kVar2.b(0);
                }
            } else if (i10 >= 20 || i10 == 15) {
                kVar2.b(kVar2.e / 2);
            }
        }
    }
}
