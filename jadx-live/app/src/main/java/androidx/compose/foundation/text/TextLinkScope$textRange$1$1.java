package androidx.compose.foundation.text;

import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLinkScope$textRange$1$1 extends t implements s9.a {
    final /* synthetic */ IntRect $bounds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLinkScope$textRange$1$1(IntRect intRect) {
        super(0);
        this.$bounds = intRect;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return IntOffset.m6958boximpl(m1124invokenOccac());
    }

    /* JADX INFO: renamed from: invoke-nOcc-ac, reason: not valid java name */
    public final long m1124invokenOccac() {
        return this.$bounds.m6996getTopLeftnOccac();
    }
}
