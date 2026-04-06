package com.google.firebase.database;

import ha.j;
import ha.k;
import k9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class DatabaseKt$values$$inlined$map$1 implements j {
    final /* synthetic */ j $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseKt$values$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2<T> implements k {
        final /* synthetic */ k $this_unsafeFlow;

        /* JADX INFO: renamed from: com.google.firebase.database.DatabaseKt$values$$inlined$map$1$2$1, reason: invalid class name */
        @e(c = "com.google.firebase.database.DatabaseKt$values$$inlined$map$1$2", f = "Database.kt", l = {50}, m = "emit")
        public static final class AnonymousClass1 extends k9.c {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(i9.e eVar) {
                super(eVar);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(k kVar) {
            this.$this_unsafeFlow = kVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // ha.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r5, i9.e r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.google.firebase.database.DatabaseKt$values$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.google.firebase.database.DatabaseKt$values$$inlined$map$1$2$1 r0 = (com.google.firebase.database.DatabaseKt$values$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.google.firebase.database.DatabaseKt$values$$inlined$map$1$2$1 r0 = new com.google.firebase.database.DatabaseKt$values$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                j9.a r1 = j9.a.f2417j
                int r0 = r0.label
                if (r0 == 0) goto L31
                r5 = 1
                if (r0 != r5) goto L29
                com.bumptech.glide.d.p0(r6)
                d9.r0 r5 = d9.r0.f1833a
                return r5
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                com.bumptech.glide.d.p0(r6)
                com.google.firebase.database.DataSnapshot r5 = (com.google.firebase.database.DataSnapshot) r5
                kotlin.jvm.internal.s.n()
                r5 = 0
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.DatabaseKt$values$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, i9.e):java.lang.Object");
        }

        public final Object emit$$forInline(Object obj, i9.e eVar) {
            new AnonymousClass1(eVar);
            s.n();
            throw null;
        }
    }

    public DatabaseKt$values$$inlined$map$1(j jVar) {
        this.$this_unsafeTransform$inlined = jVar;
    }

    @Override // ha.j
    public Object collect(k kVar, i9.e eVar) {
        s.n();
        throw null;
    }

    public Object collect$$forInline(k kVar, i9.e eVar) {
        new k9.c(eVar) { // from class: com.google.firebase.database.DatabaseKt$values$$inlined$map$1.1
            int label;
            /* synthetic */ Object result;

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return DatabaseKt$values$$inlined$map$1.this.collect(null, this);
            }
        };
        s.n();
        throw null;
    }
}
