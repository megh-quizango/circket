package b3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import b3.n;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i extends Drawable implements TintAwareDrawable, u {
    public static final Paint O;
    public static final k[] P;
    public final h A;
    public final p B;
    public PorterDuffColorFilter C;
    public PorterDuffColorFilter D;
    public int E;
    public final RectF F;
    public boolean G;
    public boolean H;
    public n I;
    public SpringForce J;
    public final SpringAnimation[] K;
    public float[] L;
    public float[] M;
    public j N;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a4.g f850j;
    public a k;
    public final s[] l;
    public final s[] m;
    public final BitSet n;
    public boolean o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Path f852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Path f853s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RectF f854t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f855u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Region f856v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Region f857w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f858x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f859y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final a3.a f860z;

    static {
        l lVar = n.m;
        n.a aVar = new n.a();
        int i10 = 0;
        e eVarC = com.bumptech.glide.d.C(0);
        aVar.f872a = eVarC;
        float fB = n.a.b(eVarC);
        if (fB != -1.0f) {
            aVar.f(fB);
        }
        aVar.b = eVarC;
        float fB2 = n.a.b(eVarC);
        if (fB2 != -1.0f) {
            aVar.g(fB2);
        }
        aVar.c = eVarC;
        float fB3 = n.a.b(eVarC);
        if (fB3 != -1.0f) {
            aVar.e(fB3);
        }
        aVar.d = eVarC;
        float fB4 = n.a.b(eVarC);
        if (fB4 != -1.0f) {
            aVar.d(fB4);
        }
        aVar.c(0.0f);
        aVar.a();
        Paint paint = new Paint(1);
        O = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        P = new k[4];
        while (true) {
            k[] kVarArr = P;
            if (i10 >= kVarArr.length) {
                return;
            }
            kVarArr[i10] = new k(i10);
            i10++;
        }
    }

    public i() {
        this(new n());
    }

    public static float c(RectF rectF, n nVar, float[] fArr) {
        if (fArr == null) {
            if (nVar.g(rectF)) {
                return nVar.e.a(rectF);
            }
            return -1.0f;
        }
        if (fArr.length > 1) {
            float f = fArr[0];
            for (int i10 = 1; i10 < fArr.length; i10++) {
                if (fArr[i10] != f) {
                    return -1.0f;
                }
            }
        }
        if (nVar.f()) {
            return fArr[0];
        }
        return -1.0f;
    }

    public final boolean A() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.C;
        PorterDuffColorFilter porterDuffColorFilter3 = this.D;
        a aVar = this.k;
        ColorStateList colorStateList = aVar.f;
        PorterDuff.Mode mode = aVar.g;
        if (colorStateList == null || mode == null) {
            int color = this.f858x.getColor();
            int iD = d(color);
            this.E = iD;
            porterDuffColorFilter = iD != color ? new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iD2 = d(colorStateList.getColorForState(getState(), 0));
            this.E = iD2;
            porterDuffColorFilter = new PorterDuffColorFilter(iD2, mode);
        }
        this.C = porterDuffColorFilter;
        this.k.getClass();
        this.D = null;
        this.k.getClass();
        return (ObjectsCompat.equals(porterDuffColorFilter2, this.C) && ObjectsCompat.equals(porterDuffColorFilter3, this.D)) ? false : true;
    }

    public final void B() {
        a aVar = this.k;
        float f = aVar.n + 0.0f;
        aVar.p = (int) Math.ceil(0.75f * f);
        this.k.f864q = (int) Math.ceil(f * 0.25f);
        A();
        super.invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        a aVar = this.k;
        this.B.a(aVar.f861a, this.L, aVar.f863j, rectF, this.A, path);
        if (this.k.f862i != 1.0f) {
            Matrix matrix = this.f851q;
            matrix.reset();
            float f = this.k.f862i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.F, true);
    }

    public final int d(int i10) {
        a aVar = this.k;
        float f = aVar.n + 0.0f + aVar.m;
        p2.a aVar2 = aVar.c;
        return aVar2 != null ? aVar2.a(f, i10) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.C;
        Paint paint2 = this.f858x;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i10 = this.k.l;
        paint2.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.D;
        Paint paint3 = this.f859y;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.k.k);
        int alpha2 = paint3.getAlpha();
        int i11 = this.k.l;
        paint3.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        Paint.Style style = this.k.f865r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z10 = this.o;
            paint = paint2;
            Path path = this.f852r;
            if (z10) {
                b(h(), path);
                this.o = false;
            }
            a aVar = this.k;
            int i12 = aVar.o;
            if (i12 != 1 && aVar.p > 0 && (i12 == 2 || (!o() && !path.isConvex() && Build.VERSION.SDK_INT < 29))) {
                canvas.save();
                canvas.translate((int) (Math.sin(Math.toRadians(0)) * ((double) this.k.f864q)), j());
                if (this.G) {
                    RectF rectF = this.F;
                    int iWidth = (int) (rectF.width() - getBounds().width());
                    int iHeight = (int) (rectF.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.k.p * 2) + ((int) rectF.width()) + iWidth, (this.k.p * 2) + ((int) rectF.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f = (getBounds().left - this.k.p) - iWidth;
                    float f8 = (getBounds().top - this.k.p) - iHeight;
                    canvas2.translate(-f, -f8);
                    e(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f, f8, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    e(canvas);
                    canvas.restore();
                }
            }
            f(canvas, paint, path, this.k.f861a, this.L, h());
        } else {
            paint = paint2;
        }
        if (m()) {
            if (this.p) {
                n nVar = this.k.f861a;
                nVar.getClass();
                n.a aVar2 = new n.a(nVar);
                d dVar = nVar.e;
                a4.g gVar = this.f850j;
                aVar2.e = gVar.b(dVar);
                aVar2.f = gVar.b(nVar.f);
                aVar2.h = gVar.b(nVar.h);
                aVar2.g = gVar.b(nVar.g);
                this.I = aVar2.a();
                float[] fArr = this.L;
                if (fArr != null) {
                    if (this.M == null) {
                        this.M = new float[fArr.length];
                    }
                    float fK = k();
                    int i13 = 0;
                    while (true) {
                        float[] fArr2 = this.L;
                        if (i13 >= fArr2.length) {
                            break;
                        }
                        this.M[i13] = Math.max(0.0f, fArr2[i13] - fK);
                        i13++;
                    }
                } else {
                    this.M = null;
                }
                n nVar2 = this.I;
                float[] fArr3 = this.M;
                float f10 = this.k.f863j;
                RectF rectFH = h();
                RectF rectF2 = this.f855u;
                rectF2.set(rectFH);
                float fK2 = k();
                rectF2.inset(fK2, fK2);
                this.B.a(nVar2, fArr3, f10, rectF2, null, this.f853s);
                this.p = false;
            }
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        if (this.n.cardinality() > 0) {
            Log.w("i", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i10 = this.k.f864q;
        Path path = this.f852r;
        a3.a aVar = this.f860z;
        if (i10 != 0) {
            canvas.drawPath(path, aVar.f131a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            s sVar = this.l[i11];
            int i12 = this.k.p;
            Matrix matrix = s.b;
            sVar.a(matrix, aVar, i12, canvas);
            this.m[i11].a(matrix, aVar, this.k.p, canvas);
        }
        if (this.G) {
            int iSin = (int) (Math.sin(Math.toRadians(0)) * ((double) this.k.f864q));
            int iJ = j();
            canvas.translate(-iSin, -iJ);
            canvas.drawPath(path, O);
            canvas.translate(iSin, iJ);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, n nVar, float[] fArr, RectF rectF) {
        float fC = c(rectF, nVar, fArr);
        if (fC < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f = fC * this.k.f863j;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    public void g(Canvas canvas) {
        n nVar = this.I;
        float[] fArr = this.M;
        RectF rectFH = h();
        RectF rectF = this.f855u;
        rectF.set(rectFH);
        float fK = k();
        rectF.inset(fK, fK);
        f(canvas, this.f859y, this.f853s, nVar, fArr, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.k.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.k.o == 2) {
            return;
        }
        RectF rectFH = h();
        if (rectFH.isEmpty()) {
            return;
        }
        float fC = c(rectFH, this.k.f861a, this.L);
        if (fC >= 0.0f) {
            outline.setRoundRect(getBounds(), fC * this.k.f863j);
            return;
        }
        boolean z10 = this.o;
        Path path = this.f852r;
        if (z10) {
            b(rectFH, path);
            this.o = false;
        }
        o2.c.b(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.k.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f856v;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.f852r;
        b(rectFH, path);
        Region region2 = this.f857w;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        Rect bounds = getBounds();
        RectF rectF = this.f854t;
        rectF.set(bounds);
        return rectF;
    }

    public final float i() {
        float[] fArr = this.L;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFH = h();
        n nVar = this.k.f861a;
        p pVar = this.B;
        pVar.getClass();
        float fA = nVar.e.a(rectFH);
        n nVar2 = this.k.f861a;
        pVar.getClass();
        float fA2 = nVar2.h.a(rectFH) + fA;
        n nVar3 = this.k.f861a;
        pVar.getClass();
        float fA3 = fA2 - nVar3.g.a(rectFH);
        n nVar4 = this.k.f861a;
        pVar.getClass();
        return (fA3 - nVar4.f.a(rectFH)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.o = true;
        this.p = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.k.f;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.k.getClass();
        ColorStateList colorStateList2 = this.k.e;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.k.d;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        b0 b0Var = this.k.b;
        return b0Var != null && b0Var.d();
    }

    public final int j() {
        return (int) (Math.cos(Math.toRadians(0)) * ((double) this.k.f864q));
    }

    public final float k() {
        if (m()) {
            return this.f859y.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final float l() {
        float[] fArr = this.L;
        return fArr != null ? fArr[3] : this.k.f861a.e.a(h());
    }

    public final boolean m() {
        Paint.Style style = this.k.f865r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f859y.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.k = new a(this.k);
        return this;
    }

    public final void n(Context context) {
        this.k.c = new p2.a(context);
        B();
    }

    public final boolean o() {
        if (!this.k.f861a.g(h())) {
            float[] fArr = this.L;
            if (fArr != null) {
                if (fArr.length > 1) {
                    float f = fArr[0];
                    for (int i10 = 1; i10 < fArr.length; i10++) {
                        if (fArr[i10] != f) {
                            break;
                        }
                    }
                }
                if (this.k.f861a.f()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.o = true;
        this.p = true;
        super.onBoundsChange(rect);
        if (this.k.b != null && !rect.isEmpty()) {
            z(getState(), this.H);
        }
        this.H = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.k.b != null) {
            z(iArr, false);
        }
        boolean z10 = y(iArr) || A();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public final void p(SpringForce springForce) {
        if (this.J == springForce) {
            return;
        }
        this.J = springForce;
        int i10 = 0;
        while (true) {
            SpringAnimation[] springAnimationArr = this.K;
            if (i10 >= springAnimationArr.length) {
                z(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (springAnimationArr[i10] == null) {
                    springAnimationArr[i10] = new SpringAnimation(this, P[i10]);
                }
                springAnimationArr[i10].setSpring(new SpringForce().setDampingRatio(springForce.getDampingRatio()).setStiffness(springForce.getStiffness()));
                i10++;
            }
        }
    }

    public final void q(float f) {
        a aVar = this.k;
        if (aVar.n != f) {
            aVar.n = f;
            B();
        }
    }

    public final void r(ColorStateList colorStateList) {
        a aVar = this.k;
        if (aVar.d != colorStateList) {
            aVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public final void s(float f) {
        a aVar = this.k;
        if (aVar.f863j != f) {
            aVar.f863j = f;
            this.o = true;
            this.p = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        a aVar = this.k;
        if (aVar.l != i10) {
            aVar.l = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.k.getClass();
        super.invalidateSelf();
    }

    @Override // b3.u
    public final void setShapeAppearanceModel(n nVar) {
        a aVar = this.k;
        aVar.f861a = nVar;
        aVar.b = null;
        this.L = null;
        this.M = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.k.f = colorStateList;
        A();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        a aVar = this.k;
        if (aVar.g != mode) {
            aVar.g = mode;
            A();
            super.invalidateSelf();
        }
    }

    public final void t() {
        this.k.f865r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    public final void u() {
        this.f860z.a(-12303292);
        this.k.getClass();
        super.invalidateSelf();
    }

    public final void v(int i10) {
        a aVar = this.k;
        if (aVar.o != i10) {
            aVar.o = i10;
            super.invalidateSelf();
        }
    }

    public final void w(b0 b0Var) {
        a aVar = this.k;
        if (aVar.b != b0Var) {
            aVar.b = b0Var;
            z(getState(), true);
            invalidateSelf();
        }
    }

    public final void x(ColorStateList colorStateList) {
        a aVar = this.k;
        if (aVar.e != colorStateList) {
            aVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean y(int[] iArr) {
        boolean z10;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.k.d == null || color2 == (colorForState2 = this.k.d.getColorForState(iArr, (color2 = (paint2 = this.f858x).getColor())))) {
            z10 = false;
        } else {
            paint2.setColor(colorForState2);
            z10 = true;
        }
        if (this.k.e == null || color == (colorForState = this.k.e.getColorForState(iArr, (color = (paint = this.f859y).getColor())))) {
            return z10;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final void z(int[] iArr, boolean z10) {
        n nVarA;
        int i10;
        RectF rectFH = h();
        if (this.k.b == null || rectFH.isEmpty()) {
            return;
        }
        boolean z11 = z10 | (this.J == null);
        if (this.L == null) {
            this.L = new float[4];
        }
        b0 b0Var = this.k.b;
        n[] nVarArr = b0Var.d;
        int i11 = b0Var.f844a;
        int[][] iArr2 = b0Var.c;
        z zVar = b0Var.h;
        z zVar2 = b0Var.g;
        z zVar3 = b0Var.f;
        z zVar4 = b0Var.e;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                i12 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i12], iArr)) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    i10 = -1;
                    break;
                } else {
                    if (StateSet.stateSetMatches(iArr2[i13], iArr3)) {
                        i10 = i13;
                        break;
                    }
                    i13++;
                }
            }
            i12 = i10;
        }
        if (zVar4 == null && zVar3 == null && zVar2 == null && zVar == null) {
            nVarA = nVarArr[i12];
        } else {
            n nVar = nVarArr[i12];
            nVar.getClass();
            n.a aVar = new n.a(nVar);
            if (zVar4 != null) {
                aVar.e = zVar4.c(iArr);
            }
            if (zVar3 != null) {
                aVar.f = zVar3.c(iArr);
            }
            if (zVar2 != null) {
                aVar.h = zVar2.c(iArr);
            }
            if (zVar != null) {
                aVar.g = zVar.c(iArr);
            }
            nVarA = aVar.a();
        }
        int i14 = 0;
        while (i14 < 4) {
            this.B.getClass();
            float fA = (i14 != 1 ? i14 != 2 ? i14 != 3 ? nVarA.f : nVarA.e : nVarA.h : nVarA.g).a(rectFH);
            if (z11) {
                this.L[i14] = fA;
            }
            SpringAnimation[] springAnimationArr = this.K;
            SpringAnimation springAnimation = springAnimationArr[i14];
            if (springAnimation != null) {
                springAnimation.animateToFinalPosition(fA);
                if (z11) {
                    springAnimationArr[i14].skipToEnd();
                }
            }
            i14++;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    public i(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        this(n.c(context, attributeSet, i10, i11).a());
    }

    @Deprecated
    public i(@NonNull t tVar) {
        this((n) tVar);
    }

    public i(@NonNull n nVar) {
        this(new a(nVar, null));
    }

    public i(a aVar) {
        p pVar;
        this.f850j = new a4.g(this, 3);
        this.l = new s[4];
        this.m = new s[4];
        this.n = new BitSet(8);
        this.f851q = new Matrix();
        this.f852r = new Path();
        this.f853s = new Path();
        this.f854t = new RectF();
        this.f855u = new RectF();
        this.f856v = new Region();
        this.f857w = new Region();
        Paint paint = new Paint(1);
        this.f858x = paint;
        Paint paint2 = new Paint(1);
        this.f859y = paint2;
        this.f860z = new a3.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            pVar = o.f875a;
        } else {
            pVar = new p();
        }
        this.B = pVar;
        this.F = new RectF();
        this.G = true;
        this.H = true;
        this.K = new SpringAnimation[4];
        this.k = aVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        A();
        y(getState());
        this.A = new h(this);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f861a;
        public b0 b;
        public p2.a c;
        public ColorStateList d;
        public ColorStateList e;
        public ColorStateList f;
        public PorterDuff.Mode g;
        public Rect h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f862i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f863j;
        public float k;
        public int l;
        public float m;
        public float n;
        public int o;
        public int p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f864q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Paint.Style f865r;

        public a(@NonNull n nVar, @Nullable p2.a aVar) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = PorterDuff.Mode.SRC_IN;
            this.h = null;
            this.f862i = 1.0f;
            this.f863j = 1.0f;
            this.l = 255;
            this.m = 0.0f;
            this.n = 0.0f;
            this.o = 0;
            this.p = 0;
            this.f864q = 0;
            this.f865r = Paint.Style.FILL_AND_STROKE;
            this.f861a = nVar;
            this.c = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i(this);
            iVar.o = true;
            iVar.p = true;
            return iVar;
        }

        public a(@NonNull a aVar) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = PorterDuff.Mode.SRC_IN;
            this.h = null;
            this.f862i = 1.0f;
            this.f863j = 1.0f;
            this.l = 255;
            this.m = 0.0f;
            this.n = 0.0f;
            this.o = 0;
            this.p = 0;
            this.f864q = 0;
            this.f865r = Paint.Style.FILL_AND_STROKE;
            this.f861a = aVar.f861a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.k = aVar.k;
            this.d = aVar.d;
            this.e = aVar.e;
            this.g = aVar.g;
            this.f = aVar.f;
            this.l = aVar.l;
            this.f862i = aVar.f862i;
            this.f864q = aVar.f864q;
            this.o = aVar.o;
            this.f863j = aVar.f863j;
            this.m = aVar.m;
            this.n = aVar.n;
            this.p = aVar.p;
            this.f865r = aVar.f865r;
            if (aVar.h != null) {
                this.h = new Rect(aVar.h);
            }
        }
    }
}
