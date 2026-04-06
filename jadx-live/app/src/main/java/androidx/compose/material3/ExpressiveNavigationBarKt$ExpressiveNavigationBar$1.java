package androidx.compose.material3;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.material3.NavigationBarArrangement;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExpressiveNavigationBarKt$ExpressiveNavigationBar$1 extends t implements e {
    final /* synthetic */ int $arrangement;
    final /* synthetic */ e $content;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ WindowInsets $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressiveNavigationBarKt$ExpressiveNavigationBar$1(Modifier modifier, WindowInsets windowInsets, int i10, e eVar) {
        super(2);
        this.$modifier = modifier;
        this.$windowInsets = windowInsets;
        this.$arrangement = i10;
        this.$content = eVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        MeasurePolicy centeredContentMeasurePolicy;
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1573697866, i10, -1, "androidx.compose.material3.ExpressiveNavigationBar.<anonymous> (ExpressiveNavigationBar.kt:93)");
        }
        Modifier modifierSelectableGroup = SelectableGroupKt.selectableGroup(SizeKt.m723defaultMinSizeVpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(this.$modifier, this.$windowInsets), 0.0f, ExpressiveNavigationBarKt.NavigationBarHeight, 1, null));
        int i11 = this.$arrangement;
        NavigationBarArrangement.Companion companion = NavigationBarArrangement.Companion;
        if (NavigationBarArrangement.m2007equalsimpl0(i11, companion.m2012getEqualWeightEbr7WPU())) {
            centeredContentMeasurePolicy = new EqualWeightContentMeasurePolicy();
        } else {
            if (!NavigationBarArrangement.m2007equalsimpl0(i11, companion.m2011getCenteredEbr7WPU())) {
                throw new IllegalArgumentException("Invalid ItemsArrangement value.");
            }
            centeredContentMeasurePolicy = new CenteredContentMeasurePolicy();
        }
        e eVar = this.$content;
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierSelectableGroup);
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
        e eVarV = a5.a.v(companion2, composerM3467constructorimpl, centeredContentMeasurePolicy, composerM3467constructorimpl, currentCompositionLocalMap);
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            a5.a.z(eVarV, currentCompositeKeyHash, composerM3467constructorimpl, currentCompositeKeyHash);
        }
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
        eVar.invoke(composer, 0);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
