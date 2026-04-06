package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import ja.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class RepeatOnLifecycleKt {

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {83}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass3 extends k9.j implements s9.e {
        final /* synthetic */ s9.e $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {161}, m = "invokeSuspend", v = 1)
        public static final class AnonymousClass1 extends k9.j implements s9.e {
            final /* synthetic */ c0 $$this$coroutineScope;
            final /* synthetic */ s9.e $block;
            final /* synthetic */ Lifecycle.State $state;
            final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, c0 c0Var, s9.e eVar, i9.e<? super AnonymousClass1> eVar2) {
                super(2, eVar2);
                this.$this_repeatOnLifecycle = lifecycle;
                this.$state = state;
                this.$$this$coroutineScope = c0Var;
                this.$block = eVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
            /* JADX WARN: Removed duplicated region for block: B:40:? A[SYNTHETIC] */
            @Override // k9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
                /*
                    r14 = this;
                    j9.a r0 = j9.a.f2417j
                    int r1 = r14.label
                    r2 = 0
                    d9.r0 r3 = d9.r0.f1833a
                    r4 = 1
                    if (r1 == 0) goto L36
                    if (r1 != r4) goto L2e
                    java.lang.Object r0 = r14.L$5
                    s9.e r0 = (s9.e) r0
                    java.lang.Object r0 = r14.L$4
                    ea.c0 r0 = (ea.c0) r0
                    java.lang.Object r0 = r14.L$3
                    androidx.lifecycle.Lifecycle r0 = (androidx.lifecycle.Lifecycle) r0
                    java.lang.Object r0 = r14.L$2
                    androidx.lifecycle.Lifecycle$State r0 = (androidx.lifecycle.Lifecycle.State) r0
                    java.lang.Object r0 = r14.L$1
                    r1 = r0
                    kotlin.jvm.internal.l0 r1 = (kotlin.jvm.internal.l0) r1
                    java.lang.Object r0 = r14.L$0
                    r4 = r0
                    kotlin.jvm.internal.l0 r4 = (kotlin.jvm.internal.l0) r4
                    com.bumptech.glide.d.p0(r15)     // Catch: java.lang.Throwable -> L2a
                    goto L90
                L2a:
                    r0 = move-exception
                    r15 = r0
                    goto La8
                L2e:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L36:
                    com.bumptech.glide.d.p0(r15)
                    androidx.lifecycle.Lifecycle r15 = r14.$this_repeatOnLifecycle
                    androidx.lifecycle.Lifecycle$State r15 = r15.getCurrentState()
                    androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.DESTROYED
                    if (r15 != r1) goto L44
                    goto La4
                L44:
                    kotlin.jvm.internal.l0 r7 = new kotlin.jvm.internal.l0
                    r7.<init>()
                    kotlin.jvm.internal.l0 r1 = new kotlin.jvm.internal.l0
                    r1.<init>()
                    androidx.lifecycle.Lifecycle$State r15 = r14.$state     // Catch: java.lang.Throwable -> La5
                    androidx.lifecycle.Lifecycle r13 = r14.$this_repeatOnLifecycle     // Catch: java.lang.Throwable -> La5
                    ea.c0 r8 = r14.$$this$coroutineScope     // Catch: java.lang.Throwable -> La5
                    s9.e r12 = r14.$block     // Catch: java.lang.Throwable -> La5
                    r14.L$0 = r7     // Catch: java.lang.Throwable -> La5
                    r14.L$1 = r1     // Catch: java.lang.Throwable -> La5
                    r14.L$2 = r15     // Catch: java.lang.Throwable -> La5
                    r14.L$3 = r13     // Catch: java.lang.Throwable -> La5
                    r14.L$4 = r8     // Catch: java.lang.Throwable -> La5
                    r14.L$5 = r12     // Catch: java.lang.Throwable -> La5
                    r14.label = r4     // Catch: java.lang.Throwable -> La5
                    ea.k r10 = new ea.k     // Catch: java.lang.Throwable -> La5
                    i9.e r5 = j9.f.b(r14)     // Catch: java.lang.Throwable -> La5
                    r10.<init>(r5, r4)     // Catch: java.lang.Throwable -> La5
                    r10.u()     // Catch: java.lang.Throwable -> La5
                    androidx.lifecycle.Lifecycle$Event$Companion r4 = androidx.lifecycle.Lifecycle.Event.Companion     // Catch: java.lang.Throwable -> La5
                    androidx.lifecycle.Lifecycle$Event r6 = r4.upTo(r15)     // Catch: java.lang.Throwable -> La5
                    androidx.lifecycle.Lifecycle$Event r9 = r4.downFrom(r15)     // Catch: java.lang.Throwable -> La5
                    na.b r11 = na.c.a()     // Catch: java.lang.Throwable -> La5
                    androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 r5 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1     // Catch: java.lang.Throwable -> La5
                    r5.<init>()     // Catch: java.lang.Throwable -> La5
                    r1.f2480j = r5     // Catch: java.lang.Throwable -> La5
                    r13.addObserver(r5)     // Catch: java.lang.Throwable -> La5
                    java.lang.Object r15 = r10.t()     // Catch: java.lang.Throwable -> La5
                    if (r15 != r0) goto L8f
                    return r0
                L8f:
                    r4 = r7
                L90:
                    java.lang.Object r15 = r4.f2480j
                    ea.i1 r15 = (ea.i1) r15
                    if (r15 == 0) goto L99
                    r15.cancel(r2)
                L99:
                    java.lang.Object r15 = r1.f2480j
                    androidx.lifecycle.LifecycleEventObserver r15 = (androidx.lifecycle.LifecycleEventObserver) r15
                    if (r15 == 0) goto La4
                    androidx.lifecycle.Lifecycle r0 = r14.$this_repeatOnLifecycle
                    r0.removeObserver(r15)
                La4:
                    return r3
                La5:
                    r0 = move-exception
                    r15 = r0
                    r4 = r7
                La8:
                    java.lang.Object r0 = r4.f2480j
                    ea.i1 r0 = (ea.i1) r0
                    if (r0 == 0) goto Lb1
                    r0.cancel(r2)
                Lb1:
                    java.lang.Object r0 = r1.f2480j
                    androidx.lifecycle.LifecycleEventObserver r0 = (androidx.lifecycle.LifecycleEventObserver) r0
                    if (r0 == 0) goto Lbc
                    androidx.lifecycle.Lifecycle r1 = r14.$this_repeatOnLifecycle
                    r1.removeObserver(r0)
                Lbc:
                    throw r15
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.RepeatOnLifecycleKt.AnonymousClass3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Lifecycle lifecycle, Lifecycle.State state, s9.e eVar, i9.e<? super AnonymousClass3> eVar2) {
            super(2, eVar2);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = eVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_repeatOnLifecycle, this.$state, this.$block, eVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass3) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                c0 c0Var = (c0) this.L$0;
                la.d dVar = p0.f1961a;
                fa.d dVar2 = p.f2435a.m;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, c0Var, this.$block, null);
                this.label = 1;
                if (f0.j0(dVar2, anonymousClass1, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, s9.e eVar, i9.e<? super r0> eVar2) {
        Object objB;
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        Lifecycle.State currentState = lifecycle.getCurrentState();
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        r0 r0Var = r0.f1833a;
        return (currentState != state2 && (objB = com.bumptech.glide.d.B(new AnonymousClass3(lifecycle, state, eVar, null), eVar2)) == j9.a.f2417j) ? objB : r0Var;
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, s9.e eVar, i9.e<? super r0> eVar2) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, eVar, eVar2);
        return objRepeatOnLifecycle == j9.a.f2417j ? objRepeatOnLifecycle : r0.f1833a;
    }
}
