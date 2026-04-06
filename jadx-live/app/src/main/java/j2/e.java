package j2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.DrawableCompat;
import b3.i;
import b3.n;
import b3.p;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import s2.e0;
import s2.f0;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends b3.i implements Drawable.Callback, e0 {
    public static final int[] Y0 = {R.attr.state_enabled};
    public static final ShapeDrawable Z0 = new ShapeDrawable(new OvalShape());
    public final RectF A0;
    public final PointF B0;
    public final Path C0;
    public final f0 D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public int J0;
    public boolean K0;
    public int L0;
    public int M0;
    public ColorFilter N0;
    public PorterDuffColorFilter O0;
    public ColorStateList P0;
    public ColorStateList Q;
    public PorterDuff.Mode Q0;
    public ColorStateList R;
    public int[] R0;
    public float S;
    public ColorStateList S0;
    public float T;
    public WeakReference T0;
    public ColorStateList U;
    public TextUtils.TruncateAt U0;
    public float V;
    public boolean V0;
    public ColorStateList W;
    public int W0;
    public CharSequence X;
    public boolean X0;
    public boolean Y;
    public Drawable Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f2375a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f2376b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f2377c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f2378d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Drawable f2379e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public RippleDrawable f2380f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ColorStateList f2381g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f2382h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CharSequence f2383i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f2384j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f2385k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Drawable f2386l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ColorStateList f2387m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public y1.h f2388n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public y1.h f2389o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f2390p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f2391q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f2392r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public float f2393s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f2394t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public float f2395u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f2396v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public float f2397w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final Context f2398x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final Paint f2399y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final Paint.FontMetrics f2400z0;

    public e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, Chip.C);
        this.T = -1.0f;
        this.f2399y0 = new Paint(1);
        this.f2400z0 = new Paint.FontMetrics();
        this.A0 = new RectF();
        this.B0 = new PointF();
        this.C0 = new Path();
        this.M0 = 255;
        this.Q0 = PorterDuff.Mode.SRC_IN;
        this.T0 = new WeakReference(null);
        n(context);
        this.f2398x0 = context;
        f0 f0Var = new f0(this);
        this.D0 = f0Var;
        this.X = "";
        f0Var.f3214a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = Y0;
        setState(iArr);
        a0(iArr);
        this.V0 = true;
        Z0.setTint(-1);
    }

    public static boolean H(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean I(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void j0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final void C(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        DrawableCompat.setLayoutDirection(drawable, DrawableCompat.getLayoutDirection(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f2379e0) {
            if (drawable.isStateful()) {
                drawable.setState(this.R0);
            }
            drawable.setTintList(this.f2381g0);
            return;
        }
        Drawable drawable2 = this.Z;
        if (drawable == drawable2 && this.f2377c0) {
            drawable2.setTintList(this.f2375a0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void D(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (h0() || g0()) {
            float f = this.f2390p0 + this.f2391q0;
            Drawable drawable = this.K0 ? this.f2386l0 : this.Z;
            float intrinsicWidth = this.f2376b0;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                float f8 = rect.left + f;
                rectF.left = f8;
                rectF.right = f8 + intrinsicWidth;
            } else {
                float f10 = rect.right - f;
                rectF.right = f10;
                rectF.left = f10 - intrinsicWidth;
            }
            Drawable drawable2 = this.K0 ? this.f2386l0 : this.Z;
            float fCeil = this.f2376b0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(o0.c(this.f2398x0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float E() {
        if (!h0() && !g0()) {
            return 0.0f;
        }
        float f = this.f2391q0;
        Drawable drawable = this.K0 ? this.f2386l0 : this.Z;
        float intrinsicWidth = this.f2376b0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.f2392r0;
    }

    public final float F() {
        if (i0()) {
            return this.f2395u0 + this.f2382h0 + this.f2396v0;
        }
        return 0.0f;
    }

    public final float G() {
        return this.X0 ? l() : this.T;
    }

    public final void J() {
        d dVar = (d) this.T0.get();
        if (dVar != null) {
            Chip chip = (Chip) dVar;
            chip.c(chip.f1209v);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean K(int[] r10, int[] r11) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.e.K(int[], int[]):boolean");
    }

    public final void L(boolean z10) {
        if (this.f2384j0 != z10) {
            this.f2384j0 = z10;
            float fE = E();
            if (!z10 && this.K0) {
                this.K0 = false;
            }
            float fE2 = E();
            invalidateSelf();
            if (fE != fE2) {
                J();
            }
        }
    }

    public final void M(Drawable drawable) {
        if (this.f2386l0 != drawable) {
            float fE = E();
            this.f2386l0 = drawable;
            float fE2 = E();
            j0(this.f2386l0);
            C(this.f2386l0);
            invalidateSelf();
            if (fE != fE2) {
                J();
            }
        }
    }

    public final void N(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f2387m0 != colorStateList) {
            this.f2387m0 = colorStateList;
            if (this.f2385k0 && (drawable = this.f2386l0) != null && this.f2384j0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void O(boolean z10) {
        if (this.f2385k0 != z10) {
            boolean zG0 = g0();
            this.f2385k0 = z10;
            boolean zG02 = g0();
            if (zG0 != zG02) {
                if (zG02) {
                    C(this.f2386l0);
                } else {
                    j0(this.f2386l0);
                }
                invalidateSelf();
                J();
            }
        }
    }

    public final void P(float f) {
        if (this.T != f) {
            this.T = f;
            setShapeAppearanceModel(this.k.f861a.h(f));
        }
    }

    public final void Q(Drawable drawable) {
        Drawable drawable2 = this.Z;
        Drawable drawableUnwrap = drawable2 != null ? DrawableCompat.unwrap(drawable2) : null;
        if (drawableUnwrap != drawable) {
            float fE = E();
            this.Z = drawable != null ? DrawableCompat.wrap(drawable).mutate() : null;
            float fE2 = E();
            j0(drawableUnwrap);
            if (h0()) {
                C(this.Z);
            }
            invalidateSelf();
            if (fE != fE2) {
                J();
            }
        }
    }

    public final void R(float f) {
        if (this.f2376b0 != f) {
            float fE = E();
            this.f2376b0 = f;
            float fE2 = E();
            invalidateSelf();
            if (fE != fE2) {
                J();
            }
        }
    }

    public final void S(ColorStateList colorStateList) {
        this.f2377c0 = true;
        if (this.f2375a0 != colorStateList) {
            this.f2375a0 = colorStateList;
            if (h0()) {
                this.Z.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void T(boolean z10) {
        if (this.Y != z10) {
            boolean zH0 = h0();
            this.Y = z10;
            boolean zH02 = h0();
            if (zH0 != zH02) {
                if (zH02) {
                    C(this.Z);
                } else {
                    j0(this.Z);
                }
                invalidateSelf();
                J();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (this.X0) {
                x(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void V(float f) {
        if (this.V != f) {
            this.V = f;
            this.f2399y0.setStrokeWidth(f);
            if (this.X0) {
                this.k.k = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void W(Drawable drawable) {
        Drawable drawable2 = this.f2379e0;
        Drawable drawableUnwrap = drawable2 != null ? DrawableCompat.unwrap(drawable2) : null;
        if (drawableUnwrap != drawable) {
            float F = F();
            this.f2379e0 = drawable != null ? DrawableCompat.wrap(drawable).mutate() : null;
            this.f2380f0 = new RippleDrawable(y2.a.c(this.W), this.f2379e0, Z0);
            float F2 = F();
            j0(drawableUnwrap);
            if (i0()) {
                C(this.f2379e0);
            }
            invalidateSelf();
            if (F != F2) {
                J();
            }
        }
    }

    public final void X(float f) {
        if (this.f2396v0 != f) {
            this.f2396v0 = f;
            invalidateSelf();
            if (i0()) {
                J();
            }
        }
    }

    public final void Y(float f) {
        if (this.f2382h0 != f) {
            this.f2382h0 = f;
            invalidateSelf();
            if (i0()) {
                J();
            }
        }
    }

    public final void Z(float f) {
        if (this.f2395u0 != f) {
            this.f2395u0 = f;
            invalidateSelf();
            if (i0()) {
                J();
            }
        }
    }

    @Override // s2.e0
    public final void a() {
        J();
        invalidateSelf();
    }

    public final boolean a0(int[] iArr) {
        if (Arrays.equals(this.R0, iArr)) {
            return false;
        }
        this.R0 = iArr;
        if (i0()) {
            return K(getState(), iArr);
        }
        return false;
    }

    public final void b0(ColorStateList colorStateList) {
        if (this.f2381g0 != colorStateList) {
            this.f2381g0 = colorStateList;
            if (i0()) {
                this.f2379e0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void c0(boolean z10) {
        if (this.f2378d0 != z10) {
            boolean zI0 = i0();
            this.f2378d0 = z10;
            boolean zI02 = i0();
            if (zI0 != zI02) {
                if (zI02) {
                    C(this.f2379e0);
                } else {
                    j0(this.f2379e0);
                }
                invalidateSelf();
                J();
            }
        }
    }

    public final void d0(float f) {
        if (this.f2392r0 != f) {
            float fE = E();
            this.f2392r0 = f;
            float fE2 = E();
            invalidateSelf();
            if (fE != fE2) {
                J();
            }
        }
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i10;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f;
        float f8;
        int i11;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i10 = this.M0) == 0) {
            return;
        }
        if (i10 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z10 = this.X0;
        Paint paint = this.f2399y0;
        RectF rectF = this.A0;
        if (!z10) {
            paint.setColor(this.E0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, G(), G(), paint);
        }
        if (!this.X0) {
            paint.setColor(this.F0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.N0;
            if (colorFilter == null) {
                colorFilter = this.O0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, G(), G(), paint);
        }
        if (this.X0) {
            super.draw(canvas);
        }
        if (this.V > 0.0f && !this.X0) {
            paint.setColor(this.H0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.X0) {
                ColorFilter colorFilter2 = this.N0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.O0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f10 = bounds.left;
            float f11 = this.V / 2.0f;
            rectF.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
            float f12 = this.T - (this.V / 2.0f);
            canvas2.drawRoundRect(rectF, f12, f12, paint);
        }
        paint.setColor(this.I0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.X0) {
            RectF rectF2 = new RectF(bounds);
            i.a aVar = this.k;
            n nVar = aVar.f861a;
            float[] fArr = this.L;
            float f13 = aVar.f863j;
            b3.h hVar = this.A;
            p pVar = this.B;
            f = 2.0f;
            Path path = this.C0;
            pVar.a(nVar, fArr, f13, rectF2, hVar, path);
            f(canvas2, paint, path, this.k.f861a, this.L, h());
        } else {
            canvas2.drawRoundRect(rectF, G(), G(), paint);
            f = 2.0f;
        }
        if (h0()) {
            D(bounds, rectF);
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.Z.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.Z.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (g0()) {
            D(bounds, rectF);
            float f16 = rectF.left;
            float f17 = rectF.top;
            canvas2.translate(f16, f17);
            this.f2386l0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f2386l0.draw(canvas2);
            canvas2.translate(-f16, -f17);
        }
        if (this.V0 && this.X != null) {
            PointF pointF = this.B0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.X;
            f0 f0Var = this.D0;
            if (charSequence != null) {
                float fE = E() + this.f2390p0 + this.f2393s0;
                if (DrawableCompat.getLayoutDirection(this) == 0) {
                    pointF.x = bounds.left + fE;
                } else {
                    pointF.x = bounds.right - fE;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = f0Var.f3214a;
                Paint.FontMetrics fontMetrics = this.f2400z0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / f);
            }
            rectF.setEmpty();
            if (this.X != null) {
                float fE2 = E() + this.f2390p0 + this.f2393s0;
                float F = F() + this.f2397w0 + this.f2394t0;
                if (DrawableCompat.getLayoutDirection(this) == 0) {
                    rectF.left = bounds.left + fE2;
                    rectF.right = bounds.right - F;
                } else {
                    rectF.left = bounds.left + F;
                    rectF.right = bounds.right - fE2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            x2.g gVar = f0Var.g;
            TextPaint textPaint2 = f0Var.f3214a;
            if (gVar != null) {
                textPaint2.drawableState = getState();
                f0Var.g.d(this.f2398x0, textPaint2, f0Var.b);
            }
            textPaint2.setTextAlign(align);
            String string = this.X.toString();
            if (f0Var.e) {
                f0Var.a(string);
                f8 = f0Var.c;
            } else {
                f8 = f0Var.c;
            }
            boolean z11 = Math.round(f8) > Math.round(rectF.width());
            if (z11) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i11 = iSave;
            } else {
                i11 = 0;
            }
            CharSequence charSequenceEllipsize = this.X;
            if (z11 && this.U0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.U0);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z11) {
                canvas2.restoreToCount(i11);
            }
        }
        if (i0()) {
            rectF.setEmpty();
            if (i0()) {
                float f18 = this.f2397w0 + this.f2396v0;
                if (DrawableCompat.getLayoutDirection(this) == 0) {
                    float f19 = bounds.right - f18;
                    rectF.right = f19;
                    rectF.left = f19 - this.f2382h0;
                } else {
                    float f20 = bounds.left + f18;
                    rectF.left = f20;
                    rectF.right = f20 + this.f2382h0;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f21 = this.f2382h0;
                float f22 = fExactCenterY - (f21 / f);
                rectF.top = f22;
                rectF.bottom = f22 + f21;
            }
            float f23 = rectF.left;
            float f24 = rectF.top;
            canvas2.translate(f23, f24);
            this.f2379e0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f2380f0.setBounds(this.f2379e0.getBounds());
            this.f2380f0.jumpToCurrentState();
            this.f2380f0.draw(canvas2);
            canvas2.translate(-f23, -f24);
        }
        if (this.M0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    public final void e0(float f) {
        if (this.f2391q0 != f) {
            float fE = E();
            this.f2391q0 = f;
            float fE2 = E();
            invalidateSelf();
            if (fE != fE2) {
                J();
            }
        }
    }

    public final void f0(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            this.S0 = null;
            onStateChange(getState());
        }
    }

    public final boolean g0() {
        return this.f2385k0 && this.f2386l0 != null && this.K0;
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.M0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.N0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.S;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f;
        float fE = E() + this.f2390p0 + this.f2393s0;
        String string = this.X.toString();
        f0 f0Var = this.D0;
        if (f0Var.e) {
            f0Var.a(string);
            f = f0Var.c;
        } else {
            f = f0Var.c;
        }
        return Math.min(Math.round(F() + f + fE + this.f2394t0 + this.f2397w0), this.W0);
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.X0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.S, this.T);
        } else {
            outline.setRoundRect(bounds, this.T);
            outline2 = outline;
        }
        outline2.setAlpha(this.M0 / 255.0f);
    }

    public final boolean h0() {
        return this.Y && this.Z != null;
    }

    public final boolean i0() {
        return this.f2378d0 && this.f2379e0 != null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (H(this.Q) || H(this.R) || H(this.U)) {
            return true;
        }
        x2.g gVar = this.D0.g;
        if (gVar == null || (colorStateList = gVar.k) == null || !colorStateList.isStateful()) {
            return (this.f2385k0 && this.f2386l0 != null && this.f2384j0) || I(this.Z) || I(this.f2386l0) || H(this.P0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (h0()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.Z, i10);
        }
        if (g0()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.f2386l0, i10);
        }
        if (i0()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.f2379e0, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (h0()) {
            zOnLevelChange |= this.Z.setLevel(i10);
        }
        if (g0()) {
            zOnLevelChange |= this.f2386l0.setLevel(i10);
        }
        if (i0()) {
            zOnLevelChange |= this.f2379e0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.X0) {
            super.onStateChange(iArr);
        }
        return K(iArr, this.R0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.M0 != i10) {
            this.M0 = i10;
            invalidateSelf();
        }
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.N0 != colorFilter) {
            this.N0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // b3.i, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.P0 != colorStateList) {
            this.P0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // b3.i, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.Q0 != mode) {
            this.Q0 = mode;
            ColorStateList colorStateList = this.P0;
            this.O0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (h0()) {
            visible |= this.Z.setVisible(z10, z11);
        }
        if (g0()) {
            visible |= this.f2386l0.setVisible(z10, z11);
        }
        if (i0()) {
            visible |= this.f2379e0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
