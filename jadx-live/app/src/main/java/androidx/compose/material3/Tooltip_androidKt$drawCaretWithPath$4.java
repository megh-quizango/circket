package androidx.compose.material3;

import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Tooltip_androidKt$drawCaretWithPath$4 extends t implements s9.c {
    final /* synthetic */ LayoutCoordinates $anchorLayoutCoordinates;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ Path $path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip_androidKt$drawCaretWithPath$4(LayoutCoordinates layoutCoordinates, Path path, long j10) {
        super(1);
        this.$anchorLayoutCoordinates = layoutCoordinates;
        this.$path = path;
        this.$containerColor = j10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentDrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        if (this.$anchorLayoutCoordinates != null) {
            contentDrawScope.drawContent();
            DrawScope.m4690drawPathLG529CI$default(contentDrawScope, this.$path, this.$containerColor, 0.0f, null, null, 0, 60, null);
        }
    }
}
