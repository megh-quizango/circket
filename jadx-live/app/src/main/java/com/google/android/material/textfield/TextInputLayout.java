package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.compose.foundation.b;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import b3.i;
import b3.l;
import b3.n;
import com.facebook.shimmer.e;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.datepicker.j;
import com.google.android.material.internal.CheckableImageButton;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ea.f0;
import g3.a0;
import g3.b0;
import g3.f;
import g3.g;
import g3.h;
import g3.p;
import g3.s;
import g3.t;
import g3.w;
import g3.y;
import g3.z;
import java.util.Iterator;
import java.util.LinkedHashSet;
import s2.c;
import s2.c0;
import s2.i0;
import x2.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int M0 = R$style.Widget_Design_TextInputLayout;
    public static final int[][] N0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public int A;
    public int A0;
    public CharSequence B;
    public int B0;
    public boolean C;
    public int C0;
    public AppCompatTextView D;
    public int D0;
    public ColorStateList E;
    public boolean E0;
    public int F;
    public final c F0;
    public Fade G;
    public boolean G0;
    public Fade H;
    public boolean H0;
    public ColorStateList I;
    public ValueAnimator I0;
    public ColorStateList J;
    public boolean J0;
    public ColorStateList K;
    public boolean K0;
    public ColorStateList L;
    public boolean L0;
    public boolean M;
    public CharSequence N;
    public boolean O;
    public i P;
    public i Q;
    public StateListDrawable R;
    public boolean S;
    public i T;
    public i U;
    public n V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f1371a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1372b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1373c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f1374d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f1375e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f1376f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1377g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f1378h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final Rect f1379i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FrameLayout f1380j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Rect f1381j0;
    public final y k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final RectF f1382k0;
    public final p l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Typeface f1383l0;
    public final int m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ColorDrawable f1384m0;
    public EditText n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f1385n0;
    public CharSequence o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final LinkedHashSet f1386o0;
    public int p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ColorDrawable f1387p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1388q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f1389q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1390r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Drawable f1391r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1392s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ColorStateList f1393s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t f1394t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ColorStateList f1395t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1396u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1397u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1398v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f1399v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1400w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1401w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b0 f1402x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f1403x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AppCompatTextView f1404y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f1405y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1406z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f1407z0;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextInputLayout f1408a;

        public a(@NonNull TextInputLayout textInputLayout) {
            this.f1408a = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            TextInputLayout textInputLayout = this.f1408a;
            EditText editText = textInputLayout.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean z10 = textInputLayout.E0;
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            y yVar = textInputLayout.k;
            View view2 = yVar.k;
            if (view2.getVisibility() == 0) {
                accessibilityNodeInfoCompat.setLabelFor(view2);
                accessibilityNodeInfoCompat.setTraversalAfter(view2);
            } else {
                accessibilityNodeInfoCompat.setTraversalAfter(yVar.m);
            }
            if (!zIsEmpty) {
                accessibilityNodeInfoCompat.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                accessibilityNodeInfoCompat.setText(string);
                if (!z10 && placeholderText != null) {
                    accessibilityNodeInfoCompat.setText(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                accessibilityNodeInfoCompat.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    accessibilityNodeInfoCompat.setHintText(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    accessibilityNodeInfoCompat.setText(string);
                }
                accessibilityNodeInfoCompat.setShowingHintText(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfoCompat.setMaxTextLength(counterMaxLength);
            if (z11) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfoCompat.setError(error);
            }
            View view3 = textInputLayout.f1394t.f2163y;
            if (view3 != null) {
                accessibilityNodeInfoCompat.setLabelFor(view3);
            }
            textInputLayout.l.b().m(accessibilityNodeInfoCompat);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.f1408a.l.b().n(accessibilityEvent);
        }
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.n;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.P;
        }
        int iB = m2.a.b(this.n, androidx.appcompat.R.attr.colorControlHighlight);
        int i10 = this.f1372b0;
        int[][] iArr = N0;
        if (i10 != 2) {
            if (i10 != 1) {
                return null;
            }
            i iVar = this.P;
            int i11 = this.f1378h0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{m2.a.d(0.1f, iB, i11), i11}), iVar, iVar);
        }
        Context context = getContext();
        i iVar2 = this.P;
        TypedValue typedValueC = x2.c.c(context, R$attr.colorSurface, "TextInputLayout");
        int i12 = typedValueC.resourceId;
        int color = i12 != 0 ? ContextCompat.getColor(context, i12) : typedValueC.data;
        i iVar3 = new i(iVar2.k.f861a);
        int iD = m2.a.d(0.1f, iB, color);
        iVar3.r(new ColorStateList(iArr, new int[]{iD, 0}));
        iVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iD, color});
        i iVar4 = new i(iVar2.k.f861a);
        iVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, iVar3, iVar4), iVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.R == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.R = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.R.addState(new int[0], h(false));
        }
        return this.R;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.Q == null) {
            this.Q = h(true);
        }
        return this.Q;
    }

    public static void m(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                m((ViewGroup) childAt, z10);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.n != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.n = editText;
        int i10 = this.p;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f1390r);
        }
        int i11 = this.f1388q;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f1392s);
        }
        this.S = false;
        k();
        setTextInputAccessibilityDelegate(new a(this));
        Typeface typeface = this.n.getTypeface();
        c cVar = this.F0;
        boolean zT = cVar.t(typeface);
        boolean z10 = cVar.z(typeface);
        if (zT || z10) {
            cVar.l(false);
        }
        cVar.y(this.n.getTextSize());
        float letterSpacing = this.n.getLetterSpacing();
        if (cVar.f3182h0 != letterSpacing) {
            cVar.f3182h0 = letterSpacing;
            cVar.l(false);
        }
        int gravity = this.n.getGravity();
        cVar.s((gravity & (-113)) | 48);
        cVar.x(gravity);
        this.D0 = editText.getMinimumHeight();
        this.n.addTextChangedListener(new a0(this, editText));
        if (this.f1393s0 == null) {
            this.f1393s0 = this.n.getHintTextColors();
        }
        if (this.M) {
            if (TextUtils.isEmpty(this.N)) {
                CharSequence hint = this.n.getHint();
                this.o = hint;
                setHint(hint);
                this.n.setHint((CharSequence) null);
            }
            this.O = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        if (this.f1404y != null) {
            p(this.n.getText());
        }
        t();
        this.f1394t.b();
        this.k.bringToFront();
        p pVar = this.l;
        pVar.bringToFront();
        Iterator it = this.f1386o0.iterator();
        while (it.hasNext()) {
            ((g3.n) it.next()).a(this);
        }
        pVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.N)) {
            return;
        }
        this.N = charSequence;
        this.F0.B(charSequence);
        if (this.E0) {
            return;
        }
        l();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.C == z10) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView = this.D;
            if (appCompatTextView != null) {
                this.f1380j.addView(appCompatTextView);
                this.D.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.D;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.D = null;
        }
        this.C = z10;
    }

    public final void a() {
        if (this.n == null || this.f1372b0 != 1) {
            return;
        }
        if (getHintMaxLines() != 1) {
            EditText editText = this.n;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.F0.g() + this.m), this.n.getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
        } else if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
            EditText editText2 = this.n;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), this.n.getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (d.e(getContext())) {
            EditText editText3 = this.n;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), this.n.getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f1380j;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        v();
        setEditText((EditText) view);
    }

    public final void b(float f) {
        c cVar = this.F0;
        if (cVar.b == f) {
            return;
        }
        if (this.I0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.I0 = valueAnimator;
            valueAnimator.setInterpolator(p9.a.H(getContext(), R$attr.motionEasingEmphasizedInterpolator, y1.a.b));
            this.I0.setDuration(p9.a.G(getContext(), R$attr.motionDurationMedium4, 167));
            this.I0.addUpdateListener(new e(this, 3));
        }
        this.I0.setFloatValues(cVar.b, f);
        this.I0.start();
    }

    public final void c() {
        int i10;
        int i11;
        i iVar = this.P;
        if (iVar == null) {
            return;
        }
        n nVar = iVar.k.f861a;
        n nVar2 = this.V;
        if (nVar != nVar2) {
            iVar.setShapeAppearanceModel(nVar2);
        }
        if (this.f1372b0 == 2 && (i10 = this.f1374d0) > -1 && (i11 = this.f1377g0) != 0) {
            i iVar2 = this.P;
            iVar2.k.k = i10;
            iVar2.invalidateSelf();
            iVar2.x(ColorStateList.valueOf(i11));
        }
        int iCompositeColors = this.f1378h0;
        if (this.f1372b0 == 1) {
            iCompositeColors = ColorUtils.compositeColors(this.f1378h0, m2.a.a(getContext(), R$attr.colorSurface, 0));
        }
        this.f1378h0 = iCompositeColors;
        this.P.r(ColorStateList.valueOf(iCompositeColors));
        i iVar3 = this.T;
        if (iVar3 != null && this.U != null) {
            if (this.f1374d0 > -1 && this.f1377g0 != 0) {
                iVar3.r(this.n.isFocused() ? ColorStateList.valueOf(this.f1397u0) : ColorStateList.valueOf(this.f1377g0));
                this.U.r(ColorStateList.valueOf(this.f1377g0));
            }
            invalidate();
        }
        u();
    }

    public final Rect d(Rect rect) {
        if (this.n == null) {
            throw new IllegalStateException();
        }
        boolean z10 = getLayoutDirection() == 1;
        int i10 = rect.bottom;
        Rect rect2 = this.f1381j0;
        rect2.bottom = i10;
        int i11 = this.f1372b0;
        if (i11 == 1) {
            rect2.left = i(rect.left, z10);
            rect2.top = rect.top + this.f1373c0;
            rect2.right = j(rect.right, z10);
            return rect2;
        }
        if (i11 != 2) {
            rect2.left = i(rect.left, z10);
            rect2.top = getPaddingTop();
            rect2.right = j(rect.right, z10);
            return rect2;
        }
        rect2.left = this.n.getPaddingLeft() + rect.left;
        rect2.top = rect.top - e();
        rect2.right = rect.right - this.n.getPaddingRight();
        return rect2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.n;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.o != null) {
            boolean z10 = this.O;
            this.O = false;
            CharSequence hint = editText.getHint();
            this.n.setHint(this.o);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.n.setHint(hint);
                this.O = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        FrameLayout frameLayout = this.f1380j;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i11 = 0; i11 < frameLayout.getChildCount(); i11++) {
            View childAt = frameLayout.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.n) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.K0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.K0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        i iVar;
        super.draw(canvas);
        boolean z10 = this.M;
        c cVar = this.F0;
        if (z10) {
            cVar.f(canvas);
        }
        if (this.U == null || (iVar = this.T) == null) {
            return;
        }
        iVar.draw(canvas);
        if (this.n.isFocused()) {
            Rect bounds = this.U.getBounds();
            Rect bounds2 = this.T.getBounds();
            float f = cVar.b;
            int iCenterX = bounds2.centerX();
            bounds.left = y1.a.c(iCenterX, bounds2.left, f);
            bounds.right = y1.a.c(iCenterX, bounds2.right, f);
            this.U.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.J0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.J0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            s2.c r3 = r4.F0
            if (r3 == 0) goto L2f
            r3.S = r1
            android.content.res.ColorStateList r1 = r3.p
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.o
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.l(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.n
            if (r3 == 0) goto L45
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L41
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L41
            goto L42
        L41:
            r0 = r2
        L42:
            r4.w(r0, r2)
        L45:
            r4.t()
            r4.z()
            if (r1 == 0) goto L50
            r4.invalidate()
        L50:
            r4.J0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final int e() {
        if (this.M) {
            int i10 = this.f1372b0;
            c cVar = this.F0;
            if (i10 == 0) {
                return (int) cVar.g();
            }
            if (i10 == 2) {
                if (getHintMaxLines() == 1) {
                    return (int) (cVar.g() / 2.0f);
                }
                float fG = cVar.g();
                TextPaint textPaint = cVar.V;
                textPaint.setTextSize(cVar.n);
                textPaint.setTypeface(cVar.f3206x);
                textPaint.setLetterSpacing(cVar.f3181g0);
                return Math.max(0, (int) (fG - ((-textPaint.ascent()) / 2.0f)));
            }
        }
        return 0;
    }

    public final Fade f() {
        Fade fade = new Fade();
        fade.setDuration(p9.a.G(getContext(), R$attr.motionDurationShort2, 87));
        fade.setInterpolator(p9.a.H(getContext(), R$attr.motionEasingLinearInterpolator, y1.a.f4019a));
        return fade;
    }

    public final boolean g() {
        return this.M && !TextUtils.isEmpty(this.N) && (this.P instanceof h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.n;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public i getBoxBackground() {
        int i10 = this.f1372b0;
        if (i10 == 1 || i10 == 2) {
            return this.P;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f1378h0;
    }

    public int getBoxBackgroundMode() {
        return this.f1372b0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f1373c0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f1382k0;
        return layoutDirection == 1 ? this.V.h.a(rectF) : this.V.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f1382k0;
        return layoutDirection == 1 ? this.V.g.a(rectF) : this.V.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f1382k0;
        return layoutDirection == 1 ? this.V.e.a(rectF) : this.V.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        int layoutDirection = getLayoutDirection();
        RectF rectF = this.f1382k0;
        return layoutDirection == 1 ? this.V.f.a(rectF) : this.V.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f1401w0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f1403x0;
    }

    public int getBoxStrokeWidth() {
        return this.f1375e0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f1376f0;
    }

    public int getCounterMaxLength() {
        return this.f1398v;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f1396u && this.f1400w && (appCompatTextView = this.f1404y) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.J;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.I;
    }

    @Nullable
    @RequiresApi(29)
    public ColorStateList getCursorColor() {
        return this.K;
    }

    @Nullable
    @RequiresApi(29)
    public ColorStateList getCursorErrorColor() {
        return this.L;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f1393s0;
    }

    @Nullable
    public EditText getEditText() {
        return this.n;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.l.p.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.l.p.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.l.f2144v;
    }

    public int getEndIconMode() {
        return this.l.f2140r;
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.l.f2145w;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.l.p;
    }

    @Nullable
    public CharSequence getError() {
        t tVar = this.f1394t;
        if (tVar.f2155q) {
            return tVar.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f1394t.f2158t;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.f1394t.f2157s;
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f1394t.f2156r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.l.l.getDrawable();
    }

    @Nullable
    public CharSequence getHelperText() {
        t tVar = this.f1394t;
        if (tVar.f2162x) {
            return tVar.f2161w;
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f1394t.f2163y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public CharSequence getHint() {
        if (this.M) {
            return this.N;
        }
        return null;
    }

    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        return this.F0.g();
    }

    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        c cVar = this.F0;
        return cVar.h(cVar.p);
    }

    public int getHintMaxLines() {
        return this.F0.f3191o0;
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f1395t0;
    }

    @NonNull
    public b0 getLengthCounter() {
        return this.f1402x;
    }

    public int getMaxEms() {
        return this.f1388q;
    }

    @Px
    public int getMaxWidth() {
        return this.f1392s;
    }

    public int getMinEms() {
        return this.p;
    }

    @Px
    public int getMinWidth() {
        return this.f1390r;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.l.p.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.l.p.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.C) {
            return this.B;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.F;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.E;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.k.l;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.k.k.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.k.k;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.V;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.k.m.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.k.m.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.k.p;
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.k.f2170q;
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.l.f2147y;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.l.f2148z.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.l.f2148z;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f1383l0;
    }

    public final i h(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        float f = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.n;
        float popupElevation = editText instanceof w ? ((w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(R$dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        l lVar = n.m;
        n.a aVar = new n.a();
        aVar.f(f);
        aVar.g(f);
        aVar.d(dimensionPixelOffset);
        aVar.e(dimensionPixelOffset);
        n nVarA = aVar.a();
        EditText editText2 = this.n;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof w ? ((w) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = i.O;
            TypedValue typedValueC = x2.c.c(context, R$attr.colorSurface, i.class.getSimpleName());
            int i10 = typedValueC.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i10 != 0 ? ContextCompat.getColor(context, i10) : typedValueC.data);
        }
        i iVar = new i();
        iVar.n(context);
        iVar.r(dropDownBackgroundTintList);
        iVar.q(popupElevation);
        iVar.setShapeAppearanceModel(nVarA);
        i.a aVar2 = iVar.k;
        if (aVar2.h == null) {
            aVar2.h = new Rect();
        }
        iVar.k.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        iVar.invalidateSelf();
        return iVar;
    }

    public final int i(int i10, boolean z10) {
        return ((z10 || getPrefixText() == null) ? (!z10 || getSuffixText() == null) ? this.n.getCompoundPaddingLeft() : this.l.c() : this.k.a()) + i10;
    }

    public final int j(int i10, boolean z10) {
        return i10 - ((z10 || getSuffixText() == null) ? (!z10 || getPrefixText() == null) ? this.n.getCompoundPaddingRight() : this.k.a() : this.l.c());
    }

    public final void k() {
        int i10 = this.f1372b0;
        if (i10 == 0) {
            this.P = null;
            this.T = null;
            this.U = null;
        } else if (i10 == 1) {
            this.P = new i(this.V);
            this.T = new i();
            this.U = new i();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(b.u(new StringBuilder(), " is illegal; only @BoxBackgroundMode constants are supported.", this.f1372b0));
            }
            if (!this.M || (this.P instanceof h)) {
                this.P = new i(this.V);
            } else {
                n nVar = this.V;
                int i11 = h.R;
                if (nVar == null) {
                    nVar = new n();
                }
                f fVar = new f(nVar, new RectF());
                g gVar = new g(fVar);
                gVar.Q = fVar;
                this.P = gVar;
            }
            this.T = null;
            this.U = null;
        }
        u();
        z();
        if (this.f1372b0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f1373c0 = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (d.e(getContext())) {
                this.f1373c0 = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        a();
        if (this.f1372b0 != 0) {
            v();
        }
        EditText editText = this.n;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i12 = this.f1372b0;
                if (i12 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i12 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.l():void");
    }

    public final void n(AppCompatTextView appCompatTextView, int i10) {
        try {
            TextViewCompat.setTextAppearance(appCompatTextView, i10);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        TextViewCompat.setTextAppearance(appCompatTextView, androidx.appcompat.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(ContextCompat.getColor(getContext(), R$color.design_error));
    }

    public final boolean o() {
        t tVar = this.f1394t;
        return (tVar.o != 1 || tVar.f2156r == null || TextUtils.isEmpty(tVar.p)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.F0.k(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        p pVar = this.l;
        pVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z10 = false;
        this.L0 = false;
        if (this.n != null && this.n.getMeasuredHeight() < (iMax = Math.max(pVar.getMeasuredHeight(), this.k.getMeasuredHeight()))) {
            this.n.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zS = s();
        if (z10 || zS) {
            this.n.post(new androidx.compose.material.ripple.a(this, 19));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float fI;
        int i14;
        int compoundPaddingTop;
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.n;
        if (editText != null) {
            Rect rect = this.f1379i0;
            s2.d.a(this, editText, rect);
            i iVar = this.T;
            if (iVar != null) {
                int i15 = rect.bottom;
                iVar.setBounds(rect.left, i15 - this.f1375e0, rect.right, i15);
            }
            i iVar2 = this.U;
            if (iVar2 != null) {
                int i16 = rect.bottom;
                iVar2.setBounds(rect.left, i16 - this.f1376f0, rect.right, i16);
            }
            if (this.M) {
                float textSize = this.n.getTextSize();
                c cVar = this.F0;
                cVar.y(textSize);
                TextPaint textPaint = cVar.V;
                int gravity = this.n.getGravity();
                cVar.s((gravity & (-113)) | 48);
                cVar.x(gravity);
                Rect rectD = d(rect);
                cVar.o(rectD.left, rectD.top, rectD.right, rectD.bottom);
                if (this.n == null) {
                    throw new IllegalStateException();
                }
                if (getHintMaxLines() == 1) {
                    textPaint.setTextSize(cVar.m);
                    textPaint.setTypeface(cVar.A);
                    textPaint.setLetterSpacing(cVar.f3182h0);
                    fI = -textPaint.ascent();
                } else {
                    fI = cVar.i() * cVar.f3193q;
                }
                int compoundPaddingLeft = this.n.getCompoundPaddingLeft() + rect.left;
                Rect rect2 = this.f1381j0;
                rect2.left = compoundPaddingLeft;
                if (this.f1372b0 != 1 || this.n.getMinLines() > 1) {
                    if (this.f1372b0 != 0 || getHintMaxLines() == 1) {
                        i14 = 0;
                    } else {
                        textPaint.setTextSize(cVar.m);
                        textPaint.setTypeface(cVar.A);
                        textPaint.setLetterSpacing(cVar.f3182h0);
                        i14 = (int) ((-textPaint.ascent()) / 2.0f);
                    }
                    compoundPaddingTop = (this.n.getCompoundPaddingTop() + rect.top) - i14;
                } else {
                    compoundPaddingTop = (int) (rect.centerY() - (fI / 2.0f));
                }
                rect2.top = compoundPaddingTop;
                rect2.right = rect.right - this.n.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f1372b0 != 1 || this.n.getMinLines() > 1) ? rect.bottom - this.n.getCompoundPaddingBottom() : (int) (rect2.top + fI);
                rect2.bottom = compoundPaddingBottom;
                cVar.u(rect2.left, rect2.top, rect2.right, compoundPaddingBottom, true);
                cVar.l(false);
                if (!g() || this.E0) {
                    return;
                }
                l();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        float f;
        EditText editText;
        super.onMeasure(i10, i11);
        boolean z10 = this.L0;
        p pVar = this.l;
        if (!z10) {
            pVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.L0 = true;
        }
        if (this.D != null && (editText = this.n) != null) {
            this.D.setGravity(editText.getGravity());
            this.D.setPadding(this.n.getCompoundPaddingLeft(), this.n.getCompoundPaddingTop(), this.n.getCompoundPaddingRight(), this.n.getCompoundPaddingBottom());
        }
        pVar.m();
        if (getHintMaxLines() == 1) {
            return;
        }
        int measuredWidth = (this.n.getMeasuredWidth() - this.n.getCompoundPaddingLeft()) - this.n.getCompoundPaddingRight();
        c cVar = this.F0;
        TextPaint textPaint = cVar.V;
        textPaint.setTextSize(cVar.n);
        textPaint.setTypeface(cVar.f3206x);
        textPaint.setLetterSpacing(cVar.f3181g0);
        float f8 = measuredWidth;
        cVar.f3200t0 = cVar.e(cVar.f3192p0, textPaint, cVar.H, (cVar.n / cVar.m) * f8, cVar.J).getHeight();
        textPaint.setTextSize(cVar.m);
        textPaint.setTypeface(cVar.A);
        textPaint.setLetterSpacing(cVar.f3182h0);
        cVar.f3202u0 = cVar.e(cVar.f3191o0, textPaint, cVar.H, f8, cVar.J).getHeight();
        EditText editText2 = this.n;
        Rect rect = this.f1379i0;
        s2.d.a(this, editText2, rect);
        Rect rectD = d(rect);
        cVar.o(rectD.left, rectD.top, rectD.right, rectD.bottom);
        v();
        a();
        if (this.n == null) {
            return;
        }
        int i12 = cVar.f3202u0;
        if (i12 != -1) {
            f = i12;
        } else {
            TextPaint textPaint2 = cVar.V;
            textPaint2.setTextSize(cVar.m);
            textPaint2.setTypeface(cVar.A);
            textPaint2.setLetterSpacing(cVar.f3182h0);
            f = -textPaint2.ascent();
        }
        if (this.B != null) {
            TextPaint textPaint3 = new TextPaint(TsExtractor.TS_STREAM_TYPE_AC3);
            textPaint3.set(this.D.getPaint());
            textPaint3.setTextSize(this.D.getTextSize());
            textPaint3.setTypeface(this.D.getTypeface());
            textPaint3.setLetterSpacing(this.D.getLetterSpacing());
            c0 c0Var = new c0(this.B, textPaint3, measuredWidth);
            c0Var.k = getLayoutDirection() == 1;
            c0Var.f3211j = true;
            float lineSpacingExtra = this.D.getLineSpacingExtra();
            float lineSpacingMultiplier = this.D.getLineSpacingMultiplier();
            c0Var.g = lineSpacingExtra;
            c0Var.h = lineSpacingMultiplier;
            c0Var.m = new androidx.activity.compose.b(this, 25);
            fG = (this.f1372b0 == 1 ? cVar.g() + this.f1373c0 + this.m : 0.0f) + c0Var.a().getHeight();
        }
        float fMax = Math.max(f, fG);
        if (this.n.getMeasuredHeight() < fMax) {
            this.n.setMinimumHeight(Math.round(fMax));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g3.c0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g3.c0 c0Var = (g3.c0) parcelable;
        super.onRestoreInstanceState(c0Var.getSuperState());
        setError(c0Var.f2124j);
        if (c0Var.k) {
            post(new com.bumptech.glide.n(this, 3));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.W) {
            b3.d dVar = this.V.e;
            RectF rectF = this.f1382k0;
            float fA = dVar.a(rectF);
            float fA2 = this.V.f.a(rectF);
            float fA3 = this.V.h.a(rectF);
            float fA4 = this.V.g.a(rectF);
            n nVar = this.V;
            b3.e eVar = nVar.f869a;
            b3.e eVar2 = nVar.b;
            b3.e eVar3 = nVar.d;
            b3.e eVar4 = nVar.c;
            n.a aVar = new n.a();
            aVar.f872a = eVar2;
            float fB = n.a.b(eVar2);
            if (fB != -1.0f) {
                aVar.f(fB);
            }
            aVar.b = eVar;
            float fB2 = n.a.b(eVar);
            if (fB2 != -1.0f) {
                aVar.g(fB2);
            }
            aVar.d = eVar4;
            float fB3 = n.a.b(eVar4);
            if (fB3 != -1.0f) {
                aVar.d(fB3);
            }
            aVar.c = eVar3;
            float fB4 = n.a.b(eVar3);
            if (fB4 != -1.0f) {
                aVar.e(fB4);
            }
            aVar.f(fA2);
            aVar.g(fA);
            aVar.d(fA4);
            aVar.e(fA3);
            n nVarA = aVar.a();
            this.W = z10;
            setShapeAppearanceModel(nVarA);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        g3.c0 c0Var = new g3.c0(super.onSaveInstanceState());
        if (o()) {
            c0Var.f2124j = getError();
        }
        p pVar = this.l;
        c0Var.k = pVar.f2140r != 0 && pVar.p.f1286j;
        return c0Var;
    }

    public final void p(Editable editable) {
        ((z) this.f1402x).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z10 = this.f1400w;
        int i10 = this.f1398v;
        if (i10 == -1) {
            this.f1404y.setText(String.valueOf(length));
            this.f1404y.setContentDescription(null);
            this.f1400w = false;
        } else {
            this.f1400w = length > i10;
            Context context = getContext();
            this.f1404y.setContentDescription(context.getString(this.f1400w ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f1398v)));
            if (z10 != this.f1400w) {
                q();
            }
            this.f1404y.setText(BidiFormatter.getInstance().unicodeWrap(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f1398v))));
        }
        if (this.n == null || z10 == this.f1400w) {
            return;
        }
        w(false, false);
        z();
        t();
    }

    public final void q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f1404y;
        if (appCompatTextView != null) {
            n(appCompatTextView, this.f1400w ? this.f1406z : this.A);
            if (!this.f1400w && (colorStateList2 = this.I) != null) {
                this.f1404y.setTextColor(colorStateList2);
            }
            if (!this.f1400w || (colorStateList = this.J) == null) {
                return;
            }
            this.f1404y.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r() {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.K
            if (r0 == 0) goto L5
            goto L25
        L5:
            android.content.Context r0 = r4.getContext()
            int r1 = androidx.appcompat.R.attr.colorControlActivated
            android.util.TypedValue r1 = x2.c.a(r0, r1)
            r2 = 0
            if (r1 != 0) goto L14
        L12:
            r0 = r2
            goto L25
        L14:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1d
            android.content.res.ColorStateList r0 = androidx.core.content.ContextCompat.getColorStateList(r0, r3)
            goto L25
        L1d:
            int r0 = r1.data
            if (r0 == 0) goto L12
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L25:
            android.widget.EditText r1 = r4.n
            if (r1 == 0) goto L54
            android.graphics.drawable.Drawable r1 = com.google.android.gms.internal.ads.a.f(r1)
            if (r1 != 0) goto L30
            goto L54
        L30:
            android.widget.EditText r1 = r4.n
            android.graphics.drawable.Drawable r1 = com.google.android.gms.internal.ads.a.f(r1)
            android.graphics.drawable.Drawable r1 = androidx.core.graphics.drawable.DrawableCompat.wrap(r1)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.o()
            if (r2 != 0) goto L4c
            androidx.appcompat.widget.AppCompatTextView r2 = r4.f1404y
            if (r2 == 0) goto L51
            boolean r2 = r4.f1400w
            if (r2 == 0) goto L51
        L4c:
            android.content.res.ColorStateList r2 = r4.L
            if (r2 == 0) goto L51
            r0 = r2
        L51:
            r1.setTintList(r0)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.r():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s() {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.s():boolean");
    }

    public void setBoxBackgroundColor(@ColorInt int i10) {
        if (this.f1378h0 != i10) {
            this.f1378h0 = i10;
            this.f1405y0 = i10;
            this.A0 = i10;
            this.B0 = i10;
            c();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i10) {
        setBoxBackgroundColor(ContextCompat.getColor(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f1405y0 = defaultColor;
        this.f1378h0 = defaultColor;
        this.f1407z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.A0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.B0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f1372b0) {
            return;
        }
        this.f1372b0 = i10;
        if (this.n != null) {
            k();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f1373c0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        n nVar = this.V;
        nVar.getClass();
        n.a aVar = new n.a(nVar);
        b3.d dVar = this.V.e;
        b3.e eVarC = com.bumptech.glide.d.C(i10);
        aVar.f872a = eVarC;
        float fB = n.a.b(eVarC);
        if (fB != -1.0f) {
            aVar.f(fB);
        }
        aVar.e = dVar;
        b3.d dVar2 = this.V.f;
        b3.e eVarC2 = com.bumptech.glide.d.C(i10);
        aVar.b = eVarC2;
        float fB2 = n.a.b(eVarC2);
        if (fB2 != -1.0f) {
            aVar.g(fB2);
        }
        aVar.f = dVar2;
        b3.d dVar3 = this.V.h;
        b3.e eVarC3 = com.bumptech.glide.d.C(i10);
        aVar.d = eVarC3;
        float fB3 = n.a.b(eVarC3);
        if (fB3 != -1.0f) {
            aVar.d(fB3);
        }
        aVar.h = dVar3;
        b3.d dVar4 = this.V.g;
        b3.e eVarC4 = com.bumptech.glide.d.C(i10);
        aVar.c = eVarC4;
        float fB4 = n.a.b(eVarC4);
        if (fB4 != -1.0f) {
            aVar.e(fB4);
        }
        aVar.g = dVar4;
        this.V = aVar.a();
        c();
    }

    public void setBoxStrokeColor(@ColorInt int i10) {
        if (this.f1401w0 != i10) {
            this.f1401w0 = i10;
            z();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f1397u0 = colorStateList.getDefaultColor();
            this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f1399v0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f1401w0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f1401w0 != colorStateList.getDefaultColor()) {
            this.f1401w0 = colorStateList.getDefaultColor();
        }
        z();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f1403x0 != colorStateList) {
            this.f1403x0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f1375e0 = i10;
        z();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f1376f0 = i10;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f1396u != z10) {
            t tVar = this.f1394t;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f1404y = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.f1383l0;
                if (typeface != null) {
                    this.f1404y.setTypeface(typeface);
                }
                this.f1404y.setMaxLines(1);
                tVar.a(this.f1404y, 2);
                ((ViewGroup.MarginLayoutParams) this.f1404y.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                q();
                if (this.f1404y != null) {
                    EditText editText = this.n;
                    p(editText != null ? editText.getText() : null);
                }
            } else {
                tVar.g(this.f1404y, 2);
                this.f1404y = null;
            }
            this.f1396u = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f1398v != i10) {
            if (i10 > 0) {
                this.f1398v = i10;
            } else {
                this.f1398v = -1;
            }
            if (!this.f1396u || this.f1404y == null) {
                return;
            }
            EditText editText = this.n;
            p(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f1406z != i10) {
            this.f1406z = i10;
            q();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            q();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.A != i10) {
            this.A = i10;
            q();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            q();
        }
    }

    @RequiresApi(29)
    public void setCursorColor(@Nullable ColorStateList colorStateList) {
        if (this.K != colorStateList) {
            this.K = colorStateList;
            r();
        }
    }

    @RequiresApi(29)
    public void setCursorErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            if (o() || (this.f1404y != null && this.f1400w)) {
                r();
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f1393s0 = colorStateList;
        this.f1395t0 = colorStateList;
        if (this.n != null) {
            w(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        m(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.l.p.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.l.p.setCheckable(z10);
    }

    public void setEndIconContentDescription(@StringRes int i10) {
        p pVar = this.l;
        CharSequence text = i10 != 0 ? pVar.getResources().getText(i10) : null;
        CheckableImageButton checkableImageButton = pVar.p;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(@DrawableRes int i10) {
        p pVar = this.l;
        Drawable drawable = i10 != 0 ? AppCompatResources.getDrawable(pVar.getContext(), i10) : null;
        TextInputLayout textInputLayout = pVar.f2138j;
        CheckableImageButton checkableImageButton = pVar.p;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            f0.f(textInputLayout, checkableImageButton, pVar.f2142t, pVar.f2143u);
            f0.T(textInputLayout, checkableImageButton, pVar.f2142t);
        }
    }

    public void setEndIconMinSize(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        p pVar = this.l;
        if (i10 < 0) {
            pVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != pVar.f2144v) {
            pVar.f2144v = i10;
            CheckableImageButton checkableImageButton = pVar.p;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
            CheckableImageButton checkableImageButton2 = pVar.l;
            checkableImageButton2.setMinimumWidth(i10);
            checkableImageButton2.setMinimumHeight(i10);
        }
    }

    public void setEndIconMode(int i10) {
        this.l.g(i10);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        p pVar = this.l;
        CheckableImageButton checkableImageButton = pVar.p;
        View.OnLongClickListener onLongClickListener = pVar.f2146x;
        checkableImageButton.setOnClickListener(onClickListener);
        f0.W(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        p pVar = this.l;
        pVar.f2146x = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.p;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        f0.W(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        p pVar = this.l;
        pVar.f2145w = scaleType;
        pVar.p.setScaleType(scaleType);
        pVar.l.setScaleType(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        p pVar = this.l;
        if (pVar.f2142t != colorStateList) {
            pVar.f2142t = colorStateList;
            f0.f(pVar.f2138j, pVar.p, colorStateList, pVar.f2143u);
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        p pVar = this.l;
        if (pVar.f2143u != mode) {
            pVar.f2143u = mode;
            f0.f(pVar.f2138j, pVar.p, pVar.f2142t, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        this.l.h(z10);
    }

    public void setError(@Nullable CharSequence charSequence) {
        t tVar = this.f1394t;
        if (!tVar.f2155q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            tVar.f();
            return;
        }
        tVar.c();
        tVar.p = charSequence;
        tVar.f2156r.setText(charSequence);
        int i10 = tVar.n;
        if (i10 != 1) {
            tVar.o = 1;
        }
        tVar.i(i10, tVar.o, tVar.h(tVar.f2156r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        t tVar = this.f1394t;
        tVar.f2158t = i10;
        AppCompatTextView appCompatTextView = tVar.f2156r;
        if (appCompatTextView != null) {
            appCompatTextView.setAccessibilityLiveRegion(i10);
        }
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        t tVar = this.f1394t;
        tVar.f2157s = charSequence;
        AppCompatTextView appCompatTextView = tVar.f2156r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        t tVar = this.f1394t;
        TextInputLayout textInputLayout = tVar.h;
        if (tVar.f2155q == z10) {
            return;
        }
        tVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(tVar.g);
            tVar.f2156r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            tVar.f2156r.setTextAlignment(5);
            Typeface typeface = tVar.B;
            if (typeface != null) {
                tVar.f2156r.setTypeface(typeface);
            }
            int i10 = tVar.f2159u;
            tVar.f2159u = i10;
            AppCompatTextView appCompatTextView2 = tVar.f2156r;
            if (appCompatTextView2 != null) {
                tVar.h.n(appCompatTextView2, i10);
            }
            ColorStateList colorStateList = tVar.f2160v;
            tVar.f2160v = colorStateList;
            AppCompatTextView appCompatTextView3 = tVar.f2156r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = tVar.f2157s;
            tVar.f2157s = charSequence;
            AppCompatTextView appCompatTextView4 = tVar.f2156r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i11 = tVar.f2158t;
            tVar.f2158t = i11;
            AppCompatTextView appCompatTextView5 = tVar.f2156r;
            if (appCompatTextView5 != null) {
                appCompatTextView5.setAccessibilityLiveRegion(i11);
            }
            tVar.f2156r.setVisibility(4);
            tVar.a(tVar.f2156r, 0);
        } else {
            tVar.f();
            tVar.g(tVar.f2156r, 0);
            tVar.f2156r = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        tVar.f2155q = z10;
    }

    public void setErrorIconDrawable(@DrawableRes int i10) {
        p pVar = this.l;
        pVar.i(i10 != 0 ? AppCompatResources.getDrawable(pVar.getContext(), i10) : null);
        f0.T(pVar.f2138j, pVar.l, pVar.m);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        p pVar = this.l;
        CheckableImageButton checkableImageButton = pVar.l;
        View.OnLongClickListener onLongClickListener = pVar.o;
        checkableImageButton.setOnClickListener(onClickListener);
        f0.W(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        p pVar = this.l;
        pVar.o = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.l;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        f0.W(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        p pVar = this.l;
        if (pVar.m != colorStateList) {
            pVar.m = colorStateList;
            f0.f(pVar.f2138j, pVar.l, colorStateList, pVar.n);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        p pVar = this.l;
        if (pVar.n != mode) {
            pVar.n = mode;
            f0.f(pVar.f2138j, pVar.l, pVar.m, mode);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i10) {
        t tVar = this.f1394t;
        tVar.f2159u = i10;
        AppCompatTextView appCompatTextView = tVar.f2156r;
        if (appCompatTextView != null) {
            tVar.h.n(appCompatTextView, i10);
        }
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        t tVar = this.f1394t;
        tVar.f2160v = colorStateList;
        AppCompatTextView appCompatTextView = tVar.f2156r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.G0 != z10) {
            this.G0 = z10;
            w(false, false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        t tVar = this.f1394t;
        if (zIsEmpty) {
            if (tVar.f2162x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!tVar.f2162x) {
            setHelperTextEnabled(true);
        }
        tVar.c();
        tVar.f2161w = charSequence;
        tVar.f2163y.setText(charSequence);
        int i10 = tVar.n;
        if (i10 != 2) {
            tVar.o = 2;
        }
        tVar.i(i10, tVar.o, tVar.h(tVar.f2163y, charSequence));
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        t tVar = this.f1394t;
        tVar.A = colorStateList;
        AppCompatTextView appCompatTextView = tVar.f2163y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        t tVar = this.f1394t;
        TextInputLayout textInputLayout = tVar.h;
        if (tVar.f2162x == z10) {
            return;
        }
        tVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(tVar.g);
            tVar.f2163y = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            tVar.f2163y.setTextAlignment(5);
            Typeface typeface = tVar.B;
            if (typeface != null) {
                tVar.f2163y.setTypeface(typeface);
            }
            tVar.f2163y.setVisibility(4);
            tVar.f2163y.setAccessibilityLiveRegion(1);
            int i10 = tVar.f2164z;
            tVar.f2164z = i10;
            AppCompatTextView appCompatTextView2 = tVar.f2163y;
            if (appCompatTextView2 != null) {
                TextViewCompat.setTextAppearance(appCompatTextView2, i10);
            }
            ColorStateList colorStateList = tVar.A;
            tVar.A = colorStateList;
            AppCompatTextView appCompatTextView3 = tVar.f2163y;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            tVar.a(tVar.f2163y, 1);
            tVar.f2163y.setAccessibilityDelegate(new s(tVar));
        } else {
            tVar.c();
            int i11 = tVar.n;
            if (i11 == 2) {
                tVar.o = 0;
            }
            tVar.i(i11, tVar.o, tVar.h(tVar.f2163y, ""));
            tVar.g(tVar.f2163y, 1);
            tVar.f2163y = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        tVar.f2162x = z10;
    }

    public void setHelperTextTextAppearance(@StyleRes int i10) {
        t tVar = this.f1394t;
        tVar.f2164z = i10;
        AppCompatTextView appCompatTextView = tVar.f2163y;
        if (appCompatTextView != null) {
            TextViewCompat.setTextAppearance(appCompatTextView, i10);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.M) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.H0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.M) {
            this.M = z10;
            if (z10) {
                CharSequence hint = this.n.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.N)) {
                        setHint(hint);
                    }
                    this.n.setHint((CharSequence) null);
                }
                this.O = true;
            } else {
                this.O = false;
                if (!TextUtils.isEmpty(this.N) && TextUtils.isEmpty(this.n.getHint())) {
                    this.n.setHint(this.N);
                }
                setHintInternal(null);
            }
            if (this.n != null) {
                v();
            }
        }
    }

    public void setHintMaxLines(int i10) {
        c cVar = this.F0;
        if (i10 != cVar.f3192p0) {
            cVar.f3192p0 = i10;
            cVar.l(false);
        }
        cVar.v(i10);
        requestLayout();
    }

    public void setHintTextAppearance(@StyleRes int i10) {
        c cVar = this.F0;
        cVar.q(i10);
        this.f1395t0 = cVar.p;
        if (this.n != null) {
            w(false, false);
            v();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f1395t0 != colorStateList) {
            if (this.f1393s0 == null) {
                this.F0.r(colorStateList);
            }
            this.f1395t0 = colorStateList;
            if (this.n != null) {
                w(false, false);
            }
        }
    }

    public void setLengthCounter(@NonNull b0 b0Var) {
        this.f1402x = b0Var;
    }

    public void setMaxEms(int i10) {
        this.f1388q = i10;
        EditText editText = this.n;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(@Px int i10) {
        this.f1392s = i10;
        EditText editText = this.n;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(@DimenRes int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.p = i10;
        EditText editText = this.n;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(@Px int i10) {
        this.f1390r = i10;
        EditText editText = this.n;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(@DimenRes int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i10) {
        p pVar = this.l;
        pVar.p.setContentDescription(i10 != 0 ? pVar.getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i10) {
        p pVar = this.l;
        pVar.p.setImageDrawable(i10 != 0 ? AppCompatResources.getDrawable(pVar.getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        p pVar = this.l;
        if (z10 && pVar.f2140r != 1) {
            pVar.g(1);
        } else if (z10) {
            pVar.getClass();
        } else {
            pVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        p pVar = this.l;
        pVar.f2142t = colorStateList;
        f0.f(pVar.f2138j, pVar.p, colorStateList, pVar.f2143u);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        p pVar = this.l;
        pVar.f2143u = mode;
        f0.f(pVar.f2138j, pVar.p, pVar.f2142t, mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.D == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.D = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            this.D.setImportantForAccessibility(1);
            this.D.setAccessibilityLiveRegion(1);
            Fade fadeF = f();
            this.G = fadeF;
            fadeF.setStartDelay(67L);
            this.H = f();
            setPlaceholderTextAppearance(this.F);
            setPlaceholderTextColor(this.E);
            ViewCompat.setAccessibilityDelegate(this.D, new j(3));
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.C) {
                setPlaceholderTextEnabled(true);
            }
            this.B = charSequence;
        }
        EditText editText = this.n;
        x(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(@StyleRes int i10) {
        this.F = i10;
        AppCompatTextView appCompatTextView = this.D;
        if (appCompatTextView != null) {
            TextViewCompat.setTextAppearance(appCompatTextView, i10);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            AppCompatTextView appCompatTextView = this.D;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        y yVar = this.k;
        yVar.getClass();
        yVar.l = TextUtils.isEmpty(charSequence) ? null : charSequence;
        yVar.k.setText(charSequence);
        yVar.e();
    }

    public void setPrefixTextAppearance(@StyleRes int i10) {
        TextViewCompat.setTextAppearance(this.k.k, i10);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.k.k.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        i iVar = this.P;
        if (iVar == null || iVar.k.f861a == nVar) {
            return;
        }
        this.V = nVar;
        c();
    }

    public void setStartIconCheckable(boolean z10) {
        this.k.m.setCheckable(z10);
    }

    public void setStartIconContentDescription(@StringRes int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i10) {
        setStartIconDrawable(i10 != 0 ? AppCompatResources.getDrawable(getContext(), i10) : null);
    }

    public void setStartIconMinSize(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        y yVar = this.k;
        if (i10 < 0) {
            yVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != yVar.p) {
            yVar.p = i10;
            CheckableImageButton checkableImageButton = yVar.m;
            checkableImageButton.setMinimumWidth(i10);
            checkableImageButton.setMinimumHeight(i10);
        }
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        y yVar = this.k;
        CheckableImageButton checkableImageButton = yVar.m;
        View.OnLongClickListener onLongClickListener = yVar.f2171r;
        checkableImageButton.setOnClickListener(onClickListener);
        f0.W(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        y yVar = this.k;
        yVar.f2171r = onLongClickListener;
        CheckableImageButton checkableImageButton = yVar.m;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        f0.W(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        y yVar = this.k;
        yVar.f2170q = scaleType;
        yVar.m.setScaleType(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        y yVar = this.k;
        if (yVar.n != colorStateList) {
            yVar.n = colorStateList;
            f0.f(yVar.f2169j, yVar.m, colorStateList, yVar.o);
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        y yVar = this.k;
        if (yVar.o != mode) {
            yVar.o = mode;
            f0.f(yVar.f2169j, yVar.m, yVar.n, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.k.c(z10);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        p pVar = this.l;
        pVar.getClass();
        pVar.f2147y = TextUtils.isEmpty(charSequence) ? null : charSequence;
        pVar.f2148z.setText(charSequence);
        pVar.n();
    }

    public void setSuffixTextAppearance(@StyleRes int i10) {
        TextViewCompat.setTextAppearance(this.l.f2148z, i10);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.l.f2148z.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable a aVar) {
        EditText editText = this.n;
        if (editText != null) {
            ViewCompat.setAccessibilityDelegate(editText, aVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f1383l0) {
            this.f1383l0 = typeface;
            c cVar = this.F0;
            boolean zT = cVar.t(typeface);
            boolean z10 = cVar.z(typeface);
            if (zT || z10) {
                cVar.l(false);
            }
            t tVar = this.f1394t;
            if (typeface != tVar.B) {
                tVar.B = typeface;
                AppCompatTextView appCompatTextView = tVar.f2156r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = tVar.f2163y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f1404y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.n;
        if (editText == null || this.f1372b0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (DrawableUtils.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        if (o()) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f1400w && (appCompatTextView = this.f1404y) != null) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            DrawableCompat.clearColorFilter(background);
            this.n.refreshDrawableState();
        }
    }

    public final void u() {
        EditText editText = this.n;
        if (editText == null || this.P == null) {
            return;
        }
        if ((this.S || editText.getBackground() == null) && this.f1372b0 != 0) {
            this.n.setBackground(getEditTextBoxBackground());
            this.S = true;
        }
    }

    public final void v() {
        if (this.f1372b0 != 1) {
            FrameLayout frameLayout = this.f1380j;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iE = e();
            if (iE != layoutParams.topMargin) {
                layoutParams.topMargin = iE;
                frameLayout.requestLayout();
            }
        }
    }

    public final void w(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.n;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.n;
        boolean z13 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f1393s0;
        c cVar = this.F0;
        if (colorStateList2 != null) {
            cVar.n(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f1393s0;
            cVar.n(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.C0) : this.C0));
        } else if (o()) {
            AppCompatTextView appCompatTextView2 = this.f1394t.f2156r;
            cVar.n(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.f1400w && (appCompatTextView = this.f1404y) != null) {
            cVar.n(appCompatTextView.getTextColors());
        } else if (z13 && (colorStateList = this.f1395t0) != null) {
            cVar.r(colorStateList);
        }
        p pVar = this.l;
        y yVar = this.k;
        if (z12 || !this.G0 || (isEnabled() && z13)) {
            if (z11 || this.E0) {
                ValueAnimator valueAnimator = this.I0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.I0.cancel();
                }
                if (z10 && this.H0) {
                    b(1.0f);
                } else {
                    cVar.A(1.0f);
                }
                this.E0 = false;
                if (g()) {
                    l();
                }
                EditText editText3 = this.n;
                x(editText3 != null ? editText3.getText() : null);
                yVar.f2172s = false;
                yVar.e();
                pVar.A = false;
                pVar.n();
                return;
            }
            return;
        }
        if (z11 || !this.E0) {
            ValueAnimator valueAnimator2 = this.I0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.I0.cancel();
            }
            if (z10 && this.H0) {
                b(0.0f);
            } else {
                cVar.A(0.0f);
            }
            if (g() && !((h) this.P).Q.f2127s.isEmpty() && g()) {
                ((h) this.P).C(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.E0 = true;
            AppCompatTextView appCompatTextView3 = this.D;
            if (appCompatTextView3 != null && this.C) {
                appCompatTextView3.setText((CharSequence) null);
                TransitionManager.beginDelayedTransition(this.f1380j, this.H);
                this.D.setVisibility(4);
            }
            yVar.f2172s = true;
            yVar.e();
            pVar.A = true;
            pVar.n();
        }
    }

    public final void x(Editable editable) {
        ((z) this.f1402x).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f1380j;
        if (length != 0 || this.E0) {
            AppCompatTextView appCompatTextView = this.D;
            if (appCompatTextView == null || !this.C) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            TransitionManager.beginDelayedTransition(frameLayout, this.H);
            this.D.setVisibility(4);
            return;
        }
        if (this.D == null || !this.C || TextUtils.isEmpty(this.B)) {
            return;
        }
        this.D.setText(this.B);
        TransitionManager.beginDelayedTransition(frameLayout, this.G);
        this.D.setVisibility(0);
        this.D.bringToFront();
    }

    public final void y(boolean z10, boolean z11) {
        int defaultColor = this.f1403x0.getDefaultColor();
        int colorForState = this.f1403x0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f1403x0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f1377g0 = colorForState2;
        } else if (z11) {
            this.f1377g0 = colorForState;
        } else {
            this.f1377g0 = defaultColor;
        }
    }

    public final void z() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.P == null || this.f1372b0 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.n) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.n) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f1377g0 = this.C0;
        } else if (o()) {
            if (this.f1403x0 != null) {
                y(z11, z10);
            } else {
                this.f1377g0 = getErrorCurrentTextColors();
            }
        } else if (!this.f1400w || (appCompatTextView = this.f1404y) == null) {
            if (z11) {
                this.f1377g0 = this.f1401w0;
            } else if (z10) {
                this.f1377g0 = this.f1399v0;
            } else {
                this.f1377g0 = this.f1397u0;
            }
        } else if (this.f1403x0 != null) {
            y(z11, z10);
        } else {
            this.f1377g0 = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        p pVar = this.l;
        TextInputLayout textInputLayout = pVar.f2138j;
        CheckableImageButton checkableImageButton = pVar.p;
        TextInputLayout textInputLayout2 = pVar.f2138j;
        pVar.l();
        f0.T(textInputLayout2, pVar.l, pVar.m);
        f0.T(textInputLayout2, checkableImageButton, pVar.f2142t);
        if (pVar.b() instanceof g3.l) {
            if (!textInputLayout.o() || checkableImageButton.getDrawable() == null) {
                f0.f(textInputLayout, checkableImageButton, pVar.f2142t, pVar.f2143u);
            } else {
                Drawable drawableMutate = DrawableCompat.wrap(checkableImageButton.getDrawable()).mutate();
                drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        y yVar = this.k;
        f0.T(yVar.f2169j, yVar.m, yVar.n);
        if (this.f1372b0 == 2) {
            int i10 = this.f1374d0;
            if (z11 && isEnabled()) {
                this.f1374d0 = this.f1376f0;
            } else {
                this.f1374d0 = this.f1375e0;
            }
            if (this.f1374d0 != i10 && g() && !this.E0) {
                if (g()) {
                    ((h) this.P).C(0.0f, 0.0f, 0.0f, 0.0f);
                }
                l();
            }
        }
        if (this.f1372b0 == 1) {
            if (!isEnabled()) {
                this.f1378h0 = this.f1407z0;
            } else if (z10 && !z11) {
                this.f1378h0 = this.B0;
            } else if (z11) {
                this.f1378h0 = this.A0;
            } else {
                this.f1378h0 = this.f1405y0;
            }
        }
        c();
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.k.m;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.k.b(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = M0;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.p = -1;
        this.f1388q = -1;
        this.f1390r = -1;
        this.f1392s = -1;
        this.f1394t = new t(this);
        this.f1402x = new z(0);
        this.f1379i0 = new Rect();
        this.f1381j0 = new Rect();
        this.f1382k0 = new RectF();
        this.f1386o0 = new LinkedHashSet();
        c cVar = new c(this);
        this.F0 = cVar;
        this.L0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f1380j = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = y1.a.f4019a;
        cVar.X = linearInterpolator;
        cVar.l(false);
        cVar.W = linearInterpolator;
        cVar.l(false);
        cVar.s(8388659);
        int[] iArr = R$styleable.TextInputLayout;
        int[] iArr2 = {R$styleable.TextInputLayout_counterTextAppearance, R$styleable.TextInputLayout_counterOverflowTextAppearance, R$styleable.TextInputLayout_errorTextAppearance, R$styleable.TextInputLayout_helperTextTextAppearance, R$styleable.TextInputLayout_hintTextAppearance};
        i0.a(context2, attributeSet, i10, i11);
        i0.b(context2, attributeSet, iArr, i10, i11, iArr2);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context2, attributeSet, iArr, i10, i11);
        y yVar = new y(this, tintTypedArrayObtainStyledAttributes);
        this.k = yVar;
        this.M = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_hintEnabled, true);
        setHint(tintTypedArrayObtainStyledAttributes.getText(R$styleable.TextInputLayout_android_hint));
        this.H0 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.G0 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_expandedHintEnabled, true);
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_android_minEms)) {
            setMinEms(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.TextInputLayout_android_minEms, -1));
        } else if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_android_minWidth)) {
            setMinWidth(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextInputLayout_android_minWidth, -1));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_android_maxEms)) {
            setMaxEms(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.TextInputLayout_android_maxEms, -1));
        } else if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextInputLayout_android_maxWidth, -1));
        }
        this.V = n.c(context2, attributeSet, i10, i11).a();
        this.f1371a0 = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.f1373c0 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.m = getResources().getDimensionPixelSize(R$dimen.m3_multiline_hint_filled_text_extra_space);
        this.f1375e0 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.f1376f0 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.f1374d0 = this.f1375e0;
        float dimension = tintTypedArrayObtainStyledAttributes.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float dimension2 = tintTypedArrayObtainStyledAttributes.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float dimension3 = tintTypedArrayObtainStyledAttributes.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float dimension4 = tintTypedArrayObtainStyledAttributes.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        n nVar = this.V;
        nVar.getClass();
        n.a aVar = new n.a(nVar);
        if (dimension >= 0.0f) {
            aVar.f(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVar.g(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVar.e(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVar.d(dimension4);
        }
        this.V = aVar.a();
        ColorStateList colorStateListB = d.b(context2, tintTypedArrayObtainStyledAttributes, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f1405y0 = defaultColor;
            this.f1378h0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f1407z0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.A0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.B0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.A0 = this.f1405y0;
                ColorStateList colorStateList = AppCompatResources.getColorStateList(context2, R$color.mtrl_filled_background_color);
                this.f1407z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.B0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f1378h0 = 0;
            this.f1405y0 = 0;
            this.f1407z0 = 0;
            this.A0 = 0;
            this.B0 = 0;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateList2 = tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_android_textColorHint);
            this.f1395t0 = colorStateList2;
            this.f1393s0 = colorStateList2;
        }
        ColorStateList colorStateListB2 = d.b(context2, tintTypedArrayObtainStyledAttributes, R$styleable.TextInputLayout_boxStrokeColor);
        this.f1401w0 = tintTypedArrayObtainStyledAttributes.getColor(R$styleable.TextInputLayout_boxStrokeColor, 0);
        this.f1397u0 = ContextCompat.getColor(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.C0 = ContextCompat.getColor(context2, R$color.mtrl_textinput_disabled_color);
        this.f1399v0 = ContextCompat.getColor(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(d.b(context2, tintTypedArrayObtainStyledAttributes, R$styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_hintTextAppearance, 0));
        }
        this.K = tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_cursorColor);
        this.L = tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_cursorErrorColor);
        int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_errorTextAppearance, 0);
        CharSequence text = tintTypedArrayObtainStyledAttributes.getText(R$styleable.TextInputLayout_errorContentDescription);
        int i12 = tintTypedArrayObtainStyledAttributes.getInt(R$styleable.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean z10 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_errorEnabled, false);
        int resourceId2 = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean z11 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence text2 = tintTypedArrayObtainStyledAttributes.getText(R$styleable.TextInputLayout_helperText);
        int resourceId3 = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence text3 = tintTypedArrayObtainStyledAttributes.getText(R$styleable.TextInputLayout_placeholderText);
        boolean z12 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.A = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_counterTextAppearance, 0);
        this.f1406z = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i12);
        setCounterOverflowTextAppearance(this.f1406z);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.A);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_errorTextColor));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_helperTextTextColor));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_hintTextColor));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_counterTextColor));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_counterOverflowTextColor));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.TextInputLayout_placeholderTextColor));
        }
        p pVar = new p(this, tintTypedArrayObtainStyledAttributes);
        this.l = pVar;
        boolean z13 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.TextInputLayout_android_enabled, true);
        setHintMaxLines(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.TextInputLayout_hintMaxLines, 1));
        tintTypedArrayObtainStyledAttributes.recycle();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
        frameLayout.addView(yVar);
        frameLayout.addView(pVar);
        addView(frameLayout);
        setEnabled(z13);
        setHelperTextEnabled(z11);
        setErrorEnabled(z10);
        setCounterEnabled(z12);
        setHelperText(text2);
    }

    public void setHint(@StringRes int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.l.p.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.l.p.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.l.i(drawable);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.l.p;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        p pVar = this.l;
        TextInputLayout textInputLayout = pVar.f2138j;
        CheckableImageButton checkableImageButton = pVar.p;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            f0.f(textInputLayout, checkableImageButton, pVar.f2142t, pVar.f2143u);
            f0.T(textInputLayout, checkableImageButton, pVar.f2142t);
        }
    }
}
