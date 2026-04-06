package androidx.compose.foundation.pager;

import androidx.annotation.FloatRange;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.experimental.SlidingPercentileBandwidthStatistic;
import com.bumptech.glide.d;
import d9.r0;
import e9.p0;
import e9.q0;
import i9.k;
import java.util.Map;
import k9.e;
import k9.j;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t;
import s9.a;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerStateKt {
    private static final int MaxPagesForAnimateScroll = 3;
    public static final int PagesToPrefetch = 1;
    private static final float DefaultPositionThreshold = Dp.m6839constructorimpl(56);
    private static final PagerMeasureResult EmptyLayoutInfo = new PagerMeasureResult(p0.f1915j, 0, 0, 0, Orientation.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, SnapPosition.Start.INSTANCE, new MeasureResult() { // from class: androidx.compose.foundation.pager.PagerStateKt$EmptyLayoutInfo$1
        private final Map<AlignmentLine, Integer> alignmentLines = q0.f1917j;
        private final int height;
        private final int width;

        public static /* synthetic */ void getAlignmentLines$annotations() {
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public Map<AlignmentLine, Integer> getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public void placeChildren() {
        }
    }, false, null, null, d.b(k.f2339j), 393216, null);
    private static final PagerStateKt$UnitDensity$1 UnitDensity = new Density() { // from class: androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1
        private final float density = 1.0f;
        private final float fontScale = 1.0f;

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            return this.fontScale;
        }
    };

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2", f = "PagerState.kt", l = {953}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ AnimationSpec<Float> $animationSpec;
        final /* synthetic */ int $targetPage;
        final /* synthetic */ float $targetPageOffsetToSnappedPosition;
        final /* synthetic */ LazyLayoutAnimateScrollScope $this_animateScrollToPage;
        final /* synthetic */ s9.e $updateTargetPage;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass3 extends t implements s9.e {
            final /* synthetic */ ScrollScope $$this$scroll;
            final /* synthetic */ i0 $previousValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(i0 i0Var, ScrollScope scrollScope) {
                super(2);
                this.$previousValue = i0Var;
                this.$$this$scroll = scrollScope;
            }

            @Override // s9.e
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return r0.f1833a;
            }

            public final void invoke(float f, float f8) {
                this.$previousValue.f2475j += this.$$this$scroll.scrollBy(f - this.$previousValue.f2475j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s9.e eVar, int i10, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, float f, AnimationSpec<Float> animationSpec, i9.e<? super AnonymousClass2> eVar2) {
            super(2, eVar2);
            this.$updateTargetPage = eVar;
            this.$targetPage = i10;
            this.$this_animateScrollToPage = lazyLayoutAnimateScrollScope;
            this.$targetPageOffsetToSnappedPosition = f;
            this.$animationSpec = animationSpec;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$updateTargetPage, this.$targetPage, this.$this_animateScrollToPage, this.$targetPageOffsetToSnappedPosition, this.$animationSpec, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(ScrollScope scrollScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(scrollScope, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
        
            r1 = r3;
         */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                j9.a r0 = j9.a.f2417j
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                com.bumptech.glide.d.p0(r13)
                goto Lb3
            Le:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L16:
                com.bumptech.glide.d.p0(r13)
                java.lang.Object r13 = r12.L$0
                androidx.compose.foundation.gestures.ScrollScope r13 = (androidx.compose.foundation.gestures.ScrollScope) r13
                s9.e r1 = r12.$updateTargetPage
                int r3 = r12.$targetPage
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                r1.invoke(r13, r4)
                int r1 = r12.$targetPage
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
                int r3 = r3.getFirstVisibleItemIndex()
                r4 = 0
                if (r1 <= r3) goto L36
                r1 = r2
                goto L37
            L36:
                r1 = r4
            L37:
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
                int r3 = r3.getLastVisibleItemIndex()
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r5 = r12.$this_animateScrollToPage
                int r5 = r5.getFirstVisibleItemIndex()
                int r3 = r3 - r5
                int r3 = r3 + r2
                if (r1 == 0) goto L51
                int r5 = r12.$targetPage
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r6 = r12.$this_animateScrollToPage
                int r6 = r6.getLastVisibleItemIndex()
                if (r5 > r6) goto L5d
            L51:
                if (r1 != 0) goto L8d
                int r5 = r12.$targetPage
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r6 = r12.$this_animateScrollToPage
                int r6 = r6.getFirstVisibleItemIndex()
                if (r5 >= r6) goto L8d
            L5d:
                int r5 = r12.$targetPage
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r6 = r12.$this_animateScrollToPage
                int r6 = r6.getFirstVisibleItemIndex()
                int r5 = r5 - r6
                int r5 = java.lang.Math.abs(r5)
                r6 = 3
                if (r5 < r6) goto L8d
                if (r1 == 0) goto L7c
                int r1 = r12.$targetPage
                int r1 = r1 - r3
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
                int r3 = r3.getFirstVisibleItemIndex()
                if (r1 >= r3) goto L88
            L7a:
                r1 = r3
                goto L88
            L7c:
                int r1 = r12.$targetPage
                int r1 = r1 + r3
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
                int r3 = r3.getFirstVisibleItemIndex()
                if (r1 <= r3) goto L88
                goto L7a
            L88:
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r12.$this_animateScrollToPage
                r3.snapToItem(r13, r1, r4)
            L8d:
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r1 = r12.$this_animateScrollToPage
                int r3 = r12.$targetPage
                float r1 = r1.calculateDistanceTo(r3)
                float r3 = r12.$targetPageOffsetToSnappedPosition
                float r5 = r1 + r3
                kotlin.jvm.internal.i0 r1 = new kotlin.jvm.internal.i0
                r1.<init>()
                androidx.compose.animation.core.AnimationSpec<java.lang.Float> r7 = r12.$animationSpec
                androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2$3 r8 = new androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2$3
                r8.<init>(r1, r13)
                r12.label = r2
                r4 = 0
                r6 = 0
                r10 = 4
                r11 = 0
                r9 = r12
                java.lang.Object r13 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto Lb3
                return r0
            Lb3:
                d9.r0 r13 = d9.r0.f1833a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerStateKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final PagerState PagerState(int i10, @FloatRange(from = -0.5d, to = SlidingPercentileBandwidthStatistic.DEFAULT_PERCENTILE) float f, a aVar) {
        return new DefaultPagerState(i10, f, aVar);
    }

    public static /* synthetic */ PagerState PagerState$default(int i10, float f, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            f = 0.0f;
        }
        return PagerState(i10, f, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object animateScrollToPage(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i10, float f, AnimationSpec<Float> animationSpec, s9.e eVar, i9.e<? super r0> eVar2) {
        Object objScroll = lazyLayoutAnimateScrollScope.scroll(new AnonymousClass2(eVar, i10, lazyLayoutAnimateScrollScope, f, animationSpec, null), eVar2);
        return objScroll == j9.a.f2417j ? objScroll : r0.f1833a;
    }

    public static final Object animateToNextPage(PagerState pagerState, i9.e<? super r0> eVar) {
        Object objAnimateScrollToPage$default;
        return (pagerState.getCurrentPage() + 1 >= pagerState.getPageCount() || (objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, pagerState.getCurrentPage() + 1, 0.0f, null, eVar, 6, null)) != j9.a.f2417j) ? r0.f1833a : objAnimateScrollToPage$default;
    }

    public static final Object animateToPreviousPage(PagerState pagerState, i9.e<? super r0> eVar) {
        Object objAnimateScrollToPage$default;
        return (pagerState.getCurrentPage() + (-1) < 0 || (objAnimateScrollToPage$default = PagerState.animateScrollToPage$default(pagerState, pagerState.getCurrentPage() + (-1), 0.0f, null, eVar, 6, null)) != j9.a.f2417j) ? r0.f1833a : objAnimateScrollToPage$default;
    }

    public static final long calculateNewMaxScrollOffset(PagerLayoutInfo pagerLayoutInfo, int i10) {
        long pageSize = (((long) i10) * ((long) (pagerLayoutInfo.getPageSize() + pagerLayoutInfo.getPageSpacing()))) + ((long) pagerLayoutInfo.getBeforeContentPadding()) + ((long) pagerLayoutInfo.getAfterContentPadding());
        int iM7010getWidthimpl = pagerLayoutInfo.getOrientation() == Orientation.Horizontal ? IntSize.m7010getWidthimpl(pagerLayoutInfo.mo934getViewportSizeYbymL2g()) : IntSize.m7009getHeightimpl(pagerLayoutInfo.mo934getViewportSizeYbymL2g());
        long jC = pageSize - ((long) (iM7010getWidthimpl - h.c(pagerLayoutInfo.getSnapPosition().position(iM7010getWidthimpl, pagerLayoutInfo.getPageSize(), pagerLayoutInfo.getBeforeContentPadding(), pagerLayoutInfo.getAfterContentPadding(), i10 - 1, i10), 0, iM7010getWidthimpl)));
        if (jC < 0) {
            return 0L;
        }
        return jC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long calculateNewMinScrollOffset(PagerMeasureResult pagerMeasureResult, int i10) {
        int iM7010getWidthimpl = pagerMeasureResult.getOrientation() == Orientation.Horizontal ? IntSize.m7010getWidthimpl(pagerMeasureResult.mo934getViewportSizeYbymL2g()) : IntSize.m7009getHeightimpl(pagerMeasureResult.mo934getViewportSizeYbymL2g());
        return h.c(pagerMeasureResult.getSnapPosition().position(iM7010getWidthimpl, pagerMeasureResult.getPageSize(), pagerMeasureResult.getBeforeContentPadding(), pagerMeasureResult.getAfterContentPadding(), 0, i10), 0, iM7010getWidthimpl);
    }

    private static final void debugLog(a aVar) {
    }

    public static final float getDefaultPositionThreshold() {
        return DefaultPositionThreshold;
    }

    public static final PagerMeasureResult getEmptyLayoutInfo() {
        return EmptyLayoutInfo;
    }

    @Composable
    public static final PagerState rememberPagerState(int i10, @FloatRange(from = -0.5d, to = SlidingPercentileBandwidthStatistic.DEFAULT_PERCENTILE) float f, a aVar, Composer composer, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            f = 0.0f;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1210768637, i11, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:86)");
        }
        Object[] objArr = new Object[0];
        Saver<DefaultPagerState, ?> saver = DefaultPagerState.Companion.getSaver();
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && composer.changed(i10)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && composer.changed(f)) || (i11 & 48) == 32) | ((((i11 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(aVar)) || (i11 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256);
        Object objRememberedValue = composer.rememberedValue();
        if (z10 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new PagerStateKt$rememberPagerState$1$1(i10, f, aVar);
            composer.updateRememberedValue(objRememberedValue);
        }
        DefaultPagerState defaultPagerState = (DefaultPagerState) RememberSaveableKt.m3583rememberSaveable(objArr, (Saver) saver, (String) null, (a) objRememberedValue, composer, 0, 4);
        defaultPagerState.getPageCountState().setValue(aVar);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultPagerState;
    }
}
