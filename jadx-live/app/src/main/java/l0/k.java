package l0;

import a1.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2504a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public com.bumptech.glide.f c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public f1.i h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j0.j f2505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f2506j;
    public Class k;
    public boolean l;
    public boolean m;
    public j0.g n;
    public com.bumptech.glide.i o;
    public p p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2507q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2508r;

    public final ArrayList a() {
        boolean z10 = this.m;
        ArrayList arrayList = this.b;
        if (!z10) {
            this.m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i10 = 0; i10 < size; i10++) {
                p0.c0 c0Var = (p0.c0) arrayListB.get(i10);
                j0.g gVar = c0Var.f2785a;
                List list = c0Var.b;
                if (!arrayList.contains(gVar)) {
                    arrayList.add(c0Var.f2785a);
                }
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (!arrayList.contains(list.get(i11))) {
                        arrayList.add((j0.g) list.get(i11));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z10 = this.l;
        ArrayList arrayList = this.f2504a;
        if (!z10) {
            this.l = true;
            arrayList.clear();
            List listF = this.c.a().f(this.d);
            int size = listF.size();
            for (int i10 = 0; i10 < size; i10++) {
                p0.c0 c0VarB = ((p0.d0) listF.get(i10)).b(this.d, this.e, this.f, this.f2505i);
                if (c0VarB != null) {
                    arrayList.add(c0VarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g0 c(Class cls) {
        g0 g0Var;
        Class cls2;
        Class cls3;
        Class cls4;
        g0 g0Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        x0.e eVar;
        Class cls5 = cls;
        com.bumptech.glide.j jVarA = this.c.a();
        Class cls6 = this.g;
        Class cls7 = this.k;
        a1.d dVar = jVarA.f1006i;
        f1.o oVar = (f1.o) dVar.b.getAndSet(null);
        if (oVar == null) {
            oVar = new f1.o();
        }
        oVar.f1994a = cls5;
        oVar.b = cls6;
        oVar.c = cls7;
        synchronized (dVar.f99a) {
            g0Var = (g0) dVar.f99a.get(oVar);
        }
        dVar.b.set(oVar);
        jVarA.f1006i.getClass();
        if (a1.d.c.equals(g0Var)) {
            return null;
        }
        if (g0Var != null) {
            return g0Var;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListB = jVarA.c.b(cls5, cls6);
        int size = arrayListB.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            Class<?> cls8 = (Class) arrayListB.get(i10);
            ArrayList arrayListA = jVarA.f.a(cls8, cls7);
            int size2 = arrayListA.size();
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 + 1;
                Class cls9 = (Class) arrayListA.get(i12);
                a1.f fVar = jVarA.c;
                synchronized (fVar) {
                    arrayList = new ArrayList();
                    ArrayList arrayList4 = fVar.f101a;
                    int size3 = arrayList4.size();
                    int i14 = 0;
                    while (i14 < size3) {
                        Object obj = arrayList4.get(i14);
                        int i15 = i14 + 1;
                        String str = (String) obj;
                        ArrayList arrayList5 = arrayListA;
                        List list = (List) fVar.b.get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                f.a aVar = (f.a) it.next();
                                Iterator it2 = it;
                                if (aVar.f102a.isAssignableFrom(cls5) && cls8.isAssignableFrom(aVar.b)) {
                                    arrayList.add(aVar.c);
                                }
                                it = it2;
                            }
                        }
                        arrayListA = arrayList5;
                        i14 = i15;
                    }
                    arrayList2 = arrayListA;
                }
                x0.g gVar = jVarA.f;
                synchronized (gVar) {
                    if (!cls9.isAssignableFrom(cls8)) {
                        ArrayList arrayList6 = gVar.f3977a;
                        int size4 = arrayList6.size();
                        int i16 = 0;
                        while (i16 < size4) {
                            Object obj2 = arrayList6.get(i16);
                            i16++;
                            x0.f fVar2 = (x0.f) obj2;
                            ArrayList arrayList7 = arrayList6;
                            if (fVar2.f3976a.isAssignableFrom(cls8) && cls9.isAssignableFrom(fVar2.b)) {
                                eVar = fVar2.c;
                            } else {
                                cls5 = cls;
                                arrayList6 = arrayList7;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                    }
                    eVar = x0.h.f3978a;
                }
                arrayList3.add(new n(cls5, cls8, cls9, arrayList, eVar, jVarA.f1007j));
                cls5 = cls;
                size2 = size2;
                i12 = i13;
                arrayListA = arrayList2;
            }
            cls5 = cls;
            i10 = i11;
        }
        if (arrayList3.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            g0Var2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            g0Var2 = new g0(cls2, cls3, cls4, arrayList3, jVarA.f1007j);
        }
        a1.d dVar2 = jVarA.f1006i;
        synchronized (dVar2.f99a) {
            dVar2.f99a.put(new f1.o(cls2, cls3, cls4), g0Var2 != null ? g0Var2 : a1.d.c);
        }
        return g0Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        r1 = r5.b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j0.c d(java.lang.Object r8) {
        /*
            r7 = this;
            com.bumptech.glide.f r0 = r7.c
            com.bumptech.glide.j r0 = r0.a()
            a1.b r0 = r0.b
            java.lang.Class r1 = r8.getClass()
            monitor-enter(r0)
            java.util.ArrayList r2 = r0.f97a     // Catch: java.lang.Throwable -> L2a
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L2a
            r4 = 0
        L14:
            if (r4 >= r3) goto L2c
            java.lang.Object r5 = r2.get(r4)     // Catch: java.lang.Throwable -> L2a
            int r4 = r4 + 1
            a1.a r5 = (a1.a) r5     // Catch: java.lang.Throwable -> L2a
            java.lang.Class r6 = r5.f96a     // Catch: java.lang.Throwable -> L2a
            boolean r6 = r6.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L2a
            if (r6 == 0) goto L14
            j0.c r1 = r5.b     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)
            goto L2e
        L2a:
            r8 = move-exception
            goto L3b
        L2c:
            monitor-exit(r0)
            r1 = 0
        L2e:
            if (r1 == 0) goto L31
            return r1
        L31:
            com.bumptech.glide.j$e r0 = new com.bumptech.glide.j$e
            java.lang.Class r8 = r8.getClass()
            r0.<init>(r8)
            throw r0
        L3b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.k.d(java.lang.Object):j0.c");
    }

    public final j0.n e(Class cls) {
        j0.n nVar = (j0.n) this.f2506j.get(cls);
        if (nVar == null) {
            Iterator it = this.f2506j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    nVar = (j0.n) entry.getValue();
                    break;
                }
            }
        }
        if (nVar != null) {
            return nVar;
        }
        if (!this.f2506j.isEmpty() || !this.f2507q) {
            return r0.d.b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
