package a2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import b3.i;
import b3.n;
import com.google.android.material.R$attr;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import s2.e0;
import s2.f0;
import s2.i0;
import x2.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Drawable implements e0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f105w = R$style.Widget_MaterialComponents_Badge;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f106x = R$attr.badgeStyle;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f107j;
    public final i k;
    public final f0 l;
    public final Rect m;
    public final d n;
    public float o;
    public float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public WeakReference f112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public WeakReference f113v;

    public a(Context context, c cVar) {
        g gVar;
        WeakReference weakReference = new WeakReference(context);
        this.f107j = weakReference;
        i0.c(context, i0.b, "Theme.MaterialComponents");
        this.m = new Rect();
        f0 f0Var = new f0(this);
        this.l = f0Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = f0Var.f3214a;
        textPaint.setTextAlign(align);
        d dVar = new d(context, cVar);
        this.n = dVar;
        boolean zG = g();
        c cVar2 = dVar.b;
        i iVar = new i(n.a(context, zG ? cVar2.p.intValue() : cVar2.n.intValue(), g() ? cVar2.f116q.intValue() : cVar2.o.intValue()).a());
        this.k = iVar;
        i();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && f0Var.g != (gVar = new g(context2, cVar2.m.intValue()))) {
            f0Var.b(gVar, context2);
            textPaint.setColor(cVar2.l.intValue());
            invalidateSelf();
            k();
            invalidateSelf();
        }
        int i10 = cVar2.f120u;
        if (i10 != -2) {
            this.f108q = ((int) Math.pow(10.0d, ((double) i10) - 1.0d)) - 1;
        } else {
            this.f108q = cVar2.f121v;
        }
        f0Var.e = true;
        k();
        invalidateSelf();
        f0Var.e = true;
        i();
        k();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(cVar2.k.intValue());
        if (iVar.k.d != colorStateListValueOf) {
            iVar.r(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(cVar2.l.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f112u;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f112u.get();
            WeakReference weakReference3 = this.f113v;
            j(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        k();
        setVisible(cVar2.C.booleanValue(), false);
    }

    @Override // s2.e0
    public final void a() {
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view, View view2) {
        float y3;
        float x3;
        ViewParent parent;
        boolean z10;
        FrameLayout frameLayoutE = e();
        if (frameLayoutE == null) {
            float y10 = view.getY();
            x3 = view.getX();
            parent = view.getParent();
            y3 = y10;
        } else {
            y3 = 0.0f;
            x3 = 0.0f;
            parent = frameLayoutE;
        }
        while (true) {
            z10 = parent instanceof View;
            if (!z10 || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y3 += view3.getY();
            x3 += view3.getX();
            parent = parent.getParent();
        }
        if (z10) {
            float f = (this.p - this.f111t) + y3;
            float f8 = (this.o - this.f110s) + x3;
            View view4 = (View) parent;
            float height = ((this.p + this.f111t) - view4.getHeight()) + y3;
            float width = ((this.o + this.f110s) - view4.getWidth()) + x3;
            if (f < 0.0f) {
                this.p = Math.abs(f) + this.p;
            }
            if (f8 < 0.0f) {
                this.o = Math.abs(f8) + this.o;
            }
            if (height > 0.0f) {
                this.p -= Math.abs(height);
            }
            if (width > 0.0f) {
                this.o -= Math.abs(width);
            }
        }
    }

    public final String c() {
        d dVar = this.n;
        c cVar = dVar.b;
        c cVar2 = dVar.b;
        String str = cVar.f118s;
        WeakReference weakReference = this.f107j;
        if (str == null) {
            if (!h()) {
                return null;
            }
            if (this.f108q == -2 || f() <= this.f108q) {
                return NumberFormat.getInstance(cVar2.f122w).format(f());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(cVar2.f122w, context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f108q), "+");
        }
        int i10 = cVar.f120u;
        if (i10 == -2 || str == null || str.length() <= i10) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R$string.m3_exceed_max_badge_text_suffix), str.substring(0, i10 - 1), "…");
    }

    public final CharSequence d() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        d dVar = this.n;
        c cVar = dVar.b;
        c cVar2 = dVar.b;
        if (cVar.f118s != null) {
            CharSequence charSequence = cVar.f123x;
            return charSequence != null ? charSequence : dVar.b.f118s;
        }
        if (!h()) {
            return cVar2.f124y;
        }
        if (cVar2.f125z == 0 || (context = (Context) this.f107j.get()) == null) {
            return null;
        }
        if (this.f108q != -2) {
            int iF = f();
            int i10 = this.f108q;
            if (iF > i10) {
                return context.getString(cVar2.A, Integer.valueOf(i10));
            }
        }
        return context.getResources().getQuantityString(cVar2.f125z, f(), Integer.valueOf(f()));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strC;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.k.draw(canvas);
        if (!g() || (strC = c()) == null) {
            return;
        }
        Rect rect = new Rect();
        f0 f0Var = this.l;
        f0Var.f3214a.getTextBounds(strC, 0, strC.length(), rect);
        float fExactCenterY = this.p - rect.exactCenterY();
        canvas.drawText(strC, this.o, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), f0Var.f3214a);
    }

    public final FrameLayout e() {
        WeakReference weakReference = this.f113v;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final int f() {
        int i10 = this.n.b.f119t;
        if (i10 != -1) {
            return i10;
        }
        return 0;
    }

    public final boolean g() {
        return this.n.b.f118s != null || h();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.n.b.f117r;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.m.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.m.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final boolean h() {
        c cVar = this.n.b;
        return cVar.f118s == null && cVar.f119t != -1;
    }

    public final void i() {
        Context context = (Context) this.f107j.get();
        if (context == null) {
            return;
        }
        boolean zG = g();
        d dVar = this.n;
        this.k.setShapeAppearanceModel(n.a(context, zG ? dVar.b.p.intValue() : dVar.b.n.intValue(), g() ? dVar.b.f116q.intValue() : dVar.b.o.intValue()).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    public final void j(View view, FrameLayout frameLayout) {
        this.f112u = new WeakReference(view);
        this.f113v = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        k();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x011a A[PHI: r13
  0x011a: PHI (r13v2 int) = (r13v1 int), (r13v8 int) binds: [B:45:0x00e6, B:47:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            Method dump skipped, instruction units count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.a.k():void");
    }

    @Override // android.graphics.drawable.Drawable, s2.e0
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        d dVar = this.n;
        dVar.f126a.f117r = i10;
        dVar.b.f117r = i10;
        this.l.f3214a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
