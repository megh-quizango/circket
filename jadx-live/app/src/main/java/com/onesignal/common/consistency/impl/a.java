package com.onesignal.common.consistency.impl;

import d9.q;
import d9.r0;
import ea.i1;
import ea.n1;
import ea.r;
import ea.s;
import i9.e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import w4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements c {
    private final na.a mutex = na.c.a();
    private final Map<String, Map<w4.b, u4.b>> indexedTokens = new LinkedHashMap();
    private final List<q> conditions = new ArrayList();

    /* JADX INFO: renamed from: com.onesignal.common.consistency.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0155a extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C0155a(e<? super C0155a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.getRywDataFromAwaitableCondition(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.setRywData(null, null, null, this);
        }
    }

    private final void checkConditionsAndComplete() {
        ArrayList arrayList = new ArrayList();
        for (q qVar : this.conditions) {
            w4.a aVar = (w4.a) qVar.f1832j;
            i1 i1Var = (r) qVar.k;
            if (aVar.isMet(this.indexedTokens)) {
                u4.b rywData = aVar.getRywData(this.indexedTokens);
                if (!((n1) i1Var).L()) {
                    ((s) i1Var).N(rywData);
                }
                arrayList.add(new q(aVar, i1Var));
            }
        }
        this.conditions.removeAll(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getRywDataFromAwaitableCondition(w4.a r5, i9.e<? super ea.r> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.onesignal.common.consistency.impl.a.C0155a
            if (r0 == 0) goto L13
            r0 = r6
            com.onesignal.common.consistency.impl.a$a r0 = (com.onesignal.common.consistency.impl.a.C0155a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.common.consistency.impl.a$a r0 = new com.onesignal.common.consistency.impl.a$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$2
            na.a r5 = (na.a) r5
            java.lang.Object r1 = r0.L$1
            w4.a r1 = (w4.a) r1
            java.lang.Object r0 = r0.L$0
            com.onesignal.common.consistency.impl.a r0 = (com.onesignal.common.consistency.impl.a) r0
            com.bumptech.glide.d.p0(r6)
            r6 = r5
            r5 = r1
            goto L54
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            com.bumptech.glide.d.p0(r6)
            na.a r6 = r4.mutex
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r6
            r0.label = r3
            na.b r6 = (na.b) r6
            java.lang.Object r0 = r6.d(r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r0 = r4
        L54:
            r1 = 0
            ea.s r2 = ea.f0.b()     // Catch: java.lang.Throwable -> L6c
            d9.q r3 = new d9.q     // Catch: java.lang.Throwable -> L6c
            r3.<init>(r5, r2)     // Catch: java.lang.Throwable -> L6c
            java.util.List<d9.q> r5 = r0.conditions     // Catch: java.lang.Throwable -> L6c
            r5.add(r3)     // Catch: java.lang.Throwable -> L6c
            r0.checkConditionsAndComplete()     // Catch: java.lang.Throwable -> L6c
            na.b r6 = (na.b) r6
            r6.f(r1)
            return r2
        L6c:
            r5 = move-exception
            na.b r6 = (na.b) r6
            r6.f(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.common.consistency.impl.a.getRywDataFromAwaitableCondition(w4.a, i9.e):java.lang.Object");
    }

    @Override // w4.c
    public Object resolveConditionsWithID(String str, e<? super r0> eVar) {
        ArrayList arrayList = new ArrayList();
        for (q qVar : this.conditions) {
            w4.a aVar = (w4.a) qVar.f1832j;
            i1 i1Var = (r) qVar.k;
            if (kotlin.jvm.internal.s.b(aVar.getId(), str) && !((n1) i1Var).L()) {
                ((s) i1Var).N(null);
            }
            arrayList.add(new q(aVar, i1Var));
        }
        this.conditions.removeAll(arrayList);
        return r0.f1833a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setRywData(java.lang.String r5, w4.b r6, u4.b r7, i9.e<? super d9.r0> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.onesignal.common.consistency.impl.a.b
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.common.consistency.impl.a$b r0 = (com.onesignal.common.consistency.impl.a.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.common.consistency.impl.a$b r0 = new com.onesignal.common.consistency.impl.a$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r5 = r0.L$4
            na.a r5 = (na.a) r5
            java.lang.Object r6 = r0.L$3
            r7 = r6
            u4.b r7 = (u4.b) r7
            java.lang.Object r6 = r0.L$2
            w4.b r6 = (w4.b) r6
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.onesignal.common.consistency.impl.a r0 = (com.onesignal.common.consistency.impl.a) r0
            com.bumptech.glide.d.p0(r8)
            r8 = r5
            r5 = r1
            goto L61
        L3e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L46:
            com.bumptech.glide.d.p0(r8)
            na.a r8 = r4.mutex
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r6
            r0.L$3 = r7
            r0.L$4 = r8
            r0.label = r3
            na.b r8 = (na.b) r8
            java.lang.Object r0 = r8.d(r0)
            if (r0 != r1) goto L60
            return r1
        L60:
            r0 = r4
        L61:
            r1 = 0
            java.util.Map<java.lang.String, java.util.Map<w4.b, u4.b>> r2 = r0.indexedTokens     // Catch: java.lang.Throwable -> L73
            java.lang.Object r3 = r2.get(r5)     // Catch: java.lang.Throwable -> L73
            if (r3 != 0) goto L75
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L73
            r3.<init>()     // Catch: java.lang.Throwable -> L73
            r2.put(r5, r3)     // Catch: java.lang.Throwable -> L73
            goto L75
        L73:
            r5 = move-exception
            goto L85
        L75:
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L73
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L73
            r0.checkConditionsAndComplete()     // Catch: java.lang.Throwable -> L73
            na.b r8 = (na.b) r8
            r8.f(r1)
            d9.r0 r5 = d9.r0.f1833a
            return r5
        L85:
            na.b r8 = (na.b) r8
            r8.f(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.common.consistency.impl.a.setRywData(java.lang.String, w4.b, u4.b, i9.e):java.lang.Object");
    }
}
