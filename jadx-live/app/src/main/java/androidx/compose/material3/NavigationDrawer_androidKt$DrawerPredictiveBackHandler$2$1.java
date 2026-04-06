package androidx.compose.material3;

import androidx.compose.animation.core.SuspendAnimationKt;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import k9.e;
import k9.j;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1", f = "NavigationDrawer.android.kt", l = {60, 86, 86, 86}, m = "invokeSuspend")
public final class NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 extends j implements s9.e {
    final /* synthetic */ DrawerPredictiveBackState $drawerPredictiveBackState;
    final /* synthetic */ DrawerState $drawerState;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ i0 $maxScaleXDistanceGrow;
    final /* synthetic */ i0 $maxScaleXDistanceShrink;
    final /* synthetic */ i0 $maxScaleYDistance;
    final /* synthetic */ c0 $scope;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2", f = "NavigationDrawer.android.kt", l = {77}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ DrawerPredictiveBackState $drawerPredictiveBackState;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements s9.e {
            final /* synthetic */ DrawerPredictiveBackState $drawerPredictiveBackState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DrawerPredictiveBackState drawerPredictiveBackState) {
                super(2);
                this.$drawerPredictiveBackState = drawerPredictiveBackState;
            }

            @Override // s9.e
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return r0.f1833a;
            }

            public final void invoke(float f, float f8) {
                this.$drawerPredictiveBackState.setScaleXDistance(f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DrawerPredictiveBackState drawerPredictiveBackState, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$drawerPredictiveBackState = drawerPredictiveBackState;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass2(this.$drawerPredictiveBackState, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            AnonymousClass2 anonymousClass2;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                float scaleXDistance = this.$drawerPredictiveBackState.getScaleXDistance();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$drawerPredictiveBackState);
                this.label = 1;
                anonymousClass2 = this;
                if (SuspendAnimationKt.animate$default(scaleXDistance, 0.0f, 0.0f, null, anonymousClass1, anonymousClass2, 12, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
                anonymousClass2 = this;
            }
            anonymousClass2.$drawerPredictiveBackState.clear();
            return r0.f1833a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1(DrawerPredictiveBackState drawerPredictiveBackState, c0 c0Var, DrawerState drawerState, boolean z10, i0 i0Var, i0 i0Var2, i0 i0Var3, i9.e<? super NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1> eVar) {
        super(2, eVar);
        this.$drawerPredictiveBackState = drawerPredictiveBackState;
        this.$scope = c0Var;
        this.$drawerState = drawerState;
        this.$isRtl = z10;
        this.$maxScaleXDistanceGrow = i0Var;
        this.$maxScaleXDistanceShrink = i0Var2;
        this.$maxScaleYDistance = i0Var3;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 = new NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1(this.$drawerPredictiveBackState, this.$scope, this.$drawerState, this.$isRtl, this.$maxScaleXDistanceGrow, this.$maxScaleXDistanceShrink, this.$maxScaleYDistance, eVar);
        navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1.L$0 = obj;
        return navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1;
    }

    @Override // s9.e
    public final Object invoke(ha.j jVar, i9.e<? super r0> eVar) {
        return ((NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1) create(jVar, eVar)).invokeSuspend(r0.f1833a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r14.close(r13) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
    
        if (r14.close(r13) != r1) goto L33;
     */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            r13 = this;
            j9.a r1 = j9.a.f2417j
            int r0 = r13.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L2f
            if (r0 == r5) goto L28
            if (r0 == r4) goto L24
            if (r0 == r3) goto L24
            if (r0 == r2) goto L1b
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1b:
            java.lang.Object r0 = r13.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.bumptech.glide.d.p0(r14)
            goto Lb5
        L24:
            com.bumptech.glide.d.p0(r14)
            goto L91
        L28:
            com.bumptech.glide.d.p0(r14)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            goto L4e
        L2c:
            r0 = move-exception
            r14 = r0
            goto L94
        L2f:
            com.bumptech.glide.d.p0(r14)
            java.lang.Object r14 = r13.L$0
            ha.j r14 = (ha.j) r14
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$1 r7 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$1     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            androidx.compose.material3.DrawerPredictiveBackState r8 = r13.$drawerPredictiveBackState     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            boolean r9 = r13.$isRtl     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            kotlin.jvm.internal.i0 r10 = r13.$maxScaleXDistanceGrow     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            kotlin.jvm.internal.i0 r11 = r13.$maxScaleXDistanceShrink     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            kotlin.jvm.internal.i0 r12 = r13.$maxScaleYDistance     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            r7.<init>()     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            r13.label = r5     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            java.lang.Object r14 = r14.collect(r7, r13)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L6d
            if (r14 != r1) goto L4e
            goto Lb4
        L4e:
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState
            boolean r14 = r14.getSwipeEdgeMatchesDrawer()
            if (r14 == 0) goto L62
            ea.c0 r14 = r13.$scope
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r0 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
            androidx.compose.material3.DrawerPredictiveBackState r2 = r13.$drawerPredictiveBackState
            r0.<init>(r2, r6)
            ea.f0.J(r14, r6, r0, r3)
        L62:
            androidx.compose.material3.DrawerState r14 = r13.$drawerState
            r13.label = r4
            java.lang.Object r14 = r14.close(r13)
            if (r14 != r1) goto L91
            goto Lb4
        L6d:
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState     // Catch: java.lang.Throwable -> L2c
            r14.clear()     // Catch: java.lang.Throwable -> L2c
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState
            boolean r14 = r14.getSwipeEdgeMatchesDrawer()
            if (r14 == 0) goto L86
            ea.c0 r14 = r13.$scope
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r0 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
            androidx.compose.material3.DrawerPredictiveBackState r2 = r13.$drawerPredictiveBackState
            r0.<init>(r2, r6)
            ea.f0.J(r14, r6, r0, r3)
        L86:
            androidx.compose.material3.DrawerState r14 = r13.$drawerState
            r13.label = r3
            java.lang.Object r14 = r14.close(r13)
            if (r14 != r1) goto L91
            goto Lb4
        L91:
            d9.r0 r14 = d9.r0.f1833a
            return r14
        L94:
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState
            boolean r14 = r14.getSwipeEdgeMatchesDrawer()
            if (r14 == 0) goto La8
            ea.c0 r14 = r13.$scope
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r4 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
            androidx.compose.material3.DrawerPredictiveBackState r5 = r13.$drawerPredictiveBackState
            r4.<init>(r5, r6)
            ea.f0.J(r14, r6, r4, r3)
        La8:
            androidx.compose.material3.DrawerState r14 = r13.$drawerState
            r13.L$0 = r0
            r13.label = r2
            java.lang.Object r14 = r14.close(r13)
            if (r14 != r1) goto Lb5
        Lb4:
            return r1
        Lb5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
