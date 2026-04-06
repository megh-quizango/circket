package androidx.datastore.core;

import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.h1;
import ea.i1;
import ga.h;
import ga.k;
import ga.l;
import ga.m;
import ga.n;
import ga.r;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SimpleActor<T> {
    private final e consumeMessage;
    private final h messageQueue;
    private final AtomicInt remainingMessages;
    private final c0 scope;

    /* JADX INFO: renamed from: androidx.datastore.core.SimpleActor$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ c $onComplete;
        final /* synthetic */ e $onUndeliveredElement;
        final /* synthetic */ SimpleActor<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, SimpleActor<T> simpleActor, e eVar) {
            super(1);
            this.$onComplete = cVar;
            this.this$0 = simpleActor;
            this.$onUndeliveredElement = eVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return r0.f1833a;
        }

        public final void invoke(Throwable th) {
            r0 r0Var;
            this.$onComplete.invoke(th);
            ((SimpleActor) this.this$0).messageQueue.n(th);
            do {
                Object objK = ((SimpleActor) this.this$0).messageQueue.k();
                l lVar = n.b;
                r0Var = null;
                if (objK instanceof m) {
                    objK = null;
                }
                if (objK != null) {
                    this.$onUndeliveredElement.invoke(objK, th);
                    r0Var = r0.f1833a;
                }
            } while (r0Var != null);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.SimpleActor$offer$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements e {
        Object L$0;
        int label;
        final /* synthetic */ SimpleActor<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SimpleActor<T> simpleActor, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.this$0 = simpleActor;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass2(this.this$0, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
        
            if (r1.invoke(r6, r5) != r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[PHI: r1 r6
  0x0053: PHI (r1v1 s9.e) = (r1v2 s9.e), (r1v4 s9.e) binds: [B:13:0x0050, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]
  0x0053: PHI (r6v5 java.lang.Object) = (r6v13 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x0050, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005c -> B:18:0x005f). Please report as a decompilation issue!!! */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                j9.a r0 = j9.a.f2417j
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                com.bumptech.glide.d.p0(r6)
                goto L5f
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                java.lang.Object r1 = r5.L$0
                s9.e r1 = (s9.e) r1
                com.bumptech.glide.d.p0(r6)
                goto L53
            L20:
                com.bumptech.glide.d.p0(r6)
                androidx.datastore.core.SimpleActor<T> r6 = r5.this$0
                androidx.datastore.core.AtomicInt r6 = androidx.datastore.core.SimpleActor.access$getRemainingMessages$p(r6)
                int r6 = r6.get()
                if (r6 <= 0) goto L6e
            L2f:
                androidx.datastore.core.SimpleActor<T> r6 = r5.this$0
                ea.c0 r6 = androidx.datastore.core.SimpleActor.access$getScope$p(r6)
                i9.j r6 = r6.getCoroutineContext()
                ea.f0.s(r6)
                androidx.datastore.core.SimpleActor<T> r6 = r5.this$0
                s9.e r1 = androidx.datastore.core.SimpleActor.access$getConsumeMessage$p(r6)
                androidx.datastore.core.SimpleActor<T> r6 = r5.this$0
                ga.h r6 = androidx.datastore.core.SimpleActor.access$getMessageQueue$p(r6)
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r6.f(r5)
                if (r6 != r0) goto L53
                goto L5e
            L53:
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5f
            L5e:
                return r0
            L5f:
                androidx.datastore.core.SimpleActor<T> r6 = r5.this$0
                androidx.datastore.core.AtomicInt r6 = androidx.datastore.core.SimpleActor.access$getRemainingMessages$p(r6)
                int r6 = r6.decrementAndGet()
                if (r6 != 0) goto L2f
                d9.r0 r6 = d9.r0.f1833a
                return r6
            L6e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SimpleActor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SimpleActor(c0 scope, c onComplete, e onUndeliveredElement, e consumeMessage) {
        s.g(scope, "scope");
        s.g(onComplete, "onComplete");
        s.g(onUndeliveredElement, "onUndeliveredElement");
        s.g(consumeMessage, "consumeMessage");
        this.scope = scope;
        this.consumeMessage = consumeMessage;
        this.messageQueue = d.a(Integer.MAX_VALUE, 6, null);
        this.remainingMessages = new AtomicInt(0);
        i1 i1Var = (i1) scope.getCoroutineContext().get(h1.f1945j);
        if (i1Var != null) {
            i1Var.c(new AnonymousClass1(onComplete, this, onUndeliveredElement));
        }
    }

    public final void offer(T t2) {
        Object objH = this.messageQueue.h(t2);
        if (objH instanceof k) {
            l lVar = n.b;
            Throwable th = ((k) objH).f2204a;
            if (th != null) {
                throw th;
            }
            throw new r("Channel was closed normally");
        }
        l lVar2 = n.b;
        if (objH instanceof m) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.remainingMessages.getAndIncrement() == 0) {
            f0.J(this.scope, null, new AnonymousClass2(this, null), 3);
        }
    }
}
