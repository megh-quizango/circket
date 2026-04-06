package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.ConnectionResult;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyAnimateScrollKt {
    private static final boolean DEBUG = false;
    private static final float TargetDistance = Dp.m6839constructorimpl(2500);
    private static final float BoundDistance = Dp.m6839constructorimpl(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
    private static final float MinimumDistance = Dp.m6839constructorimpl(50);

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", l = {174, 272}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ Density $density;
        final /* synthetic */ int $index;
        final /* synthetic */ int $numOfItemsForTeleport;
        final /* synthetic */ int $scrollOffset;
        final /* synthetic */ LazyLayoutAnimateScrollScope $this_animateScrollToItem;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass3 extends t implements c {
            final /* synthetic */ ScrollScope $$this$scroll;
            final /* synthetic */ l0 $anim;
            final /* synthetic */ float $boundDistancePx;
            final /* synthetic */ boolean $forward;
            final /* synthetic */ int $index;
            final /* synthetic */ h0 $loop;
            final /* synthetic */ j0 $loops;
            final /* synthetic */ int $numOfItemsForTeleport;
            final /* synthetic */ i0 $prevValue;
            final /* synthetic */ int $scrollOffset;
            final /* synthetic */ float $target;
            final /* synthetic */ LazyLayoutAnimateScrollScope $this_animateScrollToItem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i10, float f, i0 i0Var, ScrollScope scrollScope, h0 h0Var, boolean z10, float f8, j0 j0Var, int i11, int i12, l0 l0Var) {
                super(1);
                this.$this_animateScrollToItem = lazyLayoutAnimateScrollScope;
                this.$index = i10;
                this.$target = f;
                this.$prevValue = i0Var;
                this.$$this$scroll = scrollScope;
                this.$loop = h0Var;
                this.$forward = z10;
                this.$boundDistancePx = f8;
                this.$loops = j0Var;
                this.$numOfItemsForTeleport = i11;
                this.$scrollOffset = i12;
                this.$anim = l0Var;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AnimationScope<Float, AnimationVector1D>) obj);
                return r0.f1833a;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[PHI: r2
  0x0022: PHI (r2v19 float) = (r2v3 float), (r2v20 float) binds: [B:10:0x0032, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r8) {
                /*
                    Method dump skipped, instruction units count: 284
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2.AnonymousClass3.invoke(androidx.compose.animation.core.AnimationScope):void");
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass5 extends t implements c {
            final /* synthetic */ ScrollScope $$this$scroll;
            final /* synthetic */ i0 $prevValue;
            final /* synthetic */ float $target;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(float f, i0 i0Var, ScrollScope scrollScope) {
                super(1);
                this.$target = f;
                this.$prevValue = i0Var;
                this.$$this$scroll = scrollScope;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AnimationScope<Float, AnimationVector1D>) obj);
                return r0.f1833a;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[PHI: r0
  0x0018: PHI (r0v8 float) = (r0v4 float), (r0v11 float) binds: [B:11:0x002c, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.animation.core.AnimationScope<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r4) {
                /*
                    r3 = this;
                    float r0 = r3.$target
                    r1 = 0
                    int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r2 <= 0) goto L1a
                    java.lang.Object r0 = r4.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    float r0 = r0.floatValue()
                    float r1 = r3.$target
                    int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r2 <= 0) goto L18
                    goto L2e
                L18:
                    r1 = r0
                    goto L2e
                L1a:
                    int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L2e
                    java.lang.Object r0 = r4.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    float r0 = r0.floatValue()
                    float r1 = r3.$target
                    int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r2 >= 0) goto L18
                L2e:
                    kotlin.jvm.internal.i0 r0 = r3.$prevValue
                    float r0 = r0.f2475j
                    float r0 = r1 - r0
                    androidx.compose.foundation.gestures.ScrollScope r2 = r3.$$this$scroll
                    float r2 = r2.scrollBy(r0)
                    int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r2 != 0) goto L4d
                    java.lang.Object r2 = r4.getValue()
                    java.lang.Number r2 = (java.lang.Number) r2
                    float r2 = r2.floatValue()
                    int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                    if (r1 != 0) goto L4d
                    goto L50
                L4d:
                    r4.cancelAnimation()
                L50:
                    kotlin.jvm.internal.i0 r4 = r3.$prevValue
                    float r1 = r4.f2475j
                    float r1 = r1 + r0
                    r4.f2475j = r1
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2.AnonymousClass5.invoke(androidx.compose.animation.core.AnimationScope):void");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i10, Density density, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i11, int i12, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$index = i10;
            this.$density = density;
            this.$this_animateScrollToItem = lazyLayoutAnimateScrollScope;
            this.$scrollOffset = i11;
            this.$numOfItemsForTeleport = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$isOvershot(boolean z10, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i10, int i11) {
            if (z10) {
                if (lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() > i10) {
                    return true;
                }
                return lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() == i10 && lazyLayoutAnimateScrollScope.getFirstVisibleItemScrollOffset() > i11;
            }
            if (lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() < i10) {
                return true;
            }
            return lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() == i10 && lazyLayoutAnimateScrollScope.getFirstVisibleItemScrollOffset() < i11;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, this.$numOfItemsForTeleport, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(ScrollScope scrollScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(scrollScope, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00c8 A[Catch: ItemFoundInScroll -> 0x00f1, TryCatch #5 {ItemFoundInScroll -> 0x00f1, blocks: (B:27:0x00c4, B:29:0x00c8, B:31:0x00d0, B:33:0x00e4, B:43:0x00fd, B:47:0x013a), top: B:97:0x00c4 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00e4 A[Catch: ItemFoundInScroll -> 0x00f1, TryCatch #5 {ItemFoundInScroll -> 0x00f1, blocks: (B:27:0x00c4, B:29:0x00c8, B:31:0x00d0, B:33:0x00e4, B:43:0x00fd, B:47:0x013a), top: B:97:0x00c4 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x018e  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0201  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0227  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x018e -> B:87:0x0196). Please report as a decompilation issue!!! */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 582
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object animateScrollToItem(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i10, int i11, int i12, Density density, i9.e<? super r0> eVar) {
        Object objScroll = lazyLayoutAnimateScrollScope.scroll(new AnonymousClass2(i10, density, lazyLayoutAnimateScrollScope, i11, i12, null), eVar);
        return objScroll == a.f2417j ? objScroll : r0.f1833a;
    }

    private static final void debugLog(s9.a aVar) {
    }

    public static final boolean isItemVisible(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i10) {
        return i10 <= lazyLayoutAnimateScrollScope.getLastVisibleItemIndex() && lazyLayoutAnimateScrollScope.getFirstVisibleItemIndex() <= i10;
    }
}
