package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b3.i;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import d9.d0;
import d9.e0;
import d9.h0;
import d9.i0;
import d9.r0;
import d9.t;
import ea.a0;
import ea.a1;
import ea.b2;
import ea.c0;
import ea.f0;
import ea.f2;
import ea.g2;
import ea.h1;
import ea.i1;
import ea.j2;
import ea.o0;
import ea.p1;
import ea.t0;
import ea.y;
import ja.u;
import ja.v;
import ja.x;
import ja.z;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;
import o3.b0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static void A(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static final Object B(s9.e eVar, i9.e eVar2) throws Throwable {
        u uVar = new u(eVar2.getContext(), eVar2);
        Object objX = f0.X(uVar, uVar, eVar);
        j9.a aVar = j9.a.f2417j;
        return objX;
    }

    public static b3.e C(int i10) {
        return i10 != 0 ? i10 != 1 ? new b3.m() : new b3.f() : new b3.m();
    }

    public static final t D(Throwable exception) {
        s.g(exception, "exception");
        return new t(exception);
    }

    public static final l9.b E(Enum[] entries) {
        s.g(entries, "entries");
        return new l9.b(entries);
    }

    public static Object F(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static Object G(i9.h hVar, Object obj, s9.e operation) {
        s.g(operation, "operation");
        return operation.invoke(obj, hVar);
    }

    public static final y H(Executor executor) {
        y yVar;
        o0 o0Var = executor instanceof o0 ? (o0) executor : null;
        return (o0Var == null || (yVar = o0Var.f1959j) == null) ? new a1(executor) : yVar;
    }

    public static i9.h I(i9.h hVar, i9.i key) {
        s.g(key, "key");
        if (s.b(hVar.getKey(), key)) {
            return hVar;
        }
        return null;
    }

    public static final ea.k O(i9.e eVar) {
        ea.k kVar;
        ea.k kVar2;
        if (!(eVar instanceof ja.f)) {
            return new ea.k(eVar, 1);
        }
        ja.f fVar = (ja.f) eVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ja.f.f2427q;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            kVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(fVar, ja.g.b);
                kVar2 = null;
                break;
            }
            if (obj instanceof ea.k) {
                x xVar = ja.g.b;
                while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, xVar)) {
                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                        break;
                    }
                }
                kVar2 = (ea.k) obj;
                break loop0;
            }
            if (obj != ja.g.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (kVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = ea.k.p;
            Object obj2 = atomicReferenceFieldUpdater2.get(kVar2);
            if (!(obj2 instanceof ea.u) || ((ea.u) obj2).d == null) {
                ea.k.o.set(kVar2, 536870911);
                atomicReferenceFieldUpdater2.set(kVar2, ea.b.f1929j);
                kVar = kVar2;
            } else {
                kVar2.l();
            }
            if (kVar != null) {
                return kVar;
            }
        }
        return new ea.k(eVar, 2);
    }

    public static final v R(Object obj) {
        if (obj == ja.a.f2420a) {
            throw new IllegalStateException("Does not contain segment");
        }
        s.e(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (v) obj;
    }

    public static final void T(i9.j jVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = ja.d.f2425a.iterator();
        while (it.hasNext()) {
            try {
                ((a0) it.next()).handleException(jVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    d9.g.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            d9.g.a(th, new ja.e(jVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean U(c0 c0Var) {
        i1 i1Var = (i1) c0Var.getCoroutineContext().get(h1.f1945j);
        if (i1Var != null) {
            return i1Var.isActive();
        }
        return true;
    }

    public static final boolean V(Object obj) {
        return obj == ja.a.f2420a;
    }

    public static boolean X(Uri uri) {
        return uri != null && FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static ga.c a(int i10, int i11, ga.a aVar) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = ga.a.f2184j;
        }
        if (i10 == -2) {
            if (aVar != ga.a.f2184j) {
                return new ga.s(1, aVar, null);
            }
            ga.h.f2203i.getClass();
            return new ga.c(ga.g.b, null);
        }
        if (i10 != -1) {
            return i10 != 0 ? i10 != Integer.MAX_VALUE ? aVar == ga.a.f2184j ? new ga.c(i10, null) : new ga.s(i10, aVar, null) : new ga.c(Integer.MAX_VALUE, null) : aVar == ga.a.f2184j ? new ga.c(0, null) : new ga.s(1, aVar, null);
        }
        if (aVar == ga.a.f2184j) {
            return new ga.s(1, ga.a.k, null);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a0(java.util.ArrayList r4, k9.c r5) {
        /*
            boolean r0 = r5 instanceof ea.c
            if (r0 == 0) goto L13
            r0 = r5
            ea.c r0 = (ea.c) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ea.c r0 = new ea.c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.Iterator r4 = r0.f1932j
            p0(r5)
            goto L38
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p0(r5)
            java.util.Iterator r4 = r4.iterator()
        L38:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4f
            java.lang.Object r5 = r4.next()
            ea.i1 r5 = (ea.i1) r5
            r0.f1932j = r4
            r0.l = r3
            java.lang.Object r5 = r5.j(r0)
            if (r5 != r1) goto L38
            return r1
        L4f:
            d9.r0 r4 = d9.r0.f1833a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.a0(java.util.ArrayList, k9.c):java.lang.Object");
    }

    public static final ja.c b(i9.j jVar) {
        if (jVar.get(h1.f1945j) == null) {
            jVar = jVar.plus(f0.c());
        }
        return new ja.c(jVar);
    }

    public static o3.a0 b0(o3.a0 a0Var) {
        return ((a0Var instanceof o3.c0) || (a0Var instanceof b0)) ? a0Var : a0Var instanceof Serializable ? new b0(a0Var) : new o3.c0(a0Var);
    }

    public static b2 c() {
        return new b2(null);
    }

    public static i9.j c0(i9.h hVar, i9.i key) {
        s.g(key, "key");
        return s.b(hVar.getKey(), key) ? i9.k.f2339j : hVar;
    }

    public static final String d(Object[] objArr, int i10, int i11, e9.k kVar) {
        StringBuilder sb = new StringBuilder((i11 * 3) + 2);
        sb.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i10 + i12];
            if (obj == kVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public static void d0(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof j8.d) && !(th instanceof j8.c) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof j8.b)) {
            th = new j8.f(th);
        }
        th.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static final Object e(Task task, i9.e eVar) throws Exception {
        if (!task.isComplete()) {
            ea.k kVar = new ea.k(j9.f.b(eVar), 1);
            kVar.u();
            task.addOnCompleteListener(oa.a.f2766j, new o3.x(kVar, 1));
            Object objT = kVar.t();
            j9.a aVar = j9.a.f2417j;
            return objT;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static i9.j e0(i9.j context, i9.h hVar) {
        s.g(context, "context");
        return context == i9.k.f2339j ? hVar : (i9.j) context.fold(hVar, new i9.c(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(ga.w r4, s9.a r5, k9.c r6) {
        /*
            boolean r0 = r6 instanceof ga.t
            if (r0 == 0) goto L13
            r0 = r6
            ga.t r0 = (ga.t) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ga.t r0 = new ga.t
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            s9.a r5 = r0.f2208j
            p0(r6)     // Catch: java.lang.Throwable -> L29
            goto L63
        L29:
            r4 = move-exception
            goto L69
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p0(r6)
            i9.j r6 = r0.getContext()
            ea.h1 r2 = ea.h1.f1945j
            i9.h r6 = r6.get(r2)
            if (r6 != r4) goto L6d
            r0.f2208j = r5     // Catch: java.lang.Throwable -> L29
            r0.l = r3     // Catch: java.lang.Throwable -> L29
            ea.k r6 = new ea.k     // Catch: java.lang.Throwable -> L29
            i9.e r0 = j9.f.b(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r0, r3)     // Catch: java.lang.Throwable -> L29
            r6.u()     // Catch: java.lang.Throwable -> L29
            ga.u r0 = new ga.u     // Catch: java.lang.Throwable -> L29
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L29
            ga.i r4 = (ga.i) r4     // Catch: java.lang.Throwable -> L29
            r4.l(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.t()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L63
            return r1
        L63:
            r5.invoke()
            d9.r0 r4 = d9.r0.f1833a
            return r4
        L69:
            r5.invoke()
            throw r4
        L6d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.f(ga.w, s9.a, k9.c):java.lang.Object");
    }

    public static String g(int i10, int i11, String str) {
        if (i10 < 0) {
            return f0.K("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return f0.K("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(a5.a.h(i11, "negative size: "));
    }

    public static final Object g0(Object obj) {
        if (obj instanceof ea.v) {
            int i10 = d9.u.f1836j;
            return D(((ea.v) obj).f1969a);
        }
        int i11 = d9.u.f1836j;
        return obj;
    }

    public static final void h0(int i10, int i11, Object[] objArr) {
        s.g(objArr, "<this>");
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    public static final void i0(ea.k kVar, i9.e eVar, boolean z10) {
        Object objE;
        Object obj = ea.k.p.get(kVar);
        Throwable thD = kVar.d(obj);
        if (thD != null) {
            int i10 = d9.u.f1836j;
            objE = D(thD);
        } else {
            int i11 = d9.u.f1836j;
            objE = kVar.e(obj);
        }
        if (!z10) {
            eVar.resumeWith(objE);
            return;
        }
        s.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        ja.f fVar = (ja.f) eVar;
        i9.e eVar2 = fVar.n;
        Object obj2 = fVar.p;
        i9.j context = eVar2.getContext();
        Object objC = z.c(context, obj2);
        j2 j2VarC = objC != z.f2442a ? ea.x.c(eVar2, context, objC) : null;
        try {
            eVar2.resumeWith(objE);
            if (j2VarC == null || j2VarC.d0()) {
                z.a(context, objC);
            }
        } catch (Throwable th) {
            if (j2VarC == null || j2VarC.d0()) {
                z.a(context, objC);
            }
            throw th;
        }
    }

    public static g8.v j(Callable callable) {
        try {
            Object objCall = callable.call();
            m8.i.b(objCall, "Scheduler Callable result can't be null");
            return (g8.v) objCall;
        } catch (Throwable th) {
            throw x8.h.d(th);
        }
    }

    public static void j0(ViewGroup viewGroup, float f) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof b3.i) {
            ((b3.i) background).q(f);
        }
    }

    public static final void k(c0 c0Var, CancellationException cancellationException) {
        i1 i1Var = (i1) c0Var.getCoroutineContext().get(h1.f1945j);
        if (i1Var != null) {
            i1Var.cancel(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + c0Var).toString());
        }
    }

    public static void k0(View view, b3.i iVar) {
        p2.a aVar = iVar.k.c;
        if (aVar == null || !aVar.f2820a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        i.a aVar2 = iVar.k;
        if (aVar2.m != elevation) {
            aVar2.m = elevation;
            iVar.B();
        }
    }

    public static void l(int i10, String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(f0.K(str, Integer.valueOf(i10)));
        }
    }

    public static void l0(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof b3.i) {
            k0(viewGroup, (b3.i) background);
        }
    }

    public static void m(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static final Object m0(g2 g2Var, s9.e eVar) throws Throwable {
        Object vVar;
        Object objO;
        f0.G(g2Var, true, new t0(f0.v(g2Var.m.getContext()).f(g2Var.n, g2Var, g2Var.l)));
        try {
            if (eVar instanceof k9.a) {
                p0.d(2, eVar);
                vVar = eVar.invoke(g2Var, g2Var);
            } else {
                vVar = j9.f.c(g2Var, eVar, g2Var);
            }
        } catch (Throwable th) {
            vVar = new ea.v(th, false, 2, null);
        }
        j9.a aVar = j9.a.f2417j;
        if (vVar == aVar || (objO = g2Var.O(vVar)) == p1.b) {
            return aVar;
        }
        if (objO instanceof ea.v) {
            Throwable th2 = ((ea.v) objO).f1969a;
            if (!(th2 instanceof f2) || ((f2) th2).f1940j != g2Var) {
                throw th2;
            }
            if (vVar instanceof ea.v) {
                throw ((ea.v) vVar).f1969a;
            }
        } else {
            vVar = p1.a(objO);
        }
        return vVar;
    }

    public static void n(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void o(boolean z10, String str, int i10, int i11) {
        if (!z10) {
            throw new IllegalArgumentException(f0.K(str, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    public static final void o0(s9.e eVar, ea.a aVar, ea.a aVar2) {
        try {
            i9.e eVarB = j9.f.b(j9.f.a(eVar, aVar, aVar2));
            int i10 = d9.u.f1836j;
            ja.g.a(eVarB, r0.f1833a);
        } catch (Throwable th) {
            int i11 = d9.u.f1836j;
            aVar2.resumeWith(D(th));
            throw th;
        }
    }

    public static void p(boolean z10, String str, long j10) {
        if (!z10) {
            throw new IllegalArgumentException(f0.K(str, Long.valueOf(j10)));
        }
    }

    public static final void p0(Object obj) {
        if (obj instanceof t) {
            throw ((t) obj).f1835j;
        }
    }

    public static void q(boolean z10, String str, long j10, long j11) {
        if (!z10) {
            throw new IllegalArgumentException(f0.K(str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    public static final e0 q0(String str) {
        int i10;
        ba.a.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (s.i(cCharAt, 48) < 0) {
            i10 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i10 = 0;
        }
        d0 d0Var = e0.k;
        int i12 = 119304647;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            int i13 = i11 ^ Integer.MIN_VALUE;
            if (Integer.compare(i13, i12 ^ Integer.MIN_VALUE) > 0) {
                if (i12 != 119304647) {
                    return null;
                }
                i12 = (int) ((((long) (-1)) & 4294967295L) / (4294967295L & ((long) 10)));
                if (Integer.compare(i13, i12 ^ Integer.MIN_VALUE) > 0) {
                    return null;
                }
            }
            int i14 = i11 * 10;
            int i15 = iDigit + i14;
            if (Integer.compare(i15 ^ Integer.MIN_VALUE, i14 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i10++;
            i11 = i15;
        }
        return new e0(i11);
    }

    public static void r(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(f0.K(str, obj));
        }
    }

    public static final i0 r0(String str) {
        int i10;
        long j10;
        s.g(str, "<this>");
        int i11 = 10;
        ba.a.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        char cCharAt = str.charAt(0);
        int i12 = 1;
        if (s.i(cCharAt, 48) >= 0) {
            i10 = 0;
        } else {
            if (length == 1 || cCharAt != '+') {
                return null;
            }
            i10 = 1;
        }
        long j11 = 10;
        h0 h0Var = i0.k;
        long j12 = 0;
        long j13 = 512409557603043100L;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), i11);
            if (iDigit < 0) {
                return null;
            }
            int i13 = length;
            long j14 = j12 ^ Long.MIN_VALUE;
            int i14 = i10;
            if (Long.compare(j14, j13 ^ Long.MIN_VALUE) <= 0) {
                j10 = j11;
            } else {
                if (j13 != 512409557603043100L) {
                    return null;
                }
                if (j11 >= 0) {
                    long j15 = (Long.MAX_VALUE / j11) << i12;
                    j10 = j11;
                    j13 = j15 + ((long) ((((-1) - (j15 * j11)) ^ Long.MIN_VALUE) >= (j11 ^ Long.MIN_VALUE) ? i12 : 0));
                } else if (Long.MAX_VALUE < (j11 ^ Long.MIN_VALUE)) {
                    j10 = j11;
                    j13 = 0;
                } else {
                    j13 = 1;
                    j10 = j11;
                }
                if (Long.compare(j14, j13 ^ Long.MIN_VALUE) > 0) {
                    return null;
                }
            }
            long j16 = j12 * j10;
            d0 d0Var = e0.k;
            long j17 = (((long) iDigit) & 4294967295L) + j16;
            if (Long.compare(j17 ^ Long.MIN_VALUE, j16 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i10 = i14 + 1;
            j12 = j17;
            length = i13;
            j11 = j10;
            i11 = 10;
            i12 = 1;
        }
        return new i0(j12);
    }

    public static void s(boolean z10, String str, Object obj, Comparable comparable) {
        if (!z10) {
            throw new IllegalArgumentException(f0.K(str, obj, comparable));
        }
    }

    public static void t(int i10, int i11) {
        String strK;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strK = f0.K("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(a5.a.h(i11, "negative size: "));
                }
                strK = f0.K("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strK);
        }
    }

    public static void u(Object obj) {
        obj.getClass();
    }

    public static void v(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static final void w(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(a5.a.h(i10, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object w0(long j10, s9.e eVar, k9.c cVar) throws Throwable {
        if (j10 <= 0) {
            throw new f2("Timed out immediately");
        }
        Object objM0 = m0(new g2(j10, cVar), eVar);
        j9.a aVar = j9.a.f2417j;
        return objM0;
    }

    public static void x(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(g(i10, i11, FirebaseAnalytics.Param.INDEX));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object x0(long r6, s9.e r8, i9.e r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof ea.h2
            if (r0 == 0) goto L13
            r0 = r9
            ea.h2 r0 = (ea.h2) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ea.h2 r0 = new ea.h2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.l0 r6 = r0.f1946j
            p0(r9)     // Catch: ea.f2 -> L29
            return r9
        L29:
            r7 = move-exception
            goto L57
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p0(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3d
            goto L5d
        L3d:
            kotlin.jvm.internal.l0 r9 = new kotlin.jvm.internal.l0
            r9.<init>()
            r0.f1946j = r9     // Catch: ea.f2 -> L55
            r0.l = r3     // Catch: ea.f2 -> L55
            ea.g2 r2 = new ea.g2     // Catch: ea.f2 -> L55
            r2.<init>(r6, r0)     // Catch: ea.f2 -> L55
            r9.f2480j = r2     // Catch: ea.f2 -> L55
            java.lang.Object r6 = m0(r2, r8)     // Catch: ea.f2 -> L55
            if (r6 != r1) goto L54
            return r1
        L54:
            return r6
        L55:
            r7 = move-exception
            r6 = r9
        L57:
            ea.i1 r8 = r7.f1940j
            java.lang.Object r6 = r6.f2480j
            if (r8 != r6) goto L5f
        L5d:
            r6 = 0
            return r6
        L5f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.x0(long, s9.e, i9.e):java.lang.Object");
    }

    public static void y(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException((i10 < 0 || i10 > i12) ? g(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? g(i11, i12, "end index") : f0.K("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public static void z(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public abstract int J(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int K();

    public abstract int L();

    public abstract int M();

    public abstract int N();

    public abstract int P(View view);

    public abstract int Q(CoordinatorLayout coordinatorLayout);

    public abstract int S();

    public abstract boolean W(float f);

    public abstract boolean Y(View view);

    public abstract boolean Z(float f, float f8);

    public abstract void f0(String str);

    public abstract int h(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float i(int i10);

    public abstract boolean n0(View view, float f);

    public abstract void u0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10);

    public abstract void v0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11);
}
