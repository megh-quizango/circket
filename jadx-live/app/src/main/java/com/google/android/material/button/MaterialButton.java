package com.google.android.material.button;

import a4.g;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.customview.view.AbsSavedState;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import b3.b0;
import b3.d0;
import b3.i;
import b3.n;
import b3.u;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import f2.d;
import java.util.Iterator;
import java.util.LinkedHashSet;
import s2.i0;
import s2.o0;
import x2.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MaterialButton extends AppCompatButton implements Checkable, u {
    public static final int[] L = {R.attr.state_checkable};
    public static final int[] M = {R.attr.state_checked};
    public static final int N = R$style.Widget_MaterialComponents_Button;
    public static final int O = R$attr.materialSizeOverlay;
    public static final f2.a P = new f2.a("widthIncrease");
    public int A;
    public LinearLayout.LayoutParams B;
    public boolean C;
    public int D;
    public boolean E;
    public int F;
    public d0 G;
    public int H;
    public float I;
    public float J;
    public SpringAnimation K;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f1179j;
    public final LinkedHashSet k;
    public f2.b l;
    public PorterDuff.Mode m;
    public ColorStateList n;
    public Drawable o;
    public String p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1180q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1181r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1182s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1183t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1184u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1185v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1186w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1187x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1188y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1189z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AbsSavedState {
        public static final Parcelable.Creator<a> CREATOR = new com.google.android.material.button.a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1190j;

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1190j ? 1 : 0);
        }

        public a(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f1190j = parcel.readInt() == 1;
        }
    }

    public MaterialButton(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.D = materialButton.getOpticalCenterShift();
        materialButton.j();
        materialButton.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.I;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        i iVarA;
        if (this.C && this.E && (iVarA = this.f1179j.a(false)) != null) {
            return (int) (iVarA.i() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    private void setCheckedInternal(boolean z10) {
        d dVar = this.f1179j;
        if (dVar == null || !dVar.f2004t || this.f1184u == z10) {
            return;
        }
        this.f1184u = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z11 = this.f1184u;
            if (!materialButtonToggleGroup.f1192v) {
                materialButtonToggleGroup.f(getId(), z11);
            }
        }
        if (this.f1185v) {
            return;
        }
        this.f1185v = true;
        Iterator it = this.k.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f1185v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        if (this.I != f) {
            this.I = f;
            j();
            invalidate();
            if (getParent() instanceof b) {
                b bVar = (b) getParent();
                int i10 = (int) this.I;
                int iIndexOfChild = bVar.indexOfChild(this);
                if (iIndexOfChild < 0) {
                    return;
                }
                int i11 = iIndexOfChild - 1;
                while (true) {
                    materialButton = null;
                    if (i11 < 0) {
                        materialButton2 = null;
                        break;
                    } else {
                        if (bVar.c(i11)) {
                            materialButton2 = (MaterialButton) bVar.getChildAt(i11);
                            break;
                        }
                        i11--;
                    }
                }
                int childCount = bVar.getChildCount();
                while (true) {
                    iIndexOfChild++;
                    if (iIndexOfChild >= childCount) {
                        break;
                    } else if (bVar.c(iIndexOfChild)) {
                        materialButton = (MaterialButton) bVar.getChildAt(iIndexOfChild);
                        break;
                    }
                }
                if (materialButton2 == null && materialButton == null) {
                    return;
                }
                if (materialButton2 == null) {
                    materialButton.setDisplayedWidthDecrease(i10);
                }
                if (materialButton == null) {
                    materialButton2.setDisplayedWidthDecrease(i10);
                }
                if (materialButton2 == null || materialButton == null) {
                    return;
                }
                materialButton2.setDisplayedWidthDecrease(i10 / 2);
                materialButton.setDisplayedWidthDecrease((i10 + 1) / 2);
            }
        }
    }

    public final SpringForce d() {
        Context context = getContext();
        int i10 = R$attr.motionSpringFastSpatial;
        int i11 = R$style.Motion_Material3_Spring_Standard_Fast_Spatial;
        TypedValue typedValueA = c.a(context, i10);
        TypedArray typedArrayObtainStyledAttributes = typedValueA == null ? context.obtainStyledAttributes(null, R$styleable.MaterialSpring, 0, i11) : context.obtainStyledAttributes(typedValueA.resourceId, R$styleable.MaterialSpring);
        SpringForce springForce = new SpringForce();
        try {
            float f = typedArrayObtainStyledAttributes.getFloat(R$styleable.MaterialSpring_stiffness, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f8 = typedArrayObtainStyledAttributes.getFloat(R$styleable.MaterialSpring_damping, Float.MIN_VALUE);
            if (f8 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            springForce.setStiffness(f);
            springForce.setDampingRatio(f8);
            return springForce;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean e() {
        d dVar = this.f1179j;
        return (dVar == null || dVar.f2002r) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(boolean r9) {
        /*
            r8 = this;
            b3.d0 r0 = r8.G
            if (r0 != 0) goto L6
            goto L86
        L6:
            androidx.dynamicanimation.animation.SpringAnimation r0 = r8.K
            if (r0 != 0) goto L1a
            androidx.dynamicanimation.animation.SpringAnimation r0 = new androidx.dynamicanimation.animation.SpringAnimation
            f2.a r1 = com.google.android.material.button.MaterialButton.P
            r0.<init>(r8, r1)
            r8.K = r0
            androidx.dynamicanimation.animation.SpringForce r1 = r8.d()
            r0.setSpring(r1)
        L1a:
            boolean r0 = r8.E
            if (r0 == 0) goto L86
            int r0 = r8.H
            b3.d0 r1 = r8.G
            int[] r2 = r8.getDrawableState()
            int[][] r3 = r1.c
            r4 = 0
            r5 = r4
        L2a:
            int r6 = r1.f847a
            r7 = -1
            if (r5 >= r6) goto L3b
            r6 = r3[r5]
            boolean r6 = android.util.StateSet.stateSetMatches(r6, r2)
            if (r6 == 0) goto L38
            goto L3c
        L38:
            int r5 = r5 + 1
            goto L2a
        L3b:
            r5 = r7
        L3c:
            if (r5 >= 0) goto L55
            int[] r2 = android.util.StateSet.WILD_CARD
            int[][] r3 = r1.c
            r5 = r4
        L43:
            int r6 = r1.f847a
            if (r5 >= r6) goto L54
            r6 = r3[r5]
            boolean r6 = android.util.StateSet.stateSetMatches(r6, r2)
            if (r6 == 0) goto L51
            r7 = r5
            goto L54
        L51:
            int r5 = r5 + 1
            goto L43
        L54:
            r5 = r7
        L55:
            if (r5 >= 0) goto L5a
            a4.g r1 = r1.b
            goto L5e
        L5a:
            a4.g[] r1 = r1.d
            r1 = r1[r5]
        L5e:
            java.lang.Object r1 = r1.k
            b3.c0 r1 = (b3.c0) r1
            int r2 = r8.getWidth()
            float r3 = r1.b
            int r1 = r1.f846a
            r5 = 1
            if (r1 != r5) goto L71
            float r1 = (float) r2
            float r3 = r3 * r1
        L6f:
            int r4 = (int) r3
            goto L75
        L71:
            r2 = 2
            if (r1 != r2) goto L75
            goto L6f
        L75:
            int r0 = java.lang.Math.min(r0, r4)
            androidx.dynamicanimation.animation.SpringAnimation r1 = r8.K
            float r0 = (float) r0
            r1.animateToFinalPosition(r0)
            if (r9 == 0) goto L86
            androidx.dynamicanimation.animation.SpringAnimation r9 = r8.K
            r9.skipToEnd()
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.f(boolean):void");
    }

    public final void g() {
        int i10 = this.f1186w;
        if (i10 == 1 || i10 == 2) {
            setCompoundDrawablesRelative(this.o, null, null, null);
            return;
        }
        if (i10 == 3 || i10 == 4) {
            setCompoundDrawablesRelative(null, null, this.o, null);
        } else if (i10 == 16 || i10 == 32) {
            setCompoundDrawablesRelative(null, this.o, null, null);
        }
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.p)) {
            return this.p;
        }
        d dVar = this.f1179j;
        return ((dVar == null || !dVar.f2004t) ? Button.class : CompoundButton.class).getName();
    }

    @Px
    public int getAllowedWidthDecrease() {
        return this.F;
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (e()) {
            return this.f1179j.f2000j;
        }
        return 0;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SpringForce getCornerSpringForce() {
        return this.f1179j.d;
    }

    public Drawable getIcon() {
        return this.o;
    }

    public int getIconGravity() {
        return this.f1186w;
    }

    @Px
    public int getIconPadding() {
        return this.f1183t;
    }

    @Px
    public int getIconSize() {
        return this.f1180q;
    }

    public ColorStateList getIconTint() {
        return this.n;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.m;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f1179j.f1999i;
    }

    @Dimension
    public int getInsetTop() {
        return this.f1179j.h;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (e()) {
            return this.f1179j.o;
        }
        return null;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        if (e()) {
            return this.f1179j.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public b0 getStateListShapeAppearanceModel() {
        if (e()) {
            return this.f1179j.c;
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (e()) {
            return this.f1179j.n;
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (e()) {
            return this.f1179j.k;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ColorStateList getSupportBackgroundTintList() {
        return e() ? this.f1179j.m : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return e() ? this.f1179j.l : super.getSupportBackgroundTintMode();
    }

    public final void h(boolean z10) {
        Drawable drawable = this.o;
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
            this.o = drawableMutate;
            drawableMutate.setTintList(this.n);
            PorterDuff.Mode mode = this.m;
            if (mode != null) {
                this.o.setTintMode(mode);
            }
            int intrinsicWidth = this.f1180q;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.o.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f1180q;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.o.getIntrinsicHeight();
            }
            Drawable drawable2 = this.o;
            int i10 = this.f1181r;
            int i11 = this.f1182s;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.o.setVisible(true, z10);
        }
        if (z10) {
            g();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i12 = this.f1186w;
        if (((i12 == 1 || i12 == 2) && drawable3 != this.o) || (((i12 == 3 || i12 == 4) && drawable5 != this.o) || ((i12 == 16 || i12 == 32) && drawable4 != this.o))) {
            g();
        }
    }

    public final void i(int i10, int i11) {
        if (this.o == null || getLayout() == null) {
            return;
        }
        int i12 = this.f1186w;
        if (i12 != 1 && i12 != 2 && i12 != 3 && i12 != 4) {
            if (i12 == 16 || i12 == 32) {
                this.f1181r = 0;
                if (i12 == 16) {
                    this.f1182s = 0;
                    h(false);
                    return;
                }
                int intrinsicHeight = this.f1180q;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.o.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f1183t) - getPaddingBottom()) / 2);
                if (this.f1182s != iMax) {
                    this.f1182s = iMax;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f1182s = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f1186w;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f1181r = 0;
            h(false);
            return;
        }
        int intrinsicWidth = this.f1180q;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.o.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.f1183t) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f1186w == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f1181r != textLayoutWidth) {
            this.f1181r = textLayoutWidth;
            h(false);
        }
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f1184u;
    }

    public final void j() {
        int i10 = (int) (this.I - this.J);
        int i11 = (i10 / 2) + this.D;
        getLayoutParams().width = (int) (this.f1188y + i10);
        setPaddingRelative(this.f1189z + i11, getPaddingTop(), (this.A + i10) - i11, getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (e()) {
            com.bumptech.glide.d.k0(this, this.f1179j.a(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        d dVar = this.f1179j;
        if (dVar != null && dVar.f2004t) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, L);
        }
        if (this.f1184u) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, M);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f1184u);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        d dVar = this.f1179j;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.f2004t);
        accessibilityNodeInfo.setChecked(this.f1184u);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        super.onLayout(z10, i10, i11, i12, i13);
        i(getMeasuredWidth(), getMeasuredHeight());
        int i15 = getResources().getConfiguration().orientation;
        if (this.f1187x != i15) {
            this.f1187x = i15;
            this.f1188y = -1.0f;
        }
        if (this.f1188y == -1.0f) {
            this.f1188y = getMeasuredWidth();
            if (this.B == null && (getParent() instanceof b) && ((b) getParent()).getButtonSizeChange() != null) {
                this.B = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.B);
                layoutParams.width = (int) this.f1188y;
                setLayoutParams(layoutParams);
            }
        }
        boolean z11 = false;
        if (this.F == -1) {
            if (this.o == null) {
                i14 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.f1180q;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.o.getIntrinsicWidth();
                }
                i14 = iconPadding + intrinsicWidth;
            }
            this.F = (getMeasuredWidth() - getTextLayoutWidth()) - i14;
        }
        if (this.f1189z == -1) {
            this.f1189z = getPaddingStart();
        }
        if (this.A == -1) {
            this.A = getPaddingEnd();
        }
        if ((getParent() instanceof b) && ((b) getParent()).getOrientation() == 0) {
            z11 = true;
        }
        this.E = z11;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setChecked(aVar.f1190j);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f1190j = this.f1184u;
        return aVar;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled() && this.f1179j.f2005u) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.o != null) {
            if (this.o.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setA11yClassName(@Nullable String str) {
        this.p = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i10) {
        if (!e()) {
            super.setBackgroundColor(i10);
            return;
        }
        d dVar = this.f1179j;
        if (dVar.a(false) != null) {
            dVar.a(false).setTint(i10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!e()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        d dVar = this.f1179j;
        dVar.f2002r = true;
        MaterialButton materialButton = dVar.f1998a;
        materialButton.setSupportBackgroundTintList(dVar.m);
        materialButton.setSupportBackgroundTintMode(dVar.l);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i10) {
        setBackgroundDrawable(i10 != 0 ? AppCompatResources.getDrawable(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (e()) {
            this.f1179j.f2004t = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedInternal(z10);
    }

    public void setCornerRadius(@Px int i10) {
        if (e()) {
            d dVar = this.f1179j;
            if (dVar.f2003s && dVar.f2000j == i10) {
                return;
            }
            dVar.f2000j = i10;
            dVar.f2003s = true;
            dVar.b = dVar.b.h(i10);
            dVar.c = null;
            dVar.d();
        }
    }

    public void setCornerRadiusResource(@DimenRes int i10) {
        if (e()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setCornerSpringForce(@NonNull SpringForce springForce) {
        d dVar = this.f1179j;
        dVar.d = springForce;
        if (dVar.c != null) {
            dVar.d();
        }
    }

    public void setDisplayedWidthDecrease(int i10) {
        this.J = Math.min(i10, this.F);
        j();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (e()) {
            this.f1179j.a(false).q(f);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.o != drawable) {
            this.o = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f1186w != i10) {
            this.f1186w = i10;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@Px int i10) {
        if (this.f1183t != i10) {
            this.f1183t = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(@DrawableRes int i10) {
        setIcon(i10 != 0 ? AppCompatResources.getDrawable(getContext(), i10) : null);
    }

    public void setIconSize(@Px int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f1180q != i10) {
            this.f1180q = i10;
            h(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.m != mode) {
            this.m = mode;
            h(false);
        }
    }

    public void setIconTintResource(@ColorRes int i10) {
        setIconTint(AppCompatResources.getColorStateList(getContext(), i10));
    }

    public void setInsetBottom(@Dimension int i10) {
        d dVar = this.f1179j;
        dVar.b(dVar.h, i10);
    }

    public void setInsetTop(@Dimension int i10) {
        d dVar = this.f1179j;
        dVar.b(i10, dVar.f1999i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@Nullable f2.b bVar) {
        this.l = bVar;
    }

    public void setOpticalCenterEnabled(boolean z10) {
        if (this.C != z10) {
            this.C = z10;
            d dVar = this.f1179j;
            if (z10) {
                androidx.activity.compose.b bVar = new androidx.activity.compose.b(this, 24);
                dVar.e = bVar;
                i iVarA = dVar.a(false);
                if (iVarA != null) {
                    iVarA.N = bVar;
                }
            } else {
                dVar.e = null;
                i iVarA2 = dVar.a(false);
                if (iVarA2 != null) {
                    iVarA2.N = null;
                }
            }
            post(new androidx.compose.material.ripple.a(this, 16));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        f2.b bVar = this.l;
        if (bVar != null) {
            ((b) ((g) bVar).k).invalidate();
        }
        super.setPressed(z10);
        f(false);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (e()) {
            d dVar = this.f1179j;
            MaterialButton materialButton = dVar.f1998a;
            if (dVar.o != colorStateList) {
                dVar.o = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(y2.a.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(@ColorRes int i10) {
        if (e()) {
            setRippleColor(AppCompatResources.getColorStateList(getContext(), i10));
        }
    }

    @Override // b3.u
    public void setShapeAppearanceModel(@NonNull n nVar) {
        if (!e()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        d dVar = this.f1179j;
        dVar.b = nVar;
        dVar.c = null;
        dVar.d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (e()) {
            d dVar = this.f1179j;
            dVar.f2001q = z10;
            dVar.e();
        }
    }

    public void setSizeChange(@NonNull d0 d0Var) {
        if (this.G != d0Var) {
            this.G = d0Var;
            f(true);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setStateListShapeAppearanceModel(@NonNull b0 b0Var) {
        if (!e()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        d dVar = this.f1179j;
        if (dVar.d == null && b0Var.d()) {
            dVar.d = d();
            if (dVar.c != null) {
                dVar.d();
            }
        }
        dVar.c = b0Var;
        dVar.d();
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (e()) {
            d dVar = this.f1179j;
            if (dVar.n != colorStateList) {
                dVar.n = colorStateList;
                dVar.e();
            }
        }
    }

    public void setStrokeColorResource(@ColorRes int i10) {
        if (e()) {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), i10));
        }
    }

    public void setStrokeWidth(@Px int i10) {
        if (e()) {
            d dVar = this.f1179j;
            if (dVar.k != i10) {
                dVar.k = i10;
                dVar.e();
            }
        }
    }

    public void setStrokeWidthResource(@DimenRes int i10) {
        if (e()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (!e()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        d dVar = this.f1179j;
        if (dVar.m != colorStateList) {
            dVar.m = colorStateList;
            if (dVar.a(false) != null) {
                dVar.a(false).setTintList(dVar.m);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (!e()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        d dVar = this.f1179j;
        if (dVar.l != mode) {
            dVar.l = mode;
            if (dVar.a(false) == null || dVar.l == null) {
                return;
            }
            dVar.a(false).setTintMode(dVar.l);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f1179j.f2005u = z10;
    }

    @Override // android.widget.TextView
    public void setWidth(@Px int i10) {
        this.f1188y = -1.0f;
        super.setWidth(i10);
    }

    public void setWidthChangeMax(@Px int i10) {
        if (this.H != i10) {
            this.H = i10;
            f(true);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f1184u);
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        n nVarA;
        int[] iArr = {O};
        int i11 = N;
        super(i3.a.b(context, attributeSet, iArr, i10, i11), attributeSet, i10);
        this.k = new LinkedHashSet();
        this.f1184u = false;
        this.f1185v = false;
        this.f1187x = -1;
        this.f1188y = -1.0f;
        this.f1189z = -1;
        this.A = -1;
        this.F = -1;
        Context context2 = getContext();
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.MaterialButton, i10, i11, new int[0]);
        this.f1183t = typedArrayD.getDimensionPixelSize(R$styleable.MaterialButton_iconPadding, 0);
        int i12 = typedArrayD.getInt(R$styleable.MaterialButton_iconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.m = o0.d(i12, mode);
        this.n = x2.d.a(getContext(), typedArrayD, R$styleable.MaterialButton_iconTint);
        this.o = x2.d.c(getContext(), typedArrayD, R$styleable.MaterialButton_icon);
        this.f1186w = typedArrayD.getInteger(R$styleable.MaterialButton_iconGravity, 1);
        this.f1180q = typedArrayD.getDimensionPixelSize(R$styleable.MaterialButton_iconSize, 0);
        b0 b0VarB = b0.b(context2, typedArrayD, R$styleable.MaterialButton_shapeAppearance);
        if (b0VarB != null) {
            nVarA = b0VarB.c();
        } else {
            nVarA = n.c(context2, attributeSet, i10, i11).a();
        }
        boolean z10 = typedArrayD.getBoolean(R$styleable.MaterialButton_opticalCenterEnabled, false);
        d dVar = new d(this, nVarA);
        this.f1179j = dVar;
        dVar.f = typedArrayD.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        dVar.g = typedArrayD.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        dVar.h = typedArrayD.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        dVar.f1999i = typedArrayD.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        if (typedArrayD.hasValue(R$styleable.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(R$styleable.MaterialButton_cornerRadius, -1);
            dVar.f2000j = dimensionPixelSize;
            dVar.b = dVar.b.h(dimensionPixelSize);
            dVar.c = null;
            dVar.d();
            dVar.f2003s = true;
        }
        dVar.k = typedArrayD.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        dVar.l = o0.d(typedArrayD.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), mode);
        dVar.m = x2.d.a(getContext(), typedArrayD, R$styleable.MaterialButton_backgroundTint);
        dVar.n = x2.d.a(getContext(), typedArrayD, R$styleable.MaterialButton_strokeColor);
        dVar.o = x2.d.a(getContext(), typedArrayD, R$styleable.MaterialButton_rippleColor);
        dVar.f2004t = typedArrayD.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        dVar.f2007w = typedArrayD.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        dVar.f2005u = typedArrayD.getBoolean(R$styleable.MaterialButton_toggleCheckedStateOnClick, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(R$styleable.MaterialButton_android_background)) {
            dVar.f2002r = true;
            setSupportBackgroundTintList(dVar.m);
            setSupportBackgroundTintMode(dVar.l);
        } else {
            dVar.c();
        }
        setPaddingRelative(paddingStart + dVar.f, paddingTop + dVar.h, paddingEnd + dVar.g, paddingBottom + dVar.f1999i);
        setCheckedInternal(typedArrayD.getBoolean(R$styleable.MaterialButton_android_checked, false));
        if (b0VarB != null) {
            dVar.d = d();
            if (dVar.c != null) {
                dVar.d();
            }
            dVar.c = b0VarB;
            dVar.d();
        }
        setOpticalCenterEnabled(z10);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f1183t);
        h(this.o != null);
    }
}
