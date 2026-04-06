package f2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.dynamicanimation.animation.SpringForce;
import b3.b0;
import b3.i;
import b3.j;
import b3.n;
import b3.u;
import com.google.android.material.R$attr;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f1998a;
    public n b;
    public b0 c;
    public SpringForce d;
    public j e;
    public int f;
    public int g;
    public int h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2000j;
    public int k;
    public PorterDuff.Mode l;
    public ColorStateList m;
    public ColorStateList n;
    public ColorStateList o;
    public i p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2004t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RippleDrawable f2006v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2007w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2001q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2002r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2003s = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2005u = true;

    public d(MaterialButton materialButton, n nVar) {
        this.f1998a = materialButton;
        this.b = nVar;
    }

    public final i a(boolean z10) {
        RippleDrawable rippleDrawable = this.f2006v;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (i) ((LayerDrawable) ((InsetDrawable) this.f2006v.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void b(int i10, int i11) {
        MaterialButton materialButton = this.f1998a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i12 = this.h;
        int i13 = this.f1999i;
        this.f1999i = i11;
        this.h = i10;
        if (!this.f2002r) {
            c();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    public final void c() {
        i iVar = new i(this.b);
        b0 b0Var = this.c;
        if (b0Var != null) {
            iVar.w(b0Var);
        }
        SpringForce springForce = this.d;
        if (springForce != null) {
            iVar.p(springForce);
        }
        j jVar = this.e;
        if (jVar != null) {
            iVar.N = jVar;
        }
        MaterialButton materialButton = this.f1998a;
        iVar.n(materialButton.getContext());
        iVar.setTintList(this.m);
        PorterDuff.Mode mode = this.l;
        if (mode != null) {
            iVar.setTintMode(mode);
        }
        float f = this.k;
        ColorStateList colorStateList = this.n;
        iVar.k.k = f;
        iVar.invalidateSelf();
        iVar.x(colorStateList);
        i iVar2 = new i(this.b);
        b0 b0Var2 = this.c;
        if (b0Var2 != null) {
            iVar2.w(b0Var2);
        }
        SpringForce springForce2 = this.d;
        if (springForce2 != null) {
            iVar2.p(springForce2);
        }
        iVar2.setTint(0);
        float f8 = this.k;
        int iB = this.f2001q ? m2.a.b(materialButton, R$attr.colorSurface) : 0;
        iVar2.k.k = f8;
        iVar2.invalidateSelf();
        iVar2.x(ColorStateList.valueOf(iB));
        i iVar3 = new i(this.b);
        this.p = iVar3;
        b0 b0Var3 = this.c;
        if (b0Var3 != null) {
            iVar3.w(b0Var3);
        }
        SpringForce springForce3 = this.d;
        if (springForce3 != null) {
            this.p.p(springForce3);
        }
        this.p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(y2.a.c(this.o), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{iVar2, iVar}), this.f, this.h, this.g, this.f1999i), this.p);
        this.f2006v = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        i iVarA = a(false);
        if (iVarA != null) {
            iVarA.q(this.f2007w);
            iVarA.setState(materialButton.getDrawableState());
        }
    }

    public final void d() {
        i iVarA = a(false);
        if (iVarA != null) {
            b0 b0Var = this.c;
            if (b0Var != null) {
                iVarA.w(b0Var);
            } else {
                iVarA.setShapeAppearanceModel(this.b);
            }
            SpringForce springForce = this.d;
            if (springForce != null) {
                iVarA.p(springForce);
            }
        }
        i iVarA2 = a(true);
        if (iVarA2 != null) {
            b0 b0Var2 = this.c;
            if (b0Var2 != null) {
                iVarA2.w(b0Var2);
            } else {
                iVarA2.setShapeAppearanceModel(this.b);
            }
            SpringForce springForce2 = this.d;
            if (springForce2 != null) {
                iVarA2.p(springForce2);
            }
        }
        RippleDrawable rippleDrawable = this.f2006v;
        u uVar = (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) ? null : this.f2006v.getNumberOfLayers() > 2 ? (u) this.f2006v.getDrawable(2) : (u) this.f2006v.getDrawable(1);
        if (uVar != null) {
            uVar.setShapeAppearanceModel(this.b);
            if (uVar instanceof i) {
                i iVar = (i) uVar;
                b0 b0Var3 = this.c;
                if (b0Var3 != null) {
                    iVar.w(b0Var3);
                }
                SpringForce springForce3 = this.d;
                if (springForce3 != null) {
                    iVar.p(springForce3);
                }
            }
        }
    }

    public final void e() {
        i iVarA = a(false);
        i iVarA2 = a(true);
        if (iVarA != null) {
            float f = this.k;
            ColorStateList colorStateList = this.n;
            iVarA.k.k = f;
            iVarA.invalidateSelf();
            iVarA.x(colorStateList);
            if (iVarA2 != null) {
                float f8 = this.k;
                int iB = this.f2001q ? m2.a.b(this.f1998a, R$attr.colorSurface) : 0;
                iVarA2.k.k = f8;
                iVarA2.invalidateSelf();
                iVarA2.x(ColorStateList.valueOf(iB));
            }
        }
    }
}
