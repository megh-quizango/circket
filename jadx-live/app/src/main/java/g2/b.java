package g2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import b3.i;
import b3.n;
import b3.u;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import s2.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends CardView implements Checkable, u {
    public static final int[] n = {R.attr.state_checkable};
    public static final int[] o = {R.attr.state_checked};
    public static final int[] p = {R$attr.state_dragged};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f2105q = R$style.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f2106j;
    public final boolean k;
    public boolean l;
    public boolean m;

    public b(Context context) {
        this(context, null);
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f2106j.c.getBounds());
        return rectF;
    }

    public final void e() {
        d dVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (dVar = this.f2106j).o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i10 = bounds.bottom;
        dVar.o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
        dVar.o.setBounds(bounds.left, bounds.top, bounds.right, i10);
    }

    public final void f(int i10, int i11, int i12, int i13) {
        super.setContentPadding(i10, i11, i12, i13);
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f2106j.c.k.d;
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f2106j.d.k.d;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f2106j.f2111j;
    }

    public int getCheckedIconGravity() {
        return this.f2106j.g;
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f2106j.e;
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f2106j.f;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f2106j.l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f2106j.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f2106j.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f2106j.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f2106j.b.top;
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public float getProgress() {
        return this.f2106j.c.k.f863j;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f2106j.c.l();
    }

    public ColorStateList getRippleColor() {
        return this.f2106j.k;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f2106j.m;
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f2106j.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f2106j.n;
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f2106j.h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d dVar = this.f2106j;
        dVar.k();
        com.bumptech.glide.d.k0(this, dVar.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        d dVar = this.f2106j;
        if (dVar != null && dVar.f2114s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, n);
        }
        if (this.l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o);
        }
        if (this.m) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.l);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        d dVar = this.f2106j;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.f2114s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.l);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f2106j.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.k) {
            d dVar = this.f2106j;
            if (!dVar.f2113r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                dVar.f2113r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i10) {
        this.f2106j.c.r(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        d dVar = this.f2106j;
        dVar.c.q(dVar.f2109a.getCardElevation());
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        i iVar = this.f2106j.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        iVar.r(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f2106j.f2114s = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.l != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f2106j.g(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        d dVar = this.f2106j;
        if (dVar.g != i10) {
            dVar.g = i10;
            b bVar = dVar.f2109a;
            dVar.e(bVar.getMeasuredWidth(), bVar.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(@Dimension int i10) {
        this.f2106j.e = i10;
    }

    public void setCheckedIconMarginResource(@DimenRes int i10) {
        if (i10 != -1) {
            this.f2106j.e = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconResource(@DrawableRes int i10) {
        this.f2106j.g(AppCompatResources.getDrawable(getContext(), i10));
    }

    public void setCheckedIconSize(@Dimension int i10) {
        this.f2106j.f = i10;
    }

    public void setCheckedIconSizeResource(@DimenRes int i10) {
        if (i10 != 0) {
            this.f2106j.f = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        d dVar = this.f2106j;
        dVar.l = colorStateList;
        Drawable drawable = dVar.f2111j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        d dVar = this.f2106j;
        if (dVar != null) {
            dVar.k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public final void setContentPadding(int i10, int i11, int i12, int i13) {
        d dVar = this.f2106j;
        dVar.b.set(i10, i11, i12, i13);
        dVar.l();
    }

    public void setDragged(boolean z10) {
        if (this.m != z10) {
            this.m = z10;
            refreshDrawableState();
            e();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f2106j.m();
    }

    public void setOnCheckedChangeListener(@Nullable a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        d dVar = this.f2106j;
        dVar.m();
        dVar.l();
    }

    public void setProgress(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        d dVar = this.f2106j;
        dVar.c.s(f);
        i iVar = dVar.d;
        if (iVar != null) {
            iVar.s(f);
        }
        i iVar2 = dVar.f2112q;
        if (iVar2 != null) {
            iVar2.s(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        d dVar = this.f2106j;
        dVar.h(dVar.m.h(f));
        dVar.f2110i.invalidateSelf();
        if (dVar.i() || (dVar.f2109a.getPreventCornerOverlap() && !dVar.c.o())) {
            dVar.l();
        }
        if (dVar.i()) {
            dVar.m();
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        d dVar = this.f2106j;
        dVar.k = colorStateList;
        RippleDrawable rippleDrawable = dVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i10) {
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), i10);
        d dVar = this.f2106j;
        dVar.k = colorStateList;
        RippleDrawable rippleDrawable = dVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    @Override // b3.u
    public void setShapeAppearanceModel(@NonNull n nVar) {
        setClipToOutline(nVar.g(getBoundsAsRectF()));
        this.f2106j.h(nVar);
    }

    public void setStrokeColor(@ColorInt int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(@Dimension int i10) {
        d dVar = this.f2106j;
        if (i10 != dVar.h) {
            dVar.h = i10;
            i iVar = dVar.d;
            ColorStateList colorStateList = dVar.n;
            iVar.k.k = i10;
            iVar.invalidateSelf();
            iVar.x(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        d dVar = this.f2106j;
        dVar.m();
        dVar.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        d dVar = this.f2106j;
        if (dVar != null && dVar.f2114s && isEnabled()) {
            this.l = !this.l;
            refreshDrawableState();
            e();
            dVar.f(this.l, true);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialCardViewStyle);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f2106j;
        if (dVar.n != colorStateList) {
            dVar.n = colorStateList;
            i iVar = dVar.d;
            iVar.k.k = dVar.h;
            iVar.invalidateSelf();
            iVar.x(colorStateList);
        }
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f2105q;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.l = false;
        this.m = false;
        this.k = true;
        TypedArray typedArrayD = i0.d(getContext(), attributeSet, R$styleable.MaterialCardView, i10, i11, new int[0]);
        d dVar = new d(this, attributeSet, i10, i11);
        this.f2106j = dVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        i iVar = dVar.c;
        iVar.r(cardBackgroundColor);
        dVar.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        dVar.l();
        b bVar = dVar.f2109a;
        ColorStateList colorStateListA = x2.d.a(bVar.getContext(), typedArrayD, R$styleable.MaterialCardView_strokeColor);
        dVar.n = colorStateListA;
        if (colorStateListA == null) {
            dVar.n = ColorStateList.valueOf(-1);
        }
        dVar.h = typedArrayD.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArrayD.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        dVar.f2114s = z10;
        bVar.setLongClickable(z10);
        dVar.l = x2.d.a(bVar.getContext(), typedArrayD, R$styleable.MaterialCardView_checkedIconTint);
        dVar.g(x2.d.c(bVar.getContext(), typedArrayD, R$styleable.MaterialCardView_checkedIcon));
        dVar.f = typedArrayD.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0);
        dVar.e = typedArrayD.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0);
        dVar.g = typedArrayD.getInteger(R$styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateListA2 = x2.d.a(bVar.getContext(), typedArrayD, R$styleable.MaterialCardView_rippleColor);
        dVar.k = colorStateListA2;
        if (colorStateListA2 == null) {
            dVar.k = ColorStateList.valueOf(m2.a.b(bVar, androidx.appcompat.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListA3 = x2.d.a(bVar.getContext(), typedArrayD, R$styleable.MaterialCardView_cardForegroundColor);
        colorStateListA3 = colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3;
        i iVar2 = dVar.d;
        iVar2.r(colorStateListA3);
        RippleDrawable rippleDrawable = dVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(dVar.k);
        }
        iVar.q(bVar.getCardElevation());
        float f = dVar.h;
        ColorStateList colorStateList = dVar.n;
        iVar2.k.k = f;
        iVar2.invalidateSelf();
        iVar2.x(colorStateList);
        bVar.setBackgroundInternal(dVar.d(iVar));
        Drawable drawableC = dVar.j() ? dVar.c() : iVar2;
        dVar.f2110i = drawableC;
        bVar.setForeground(dVar.d(drawableC));
        typedArrayD.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f2106j.c.r(colorStateList);
    }
}
