package androidx.compose.ui.layout;

import a5.a;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutKt$materializerOfWithCompositionLocalInjection$1 extends t implements f {
    final /* synthetic */ Modifier $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$materializerOfWithCompositionLocalInjection$1(Modifier modifier) {
        super(3);
        this.$modifier = modifier;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m5568invokeDeg8D_g(((SkippableUpdater) obj).m3447unboximpl(), (Composer) obj2, ((Number) obj3).intValue());
        return r0.f1833a;
    }

    @Composable
    /* JADX INFO: renamed from: invoke-Deg8D_g, reason: not valid java name */
    public final void m5568invokeDeg8D_g(Composer composer, Composer composer2, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2123382363, i10, -1, "androidx.compose.ui.layout.materializerOfWithCompositionLocalInjection.<anonymous> (Layout.kt:219)");
        }
        int iHashCode = Integer.hashCode(ComposablesKt.getCurrentCompositeKeyHash(composer2, 0));
        Modifier modifierMaterializeWithCompositionLocalInjectionInternal = ComposedModifierKt.materializeWithCompositionLocalInjectionInternal(composer2, this.$modifier);
        composer.startReplaceableGroup(509942095);
        Composer composerM3467constructorimpl = Updater.m3467constructorimpl(composer);
        ComposeUiNode.Companion companion = ComposeUiNode.Companion;
        Updater.m3474setimpl(composerM3467constructorimpl, modifierMaterializeWithCompositionLocalInjectionInternal, companion.getSetModifier());
        e setCompositeKeyHash = companion.getSetCompositeKeyHash();
        if (composerM3467constructorimpl.getInserting() || !s.b(composerM3467constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
            a.z(setCompositeKeyHash, iHashCode, composerM3467constructorimpl, iHashCode);
        }
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
