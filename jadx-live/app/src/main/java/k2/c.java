package k2;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2451a;
    public final View b;
    public final Paint c;
    public g d;
    public Drawable e;

    /* JADX WARN: Multi-variable type inference failed */
    public c(b bVar) {
        this.f2451a = bVar;
        View view = (View) bVar;
        this.b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.graphics.Canvas r8) {
        /*
            r7 = this;
            k2.g r0 = r7.d
            if (r0 == 0) goto L10
            float r0 = r0.c
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            android.graphics.Paint r6 = r7.c
            k2.b r1 = r7.f2451a
            android.view.View r2 = r7.b
            if (r0 != 0) goto L39
            r1.c(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L37
            int r0 = r2.getWidth()
            float r4 = (float) r0
            int r0 = r2.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
            goto L56
        L37:
            r1 = r8
            goto L56
        L39:
            r1.c(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L37
            int r0 = r2.getWidth()
            float r4 = (float) r0
            int r0 = r2.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
        L56:
            android.graphics.drawable.Drawable r8 = r7.e
            if (r8 == 0) goto L87
            k2.g r0 = r7.d
            if (r0 == 0) goto L87
            android.graphics.Rect r8 = r8.getBounds()
            k2.g r0 = r7.d
            float r0 = r0.f2455a
            int r2 = r8.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r0 = r0 - r2
            k2.g r2 = r7.d
            float r2 = r2.b
            int r8 = r8.height()
            float r8 = (float) r8
            float r8 = r8 / r3
            float r2 = r2 - r8
            r1.translate(r0, r2)
            android.graphics.drawable.Drawable r8 = r7.e
            r8.draw(r1)
            float r8 = -r0
            float r0 = -r2
            r1.translate(r8, r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c.a(android.graphics.Canvas):void");
    }

    public final void b(g gVar) {
        View view = this.b;
        if (gVar == null) {
            this.d = null;
        } else {
            g gVar2 = this.d;
            if (gVar2 == null) {
                this.d = new g(gVar);
            } else {
                float f = gVar.f2455a;
                float f8 = gVar.b;
                float f10 = gVar.c;
                gVar2.f2455a = f;
                gVar2.b = f8;
                gVar2.c = f10;
            }
            if (gVar.c + 1.0E-4f >= pa.e.t(gVar.f2455a, gVar.b, view.getWidth(), view.getHeight())) {
                this.d.c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
