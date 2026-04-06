package androidx.compose.ui.text.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(23)
final class CanvasCompatM {
    public static final CanvasCompatM INSTANCE = new CanvasCompatM();

    private CanvasCompatM() {
    }

    public final void drawTextRun(Canvas canvas, char[] cArr, int i10, int i11, int i12, int i13, float f, float f8, boolean z10, Paint paint) {
        canvas.drawTextRun(cArr, i10, i11, i12, i13, f, f8, z10, paint);
    }

    public final void drawTextRun(Canvas canvas, CharSequence charSequence, int i10, int i11, int i12, int i13, float f, float f8, boolean z10, Paint paint) {
        canvas.drawTextRun(charSequence, i10, i11, i12, i13, f, f8, z10, paint);
    }
}
