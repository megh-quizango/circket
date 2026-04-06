package androidx.compose.material3;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import d9.r0;
import ea.c0;
import i9.k;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TabRowKt$ScrollableTabRowWithSubcomposeImpl$1 extends t implements e {
    final /* synthetic */ e $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ f $indicator;
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ e $tabs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRowWithSubcomposeImpl$1(ScrollState scrollState, float f, e eVar, e eVar2, f fVar, int i10) {
        super(2);
        this.$scrollState = scrollState;
        this.$edgePadding = f;
        this.$tabs = eVar;
        this.$divider = eVar2;
        this.$indicator = fVar;
        this.$selectedTabIndex = i10;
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
            ComposerKt.traceEventStart(-1572959552, i10, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:1016)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = a5.a.e(EffectsKt.createCompositionCoroutineScope(k.f2339j, composer), composer);
        }
        c0 coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        boolean zChanged = composer.changed(this.$scrollState) | composer.changed(coroutineScope);
        ScrollState scrollState = this.$scrollState;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new ScrollableTabData(scrollState, coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        ScrollableTabData scrollableTabData = (ScrollableTabData) objRememberedValue2;
        Modifier modifierClipToBounds = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), Alignment.Companion.getCenterStart(), false, 2, null), this.$scrollState, false, null, false, 14, null)));
        boolean zChanged2 = composer.changed(this.$edgePadding) | composer.changed(this.$tabs) | composer.changed(this.$divider) | composer.changed(this.$indicator) | composer.changedInstance(scrollableTabData) | composer.changed(this.$selectedTabIndex);
        float f = this.$edgePadding;
        e eVar = this.$tabs;
        e eVar2 = this.$divider;
        int i11 = this.$selectedTabIndex;
        f fVar = this.$indicator;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue3 == companion.getEmpty()) {
            Object tabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1 = new TabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1(f, eVar, eVar2, scrollableTabData, i11, fVar);
            composer.updateRememberedValue(tabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1);
            objRememberedValue3 = tabRowKt$ScrollableTabRowWithSubcomposeImpl$1$1$1;
        }
        SubcomposeLayoutKt.SubcomposeLayout(modifierClipToBounds, (e) objRememberedValue3, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
