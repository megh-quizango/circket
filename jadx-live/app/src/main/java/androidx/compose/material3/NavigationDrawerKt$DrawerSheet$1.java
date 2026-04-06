package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationDrawerKt$DrawerSheet$1 extends t implements e {
    final /* synthetic */ f $content;
    final /* synthetic */ DrawerPredictiveBackState $drawerPredictiveBackState;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ WindowInsets $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$DrawerSheet$1(DrawerPredictiveBackState drawerPredictiveBackState, boolean z10, WindowInsets windowInsets, f fVar) {
        super(2);
        this.$drawerPredictiveBackState = drawerPredictiveBackState;
        this.$isRtl = z10;
        this.$windowInsets = windowInsets;
        this.$content = fVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(669057502, i10, -1, "androidx.compose.material3.DrawerSheet.<anonymous> (NavigationDrawer.kt:780)");
        }
        DrawerPredictiveBackState drawerPredictiveBackState = this.$drawerPredictiveBackState;
        Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.m742sizeInqDBjuR0$default(Modifier.Companion, NavigationDrawerKt.MinimumDrawerWidth, 0.0f, DrawerDefaults.INSTANCE.m1822getMaximumDrawerWidthD9Ej5fM(), 0.0f, 10, null).then(drawerPredictiveBackState != null ? NavigationDrawerKt.predictiveBackDrawerChild(Modifier.Companion, drawerPredictiveBackState, this.$isRtl) : Modifier.Companion), this.$windowInsets);
        f fVar = this.$content;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWindowInsetsPadding);
        ComposeUiNode.Companion companion = ComposeUiNode.Companion;
        s9.a constructor = companion.getConstructor();
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM3467constructorimpl = Updater.m3467constructorimpl(composer);
        e eVarV = a5.a.v(companion, composerM3467constructorimpl, measurePolicyColumnMeasurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
        fVar.invoke(ColumnScopeInstance.INSTANCE, composer, 6);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
