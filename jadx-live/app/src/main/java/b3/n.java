package b3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class n {
    public static final l m = new l(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f869a = new m();
    public e b = new m();
    public e c = new m();
    public e d = new m();
    public d e = new b3.a(0.0f);
    public d f = new b3.a(0.0f);
    public d g = new b3.a(0.0f);
    public d h = new b3.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f870i = new g();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f871j = new g();
    public g k = new g();
    public g l = new g();

    public static a a(Context context, int i10, int i11) {
        return b(context, i10, i11, new b3.a(0));
    }

    public static a b(Context context, int i10, int i11, d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i11, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R$styleable.ShapeAppearance);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i12);
            d dVarE = e(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, dVar);
            d dVarE2 = e(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, dVarE);
            d dVarE3 = e(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, dVarE);
            d dVarE4 = e(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, dVarE);
            d dVarE5 = e(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, dVarE);
            a aVar = new a();
            e eVarC = com.bumptech.glide.d.C(i13);
            aVar.f872a = eVarC;
            float fB = a.b(eVarC);
            if (fB != -1.0f) {
                aVar.f(fB);
            }
            aVar.e = dVarE2;
            e eVarC2 = com.bumptech.glide.d.C(i14);
            aVar.b = eVarC2;
            float fB2 = a.b(eVarC2);
            if (fB2 != -1.0f) {
                aVar.g(fB2);
            }
            aVar.f = dVarE3;
            e eVarC3 = com.bumptech.glide.d.C(i15);
            aVar.c = eVarC3;
            float fB3 = a.b(eVarC3);
            if (fB3 != -1.0f) {
                aVar.e(fB3);
            }
            aVar.g = dVarE4;
            e eVarC4 = com.bumptech.glide.d.C(i16);
            aVar.d = eVarC4;
            float fB4 = a.b(eVarC4);
            if (fB4 != -1.0f) {
                aVar.d(fB4);
            }
            aVar.h = dVarE5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static a c(Context context, AttributeSet attributeSet, int i10, int i11) {
        return d(context, attributeSet, i10, i11, new b3.a(0));
    }

    public static a d(Context context, AttributeSet attributeSet, int i10, int i11, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, dVar);
    }

    public static d e(TypedArray typedArray, int i10, d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new b3.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    public final boolean f() {
        return (this.b instanceof m) && (this.f869a instanceof m) && (this.c instanceof m) && (this.d instanceof m);
    }

    public final boolean g(RectF rectF) {
        boolean z10 = this.l.getClass().equals(g.class) && this.f871j.getClass().equals(g.class) && this.f870i.getClass().equals(g.class) && this.k.getClass().equals(g.class);
        float fA = this.e.a(rectF);
        return z10 && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && f();
    }

    public final n h(float f) {
        a aVar = new a(this);
        aVar.c(f);
        return aVar.a();
    }

    public final String toString() {
        return "[" + this.e + ", " + this.f + ", " + this.g + ", " + this.h + "]";
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f872a;
        public e b;
        public e c;
        public e d;
        public d e;
        public d f;
        public d g;
        public d h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public g f873i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final g f874j;
        public final g k;
        public final g l;

        public a() {
            this.f872a = new m();
            this.b = new m();
            this.c = new m();
            this.d = new m();
            this.e = new b3.a(0.0f);
            this.f = new b3.a(0.0f);
            this.g = new b3.a(0.0f);
            this.h = new b3.a(0.0f);
            this.f873i = new g();
            this.f874j = new g();
            this.k = new g();
            this.l = new g();
        }

        public static float b(e eVar) {
            if (eVar instanceof m) {
                return ((m) eVar).f868a;
            }
            if (eVar instanceof f) {
                return ((f) eVar).f848a;
            }
            return -1.0f;
        }

        public final n a() {
            n nVar = new n();
            nVar.f869a = this.f872a;
            nVar.b = this.b;
            nVar.c = this.c;
            nVar.d = this.d;
            nVar.e = this.e;
            nVar.f = this.f;
            nVar.g = this.g;
            nVar.h = this.h;
            nVar.f870i = this.f873i;
            nVar.f871j = this.f874j;
            nVar.k = this.k;
            nVar.l = this.l;
            return nVar;
        }

        public final void c(float f) {
            f(f);
            g(f);
            e(f);
            d(f);
        }

        public final void d(float f) {
            this.h = new b3.a(f);
        }

        public final void e(float f) {
            this.g = new b3.a(f);
        }

        public final void f(float f) {
            this.e = new b3.a(f);
        }

        public final void g(float f) {
            this.f = new b3.a(f);
        }

        public a(@NonNull n nVar) {
            this.f872a = new m();
            this.b = new m();
            this.c = new m();
            this.d = new m();
            this.e = new b3.a(0.0f);
            this.f = new b3.a(0.0f);
            this.g = new b3.a(0.0f);
            this.h = new b3.a(0.0f);
            this.f873i = new g();
            this.f874j = new g();
            this.k = new g();
            this.l = new g();
            this.f872a = nVar.f869a;
            this.b = nVar.b;
            this.c = nVar.c;
            this.d = nVar.d;
            this.e = nVar.e;
            this.f = nVar.f;
            this.g = nVar.g;
            this.h = nVar.h;
            this.f873i = nVar.f870i;
            this.f874j = nVar.f871j;
            this.k = nVar.k;
            this.l = nVar.l;
        }
    }
}
