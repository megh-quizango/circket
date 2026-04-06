package retrofit2;

import com.bumptech.glide.d;
import d9.j;
import d9.r0;
import d9.u;
import ea.i;
import ea.k;
import j9.f;
import k9.c;
import k9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class KotlinExtensions {

    /* JADX INFO: renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {119}, m = "suspendAndThrow")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    public static final <T> Object await(final Call<T> call, i9.e<? super T> eVar) {
        final k kVar = new k(f.b(eVar), 1);
        kVar.u();
        kVar.q(new s9.c() { // from class: retrofit2.KotlinExtensions$await$2$1
            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return r0.f1833a;
            }

            public final void invoke(Throwable th) {
                call.cancel();
            }
        });
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t2) {
                s.g(call2, "call");
                s.g(t2, "t");
                i iVar = kVar;
                int i10 = u.f1836j;
                iVar.resumeWith(d.D(t2));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                s.g(call2, "call");
                s.g(response, "response");
                if (!response.isSuccessful()) {
                    i iVar = kVar;
                    int i10 = u.f1836j;
                    iVar.resumeWith(d.D(new HttpException(response)));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    i iVar2 = kVar;
                    int i11 = u.f1836j;
                    iVar2.resumeWith(tBody);
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                s.d(objTag);
                Invocation invocation = (Invocation) objTag;
                j jVar = new j("Response from " + invocation.service().getName() + '.' + invocation.method().getName() + " was null but response body type was declared as non-null");
                i iVar3 = kVar;
                int i12 = u.f1836j;
                iVar3.resumeWith(d.D(jVar));
            }
        });
        Object objT = kVar.t();
        j9.a aVar = j9.a.f2417j;
        return objT;
    }

    public static final <T> Object awaitNullable(final Call<T> call, i9.e<? super T> eVar) {
        final k kVar = new k(f.b(eVar), 1);
        kVar.u();
        kVar.q(new s9.c() { // from class: retrofit2.KotlinExtensions$await$4$1
            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return r0.f1833a;
            }

            public final void invoke(Throwable th) {
                call.cancel();
            }
        });
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t2) {
                s.g(call2, "call");
                s.g(t2, "t");
                i iVar = kVar;
                int i10 = u.f1836j;
                iVar.resumeWith(d.D(t2));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                s.g(call2, "call");
                s.g(response, "response");
                if (response.isSuccessful()) {
                    i iVar = kVar;
                    int i10 = u.f1836j;
                    iVar.resumeWith(response.body());
                } else {
                    i iVar2 = kVar;
                    int i11 = u.f1836j;
                    iVar2.resumeWith(d.D(new HttpException(response)));
                }
            }
        });
        Object objT = kVar.t();
        j9.a aVar = j9.a.f2417j;
        return objT;
    }

    public static final <T> Object awaitResponse(final Call<T> call, i9.e<? super Response<T>> eVar) {
        final k kVar = new k(f.b(eVar), 1);
        kVar.u();
        kVar.q(new s9.c() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$1
            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return r0.f1833a;
            }

            public final void invoke(Throwable th) {
                call.cancel();
            }
        });
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t2) {
                s.g(call2, "call");
                s.g(t2, "t");
                i iVar = kVar;
                int i10 = u.f1836j;
                iVar.resumeWith(d.D(t2));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                s.g(call2, "call");
                s.g(response, "response");
                i iVar = kVar;
                int i10 = u.f1836j;
                iVar.resumeWith(response);
            }
        });
        Object objT = kVar.t();
        j9.a aVar = j9.a.f2417j;
        return objT;
    }

    public static final Object awaitUnit(Call<r0> call, i9.e<? super r0> eVar) {
        s.e(call, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
        return awaitNullable(call, eVar);
    }

    public static final <T> T create(Retrofit retrofit) {
        s.g(retrofit, "<this>");
        s.n();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object suspendAndThrow(final java.lang.Throwable r4, i9.e<?> r5) {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$0
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            com.bumptech.glide.d.p0(r5)
            d9.i r4 = new d9.i
            r4.<init>()
            throw r4
        L38:
            com.bumptech.glide.d.p0(r5)
            r0.L$0 = r4
            r0.label = r3
            la.d r5 = ea.p0.f1961a
            i9.j r2 = r0.getContext()
            retrofit2.KotlinExtensions$suspendAndThrow$2$1 r3 = new retrofit2.KotlinExtensions$suspendAndThrow$2$1
            r3.<init>()
            r5.dispatch(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.suspendAndThrow(java.lang.Throwable, i9.e):java.lang.Object");
    }
}
