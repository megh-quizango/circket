package s2;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public Typeface A;
    public Typeface B;
    public Typeface C;
    public Typeface D;
    public x2.b E;
    public x2.b F;
    public CharSequence H;
    public CharSequence I;
    public boolean J;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public int Q;
    public int R;
    public int[] S;
    public boolean T;
    public final TextPaint U;
    public final TextPaint V;
    public TimeInterpolator W;
    public TimeInterpolator X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3174a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f3175a0;
    public float b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorStateList f3176b0;
    public boolean c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f3177c0;
    public float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f3178d0;
    public float e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f3179e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorStateList f3180f0;
    public final Rect g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f3181g0;
    public final Rect h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f3182h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f3183i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f3184i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f3185j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public StaticLayout f3186j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f3187k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f3188l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f3189m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public CharSequence f3190n0;
    public ColorStateList o;
    public ColorStateList p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3197s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3201u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3203v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f3204v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3205w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f3206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Typeface f3207y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Typeface f3208z;
    public int k = 16;
    public int l = 16;
    public float m = 15.0f;
    public float n = 15.0f;
    public TextUtils.TruncateAt G = TextUtils.TruncateAt.END;
    public boolean K = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f3191o0 = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f3192p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f3194q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f3196r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f3198s0 = 1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f3200t0 = -1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f3202u0 = -1;

    public c(View view) {
        this.f3174a = view;
        TextPaint textPaint = new TextPaint(TsExtractor.TS_STREAM_TYPE_AC3);
        this.U = textPaint;
        this.V = new TextPaint(textPaint);
        this.h = new Rect();
        this.g = new Rect();
        this.f3185j = new RectF();
        float f = this.d;
        this.e = a5.a.a(1.0f, f, 0.5f, f);
        k(view.getContext().getResources().getConfiguration());
    }

    public static int a(int i10, int i11, float f) {
        float f8 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i11) * f) + (Color.alpha(i10) * f8)), Math.round((Color.red(i11) * f) + (Color.red(i10) * f8)), Math.round((Color.green(i11) * f) + (Color.green(i10) * f8)), Math.round((Color.blue(i11) * f) + (Color.blue(i10) * f8)));
    }

    public static float j(float f, float f8, float f10, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f10 = timeInterpolator.getInterpolation(f10);
        }
        return y1.a.a(f, f8, f10);
    }

    public static boolean m(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    public final void A(float f) {
        float fClamp = MathUtils.clamp(f, 0.0f, 1.0f);
        if (fClamp != this.b) {
            this.b = fClamp;
            b();
        }
    }

    public final void B(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.H, charSequence)) {
            this.H = charSequence;
            this.I = null;
            l(false);
        }
    }

    public final boolean C() {
        return this.f3192p0 == 1;
    }

    public final void b() {
        float f;
        float f8 = this.b;
        boolean z10 = this.c;
        Rect rect = this.h;
        Rect rect2 = this.g;
        RectF rectF = this.f3185j;
        if (z10) {
            if (f8 < this.e) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = j(rect2.left, rect.left, f8, this.W);
            rectF.top = j(this.f3195r, this.f3197s, f8, this.W);
            rectF.right = j(rect2.right, rect.right, f8, this.W);
            rectF.bottom = j(rect2.bottom, rect.bottom, f8, this.W);
        }
        boolean z11 = this.c;
        View view = this.f3174a;
        if (!z11) {
            this.f3203v = j(this.f3199t, this.f3201u, f8, this.W);
            this.f3205w = j(this.f3195r, this.f3197s, f8, this.W);
            d(f8, false);
            view.postInvalidateOnAnimation();
            f = f8;
        } else if (f8 < this.e) {
            this.f3203v = this.f3199t;
            this.f3205w = this.f3195r;
            d(0.0f, false);
            view.postInvalidateOnAnimation();
            f = 0.0f;
        } else {
            this.f3203v = this.f3201u;
            this.f3205w = this.f3197s - Math.max(0, this.f);
            d(1.0f, false);
            view.postInvalidateOnAnimation();
            f = 1.0f;
        }
        FastOutSlowInInterpolator fastOutSlowInInterpolator = y1.a.b;
        this.f3188l0 = 1.0f - j(0.0f, 1.0f, 1.0f - f8, fastOutSlowInInterpolator);
        view.postInvalidateOnAnimation();
        this.f3189m0 = j(1.0f, 0.0f, f8, fastOutSlowInInterpolator);
        view.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.p;
        ColorStateList colorStateList2 = this.o;
        TextPaint textPaint = this.U;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(h(colorStateList2), h(this.p), f));
        } else {
            textPaint.setColor(h(colorStateList));
        }
        float f10 = this.f3181g0;
        float f11 = this.f3182h0;
        if (f10 != f11) {
            textPaint.setLetterSpacing(j(f11, f10, f8, fastOutSlowInInterpolator));
        } else {
            textPaint.setLetterSpacing(f10);
        }
        this.N = y1.a.a(this.f3177c0, this.Y, f8);
        this.O = y1.a.a(this.f3178d0, this.Z, f8);
        this.P = y1.a.a(this.f3179e0, this.f3175a0, f8);
        int iA = a(h(this.f3180f0), h(this.f3176b0), f8);
        this.Q = iA;
        textPaint.setShadowLayer(this.N, this.O, this.P, iA);
        if (this.c) {
            int alpha = textPaint.getAlpha();
            float f12 = this.e;
            textPaint.setAlpha((int) ((f8 <= f12 ? y1.a.b(1.0f, 0.0f, this.d, f12, f8) : y1.a.b(0.0f, 1.0f, f12, 1.0f, f8)) * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                float f13 = this.N;
                float f14 = this.O;
                float f15 = this.P;
                int i10 = this.Q;
                textPaint.setShadowLayer(f13, f14, f15, ColorUtils.setAlphaComponent(i10, (Color.alpha(i10) * textPaint.getAlpha()) / 255));
            }
        }
        view.postInvalidateOnAnimation();
    }

    public final boolean c(CharSequence charSequence) {
        boolean z10 = this.f3174a.getLayoutDirection() == 1;
        if (this.K) {
            return (z10 ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence, 0, charSequence.length());
        }
        return z10;
    }

    public final void d(float f, boolean z10) {
        float f8;
        Typeface typeface;
        float f10;
        if (this.H == null) {
            return;
        }
        float fWidth = this.h.width();
        float fWidth2 = this.g.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f8 = C() ? this.n : this.m;
            f10 = C() ? this.f3181g0 : this.f3182h0;
            this.L = C() ? 1.0f : j(this.m, this.n, f, this.X) / this.m;
            if (!C()) {
                fWidth = fWidth2;
            }
            typeface = this.f3206x;
            fWidth2 = fWidth;
        } else {
            f8 = this.m;
            float f11 = this.f3182h0;
            typeface = this.A;
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.L = 1.0f;
            } else {
                this.L = j(this.m, this.n, f, this.X) / this.m;
            }
            float f12 = this.n / this.m;
            float f13 = fWidth2 * f12;
            if (!z10 && !this.c && f13 > fWidth && C()) {
                fWidth2 = Math.min(fWidth / f12, fWidth2);
            }
            f10 = f11;
        }
        int i10 = f < 0.5f ? this.f3191o0 : this.f3192p0;
        TextPaint textPaint = this.U;
        if (fWidth2 > 0.0f) {
            boolean z11 = this.M != f8;
            boolean z12 = this.f3184i0 != f10;
            boolean z13 = this.D != typeface;
            StaticLayout staticLayout = this.f3186j0;
            boolean z14 = z11 || z12 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z13 || (this.R != i10) || this.T;
            this.M = f8;
            this.f3184i0 = f10;
            this.D = typeface;
            this.T = false;
            this.R = i10;
            textPaint.setLinearText(this.L != 1.0f);
            z = z14;
        }
        if (this.I == null || z) {
            textPaint.setTextSize(this.M);
            textPaint.setTypeface(this.D);
            textPaint.setLetterSpacing(this.f3184i0);
            boolean zC = c(this.H);
            this.J = zC;
            StaticLayout staticLayoutE = e(((this.f3191o0 > 1 || this.f3192p0 > 1) && (!zC || this.c)) ? i10 : 1, textPaint, this.H, fWidth2 * (C() ? 1.0f : this.L), this.J);
            this.f3186j0 = staticLayoutE;
            this.I = staticLayoutE.getText();
        }
    }

    public final StaticLayout e(int i10, TextPaint textPaint, CharSequence charSequence, float f, boolean z10) {
        Layout.Alignment alignment;
        if (i10 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(this.k, this.J ? 1 : 0) & 7;
            alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.J ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.J ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
        }
        c0 c0Var = new c0(charSequence, textPaint, (int) f);
        c0Var.l = this.G;
        c0Var.k = z10;
        c0Var.e = alignment;
        c0Var.f3211j = false;
        c0Var.f = i10;
        float f8 = this.f3194q0;
        float f10 = this.f3196r0;
        c0Var.g = f8;
        c0Var.h = f10;
        c0Var.f3210i = this.f3198s0;
        c0Var.m = null;
        return (StaticLayout) Preconditions.checkNotNull(c0Var.a());
    }

    public final void f(Canvas canvas) {
        int iSave = canvas.save();
        if (this.I != null) {
            RectF rectF = this.f3185j;
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            float f = this.M;
            TextPaint textPaint = this.U;
            textPaint.setTextSize(f);
            float f8 = this.f3203v;
            float f10 = this.f3205w;
            float f11 = this.L;
            if (f11 != 1.0f && !this.c) {
                canvas.scale(f11, f11, f8, f10);
            }
            if ((this.f3191o0 > 1 || this.f3192p0 > 1) && ((!this.J || this.c) && C() && (!this.c || this.b > this.e))) {
                float lineStart = this.f3203v - this.f3186j0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f10);
                if (!this.c) {
                    textPaint.setAlpha((int) (this.f3189m0 * alpha));
                    if (Build.VERSION.SDK_INT >= 31) {
                        float f12 = this.N;
                        float f13 = this.O;
                        float f14 = this.P;
                        int i10 = this.Q;
                        textPaint.setShadowLayer(f12, f13, f14, ColorUtils.setAlphaComponent(i10, (Color.alpha(i10) * textPaint.getAlpha()) / 255));
                    }
                    this.f3186j0.draw(canvas);
                }
                if (!this.c) {
                    textPaint.setAlpha((int) (this.f3188l0 * alpha));
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 31) {
                    float f15 = this.N;
                    float f16 = this.O;
                    float f17 = this.P;
                    int i12 = this.Q;
                    textPaint.setShadowLayer(f15, f16, f17, ColorUtils.setAlphaComponent(i12, (Color.alpha(i12) * textPaint.getAlpha()) / 255));
                }
                int lineBaseline = this.f3186j0.getLineBaseline(0);
                CharSequence charSequence = this.f3190n0;
                float f18 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f18, textPaint);
                if (i11 >= 31) {
                    textPaint.setShadowLayer(this.N, this.O, this.P, this.Q);
                }
                if (!this.c) {
                    String strTrim = this.f3190n0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f3186j0.getLineEnd(0), str.length()), 0.0f, f18, (Paint) textPaint);
                }
                canvas = canvas;
            } else {
                canvas.translate(f8, f10);
                this.f3186j0.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }
    }

    public final float g() {
        int i10 = this.f3200t0;
        if (i10 != -1) {
            return i10;
        }
        float f = this.n;
        TextPaint textPaint = this.V;
        textPaint.setTextSize(f);
        textPaint.setTypeface(this.f3206x);
        textPaint.setLetterSpacing(this.f3181g0);
        return -textPaint.ascent();
    }

    public final int h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.S;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final float i() {
        float f = this.m;
        TextPaint textPaint = this.V;
        textPaint.setTextSize(f);
        textPaint.setTypeface(this.A);
        textPaint.setLetterSpacing(this.f3182h0);
        return textPaint.descent() + (-textPaint.ascent());
    }

    public final void k(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f3208z;
            if (typeface != null) {
                this.f3207y = x2.i.a(configuration, typeface);
            }
            Typeface typeface2 = this.C;
            if (typeface2 != null) {
                this.B = x2.i.a(configuration, typeface2);
            }
            Typeface typeface3 = this.f3207y;
            if (typeface3 == null) {
                typeface3 = this.f3208z;
            }
            this.f3206x = typeface3;
            Typeface typeface4 = this.B;
            if (typeface4 == null) {
                typeface4 = this.C;
            }
            this.A = typeface4;
            l(true);
        }
    }

    public final void l(boolean z10) {
        float fMeasureText;
        View view = this.f3174a;
        if ((view.getHeight() <= 0 || view.getWidth() <= 0) && !z10) {
            return;
        }
        d(1.0f, z10);
        CharSequence charSequence = this.I;
        TextPaint textPaint = this.U;
        if (charSequence != null && this.f3186j0 != null) {
            this.f3190n0 = C() ? TextUtils.ellipsize(this.I, textPaint, this.f3186j0.getWidth(), this.G) : this.I;
        }
        CharSequence charSequence2 = this.f3190n0;
        if (charSequence2 != null) {
            this.f3187k0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f3187k0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.l, this.J ? 1 : 0);
        Rect rect = this.f3183i;
        Rect rect2 = this.h;
        if (rect == null) {
            rect = rect2;
        }
        int i10 = absoluteGravity & 112;
        if (i10 == 48) {
            this.f3197s = rect.top;
        } else if (i10 != 80) {
            this.f3197s = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f3197s = textPaint.ascent() + rect.bottom;
        }
        int i11 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i11 == 1) {
            this.f3201u = rect.centerX() - (this.f3187k0 / 2.0f);
        } else if (i11 != 5) {
            this.f3201u = rect.left;
        } else {
            this.f3201u = rect.right - this.f3187k0;
        }
        if (this.f3187k0 <= rect2.width()) {
            float f = this.f3201u;
            float fMax = Math.max(0.0f, rect2.left - f) + f;
            this.f3201u = fMax;
            this.f3201u = Math.min(0.0f, rect2.right - (this.f3187k0 + fMax)) + fMax;
        }
        float f8 = this.n;
        TextPaint textPaint2 = this.V;
        textPaint2.setTextSize(f8);
        textPaint2.setTypeface(this.f3206x);
        textPaint2.setLetterSpacing(this.f3181g0);
        if (textPaint2.descent() + (-textPaint2.ascent()) <= rect2.height()) {
            float f10 = this.f3197s;
            float fMax2 = Math.max(0.0f, rect2.top - f10) + f10;
            this.f3197s = fMax2;
            this.f3197s = Math.min(0.0f, rect2.bottom - (g() + fMax2)) + fMax2;
        }
        d(0.0f, z10);
        float height = this.f3186j0 != null ? r15.getHeight() : 0.0f;
        StaticLayout staticLayout = this.f3186j0;
        if (staticLayout == null || this.f3191o0 <= 1) {
            CharSequence charSequence3 = this.I;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout.getWidth();
        }
        StaticLayout staticLayout2 = this.f3186j0;
        this.f3193q = staticLayout2 != null ? staticLayout2.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.k, this.J ? 1 : 0);
        int i12 = absoluteGravity2 & 112;
        Rect rect3 = this.g;
        if (i12 == 48) {
            this.f3195r = rect3.top;
        } else if (i12 != 80) {
            this.f3195r = rect3.centerY() - (height / 2.0f);
        } else {
            this.f3195r = (rect3.bottom - height) + (this.f3204v0 ? textPaint.descent() : 0.0f);
        }
        int i13 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i13 == 1) {
            this.f3199t = rect3.centerX() - (fMeasureText / 2.0f);
        } else if (i13 != 5) {
            this.f3199t = rect3.left;
        } else {
            this.f3199t = rect3.right - fMeasureText;
        }
        d(this.b, false);
        view.postInvalidateOnAnimation();
        b();
    }

    public final void n(ColorStateList colorStateList) {
        if (this.p == colorStateList && this.o == colorStateList) {
            return;
        }
        this.p = colorStateList;
        this.o = colorStateList;
        l(false);
    }

    public final void o(int i10, int i11, int i12, int i13) {
        Rect rect = this.h;
        if (m(rect, i10, i11, i12, i13)) {
            return;
        }
        rect.set(i10, i11, i12, i13);
        this.T = true;
    }

    public final void p(int i10, int i11, int i12, int i13) {
        if (this.f3183i == null) {
            this.f3183i = new Rect(i10, i11, i12, i13);
            this.T = true;
        }
        if (m(this.f3183i, i10, i11, i12, i13)) {
            return;
        }
        this.f3183i.set(i10, i11, i12, i13);
        this.T = true;
    }

    public final void q(int i10) {
        View view = this.f3174a;
        x2.g gVar = new x2.g(view.getContext(), i10);
        ColorStateList colorStateList = gVar.k;
        if (colorStateList != null) {
            this.p = colorStateList;
        }
        float f = gVar.l;
        if (f != 0.0f) {
            this.n = f;
        }
        ColorStateList colorStateList2 = gVar.f3983a;
        if (colorStateList2 != null) {
            this.f3176b0 = colorStateList2;
        }
        this.Z = gVar.f;
        this.f3175a0 = gVar.g;
        this.Y = gVar.h;
        this.f3181g0 = gVar.f3985j;
        x2.b bVar = this.F;
        if (bVar != null) {
            bVar.c = true;
        }
        b bVar2 = new b(this, 0);
        gVar.a();
        this.F = new x2.b(bVar2, gVar.p);
        gVar.b(view.getContext(), this.F);
        l(false);
    }

    public final void r(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            l(false);
        }
    }

    public final void s(int i10) {
        if (this.l != i10) {
            this.l = i10;
            l(false);
        }
    }

    public final boolean t(Typeface typeface) {
        x2.b bVar = this.F;
        if (bVar != null) {
            bVar.c = true;
        }
        if (this.f3208z == typeface) {
            return false;
        }
        this.f3208z = typeface;
        Typeface typefaceA = x2.i.a(this.f3174a.getContext().getResources().getConfiguration(), typeface);
        this.f3207y = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.f3208z;
        }
        this.f3206x = typefaceA;
        return true;
    }

    public final void u(int i10, int i11, int i12, int i13, boolean z10) {
        Rect rect = this.g;
        if (m(rect, i10, i11, i12, i13) && z10 == this.f3204v0) {
            return;
        }
        rect.set(i10, i11, i12, i13);
        this.T = true;
        this.f3204v0 = z10;
    }

    public final void v(int i10) {
        if (i10 != this.f3191o0) {
            this.f3191o0 = i10;
            l(false);
        }
    }

    public final void w(int i10) {
        View view = this.f3174a;
        x2.g gVar = new x2.g(view.getContext(), i10);
        ColorStateList colorStateList = gVar.k;
        if (colorStateList != null) {
            this.o = colorStateList;
        }
        float f = gVar.l;
        if (f != 0.0f) {
            this.m = f;
        }
        ColorStateList colorStateList2 = gVar.f3983a;
        if (colorStateList2 != null) {
            this.f3180f0 = colorStateList2;
        }
        this.f3178d0 = gVar.f;
        this.f3179e0 = gVar.g;
        this.f3177c0 = gVar.h;
        this.f3182h0 = gVar.f3985j;
        x2.b bVar = this.E;
        if (bVar != null) {
            bVar.c = true;
        }
        b bVar2 = new b(this, 1);
        gVar.a();
        this.E = new x2.b(bVar2, gVar.p);
        gVar.b(view.getContext(), this.E);
        l(false);
    }

    public final void x(int i10) {
        if (this.k != i10) {
            this.k = i10;
            l(false);
        }
    }

    public final void y(float f) {
        if (this.m != f) {
            this.m = f;
            l(false);
        }
    }

    public final boolean z(Typeface typeface) {
        x2.b bVar = this.E;
        if (bVar != null) {
            bVar.c = true;
        }
        if (this.C == typeface) {
            return false;
        }
        this.C = typeface;
        Typeface typefaceA = x2.i.a(this.f3174a.getContext().getResources().getConfiguration(), typeface);
        this.B = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.C;
        }
        this.A = typefaceA;
        return true;
    }
}
