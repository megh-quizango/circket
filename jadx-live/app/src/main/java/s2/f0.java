package s2;

import android.content.Context;
import android.text.TextPaint;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f0 {
    public float c;
    public float d;
    public final WeakReference f;
    public x2.g g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f3214a = new TextPaint(1);
    public final j2.b b = new j2.b(this, 1);
    public boolean e = true;

    public f0(@Nullable e0 e0Var) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(e0Var);
    }

    public final void a(String str) {
        TextPaint textPaint = this.f3214a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void b(x2.g gVar, Context context) {
        if (this.g != gVar) {
            this.g = gVar;
            if (gVar != null) {
                TextPaint textPaint = this.f3214a;
                j2.b bVar = this.b;
                gVar.e(context, textPaint, bVar);
                e0 e0Var = (e0) this.f.get();
                if (e0Var != null) {
                    textPaint.drawableState = e0Var.getState();
                }
                gVar.d(context, textPaint, bVar);
                this.e = true;
            }
            e0 e0Var2 = (e0) this.f.get();
            if (e0Var2 != null) {
                e0Var2.a();
                e0Var2.onStateChange(e0Var2.getState());
            }
        }
    }
}
