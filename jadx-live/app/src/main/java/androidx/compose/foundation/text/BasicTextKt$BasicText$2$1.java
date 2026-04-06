package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.AnnotatedString;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextKt$BasicText$2$1 extends t implements c {
    final /* synthetic */ MutableState<AnnotatedString> $displayedText$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$2$1(MutableState<AnnotatedString> mutableState) {
        super(1);
        this.$displayedText$delegate = mutableState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TextAnnotatedStringNode.TextSubstitutionValue) obj);
        return r0.f1833a;
    }

    public final void invoke(TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue) {
        this.$displayedText$delegate.setValue(textSubstitutionValue.isShowingSubstitution() ? textSubstitutionValue.getSubstitution() : textSubstitutionValue.getOriginal());
    }
}
