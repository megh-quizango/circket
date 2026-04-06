package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import b3.n;
import b3.u;
import b3.w;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import j2.b;
import j2.c;
import j2.d;
import j2.e;
import java.lang.ref.WeakReference;
import s2.f0;
import s2.i0;
import s2.j;
import s2.k;
import x2.g;
import y1.h;
import y2.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Chip extends AppCompatCheckBox implements d, u, k {
    public static final int C = R$style.Widget_MaterialComponents_Chip_Action;
    public static final Rect D = new Rect();
    public static final int[] E = {R.attr.state_selected};
    public static final int[] F = {R.attr.state_checkable};
    public final RectF A;
    public final b B;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f1203j;
    public InsetDrawable k;
    public RippleDrawable l;
    public View.OnClickListener m;
    public CompoundButton.OnCheckedChangeListener n;
    public j o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1207t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1208u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1209v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f1210w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f1211x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1212y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f1213z;

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.A;
        rectF.setEmpty();
        if (d() && this.m != null) {
            e eVar = this.f1203j;
            Rect bounds = eVar.getBounds();
            rectF.setEmpty();
            if (eVar.i0()) {
                float f = eVar.f2397w0 + eVar.f2396v0 + eVar.f2382h0 + eVar.f2395u0 + eVar.f2394t0;
                if (DrawableCompat.getLayoutDirection(eVar) == 0) {
                    float f8 = bounds.right;
                    rectF.right = f8;
                    rectF.left = f8 - f;
                } else {
                    float f10 = bounds.left;
                    rectF.left = f10;
                    rectF.right = f10 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i10 = (int) closeIconTouchBounds.left;
        int i11 = (int) closeIconTouchBounds.top;
        int i12 = (int) closeIconTouchBounds.right;
        int i13 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f1213z;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    @Nullable
    private g getTextAppearance() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.D0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f1205r != z10) {
            this.f1205r = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f1204q != z10) {
            this.f1204q = z10;
            refreshDrawableState();
        }
    }

    public final void c(int i10) {
        this.f1209v = i10;
        if (!this.f1207t) {
            InsetDrawable insetDrawable = this.k;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.k = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i10 - ((int) this.f1203j.S));
        int iMax2 = Math.max(0, i10 - this.f1203j.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.k;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.k = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.k != null) {
            Rect rect = new Rect();
            this.k.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                f();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.k = new InsetDrawable((Drawable) this.f1203j, i11, i12, i11, i12);
        f();
    }

    public final boolean d() {
        e eVar = this.f1203j;
        if (eVar == null) {
            return false;
        }
        Drawable drawable = eVar.f2379e0;
        return (drawable != null ? DrawableCompat.unwrap(drawable) : null) != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.f1212y ? super.dispatchHoverEvent(motionEvent) : this.f1211x.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f1212y) {
            return super.dispatchKeyEvent(keyEvent);
        }
        c cVar = this.f1211x;
        if (!cVar.dispatchKeyEvent(keyEvent) || cVar.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1203j;
        boolean zA0 = false;
        int i10 = 0;
        zA0 = false;
        if (eVar != null && e.I(eVar.f2379e0)) {
            e eVar2 = this.f1203j;
            ?? IsEnabled = isEnabled();
            int i11 = IsEnabled;
            if (this.f1206s) {
                i11 = IsEnabled + 1;
            }
            int i12 = i11;
            if (this.f1205r) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (this.f1204q) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (isChecked()) {
                i14 = i13 + 1;
            }
            int[] iArr = new int[i14];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i10 = 1;
            }
            if (this.f1206s) {
                iArr[i10] = 16842908;
                i10++;
            }
            if (this.f1205r) {
                iArr[i10] = 16843623;
                i10++;
            }
            if (this.f1204q) {
                iArr[i10] = 16842919;
                i10++;
            }
            if (isChecked()) {
                iArr[i10] = 16842913;
            }
            zA0 = eVar2.a0(iArr);
        }
        if (zA0) {
            invalidate();
        }
    }

    public final void e() {
        e eVar;
        if (!d() || (eVar = this.f1203j) == null || !eVar.f2378d0 || this.m == null) {
            ViewCompat.setAccessibilityDelegate(this, null);
            this.f1212y = false;
        } else {
            ViewCompat.setAccessibilityDelegate(this, this.f1211x);
            this.f1212y = true;
        }
    }

    public final void f() {
        this.l = new RippleDrawable(a.c(this.f1203j.W), getBackgroundDrawable(), null);
        this.f1203j.getClass();
        setBackground(this.l);
        g();
    }

    public final void g() {
        e eVar;
        if (TextUtils.isEmpty(getText()) || (eVar = this.f1203j) == null) {
            return;
        }
        int iF = (int) (eVar.F() + eVar.f2397w0 + eVar.f2394t0);
        e eVar2 = this.f1203j;
        int iE = (int) (eVar2.E() + eVar2.f2390p0 + eVar2.f2393s0);
        if (this.k != null) {
            Rect rect = new Rect();
            this.k.getPadding(rect);
            iE += rect.left;
            iF += rect.right;
        }
        setPaddingRelative(iE, getPaddingTop(), iF, getPaddingBottom());
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f1210w)) {
            return this.f1210w;
        }
        e eVar = this.f1203j;
        if (eVar == null || !eVar.f2384j0) {
            return isClickable() ? "android.widget.Button" : AndroidComposeViewAccessibilityDelegateCompat.ClassName;
        }
        ViewParent parent = getParent();
        return ((parent instanceof j2.g) && ((j2.g) parent).f2403q.d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.k;
        return insetDrawable == null ? this.f1203j : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2386l0;
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2387m0;
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.R;
        }
        return null;
    }

    public float getChipCornerRadius() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return Math.max(0.0f, eVar.G());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f1203j;
    }

    public float getChipEndPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2397w0;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        Drawable drawable;
        e eVar = this.f1203j;
        if (eVar == null || (drawable = eVar.Z) == null) {
            return null;
        }
        return DrawableCompat.unwrap(drawable);
    }

    public float getChipIconSize() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2376b0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2375a0;
        }
        return null;
    }

    public float getChipMinHeight() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.S;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2390p0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.U;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.V;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        Drawable drawable;
        e eVar = this.f1203j;
        if (eVar == null || (drawable = eVar.f2379e0) == null) {
            return null;
        }
        return DrawableCompat.unwrap(drawable);
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2383i0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2396v0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2382h0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2395u0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2381g0;
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.U0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f1212y) {
            c cVar = this.f1211x;
            if (cVar.getKeyboardFocusedVirtualViewId() == 1 || cVar.getAccessibilityFocusedVirtualViewId() == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Nullable
    public h getHideMotionSpec() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2389o0;
        }
        return null;
    }

    public float getIconEndPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2392r0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2391q0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.W;
        }
        return null;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f1203j.k.f861a;
    }

    @Nullable
    public h getShowMotionSpec() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2388n0;
        }
        return null;
    }

    public float getTextEndPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2394t0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        e eVar = this.f1203j;
        if (eVar != null) {
            return eVar.f2393s0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        e eVar = this.f1203j;
        if (eVar != null) {
            paint.drawableState = eVar.getState();
        }
        g textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.d(getContext(), paint, this.B);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bumptech.glide.d.k0(this, this.f1203j);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, E);
        }
        e eVar = this.f1203j;
        if (eVar != null && eVar.f2384j0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f1212y) {
            this.f1211x.onFocusChanged(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i10;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        e eVar = this.f1203j;
        int i11 = 0;
        accessibilityNodeInfo.setCheckable(eVar != null && eVar.f2384j0);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof j2.g) {
            j2.g gVar = (j2.g) getParent();
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            if (gVar.l) {
                int i12 = 0;
                while (true) {
                    if (i11 >= gVar.getChildCount()) {
                        i12 = -1;
                        break;
                    }
                    View childAt = gVar.getChildAt(i11);
                    if ((childAt instanceof Chip) && gVar.getChildAt(i11).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    i11++;
                }
                i10 = i12;
            } else {
                i10 = -1;
            }
            Object tag = getTag(R$id.row_index_key);
            accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i10, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f1208u != i10) {
            this.f1208u = i10;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f1204q
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.f1204q
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.m
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f1212y
            if (r0 == 0) goto L43
            j2.c r0 = r5.f1211x
            r0.sendEventForVirtualView(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.f1210w = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.l) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.l) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.L(z10);
        }
    }

    public void setCheckableResource(@BoolRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.L(eVar.f2398x0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        e eVar = this.f1203j;
        if (eVar == null) {
            this.p = z10;
        } else if (eVar.f2384j0) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.M(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(@DrawableRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.M(AppCompatResources.getDrawable(eVar.f2398x0, i10));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.N(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.N(AppCompatResources.getColorStateList(eVar.f2398x0, i10));
        }
    }

    public void setCheckedIconVisible(@BoolRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.O(eVar.f2398x0.getResources().getBoolean(i10));
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.R == colorStateList) {
            return;
        }
        eVar.R = colorStateList;
        eVar.onStateChange(eVar.getState());
    }

    public void setChipBackgroundColorResource(@ColorRes int i10) {
        ColorStateList colorStateList;
        e eVar = this.f1203j;
        if (eVar == null || eVar.R == (colorStateList = AppCompatResources.getColorStateList(eVar.f2398x0, i10))) {
            return;
        }
        eVar.R = colorStateList;
        eVar.onStateChange(eVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.P(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.P(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(@NonNull e eVar) {
        e eVar2 = this.f1203j;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.T0 = new WeakReference(null);
            }
            this.f1203j = eVar;
            eVar.V0 = false;
            eVar.T0 = new WeakReference(this);
            c(this.f1209v);
        }
    }

    public void setChipEndPadding(float f) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.f2397w0 == f) {
            return;
        }
        eVar.f2397w0 = f;
        eVar.invalidateSelf();
        eVar.J();
    }

    public void setChipEndPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            float dimension = eVar.f2398x0.getResources().getDimension(i10);
            if (eVar.f2397w0 != dimension) {
                eVar.f2397w0 = dimension;
                eVar.invalidateSelf();
                eVar.J();
            }
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.Q(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(@DrawableRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.Q(AppCompatResources.getDrawable(eVar.f2398x0, i10));
        }
    }

    public void setChipIconSize(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.R(f);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.R(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.S(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.S(AppCompatResources.getColorStateList(eVar.f2398x0, i10));
        }
    }

    public void setChipIconVisible(@BoolRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.T(eVar.f2398x0.getResources().getBoolean(i10));
        }
    }

    public void setChipMinHeight(float f) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.S == f) {
            return;
        }
        eVar.S = f;
        eVar.invalidateSelf();
        eVar.J();
    }

    public void setChipMinHeightResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            float dimension = eVar.f2398x0.getResources().getDimension(i10);
            if (eVar.S != dimension) {
                eVar.S = dimension;
                eVar.invalidateSelf();
                eVar.J();
            }
        }
    }

    public void setChipStartPadding(float f) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.f2390p0 == f) {
            return;
        }
        eVar.f2390p0 = f;
        eVar.invalidateSelf();
        eVar.J();
    }

    public void setChipStartPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            float dimension = eVar.f2398x0.getResources().getDimension(i10);
            if (eVar.f2390p0 != dimension) {
                eVar.f2390p0 = dimension;
                eVar.invalidateSelf();
                eVar.J();
            }
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.U(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.U(AppCompatResources.getColorStateList(eVar.f2398x0, i10));
        }
    }

    public void setChipStrokeWidth(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.V(f);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.V(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.W(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.f2383i0 == charSequence) {
            return;
        }
        eVar.f2383i0 = BidiFormatter.getInstance().unicodeWrap(charSequence);
        eVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.X(f);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.X(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(@DrawableRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.W(AppCompatResources.getDrawable(eVar.f2398x0, i10));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.Y(f);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.Y(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.Z(f);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.Z(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.b0(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.b0(AppCompatResources.getColorStateList(eVar.f2398x0, i10));
        }
    }

    public void setCloseIconVisible(@BoolRes int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.q(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f1203j == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.U0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f1207t = z10;
        c(this.f1209v);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.f2389o0 = hVar;
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.f2389o0 = h.b(eVar.f2398x0, i10);
        }
    }

    public void setIconEndPadding(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.d0(f);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.d0(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.e0(f);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.e0(eVar.f2398x0.getResources().getDimension(i10));
        }
    }

    @Override // s2.k
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setInternalOnCheckedChangeListener(@Nullable j jVar) {
        this.o = jVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f1203j == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i10) {
        super.setMaxWidth(i10);
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.W0 = i10;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.n = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.m = onClickListener;
        e();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.f0(colorStateList);
        }
        this.f1203j.getClass();
        f();
    }

    public void setRippleColorResource(@ColorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.f0(AppCompatResources.getColorStateList(eVar.f2398x0, i10));
            this.f1203j.getClass();
            f();
        }
    }

    @Override // b3.u
    public void setShapeAppearanceModel(@NonNull n nVar) {
        this.f1203j.setShapeAppearanceModel(nVar);
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.f2388n0 = hVar;
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.f2388n0 = h.b(eVar.f2398x0, i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        e eVar = this.f1203j;
        if (eVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(eVar.V0 ? null : charSequence, bufferType);
        e eVar2 = this.f1203j;
        if (eVar2 == null || TextUtils.equals(eVar2.X, charSequence)) {
            return;
        }
        eVar2.X = charSequence;
        eVar2.D0.e = true;
        eVar2.invalidateSelf();
        eVar2.J();
    }

    public void setTextAppearance(@Nullable g gVar) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.D0.b(gVar, eVar.f2398x0);
        }
        h();
    }

    public void setTextAppearanceResource(@StyleRes int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.f2394t0 == f) {
            return;
        }
        eVar.f2394t0 = f;
        eVar.invalidateSelf();
        eVar.J();
    }

    public void setTextEndPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            float dimension = eVar.f2398x0.getResources().getDimension(i10);
            if (eVar.f2394t0 != dimension) {
                eVar.f2394t0 = dimension;
                eVar.invalidateSelf();
                eVar.J();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f) {
        super.setTextSize(i10, f);
        e eVar = this.f1203j;
        if (eVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i10, f, getResources().getDisplayMetrics());
            f0 f0Var = eVar.D0;
            g gVar = f0Var.g;
            if (gVar != null) {
                gVar.l = fApplyDimension;
                f0Var.f3214a.setTextSize(fApplyDimension);
                eVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        e eVar = this.f1203j;
        if (eVar == null || eVar.f2393s0 == f) {
            return;
        }
        eVar.f2393s0 = f;
        eVar.invalidateSelf();
        eVar.J();
    }

    public void setTextStartPaddingResource(@DimenRes int i10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            float dimension = eVar.f2398x0.getResources().getDimension(i10);
            if (eVar.f2393s0 != dimension) {
                eVar.f2393s0 = dimension;
                eVar.invalidateSelf();
                eVar.J();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.c0(z10);
        }
        e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        float dimension;
        int resourceId;
        int i11 = C;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1213z = new Rect();
        this.A = new RectF();
        this.B = new b(this, 0);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                                    Log.w("Chip", "Chip text must be vertically center and start aligned");
                                }
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        e eVar = new e(context2, attributeSet, i10);
        TypedArray typedArrayD = i0.d(eVar.f2398x0, attributeSet, R$styleable.Chip, i10, i11, new int[0]);
        eVar.X0 = typedArrayD.hasValue(R$styleable.Chip_shapeAppearance);
        int i12 = R$styleable.Chip_chipSurfaceColor;
        Context context3 = eVar.f2398x0;
        ColorStateList colorStateListA = x2.d.a(context3, typedArrayD, i12);
        if (eVar.Q != colorStateListA) {
            eVar.Q = colorStateListA;
            eVar.onStateChange(eVar.getState());
        }
        ColorStateList colorStateListA2 = x2.d.a(context3, typedArrayD, R$styleable.Chip_chipBackgroundColor);
        if (eVar.R != colorStateListA2) {
            eVar.R = colorStateListA2;
            eVar.onStateChange(eVar.getState());
        }
        float dimension2 = typedArrayD.getDimension(R$styleable.Chip_chipMinHeight, 0.0f);
        if (eVar.S != dimension2) {
            eVar.S = dimension2;
            eVar.invalidateSelf();
            eVar.J();
        }
        if (typedArrayD.hasValue(R$styleable.Chip_chipCornerRadius)) {
            eVar.P(typedArrayD.getDimension(R$styleable.Chip_chipCornerRadius, 0.0f));
        }
        eVar.U(x2.d.a(context3, typedArrayD, R$styleable.Chip_chipStrokeColor));
        eVar.V(typedArrayD.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        eVar.f0(x2.d.a(context3, typedArrayD, R$styleable.Chip_rippleColor));
        String text = typedArrayD.getText(R$styleable.Chip_android_text);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(eVar.X, text);
        f0 f0Var = eVar.D0;
        if (!zEquals) {
            eVar.X = text;
            f0Var.e = true;
            eVar.invalidateSelf();
            eVar.J();
        }
        int i13 = R$styleable.Chip_android_textAppearance;
        g gVar = (!typedArrayD.hasValue(i13) || (resourceId = typedArrayD.getResourceId(i13, 0)) == 0) ? null : new g(context3, resourceId);
        gVar.l = typedArrayD.getDimension(R$styleable.Chip_android_textSize, gVar.l);
        f0Var.b(gVar, context3);
        int i14 = typedArrayD.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i14 == 1) {
            eVar.U0 = TextUtils.TruncateAt.START;
        } else if (i14 == 2) {
            eVar.U0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i14 == 3) {
            eVar.U0 = TextUtils.TruncateAt.END;
        }
        eVar.T(typedArrayD.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            eVar.T(typedArrayD.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        eVar.Q(x2.d.c(context3, typedArrayD, R$styleable.Chip_chipIcon));
        if (typedArrayD.hasValue(R$styleable.Chip_chipIconTint)) {
            eVar.S(x2.d.a(context3, typedArrayD, R$styleable.Chip_chipIconTint));
        }
        eVar.R(typedArrayD.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        eVar.c0(typedArrayD.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            eVar.c0(typedArrayD.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        eVar.W(x2.d.c(context3, typedArrayD, R$styleable.Chip_closeIcon));
        eVar.b0(x2.d.a(context3, typedArrayD, R$styleable.Chip_closeIconTint));
        eVar.Y(typedArrayD.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        eVar.L(typedArrayD.getBoolean(R$styleable.Chip_android_checkable, false));
        eVar.O(typedArrayD.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            eVar.O(typedArrayD.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        eVar.M(x2.d.c(context3, typedArrayD, R$styleable.Chip_checkedIcon));
        if (typedArrayD.hasValue(R$styleable.Chip_checkedIconTint)) {
            eVar.N(x2.d.a(context3, typedArrayD, R$styleable.Chip_checkedIconTint));
        }
        eVar.f2388n0 = h.a(context3, typedArrayD, R$styleable.Chip_showMotionSpec);
        eVar.f2389o0 = h.a(context3, typedArrayD, R$styleable.Chip_hideMotionSpec);
        float dimension3 = typedArrayD.getDimension(R$styleable.Chip_chipStartPadding, 0.0f);
        if (eVar.f2390p0 != dimension3) {
            eVar.f2390p0 = dimension3;
            eVar.invalidateSelf();
            eVar.J();
        }
        eVar.e0(typedArrayD.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        eVar.d0(typedArrayD.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        float dimension4 = typedArrayD.getDimension(R$styleable.Chip_textStartPadding, 0.0f);
        if (eVar.f2393s0 != dimension4) {
            eVar.f2393s0 = dimension4;
            eVar.invalidateSelf();
            eVar.J();
        }
        float dimension5 = typedArrayD.getDimension(R$styleable.Chip_textEndPadding, 0.0f);
        if (eVar.f2394t0 != dimension5) {
            eVar.f2394t0 = dimension5;
            eVar.invalidateSelf();
            eVar.J();
        }
        eVar.Z(typedArrayD.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        eVar.X(typedArrayD.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        float dimension6 = typedArrayD.getDimension(R$styleable.Chip_chipEndPadding, 0.0f);
        if (eVar.f2397w0 != dimension6) {
            eVar.f2397w0 = dimension6;
            eVar.invalidateSelf();
            eVar.J();
        }
        eVar.W0 = typedArrayD.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE);
        typedArrayD.recycle();
        int[] iArr = R$styleable.Chip;
        i0.a(context2, attributeSet, i10, i11);
        i0.b(context2, attributeSet, iArr, i10, i11, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        this.f1207t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Chip_ensureMinTouchTargetSize, false);
        int i15 = R$attr.minTouchTargetSize;
        int i16 = R$dimen.mtrl_min_touch_target_size;
        TypedValue typedValueA = x2.c.a(context2, i15);
        if (typedValueA != null && typedValueA.type == 5) {
            dimension = typedValueA.getDimension(context2.getResources().getDisplayMetrics());
        } else {
            dimension = context2.getResources().getDimension(i16);
        }
        this.f1209v = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(R$styleable.Chip_chipMinTouchTargetSize, (int) dimension));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(eVar);
        eVar.q(getElevation());
        int[] iArr2 = R$styleable.Chip;
        i0.a(context2, attributeSet, i10, i11);
        i0.b(context2, attributeSet, iArr2, i10, i11, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr2, i10, i11);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(R$styleable.Chip_shapeAppearance);
        typedArrayObtainStyledAttributes2.recycle();
        this.f1211x = new c(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new w(this, 3));
        }
        setChecked(this.p);
        setText(eVar.X);
        setEllipsize(eVar.U0);
        h();
        if (!this.f1203j.V0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f1207t) {
            setMinHeight(this.f1209v);
        }
        this.f1208u = getLayoutDirection();
        super.setOnCheckedChangeListener(new j2.a(this, 0));
    }

    public void setCheckedIconVisible(boolean z10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.O(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        e eVar = this.f1203j;
        if (eVar != null) {
            eVar.T(z10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        e eVar = this.f1203j;
        if (eVar != null) {
            Context context2 = eVar.f2398x0;
            eVar.D0.b(new g(context2, i10), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        e eVar = this.f1203j;
        if (eVar != null) {
            Context context = eVar.f2398x0;
            eVar.D0.b(new g(context, i10), context);
        }
        h();
    }
}
