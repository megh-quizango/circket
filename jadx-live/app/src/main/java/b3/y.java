package b3;

import android.view.View;
import androidx.annotation.DoNotInline;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends v {
    public y(v2.y yVar) {
        d(yVar);
    }

    @DoNotInline
    private void d(View view) {
        view.setOutlineProvider(new w(this, 1));
    }

    @Override // b3.v
    public final void a(v2.y yVar) {
        yVar.setClipToOutline(!this.f882a);
        if (this.f882a) {
            yVar.invalidate();
        } else {
            yVar.invalidateOutline();
        }
    }

    @Override // b3.v
    public final boolean b() {
        return this.f882a;
    }
}
