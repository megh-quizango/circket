package g2;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.cardview.R;
import androidx.compose.animation.core.AnimationConstants;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import b3.e;
import b3.f;
import b3.i;
import b3.m;
import b3.n;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.onesignal.inAppMessages.internal.display.impl.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final double f2107y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ColorDrawable f2108z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2109a;
    public final i c;
    public final i d;
    public int e;
    public int f;
    public int g;
    public int h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f2110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f2111j;
    public ColorStateList k;
    public ColorStateList l;
    public n m;
    public ColorStateList n;
    public RippleDrawable o;
    public LayerDrawable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i f2112q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f2115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f2116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2117v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f2118w;
    public final Rect b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2113r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f2119x = 0.0f;

    static {
        f2108z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public d(@NonNull b bVar, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        this.f2109a = bVar;
        i iVar = new i(bVar.getContext(), attributeSet, i10, i11);
        this.c = iVar;
        iVar.n(bVar.getContext());
        iVar.u();
        n nVar = iVar.k.f861a;
        nVar.getClass();
        n.a aVar = new n.a(nVar);
        TypedArray typedArrayObtainStyledAttributes = bVar.getContext().obtainStyledAttributes(attributeSet, R.styleable.CardView, i10, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CardView_cardCornerRadius)) {
            aVar.c(typedArrayObtainStyledAttributes.getDimension(R.styleable.CardView_cardCornerRadius, 0.0f));
        }
        this.d = new i();
        h(aVar.a());
        this.f2116u = p9.a.H(bVar.getContext(), R$attr.motionEasingLinearInterpolator, y1.a.f4019a);
        this.f2117v = p9.a.G(bVar.getContext(), R$attr.motionDurationShort2, AnimationConstants.DefaultDurationMillis);
        this.f2118w = p9.a.G(bVar.getContext(), R$attr.motionDurationShort1, AnimationConstants.DefaultDurationMillis);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(e eVar, float f) {
        if (eVar instanceof m) {
            return (float) ((1.0d - f2107y) * ((double) f));
        }
        if (eVar instanceof f) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        e eVar = this.m.f869a;
        i iVar = this.c;
        float fB = b(eVar, iVar.l());
        e eVar2 = this.m.b;
        float[] fArr = iVar.L;
        float fMax = Math.max(fB, b(eVar2, fArr != null ? fArr[0] : iVar.k.f861a.f.a(iVar.h())));
        e eVar3 = this.m.c;
        float[] fArr2 = iVar.L;
        float fB2 = b(eVar3, fArr2 != null ? fArr2[1] : iVar.k.f861a.g.a(iVar.h()));
        e eVar4 = this.m.d;
        float[] fArr3 = iVar.L;
        return Math.max(fMax, Math.max(fB2, b(eVar4, fArr3 != null ? fArr3[2] : iVar.k.f861a.h.a(iVar.h()))));
    }

    public final LayerDrawable c() {
        if (this.o == null) {
            this.f2112q = new i(this.m);
            this.o = new RippleDrawable(this.k, null, this.f2112q);
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.f2111j});
            this.p = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    public final c d(Drawable drawable) {
        int iCeil;
        int i10;
        if (this.f2109a.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((r0.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(r0.getMaxCardElevation() + (i() ? a() : 0.0f));
            i10 = iCeil2;
        } else {
            iCeil = 0;
            i10 = 0;
        }
        return new c(drawable, iCeil, i10, iCeil, i10);
    }

    public final void e(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.p != null) {
            b bVar = this.f2109a;
            if (bVar.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((bVar.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((bVar.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = this.g;
            int i15 = (i14 & GravityCompat.END) == 8388613 ? ((i10 - this.e) - this.f) - iCeil2 : this.e;
            int i16 = (i14 & 80) == 80 ? this.e : ((i11 - this.e) - this.f) - iCeil;
            int i17 = (i14 & GravityCompat.END) == 8388613 ? this.e : ((i10 - this.e) - this.f) - iCeil2;
            int i18 = (i14 & 80) == 80 ? ((i11 - this.e) - this.f) - iCeil : this.e;
            if (bVar.getLayoutDirection() == 1) {
                i13 = i17;
                i12 = i15;
            } else {
                i12 = i17;
                i13 = i15;
            }
            this.p.setLayerInset(2, i13, i18, i12, i16);
        }
    }

    public final void f(boolean z10, boolean z11) {
        Drawable drawable = this.f2111j;
        if (drawable != null) {
            if (!z11) {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f2119x = z10 ? 1.0f : 0.0f;
                return;
            }
            float f = z10 ? 1.0f : 0.0f;
            float f8 = z10 ? 1.0f - this.f2119x : this.f2119x;
            ValueAnimator valueAnimator = this.f2115t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f2115t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f2119x, f);
            this.f2115t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new j(this, 1));
            this.f2115t.setInterpolator(this.f2116u);
            this.f2115t.setDuration((long) ((z10 ? this.f2117v : this.f2118w) * f8));
            this.f2115t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
            this.f2111j = drawableMutate;
            drawableMutate.setTintList(this.l);
            f(this.f2109a.l, false);
        } else {
            this.f2111j = f2108z;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, this.f2111j);
        }
    }

    public final void h(n nVar) {
        this.m = nVar;
        i iVar = this.c;
        iVar.setShapeAppearanceModel(nVar);
        iVar.G = !iVar.o();
        i iVar2 = this.d;
        if (iVar2 != null) {
            iVar2.setShapeAppearanceModel(nVar);
        }
        i iVar3 = this.f2112q;
        if (iVar3 != null) {
            iVar3.setShapeAppearanceModel(nVar);
        }
    }

    public final boolean i() {
        b bVar = this.f2109a;
        return bVar.getPreventCornerOverlap() && this.c.o() && bVar.getUseCompatPadding();
    }

    public final boolean j() {
        View view = this.f2109a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public final void k() {
        Drawable drawable = this.f2110i;
        Drawable drawableC = j() ? c() : this.d;
        this.f2110i = drawableC;
        if (drawable != drawableC) {
            b bVar = this.f2109a;
            if (bVar.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) bVar.getForeground()).setDrawable(drawableC);
            } else {
                bVar.setForeground(d(drawableC));
            }
        }
    }

    public final void l() {
        b bVar = this.f2109a;
        float cardViewRadius = 0.0f;
        float fA = ((!bVar.getPreventCornerOverlap() || this.c.o()) && !i()) ? 0.0f : a();
        if (bVar.getPreventCornerOverlap() && bVar.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f2107y) * ((double) bVar.getCardViewRadius()));
        }
        int i10 = (int) (fA - cardViewRadius);
        Rect rect = this.b;
        bVar.f(rect.left + i10, rect.top + i10, rect.right + i10, rect.bottom + i10);
    }

    public final void m() {
        boolean z10 = this.f2113r;
        b bVar = this.f2109a;
        if (!z10) {
            bVar.setBackgroundInternal(d(this.c));
        }
        bVar.setForeground(d(this.f2110i));
    }
}
