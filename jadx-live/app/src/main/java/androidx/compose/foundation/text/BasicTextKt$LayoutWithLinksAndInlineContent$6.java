package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import d9.r0;
import java.util.Map;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextKt$LayoutWithLinksAndInlineContent$6 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ ColorProducer $color;
    final /* synthetic */ FontFamily.Resolver $fontFamilyResolver;
    final /* synthetic */ boolean $hasInlineContent;
    final /* synthetic */ Map<String, InlineTextContent> $inlineContent;
    final /* synthetic */ int $maxLines;
    final /* synthetic */ int $minLines;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ c $onShowTranslation;
    final /* synthetic */ c $onTextLayout;
    final /* synthetic */ int $overflow;
    final /* synthetic */ SelectionController $selectionController;
    final /* synthetic */ boolean $softWrap;
    final /* synthetic */ TextStyle $style;
    final /* synthetic */ AnnotatedString $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$LayoutWithLinksAndInlineContent$6(Modifier modifier, AnnotatedString annotatedString, c cVar, boolean z10, Map<String, InlineTextContent> map, TextStyle textStyle, int i10, boolean z11, int i11, int i12, FontFamily.Resolver resolver, SelectionController selectionController, ColorProducer colorProducer, c cVar2, int i13, int i14, int i15) {
        super(2);
        this.$modifier = modifier;
        this.$text = annotatedString;
        this.$onTextLayout = cVar;
        this.$hasInlineContent = z10;
        this.$inlineContent = map;
        this.$style = textStyle;
        this.$overflow = i10;
        this.$softWrap = z11;
        this.$maxLines = i11;
        this.$minLines = i12;
        this.$fontFamilyResolver = resolver;
        this.$selectionController = selectionController;
        this.$color = colorProducer;
        this.$onShowTranslation = cVar2;
        this.$$changed = i13;
        this.$$changed1 = i14;
        this.$$default = i15;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        BasicTextKt.m995LayoutWithLinksAndInlineContentvOo2fZY(this.$modifier, this.$text, this.$onTextLayout, this.$hasInlineContent, this.$inlineContent, this.$style, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$fontFamilyResolver, this.$selectionController, this.$color, this.$onShowTranslation, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), RecomposeScopeImplKt.updateChangedFlags(this.$$changed1), this.$$default);
    }
}
