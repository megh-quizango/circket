package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationConstants;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.database.core.ValidationPath;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.e;
import s9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshKt {
    private static final int CrossfadeDurationMs = 100;
    private static final float DragMultiplier = 0.5f;
    private static final float MaxAlpha = 1.0f;
    private static final float MaxProgressArc = 0.8f;
    private static final float MinAlpha = 0.3f;
    private static final float StrokeWidth = Dp.m6839constructorimpl((float) 2.5d);
    private static final float ArcRadius = Dp.m6839constructorimpl((float) 5.5d);
    private static final float SpinnerSize = Dp.m6839constructorimpl(16);
    private static final float SpinnerContainerSize = Dp.m6839constructorimpl(40);
    private static final float ArrowWidth = Dp.m6839constructorimpl(10);
    private static final float ArrowHeight = Dp.m6839constructorimpl(5);
    private static final TweenSpec<Float> AlphaTween = AnimationSpecKt.tween$default(AnimationConstants.DefaultDurationMillis, 0, EasingKt.getLinearEasing(), 2, null);

    /* JADX INFO: renamed from: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements f {
        final /* synthetic */ boolean $isRefreshing;
        final /* synthetic */ PullToRefreshState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PullToRefreshState pullToRefreshState, boolean z10) {
            super(3);
            this.$state = pullToRefreshState;
            this.$isRefreshing = z10;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return r0.f1833a;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void invoke(BoxScope boxScope, Composer composer, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (composer.changed(boxScope) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1989171225, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:127)");
            }
            PullToRefreshDefaults.INSTANCE.m2754Indicator2poqoh4(this.$state, this.$isRefreshing, boxScope.align(Modifier.Companion, Alignment.Companion.getTopCenter()), 0L, 0L, 0.0f, composer, 1572864, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ f $content;
        final /* synthetic */ Alignment $contentAlignment;
        final /* synthetic */ f $indicator;
        final /* synthetic */ boolean $isRefreshing;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ a $onRefresh;
        final /* synthetic */ PullToRefreshState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(boolean z10, a aVar, Modifier modifier, PullToRefreshState pullToRefreshState, Alignment alignment, f fVar, f fVar2, int i10, int i11) {
            super(2);
            this.$isRefreshing = z10;
            this.$onRefresh = aVar;
            this.$modifier = modifier;
            this.$state = pullToRefreshState;
            this.$contentAlignment = alignment;
            this.$indicator = fVar;
            this.$content = fVar2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            PullToRefreshKt.PullToRefreshBox(this.$isRefreshing, this.$onRefresh, this.$modifier, this.$state, this.$contentAlignment, this.$indicator, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C06011 extends t implements a {
        public static final C06011 INSTANCE = new C06011();

        public C06011() {
            super(0);
        }

        @Override // s9.a
        public final PullToRefreshStateImpl invoke() {
            return new PullToRefreshStateImpl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrowValues ArrowValues(float f) {
        float fMax = (Math.max(Math.min(1.0f, f) - 0.4f, 0.0f) * 5) / 3;
        float fB = h.b(Math.abs(f) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fB - (((float) Math.pow(fB, 2)) / 4))) * 0.5f;
        float f8 = 360;
        return new ArrowValues(fPow, fPow * f8, ((0.8f * fMax) + fPow) * f8, Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /* JADX INFO: renamed from: CircularArrowProgressIndicator-RPmYEkk, reason: not valid java name */
    public static final void m2761CircularArrowProgressIndicatorRPmYEkk(a aVar, long j10, Composer composer, int i10) {
        int i11;
        Composer composerStartRestartGroup = composer.startRestartGroup(-569718810);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changedInstance(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changed(j10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-569718810, i11, -1, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:561)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                Path Path = AndroidPath_androidKt.Path();
                Path.mo4023setFillTypeoQ8Xj4U(PathFillType.Companion.m4425getEvenOddRgk1Os());
                composerStartRestartGroup.updateRememberedValue(Path);
                obj = Path;
            }
            Path path = (Path) obj;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1(aVar));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(CircularArrowProgressIndicator_RPmYEkk$lambda$4((State) objRememberedValue2), AlphaTween, 0.0f, null, null, composerStartRestartGroup, 48, 28);
            Modifier.Companion companion2 = Modifier.Companion;
            int i12 = i11 & 14;
            boolean z10 = i12 == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z10 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new PullToRefreshKt$CircularArrowProgressIndicator$1$1(aVar);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierM738size3ABfNKs = SizeKt.m738size3ABfNKs(SemanticsModifierKt.semantics(companion2, true, (c) objRememberedValue3), SpinnerSize);
            boolean zChanged = (i12 == 4) | composerStartRestartGroup.changed(stateAnimateFloatAsState) | ((i11 & 112) == 32) | composerStartRestartGroup.changedInstance(path);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == companion.getEmpty()) {
                PullToRefreshKt$CircularArrowProgressIndicator$2$1 pullToRefreshKt$CircularArrowProgressIndicator$2$1 = new PullToRefreshKt$CircularArrowProgressIndicator$2$1(aVar, stateAnimateFloatAsState, j10, path);
                composerStartRestartGroup.updateRememberedValue(pullToRefreshKt$CircularArrowProgressIndicator$2$1);
                objRememberedValue4 = pullToRefreshKt$CircularArrowProgressIndicator$2$1;
            }
            CanvasKt.Canvas(modifierM738size3ABfNKs, (c) objRememberedValue4, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new PullToRefreshKt$CircularArrowProgressIndicator$3(aVar, j10, i10));
        }
    }

    private static final float CircularArrowProgressIndicator_RPmYEkk$lambda$4(State<Float> state) {
        return state.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0104  */
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PullToRefreshBox(boolean r16, s9.a r17, androidx.compose.ui.Modifier r18, androidx.compose.material3.pulltorefresh.PullToRefreshState r19, androidx.compose.ui.Alignment r20, s9.f r21, s9.f r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.pulltorefresh.PullToRefreshKt.PullToRefreshBox(boolean, s9.a, androidx.compose.ui.Modifier, androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.ui.Alignment, s9.f, s9.f, androidx.compose.runtime.Composer, int, int):void");
    }

    @ExperimentalMaterial3Api
    public static final PullToRefreshState PullToRefreshState() {
        return new PullToRefreshStateImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawArrow-uDrxG_w, reason: not valid java name */
    public static final void m2765drawArrowuDrxG_w(DrawScope drawScope, Path path, Rect rect, long j10, float f, ArrowValues arrowValues, float f8) {
        path.reset();
        path.moveTo(0.0f, 0.0f);
        float f10 = ArrowWidth;
        path.lineTo((drawScope.mo374toPx0680j_4(f10) * arrowValues.getScale()) / 2, drawScope.mo374toPx0680j_4(ArrowHeight) * arrowValues.getScale());
        path.lineTo(drawScope.mo374toPx0680j_4(f10) * arrowValues.getScale(), 0.0f);
        path.mo4025translatek4lQ0M(OffsetKt.Offset((Offset.m3888getXimpl(rect.m3918getCenterF1C5BW0()) + (Math.min(rect.getWidth(), rect.getHeight()) / 2.0f)) - ((drawScope.mo374toPx0680j_4(f10) * arrowValues.getScale()) / 2.0f), Offset.m3889getYimpl(rect.m3918getCenterF1C5BW0()) - drawScope.mo374toPx0680j_4(f8)));
        float endAngle = arrowValues.getEndAngle() - drawScope.mo374toPx0680j_4(f8);
        long jMo4699getCenterF1C5BW0 = drawScope.mo4699getCenterF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4627rotateUv8p0NA(endAngle, jMo4699getCenterF1C5BW0);
            DrawScope.m4690drawPathLG529CI$default(drawScope, path, j10, f, new Stroke(drawScope.mo374toPx0680j_4(f8), 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
        } finally {
            a5.a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawCircularIndicator-KzyDr3Q, reason: not valid java name */
    public static final void m2766drawCircularIndicatorKzyDr3Q(DrawScope drawScope, long j10, float f, ArrowValues arrowValues, Rect rect, float f8) {
        DrawScope.m4679drawArcyD3GUKo$default(drawScope, j10, arrowValues.getStartAngle(), arrowValues.getEndAngle() - arrowValues.getStartAngle(), false, rect.m3923getTopLeftF1C5BW0(), rect.m3921getSizeNHjbRc(), f, new Stroke(drawScope.mo374toPx0680j_4(f8), 0.0f, StrokeCap.Companion.m4501getButtKaPHkGw(), 0, null, 26, null), null, 0, ValidationPath.MAX_PATH_LENGTH_BYTES, null);
    }

    public static final float getSpinnerContainerSize() {
        return SpinnerContainerSize;
    }

    public static final float getSpinnerSize() {
        return SpinnerSize;
    }

    @ExperimentalMaterial3Api
    /* JADX INFO: renamed from: pullToRefresh-Z4HSEVQ, reason: not valid java name */
    public static final Modifier m2767pullToRefreshZ4HSEVQ(Modifier modifier, boolean z10, PullToRefreshState pullToRefreshState, boolean z11, float f, a aVar) {
        return modifier.then(new PullToRefreshElement(z10, aVar, z11, pullToRefreshState, f, null));
    }

    /* JADX INFO: renamed from: pullToRefresh-Z4HSEVQ$default, reason: not valid java name */
    public static /* synthetic */ Modifier m2768pullToRefreshZ4HSEVQ$default(Modifier modifier, boolean z10, PullToRefreshState pullToRefreshState, boolean z11, float f, a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i10 & 8) != 0) {
            f = PullToRefreshDefaults.INSTANCE.m2756getPositionalThresholdD9Ej5fM();
        }
        return m2767pullToRefreshZ4HSEVQ(modifier, z10, pullToRefreshState, z12, f, aVar);
    }

    @ExperimentalMaterial3Api
    /* JADX INFO: renamed from: pullToRefreshIndicator-wUdLESc, reason: not valid java name */
    public static final Modifier m2769pullToRefreshIndicatorwUdLESc(Modifier modifier, PullToRefreshState pullToRefreshState, boolean z10, float f, Shape shape, long j10, float f8) {
        return BackgroundKt.m231backgroundbw27NRU(GraphicsLayerModifierKt.graphicsLayer(DrawModifierKt.drawWithContent(SizeKt.m738size3ABfNKs(modifier, SpinnerContainerSize), PullToRefreshKt$pullToRefreshIndicator$1.INSTANCE), new PullToRefreshKt$pullToRefreshIndicator$2(pullToRefreshState, z10, f, f8, shape)), j10, shape);
    }

    /* JADX INFO: renamed from: pullToRefreshIndicator-wUdLESc$default, reason: not valid java name */
    public static /* synthetic */ Modifier m2770pullToRefreshIndicatorwUdLESc$default(Modifier modifier, PullToRefreshState pullToRefreshState, boolean z10, float f, Shape shape, long j10, float f8, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f = PullToRefreshDefaults.INSTANCE.m2756getPositionalThresholdD9Ej5fM();
        }
        float f10 = f;
        if ((i10 & 8) != 0) {
            shape = PullToRefreshDefaults.INSTANCE.getShape();
        }
        Shape shape2 = shape;
        if ((i10 & 16) != 0) {
            j10 = Color.Companion.m4168getUnspecified0d7_KjU();
        }
        return m2769pullToRefreshIndicatorwUdLESc(modifier, pullToRefreshState, z10, f10, shape2, j10, (i10 & 32) != 0 ? PullToRefreshDefaults.INSTANCE.m2755getElevationD9Ej5fM() : f8);
    }

    @Composable
    @ExperimentalMaterial3Api
    public static final PullToRefreshState rememberPullToRefreshState(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(318623070, i10, -1, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:512)");
        }
        PullToRefreshStateImpl pullToRefreshStateImpl = (PullToRefreshStateImpl) RememberSaveableKt.m3583rememberSaveable(new Object[0], (Saver) PullToRefreshStateImpl.Companion.getSaver(), (String) null, (a) C06011.INSTANCE, composer, 3072, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return pullToRefreshStateImpl;
    }
}
