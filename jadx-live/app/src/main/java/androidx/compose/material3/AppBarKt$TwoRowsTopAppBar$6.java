package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AppBarKt$TwoRowsTopAppBar$6 extends t implements e {
    final /* synthetic */ e $actionsRow;
    final /* synthetic */ float $bottomTitleAlpha;
    final /* synthetic */ float $collapsedHeight;
    final /* synthetic */ TopAppBarColors $colors;
    final /* synthetic */ float $expandedHeight;
    final /* synthetic */ boolean $hideBottomRowSemantics;
    final /* synthetic */ boolean $hideTopRowSemantics;
    final /* synthetic */ e $navigationIcon;
    final /* synthetic */ TopAppBarScrollBehavior $scrollBehavior;
    final /* synthetic */ e $smallTitle;
    final /* synthetic */ TextStyle $smallTitleTextStyle;
    final /* synthetic */ e $title;
    final /* synthetic */ j0 $titleBottomPaddingPx;
    final /* synthetic */ TextStyle $titleTextStyle;
    final /* synthetic */ float $topTitleAlpha;
    final /* synthetic */ WindowInsets $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$TwoRowsTopAppBar$6(WindowInsets windowInsets, float f, TopAppBarColors topAppBarColors, e eVar, TextStyle textStyle, float f8, boolean z10, e eVar2, e eVar3, float f10, TopAppBarScrollBehavior topAppBarScrollBehavior, e eVar4, TextStyle textStyle2, float f11, j0 j0Var, boolean z11) {
        super(2);
        this.$windowInsets = windowInsets;
        this.$collapsedHeight = f;
        this.$colors = topAppBarColors;
        this.$smallTitle = eVar;
        this.$smallTitleTextStyle = textStyle;
        this.$topTitleAlpha = f8;
        this.$hideTopRowSemantics = z10;
        this.$navigationIcon = eVar2;
        this.$actionsRow = eVar3;
        this.$expandedHeight = f10;
        this.$scrollBehavior = topAppBarScrollBehavior;
        this.$title = eVar4;
        this.$titleTextStyle = textStyle2;
        this.$bottomTitleAlpha = f11;
        this.$titleBottomPaddingPx = j0Var;
        this.$hideBottomRowSemantics = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$3$lambda$0() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$3$lambda$2$lambda$1(TopAppBarScrollBehavior topAppBarScrollBehavior) {
        TopAppBarState state;
        if (topAppBarScrollBehavior == null || (state = topAppBarScrollBehavior.getState()) == null) {
            return 0.0f;
        }
        return state.getHeightOffset();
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
            ComposerKt.traceEventStart(-1350062619, i10, -1, "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:2043)");
        }
        WindowInsets windowInsets = this.$windowInsets;
        float f = this.$collapsedHeight;
        TopAppBarColors topAppBarColors = this.$colors;
        e eVar = this.$smallTitle;
        TextStyle textStyle = this.$smallTitleTextStyle;
        float f8 = this.$topTitleAlpha;
        boolean z10 = this.$hideTopRowSemantics;
        e eVar2 = this.$navigationIcon;
        e eVar3 = this.$actionsRow;
        float f10 = this.$expandedHeight;
        TopAppBarScrollBehavior topAppBarScrollBehavior = this.$scrollBehavior;
        e eVar4 = this.$title;
        TextStyle textStyle2 = this.$titleTextStyle;
        float f11 = this.$bottomTitleAlpha;
        j0 j0Var = this.$titleBottomPaddingPx;
        boolean z11 = this.$hideBottomRowSemantics;
        Modifier.Companion companion = Modifier.Companion;
        Arrangement arrangement = Arrangement.INSTANCE;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), Alignment.Companion.getStart(), composer, 0);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
        ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
        s9.a constructor = companion2.getConstructor();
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
        e eVarV = a5.a.v(companion2, composerM3467constructorimpl, measurePolicyColumnMeasurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        AppBarKt.m1509TopAppBarLayoutkXwM9vE(SizeKt.m726heightInVpY3zN4$default(ClipKt.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(companion, windowInsets)), 0.0f, f, 1, null), new b(), topAppBarColors.m2620getNavigationIconContentColor0d7_KjU(), topAppBarColors.m2622getTitleContentColor0d7_KjU(), topAppBarColors.m2618getActionIconContentColor0d7_KjU(), eVar, textStyle, f8, arrangement.getCenter(), arrangement.getStart(), 0, z10, eVar2, eVar3, composer, 905969712, 3078);
        int i11 = 1;
        Modifier modifierM726heightInVpY3zN4$default = SizeKt.m726heightInVpY3zN4$default(ClipKt.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(companion, WindowInsetsKt.m764onlybOOhFvg(windowInsets, WindowInsetsSides.Companion.m786getHorizontalJoeWqyM()))), 0.0f, Dp.m6839constructorimpl(f10 - f), 1, null);
        boolean zChanged = composer.changed(topAppBarScrollBehavior);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new a(topAppBarScrollBehavior, i11);
            composer.updateRememberedValue(objRememberedValue);
        }
        long jM2620getNavigationIconContentColor0d7_KjU = topAppBarColors.m2620getNavigationIconContentColor0d7_KjU();
        long jM2622getTitleContentColor0d7_KjU = topAppBarColors.m2622getTitleContentColor0d7_KjU();
        long jM2618getActionIconContentColor0d7_KjU = topAppBarColors.m2618getActionIconContentColor0d7_KjU();
        Arrangement.Vertical bottom = arrangement.getBottom();
        Arrangement.Horizontal start = arrangement.getStart();
        int i12 = j0Var.f2477j;
        ComposableSingletons$AppBarKt composableSingletons$AppBarKt = ComposableSingletons$AppBarKt.INSTANCE;
        AppBarKt.m1509TopAppBarLayoutkXwM9vE(modifierM726heightInVpY3zN4$default, (ScrolledOffset) objRememberedValue, jM2620getNavigationIconContentColor0d7_KjU, jM2622getTitleContentColor0d7_KjU, jM2618getActionIconContentColor0d7_KjU, eVar4, textStyle2, f11, bottom, start, i12, z11, composableSingletons$AppBarKt.m1686getLambda17$material3_release(), composableSingletons$AppBarKt.m1687getLambda18$material3_release(), composer, 905969664, 3456);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
