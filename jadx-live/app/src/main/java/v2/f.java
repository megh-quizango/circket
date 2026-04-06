package v2;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$string;
import com.google.android.material.internal.BaselineLayout;
import s0.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends FrameLayout implements i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int[] f3819s0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final m0 f3820t0 = new m0(6);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final e f3821u0 = new e(6);
    public final View A;
    public final FrameLayout B;
    public final ImageView C;
    public final BaselineLayout D;
    public final TextView E;
    public final TextView F;
    public final BaselineLayout G;
    public final TextView H;
    public final TextView I;
    public BaselineLayout J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public ColorStateList P;
    public boolean Q;
    public MenuItemImpl R;
    public ColorStateList S;
    public Drawable T;
    public Drawable U;
    public ValueAnimator V;
    public m0 W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f3822a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3823b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3824c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f3825d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3826e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3827f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3828g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f3829h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3830i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3831j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public a2.a f3832j0;
    public ColorStateList k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3833k0;
    public Drawable l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3834l0;
    public int m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3835m0;
    public int n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f3836n0;
    public int o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f3837o0;
    public int p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f3838p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3839q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f3840q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3841r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Rect f3842r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3846v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3847w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3848x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LinearLayout f3849y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinearLayout f3850z;

    public f(@NonNull Context context) {
        super(context);
        this.f3831j = false;
        this.K = -1;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.Q = false;
        this.W = f3820t0;
        this.f3822a0 = 0.0f;
        this.f3823b0 = false;
        this.f3824c0 = 0;
        this.f3825d0 = 0;
        this.f3826e0 = -2;
        this.f3827f0 = 0;
        this.f3828g0 = false;
        this.f3829h0 = 0;
        this.f3830i0 = 0;
        this.f3834l0 = 0;
        this.f3835m0 = 49;
        this.f3836n0 = false;
        this.f3837o0 = false;
        this.f3838p0 = false;
        this.f3840q0 = false;
        this.f3842r0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f3849y = (LinearLayout) findViewById(R$id.navigation_bar_item_content_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.navigation_bar_item_inner_content_container);
        this.f3850z = linearLayout;
        this.A = findViewById(R$id.navigation_bar_item_active_indicator_view);
        this.B = (FrameLayout) findViewById(R$id.navigation_bar_item_icon_container);
        this.C = (ImageView) findViewById(R$id.navigation_bar_item_icon_view);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(R$id.navigation_bar_item_labels_group);
        this.D = baselineLayout;
        TextView textView = (TextView) findViewById(R$id.navigation_bar_item_small_label_view);
        this.E = textView;
        TextView textView2 = (TextView) findViewById(R$id.navigation_bar_item_large_label_view);
        this.F = textView2;
        float dimension = getResources().getDimension(R$dimen.default_navigation_text_size);
        float dimension2 = getResources().getDimension(R$dimen.default_navigation_active_text_size);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext());
        this.G = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.G.setDuplicateParentStateEnabled(true);
        this.G.setMeasurePaddingFromBaseline(this.f3838p0);
        TextView textView3 = new TextView(getContext());
        this.H = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.H;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.H.setDuplicateParentStateEnabled(true);
        this.H.setIncludeFontPadding(false);
        this.H.setGravity(16);
        this.H.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.I = textView5;
        textView5.setMaxLines(1);
        this.I.setEllipsize(truncateAt);
        this.I.setDuplicateParentStateEnabled(true);
        this.I.setVisibility(4);
        this.I.setIncludeFontPadding(false);
        this.I.setGravity(16);
        this.I.setTextSize(dimension2);
        this.G.addView(this.H);
        this.G.addView(this.I);
        this.J = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.m = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.n = baselineLayout.getPaddingBottom();
        this.o = 0;
        this.p = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.H.setImportantForAccessibility(2);
        this.I.setImportantForAccessibility(2);
        setFocusable(true);
        a();
        this.f3827f0 = getResources().getDimensionPixelSize(R$dimen.m3_navigation_item_expanded_active_indicator_height_default);
        linearLayout.addOnLayoutChangeListener(new h2.a(this, 1));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof f) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconWidth() {
        a2.a aVar = this.f3832j0;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f3832j0.n.b.F.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.B.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.C.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i10, int i11, int i12) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i11;
        layoutParams.gravity = i12;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    public final void a() {
        float textSize = this.E.getTextSize();
        float textSize2 = this.F.getTextSize();
        this.f3839q = textSize - textSize2;
        this.f3841r = (textSize2 * 1.0f) / textSize;
        this.f3843s = (textSize * 1.0f) / textSize2;
        float textSize3 = this.H.getTextSize();
        float textSize4 = this.I.getTextSize();
        this.f3844t = textSize3 - textSize4;
        this.f3845u = (textSize4 * 1.0f) / textSize3;
        this.f3846v = (textSize3 * 1.0f) / textSize4;
    }

    public final void b() {
        Drawable rippleDrawable = this.l;
        RippleDrawable rippleDrawable2 = null;
        boolean z10 = true;
        if (this.k != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f3823b0 && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(y2.a.c(this.k), null, activeIndicatorDrawable);
                z10 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(y2.a.a(this.k), null, null);
            }
        }
        FrameLayout frameLayout = this.B;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(rippleDrawable2);
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z10);
        }
    }

    public final void c(float f, float f8) {
        m0 m0Var = this.W;
        m0Var.getClass();
        float fA = y1.a.a(0.4f, 1.0f, f);
        View view = this.A;
        view.setScaleX(fA);
        view.setScaleY(m0Var.i(f));
        view.setAlpha(y1.a.b(0.0f, 1.0f, f8 == 0.0f ? 0.8f : 0.0f, f8 == 0.0f ? 1.0f : 0.2f, f));
        this.f3822a0 = f;
    }

    public final void d() {
        int i10 = this.C.getLayoutParams().width > 0 ? this.p : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.G.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i10 : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i10 : 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f3823b0) {
            this.B.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(TextView textView, TextView textView2, float f, float f8) {
        h(this.f3849y, this.f3833k0 == 0 ? (int) (this.m + f8) : 0, 0, this.f3835m0);
        int i10 = this.f3833k0;
        h(this.f3850z, i10 == 0 ? 0 : this.f3842r0.top, i10 == 0 ? 0 : this.f3842r0.bottom, i10 == 0 ? 17 : 8388627);
        int i11 = this.n;
        BaselineLayout baselineLayout = this.D;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i11);
        this.J.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f);
        textView2.setScaleY(f);
        textView2.setVisibility(4);
    }

    public final void f() {
        int i10 = this.m;
        h(this.f3849y, i10, i10, this.f3833k0 == 0 ? 17 : this.f3835m0);
        h(this.f3850z, 0, 0, 17);
        BaselineLayout baselineLayout = this.D;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.J.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(android.widget.TextView r5, int r6) {
        /*
            r4 = this;
            boolean r0 = r4.f3840q0
            if (r0 == 0) goto L8
            androidx.core.widget.TextViewCompat.setTextAppearance(r5, r6)
            return
        L8:
            androidx.core.widget.TextViewCompat.setTextAppearance(r5, r6)
            android.content.Context r0 = r5.getContext()
            r1 = 0
            if (r6 != 0) goto L13
            goto L29
        L13:
            int[] r2 = androidx.appcompat.R.styleable.TextAppearance
            android.content.res.TypedArray r6 = r0.obtainStyledAttributes(r6, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            int r3 = androidx.appcompat.R.styleable.TextAppearance_android_textSize
            boolean r3 = r6.getValue(r3, r2)
            r6.recycle()
            if (r3 != 0) goto L2b
        L29:
            r6 = r1
            goto L56
        L2b:
            int r6 = r2.getComplexUnit()
            r3 = 2
            if (r6 != r3) goto L48
            int r6 = r2.data
            float r6 = android.util.TypedValue.complexToFloat(r6)
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r6 = r6 * r0
            int r6 = java.lang.Math.round(r6)
            goto L56
        L48:
            int r6 = r2.data
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r6 = android.util.TypedValue.complexToDimensionPixelSize(r6, r0)
        L56:
            if (r6 == 0) goto L5c
            float r6 = (float) r6
            r5.setTextSize(r1, r6)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.f.g(android.widget.TextView, int):void");
    }

    @Nullable
    public Drawable getActiveIndicatorDrawable() {
        return this.A.getBackground();
    }

    @Nullable
    public a2.a getBadge() {
        return this.f3832j0;
    }

    @NonNull
    public BaselineLayout getExpandedLabelGroup() {
        return this.G;
    }

    @DrawableRes
    public int getItemBackgroundResId() {
        return R$drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    @Nullable
    public MenuItemImpl getItemData() {
        return this.R;
    }

    @DimenRes
    public int getItemDefaultMarginResId() {
        return R$dimen.mtrl_navigation_bar_item_default_margin;
    }

    @LayoutRes
    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.K;
    }

    @NonNull
    public BaselineLayout getLabelGroup() {
        return this.D;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.f3849y;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.f3833k0 == 1) {
            LinearLayout linearLayout = this.f3850z;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.D;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    public final void i(int i10) {
        if (i10 > 0 || getVisibility() != 0) {
            int iMin = Math.min(this.f3824c0, i10 - (this.f3829h0 * 2));
            int iMax = this.f3825d0;
            if (this.f3833k0 == 1) {
                int measuredWidth = i10 - (this.f3830i0 * 2);
                int i11 = this.f3826e0;
                if (i11 != -1) {
                    measuredWidth = i11 == -2 ? this.f3849y.getMeasuredWidth() : Math.min(i11, measuredWidth);
                }
                iMin = measuredWidth;
                iMax = Math.max(this.f3827f0, this.f3850z.getMeasuredHeight());
            }
            View view = this.A;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.f3828g0 && this.f3847w == 2) {
                iMax = iMin;
            }
            layoutParams.height = iMax;
            layoutParams.width = Math.max(0, iMin);
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void initialize(MenuItemImpl menuItemImpl, int i10) {
        this.R = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        if (!TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(menuItemImpl.getContentDescription());
        }
        TooltipCompat.setTooltipText(this, !TextUtils.isEmpty(menuItemImpl.getTooltipText()) ? menuItemImpl.getTooltipText() : menuItemImpl.getTitle());
        k();
        this.f3831j = true;
    }

    public final void j(TextView textView, int i10) {
        if (textView == null) {
            return;
        }
        g(textView, i10);
        a();
        textView.setMinimumHeight(x2.d.d(textView.getContext(), i10));
        ColorStateList colorStateList = this.P;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.F;
        textView2.setTypeface(textView2.getTypeface(), this.Q ? 1 : 0);
        TextView textView3 = this.I;
        textView3.setTypeface(textView3.getTypeface(), this.Q ? 1 : 0);
    }

    public final void k() {
        MenuItemImpl menuItemImpl = this.R;
        if (menuItemImpl != null) {
            setVisibility((!menuItemImpl.isVisible() || (!this.f3836n0 && this.f3837o0)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        MenuItemImpl menuItemImpl = this.R;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.R.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3819s0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        a2.a aVar = this.f3832j0;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.R.getTitle();
            if (!TextUtils.isEmpty(this.R.getContentDescription())) {
                title = this.R.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f3832j0.d()));
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfoCompatWrap.setClickable(false);
            accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
        accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(R$string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new com.google.android.material.datepicker.i(this, i10, 1));
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean prefersCondensedTitle() {
        return false;
    }

    public void setActiveIndicatorDrawable(@Nullable Drawable drawable) {
        this.A.setBackground(drawable);
        b();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f3823b0 = z10;
        b();
        this.A.setVisibility(z10 ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i10) {
        this.f3827f0 = i10;
        i(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(@Px int i10) {
        this.f3830i0 = i10;
        if (this.f3833k0 == 1) {
            setPadding(i10, 0, i10, 0);
        }
        i(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(@NonNull Rect rect) {
        this.f3842r0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i10) {
        this.f3826e0 = i10;
        i(getWidth());
    }

    public void setActiveIndicatorHeight(int i10) {
        this.f3825d0 = i10;
        i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.o != i10) {
            this.o = i10;
            ((LinearLayout.LayoutParams) this.D.getLayoutParams()).topMargin = i10;
            if (this.G.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.G.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i10 : 0;
                if (getLayoutDirection() == 1) {
                    i10 = 0;
                }
                layoutParams.leftMargin = i10;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(@Px int i10) {
        this.f3829h0 = i10;
        i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f3828g0 = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f3824c0 = i10;
        i(getWidth());
    }

    public void setBadge(@NonNull a2.a aVar) {
        a2.a aVar2 = this.f3832j0;
        if (aVar2 == aVar) {
            return;
        }
        ImageView imageView = this.C;
        if (aVar2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.f3832j0 != null) {
                setClipChildren(true);
                setClipToPadding(true);
                a2.a aVar3 = this.f3832j0;
                if (aVar3 != null) {
                    if (aVar3.e() != null) {
                        aVar3.e().setForeground(null);
                    } else {
                        imageView.getOverlay().remove(aVar3);
                    }
                }
                this.f3832j0 = null;
            }
        }
        this.f3832j0 = aVar;
        int i10 = this.f3834l0;
        a2.d dVar = aVar.n;
        if (dVar.l != i10) {
            dVar.l = i10;
            aVar.k();
        }
        if (imageView == null || this.f3832j0 == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        a2.a aVar4 = this.f3832j0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar4.setBounds(rect);
        aVar4.j(imageView, null);
        if (aVar4.e() != null) {
            aVar4.e().setForeground(aVar4);
        } else {
            imageView.getOverlay().add(aVar4);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z10) {
        TextView textView = this.F;
        setLabelPivots(textView);
        TextView textView2 = this.E;
        setLabelPivots(textView2);
        TextView textView3 = this.I;
        setLabelPivots(textView3);
        TextView textView4 = this.H;
        setLabelPivots(textView4);
        float f = z10 ? 1.0f : 0.0f;
        if (this.f3823b0 && this.f3831j && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f3822a0, f);
            this.V = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new d(this, f));
            this.V.setInterpolator(p9.a.H(getContext(), R$attr.motionEasingEmphasizedInterpolator, y1.a.b));
            this.V.setDuration(p9.a.G(getContext(), R$attr.motionDurationLong2, getResources().getInteger(R$integer.material_motion_duration_long_1)));
            this.V.start();
        } else {
            c(f, f);
        }
        float f8 = this.f3839q;
        float f10 = this.f3841r;
        float f11 = this.f3843s;
        if (this.f3833k0 == 1) {
            f8 = this.f3844t;
            f10 = this.f3845u;
            f11 = this.f3846v;
            textView = textView3;
            textView2 = textView4;
        }
        int i10 = this.f3847w;
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        f();
                    }
                } else if (z10) {
                    e(textView, textView2, f10, f8);
                } else {
                    e(textView2, textView, f11, 0.0f);
                }
            } else if (z10) {
                e(textView, textView2, f10, 0.0f);
            } else {
                f();
            }
        } else if (this.f3848x) {
            if (z10) {
                e(textView, textView2, f10, 0.0f);
            } else {
                f();
            }
        } else if (z10) {
            e(textView, textView2, f10, f8);
        } else {
            e(textView2, textView, f11, 0.0f);
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.MenuView.ItemView
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.E.setEnabled(z10);
        this.F.setEnabled(z10);
        this.H.setEnabled(z10);
        this.I.setEnabled(z10);
        this.C.setEnabled(z10);
    }

    @Override // v2.i
    public void setExpanded(boolean z10) {
        this.f3836n0 = z10;
        k();
    }

    public void setHorizontalTextAppearanceActive(@StyleRes int i10) {
        this.N = i10;
        if (i10 == 0) {
            i10 = this.L;
        }
        j(this.I, i10);
    }

    public void setHorizontalTextAppearanceInactive(@StyleRes int i10) {
        this.O = i10;
        if (i10 == 0) {
            i10 = this.M;
        }
        TextView textView = this.H;
        if (textView == null) {
            return;
        }
        g(textView, i10);
        a();
        textView.setMinimumHeight(x2.d.d(textView.getContext(), i10));
        ColorStateList colorStateList = this.P;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(@Nullable Drawable drawable) {
        if (drawable == this.T) {
            return;
        }
        this.T = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = DrawableCompat.wrap(drawable).mutate();
            this.U = drawable;
            ColorStateList colorStateList = this.S;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.C.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i10) {
        if (this.p != i10) {
            this.p = i10;
            d();
            requestLayout();
        }
    }

    public void setIconSize(int i10) {
        ImageView imageView = this.C;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        d();
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.S = colorStateList;
        if (this.R == null || (drawable = this.U) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.U.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : getContext().getDrawable(i10));
    }

    public void setItemGravity(int i10) {
        this.f3835m0 = i10;
        requestLayout();
    }

    public void setItemIconGravity(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (this.f3833k0 != i10) {
            this.f3833k0 = i10;
            this.f3834l0 = 0;
            BaselineLayout baselineLayout = this.D;
            this.J = baselineLayout;
            LinearLayout linearLayout = this.f3850z;
            int i17 = 8;
            if (i10 == 1) {
                if (this.G.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(this.G, layoutParams);
                    d();
                }
                Rect rect = this.f3842r0;
                int i18 = rect.left;
                int i19 = rect.right;
                int i20 = rect.top;
                i11 = rect.bottom;
                this.f3834l0 = 1;
                int i21 = this.f3830i0;
                this.J = this.G;
                i15 = i20;
                i14 = i19;
                i13 = i18;
                i12 = i21;
                i16 = 0;
            } else {
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                i16 = 8;
                i17 = 0;
            }
            baselineLayout.setVisibility(i17);
            this.G.setVisibility(i16);
            ((FrameLayout.LayoutParams) this.f3849y.getLayoutParams()).gravity = this.f3835m0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i13;
            layoutParams2.rightMargin = i14;
            layoutParams2.topMargin = i15;
            layoutParams2.bottomMargin = i11;
            setPadding(i12, 0, i12, 0);
            i(getWidth());
            b();
        }
    }

    public void setItemPaddingBottom(int i10) {
        if (this.n != i10) {
            this.n = i10;
            MenuItemImpl menuItemImpl = this.R;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.m != i10) {
            this.m = i10;
            MenuItemImpl menuItemImpl = this.R;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setItemPosition(int i10) {
        this.K = i10;
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.k = colorStateList;
        b();
    }

    public void setLabelFontScalingEnabled(boolean z10) {
        this.f3840q0 = z10;
        setTextAppearanceActive(this.L);
        setTextAppearanceInactive(this.M);
        setHorizontalTextAppearanceActive(this.N);
        setHorizontalTextAppearanceInactive(this.O);
    }

    public void setLabelMaxLines(int i10) {
        TextView textView = this.E;
        textView.setMaxLines(i10);
        TextView textView2 = this.F;
        textView2.setMaxLines(i10);
        this.H.setMaxLines(i10);
        this.I.setMaxLines(i10);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i10 > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f3847w != i10) {
            this.f3847w = i10;
            if (this.f3828g0 && i10 == 2) {
                this.W = f3821u0;
            } else {
                this.W = f3820t0;
            }
            i(getWidth());
            MenuItemImpl menuItemImpl = this.R;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z10) {
        this.f3838p0 = z10;
        this.D.setMeasurePaddingFromBaseline(z10);
        this.E.setIncludeFontPadding(z10);
        this.F.setIncludeFontPadding(z10);
        this.G.setMeasurePaddingFromBaseline(z10);
        this.H.setIncludeFontPadding(z10);
        this.I.setIncludeFontPadding(z10);
        requestLayout();
    }

    @Override // v2.i
    public void setOnlyShowWhenExpanded(boolean z10) {
        this.f3837o0 = z10;
        k();
    }

    public void setShifting(boolean z10) {
        if (this.f3848x != z10) {
            this.f3848x = z10;
            MenuItemImpl menuItemImpl = this.R;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final void setShortcut(boolean z10, char c) {
    }

    public void setTextAppearanceActive(@StyleRes int i10) {
        this.L = i10;
        j(this.F, i10);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        this.Q = z10;
        setTextAppearanceActive(this.L);
        setHorizontalTextAppearanceActive(this.N);
        TextView textView = this.F;
        textView.setTypeface(textView.getTypeface(), this.Q ? 1 : 0);
        TextView textView2 = this.I;
        textView2.setTypeface(textView2.getTypeface(), this.Q ? 1 : 0);
    }

    public void setTextAppearanceInactive(@StyleRes int i10) {
        this.M = i10;
        TextView textView = this.E;
        if (textView == null) {
            return;
        }
        g(textView, i10);
        a();
        textView.setMinimumHeight(x2.d.d(textView.getContext(), i10));
        ColorStateList colorStateList = this.P;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        this.P = colorStateList;
        if (colorStateList != null) {
            this.E.setTextColor(colorStateList);
            this.F.setTextColor(colorStateList);
            this.H.setTextColor(colorStateList);
            this.I.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(@Nullable CharSequence charSequence) {
        this.E.setText(charSequence);
        this.F.setText(charSequence);
        this.H.setText(charSequence);
        this.I.setText(charSequence);
        MenuItemImpl menuItemImpl = this.R;
        if (menuItemImpl == null || TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(charSequence);
        }
        MenuItemImpl menuItemImpl2 = this.R;
        if (menuItemImpl2 != null && !TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
            charSequence = this.R.getTooltipText();
        }
        TooltipCompat.setTooltipText(this, charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public final boolean showsIcon() {
        return true;
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.l = drawable;
        b();
    }
}
