package com.onesignal.common.events;

import d9.r0;
import e9.m0;
import ea.c0;
import ea.f0;
import ea.p0;
import i9.e;
import ja.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b implements d {
    private final List<Object> subscribers;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements s9.c {
        final /* synthetic */ s9.c $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s9.c cVar, e<? super a> eVar) {
            super(1, eVar);
            this.$callback = cVar;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return b.this.new a(this.$callback, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            List listS;
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            List list = b.this.subscribers;
            b bVar = b.this;
            synchronized (list) {
                listS = m0.S(bVar.subscribers);
            }
            Iterator it = listS.iterator();
            while (it.hasNext()) {
                this.$callback.invoke(it.next());
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.events.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0157b extends k9.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C0157b(e<? super C0157b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.suspendingFire(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends j implements s9.e {
        final /* synthetic */ s9.e $callback;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(s9.e eVar, e<? super c> eVar2) {
            super(2, eVar2);
            this.$callback = eVar;
        }

        @Override // k9.a
        public final e<r0> create(Object obj, e<?> eVar) {
            return b.this.new c(this.$callback, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, e<? super r0> eVar) {
            return ((c) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            List listS;
            Iterator it;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                List list = b.this.subscribers;
                b bVar = b.this;
                synchronized (list) {
                    listS = m0.S(bVar.subscribers);
                }
                it = listS.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$0;
                com.bumptech.glide.d.p0(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                s9.e eVar = this.$callback;
                this.L$0 = it;
                this.label = 1;
                if (eVar.invoke(next, this) == aVar) {
                    return aVar;
                }
            }
            return r0.f1833a;
        }
    }

    public b() {
        List<Object> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        s.f(listSynchronizedList, "synchronizedList(...)");
        this.subscribers = listSynchronizedList;
    }

    public final void fire(s9.c callback) {
        List listS;
        s.g(callback, "callback");
        synchronized (this.subscribers) {
            listS = m0.S(this.subscribers);
        }
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            callback.invoke(it.next());
        }
    }

    public final void fireOnMain(s9.c callback) {
        s.g(callback, "callback");
        com.onesignal.common.threading.b.suspendifyOnMain(new a(callback, null));
    }

    @Override // com.onesignal.common.events.d
    public boolean getHasSubscribers() {
        s.g(this.subscribers, "<this>");
        return !r0.isEmpty();
    }

    @Override // com.onesignal.common.events.d
    public void subscribe(Object obj) {
        synchronized (this.subscribers) {
            this.subscribers.add(obj);
        }
    }

    public final void subscribeAll(b from) {
        s.g(from, "from");
        synchronized (this.subscribers) {
            Iterator<Object> it = from.subscribers.iterator();
            while (it.hasNext()) {
                subscribe(it.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object suspendingFire(s9.e r6, i9.e<? super d9.r0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.onesignal.common.events.b.C0157b
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.common.events.b$b r0 = (com.onesignal.common.events.b.C0157b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.common.events.b$b r0 = new com.onesignal.common.events.b$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r2 = r0.L$0
            s9.e r2 = (s9.e) r2
            com.bumptech.glide.d.p0(r7)
            r7 = r2
            goto L4c
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            com.bumptech.glide.d.p0(r7)
            java.util.List<java.lang.Object> r7 = r5.subscribers
            monitor-enter(r7)
            java.util.List<java.lang.Object> r2 = r5.subscribers     // Catch: java.lang.Throwable -> L66
            java.util.List r2 = e9.m0.S(r2)     // Catch: java.lang.Throwable -> L66
            monitor-exit(r7)
            java.util.Iterator r7 = r2.iterator()
            r4 = r7
            r7 = r6
            r6 = r4
        L4c:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L63
            java.lang.Object r2 = r6.next()
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r2 = r7.invoke(r2, r0)
            if (r2 != r1) goto L4c
            return r1
        L63:
            d9.r0 r6 = d9.r0.f1833a
            return r6
        L66:
            r6 = move-exception
            monitor-exit(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.common.events.b.suspendingFire(s9.e, i9.e):java.lang.Object");
    }

    public final Object suspendingFireOnMain(s9.e eVar, e<? super r0> eVar2) {
        la.d dVar = p0.f1961a;
        Object objJ0 = f0.j0(p.f2435a, new c(eVar, null), eVar2);
        return objJ0 == j9.a.f2417j ? objJ0 : r0.f1833a;
    }

    @Override // com.onesignal.common.events.d
    public void unsubscribe(Object obj) {
        synchronized (this.subscribers) {
            this.subscribers.remove(obj);
        }
    }
}
