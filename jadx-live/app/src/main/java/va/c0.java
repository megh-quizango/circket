package va;

import d9.r0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.p0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3914a;
    public final boolean b;
    public final boolean c;
    public int d;

    public c0(ua.g configuration, a lexer) {
        kotlin.jvm.internal.s.g(configuration, "configuration");
        kotlin.jvm.internal.s.g(lexer, "lexer");
        this.f3914a = lexer;
        this.b = configuration.c;
        this.c = configuration.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(va.c0 r10, d9.c r11, k9.a r12) {
        /*
            va.a r0 = r10.f3914a
            boolean r1 = r12 instanceof va.b0
            if (r1 == 0) goto L15
            r1 = r12
            va.b0 r1 = (va.b0) r1
            int r2 = r1.p
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.p = r2
            goto L1a
        L15:
            va.b0 r1 = new va.b0
            r1.<init>(r10, r12)
        L1a:
            java.lang.Object r12 = r1.n
            j9.a r2 = j9.a.f2417j
            int r3 = r1.p
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 7
            r8 = 4
            r9 = 1
            if (r3 == 0) goto L5a
            if (r3 != r9) goto L52
            java.lang.String r10 = r1.m
            java.util.LinkedHashMap r11 = r1.l
            va.c0 r0 = r1.k
            d9.c r3 = r1.f3912j
            com.bumptech.glide.d.p0(r12)
            ua.i r12 = (ua.i) r12
            r11.put(r10, r12)
            va.a r10 = r0.f3914a
            byte r10 = r10.e()
            if (r10 == r8) goto L4d
            if (r10 != r7) goto L45
            goto L96
        L45:
            va.a r10 = r0.f3914a
            java.lang.String r11 = "Expected end of the object or comma"
            va.a.n(r10, r11, r4, r5, r6)
            throw r5
        L4d:
            r12 = r10
            r10 = r0
            r0 = r11
            r11 = r3
            goto L6c
        L52:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L5a:
            com.bumptech.glide.d.p0(r12)
            byte r12 = r0.f(r6)
            byte r3 = r0.s()
            if (r3 == r8) goto Lb4
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L6c:
            va.a r3 = r10.f3914a
            boolean r4 = r3.b()
            if (r4 == 0) goto L93
            boolean r12 = r10.b
            if (r12 == 0) goto L7d
            java.lang.String r12 = r3.j()
            goto L81
        L7d:
            java.lang.String r12 = r3.i()
        L81:
            r4 = 5
            r3.f(r4)
            r1.f3912j = r11
            r1.k = r10
            r1.l = r0
            r1.m = r12
            r1.p = r9
            r11.a(r1)
            return r2
        L93:
            r11 = r0
            r0 = r10
            r10 = r12
        L96:
            va.a r12 = r0.f3914a
            if (r10 != r6) goto L9e
            r12.f(r7)
            goto Lae
        L9e:
            if (r10 != r8) goto Lae
            boolean r10 = r0.c
            if (r10 == 0) goto La8
            r12.f(r7)
            goto Lae
        La8:
            java.lang.String r10 = "object"
            p9.a.x(r12, r10)
            throw r5
        Lae:
            ua.t r10 = new ua.t
            r10.<init>(r11)
            return r10
        Lb4:
            java.lang.String r10 = "Unexpected leading comma"
            va.a.n(r0, r10, r4, r5, r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: va.c0.a(va.c0, d9.c, k9.a):java.lang.Object");
    }

    public final ua.i b() {
        ua.i tVar;
        Object obj;
        Object objInvoke;
        a aVar = this.f3914a;
        byte bS = aVar.s();
        if (bS == 1) {
            return d(true);
        }
        if (bS == 0) {
            return d(false);
        }
        if (bS != 6) {
            if (bS == 8) {
                return c();
            }
            a.n(aVar, "Cannot read Json element because of unexpected ".concat(pa.e.O(bS)), 0, null, 6);
            throw null;
        }
        int i10 = this.d + 1;
        this.d = i10;
        if (i10 == 200) {
            d9.a aVar2 = new d9.a(new a0(this, null));
            j9.a aVar3 = d9.b.f1815a;
            d9.d dVar = new d9.d(aVar2.f1813a, r0.f1833a);
            while (true) {
                obj = dVar.m;
                i9.e eVar = dVar.l;
                if (eVar == null) {
                    break;
                }
                j9.a aVar4 = d9.b.f1815a;
                int i11 = d9.u.f1836j;
                if (kotlin.jvm.internal.s.b(aVar4, obj)) {
                    try {
                        s9.f fVar = dVar.f1818j;
                        Object obj2 = dVar.k;
                        if (fVar instanceof k9.a) {
                            p0.d(3, fVar);
                            objInvoke = fVar.invoke(dVar, obj2, eVar);
                        } else {
                            kotlin.jvm.internal.s.g(fVar, "<this>");
                            i9.j context = eVar.getContext();
                            Object dVar2 = context == i9.k.f2339j ? new j9.d(eVar) : new j9.e(eVar, context);
                            p0.d(3, fVar);
                            objInvoke = fVar.invoke(dVar, obj2, dVar2);
                        }
                        if (objInvoke != j9.a.f2417j) {
                            eVar.resumeWith(objInvoke);
                        }
                    } catch (Throwable th) {
                        int i12 = d9.u.f1836j;
                        eVar.resumeWith(com.bumptech.glide.d.D(th));
                    }
                } else {
                    dVar.m = aVar4;
                    eVar.resumeWith(obj);
                }
            }
            com.bumptech.glide.d.p0(obj);
            tVar = (ua.i) obj;
        } else {
            byte bF = aVar.f((byte) 6);
            if (aVar.s() == 4) {
                a.n(aVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!aVar.b()) {
                    break;
                }
                String strJ = this.b ? aVar.j() : aVar.i();
                aVar.f((byte) 5);
                linkedHashMap.put(strJ, b());
                bF = aVar.e();
                if (bF != 4) {
                    if (bF != 7) {
                        a.n(aVar, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (bF == 6) {
                aVar.f((byte) 7);
            } else if (bF == 4) {
                if (!this.c) {
                    p9.a.x(aVar, "object");
                    throw null;
                }
                aVar.f((byte) 7);
            }
            tVar = new ua.t(linkedHashMap);
        }
        this.d--;
        return tVar;
    }

    public final ua.c c() {
        a aVar = this.f3914a;
        byte bE = aVar.e();
        if (aVar.s() == 4) {
            a.n(aVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.b()) {
            arrayList.add(b());
            bE = aVar.e();
            if (bE != 4) {
                boolean z10 = bE == 9;
                int i10 = aVar.f3910a;
                if (!z10) {
                    a.n(aVar, "Expected end of the array or comma", i10, null, 4);
                    throw null;
                }
            }
        }
        if (bE == 8) {
            aVar.f((byte) 9);
        } else if (bE == 4) {
            if (!this.c) {
                p9.a.x(aVar, "array");
                throw null;
            }
            aVar.f((byte) 9);
        }
        return new ua.c(arrayList);
    }

    public final ua.w d(boolean z10) {
        boolean z11 = this.b;
        a aVar = this.f3914a;
        String strJ = (z11 || !z10) ? aVar.j() : aVar.i();
        if (z10 || !kotlin.jvm.internal.s.b(strJ, "null")) {
            return new ua.n(strJ, z10, null, 4, null);
        }
        return ua.r.INSTANCE;
    }
}
