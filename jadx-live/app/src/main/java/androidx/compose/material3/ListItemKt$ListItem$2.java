package androidx.compose.material3;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.media3.exoplayer.RendererCapabilities;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ListItemKt$ListItem$2 extends t implements e {
    final /* synthetic */ e $decoratedHeadlineContent;
    final /* synthetic */ e $decoratedLeadingContent;
    final /* synthetic */ e $decoratedOverlineContent;
    final /* synthetic */ e $decoratedSupportingContent;
    final /* synthetic */ e $decoratedTrailingContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemKt$ListItem$2(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        super(2);
        this.$decoratedLeadingContent = eVar;
        this.$decoratedTrailingContent = eVar2;
        this.$decoratedHeadlineContent = eVar3;
        this.$decoratedOverlineContent = eVar4;
        this.$decoratedSupportingContent = eVar5;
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
            ComposerKt.traceEventStart(1502590376, i10, -1, "androidx.compose.material3.ListItem.<anonymous> (ListItem.kt:163)");
        }
        ListItemKt.ListItemLayout(this.$decoratedLeadingContent, this.$decoratedTrailingContent, this.$decoratedHeadlineContent, this.$decoratedOverlineContent, this.$decoratedSupportingContent, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
