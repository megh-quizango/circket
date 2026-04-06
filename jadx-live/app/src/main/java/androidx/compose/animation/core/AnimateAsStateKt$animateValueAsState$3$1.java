package androidx.compose.animation.core;

import androidx.compose.runtime.State;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ga.h;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", l = {419}, m = "invokeSuspend")
public final class AnimateAsStateKt$animateValueAsState$3$1 extends j implements s9.e {
    final /* synthetic */ State<AnimationSpec<T>> $animSpec$delegate;
    final /* synthetic */ Animatable<T, V> $animatable;
    final /* synthetic */ h $channel;
    final /* synthetic */ State<c> $listener$delegate;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", l = {428}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        final /* synthetic */ State<AnimationSpec<T>> $animSpec$delegate;
        final /* synthetic */ Animatable<T, V> $animatable;
        final /* synthetic */ State<c> $listener$delegate;
        final /* synthetic */ T $newTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(T t2, Animatable<T, V> animatable, State<? extends AnimationSpec<T>> state, State<? extends c> state2, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$newTarget = t2;
            this.$animatable = animatable;
            this.$animSpec$delegate = state;
            this.$listener$delegate = state2;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass1(this.$newTarget, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                if (s.b(this.$newTarget, this.$animatable.getTargetValue())) {
                    return r0.f1833a;
                }
                Animatable<T, V> animatable = this.$animatable;
                T t2 = this.$newTarget;
                AnimationSpec animationSpecAnimateValueAsState$lambda$6 = AnimateAsStateKt.animateValueAsState$lambda$6(this.$animSpec$delegate);
                this.label = 1;
                anonymousClass1 = this;
                if (Animatable.animateTo$default(animatable, t2, animationSpecAnimateValueAsState$lambda$6, null, null, anonymousClass1, 12, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
                anonymousClass1 = this;
            }
            c cVarAnimateValueAsState$lambda$4 = AnimateAsStateKt.animateValueAsState$lambda$4(anonymousClass1.$listener$delegate);
            if (cVarAnimateValueAsState$lambda$4 != null) {
                cVarAnimateValueAsState$lambda$4.invoke(anonymousClass1.$animatable.getValue());
            }
            return r0.f1833a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimateAsStateKt$animateValueAsState$3$1(h hVar, Animatable<T, V> animatable, State<? extends AnimationSpec<T>> state, State<? extends c> state2, i9.e<? super AnimateAsStateKt$animateValueAsState$3$1> eVar) {
        super(2, eVar);
        this.$channel = hVar;
        this.$animatable = animatable;
        this.$animSpec$delegate = state;
        this.$listener$delegate = state2;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        AnimateAsStateKt$animateValueAsState$3$1 animateAsStateKt$animateValueAsState$3$1 = new AnimateAsStateKt$animateValueAsState$3$1(this.$channel, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, eVar);
        animateAsStateKt$animateValueAsState$3$1.L$0 = obj;
        return animateAsStateKt$animateValueAsState$3$1;
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((AnimateAsStateKt$animateValueAsState$3$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            r13 = this;
            j9.a r0 = j9.a.f2417j
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r13.L$1
            ga.j r1 = (ga.j) r1
            java.lang.Object r3 = r13.L$0
            ea.c0 r3 = (ea.c0) r3
            com.bumptech.glide.d.p0(r14)
            goto L3a
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            com.bumptech.glide.d.p0(r14)
            java.lang.Object r14 = r13.L$0
            ea.c0 r14 = (ea.c0) r14
            ga.h r1 = r13.$channel
            ga.j r1 = r1.iterator()
            r3 = r14
        L2b:
            r13.L$0 = r3
            r13.L$1 = r1
            r13.label = r2
            ga.c$a r1 = (ga.c.a) r1
            java.lang.Object r14 = r1.a(r13)
            if (r14 != r0) goto L3a
            return r0
        L3a:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L6d
            ga.c$a r1 = (ga.c.a) r1
            java.lang.Object r14 = r1.c()
            ga.h r4 = r13.$channel
            java.lang.Object r4 = r4.k()
            ga.l r5 = ga.n.b
            boolean r5 = r4 instanceof ga.m
            r6 = 0
            if (r5 != 0) goto L56
            goto L57
        L56:
            r4 = r6
        L57:
            if (r4 != 0) goto L5b
            r8 = r14
            goto L5c
        L5b:
            r8 = r4
        L5c:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 r7 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1
            androidx.compose.animation.core.Animatable<T, V> r9 = r13.$animatable
            androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> r10 = r13.$animSpec$delegate
            androidx.compose.runtime.State<s9.c> r11 = r13.$listener$delegate
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            r14 = 3
            ea.f0.J(r3, r6, r7, r14)
            goto L2b
        L6d:
            d9.r0 r14 = d9.r0.f1833a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
