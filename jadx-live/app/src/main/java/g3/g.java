package g3;

import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends h {
    @Override // b3.i
    public final void g(Canvas canvas) {
        if (this.Q.f2127s.isEmpty()) {
            super.g(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.Q.f2127s);
        } else {
            canvas.clipRect(this.Q.f2127s, Region.Op.DIFFERENCE);
        }
        super.g(canvas);
        canvas.restore();
    }
}
