package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import b3.i;
import b3.n;
import com.bumptech.glide.d;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import java.util.LinkedHashSet;
import s0.m0;
import s2.i0;
import s2.j0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SearchBar extends Toolbar {
    public static final int G = R$style.Widget_Material3_SearchBar;
    public final i A;
    public boolean B;
    public int C;
    public ActionMenuView D;
    public ImageButton E;
    public final z2.a F;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f1300j;
    public final TextView k;
    public final FrameLayout l;
    public final int m;
    public boolean n;
    public final ColorStateList o;
    public final boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m0 f1302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Drawable f1303s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1304t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f1305u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f1306v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f1307w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f1308x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1309y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1310z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AbsSavedState {
        public static final Parcelable.Creator<a> CREATOR = new com.google.android.material.search.a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f1311j;

        public a(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f1311j);
        }

        public a(Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1311j = parcel.readString();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchBar(@NonNull Context context) {
        this(context, null);
    }

    @Nullable
    private AppBarLayout getAppBarLayoutParentIfExists() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof AppBarLayout) {
                return (AppBarLayout) parent;
            }
        }
        return null;
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonB = j0.b(this);
        if (imageButtonB == null) {
            return;
        }
        imageButtonB.setClickable(!z10);
        imageButtonB.setFocusable(!z10);
        Drawable background = imageButtonB.getBackground();
        if (background != null) {
            this.f1308x = background;
        }
        imageButtonB.setBackgroundDrawable(z10 ? null : this.f1308x);
        a();
    }

    public final void a() {
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonB = j0.b(this);
        int width = (imageButtonB == null || !imageButtonB.isClickable()) ? 0 : z10 ? getWidth() - imageButtonB.getLeft() : imageButtonB.getRight();
        ActionMenuView actionMenuViewA = j0.a(this);
        int right = actionMenuViewA != null ? z10 ? actionMenuViewA.getRight() : getWidth() - actionMenuViewA.getLeft() : 0;
        float f = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f, 0.0f, -width, 0.0f);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.p && this.f1306v == null && !(view instanceof ActionMenuView)) {
            this.f1306v = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public final void b() {
        if (getLayoutParams() instanceof AppBarLayout.c) {
            AppBarLayout.c cVar = (AppBarLayout.c) getLayoutParams();
            if (this.f1310z) {
                if (cVar.f1089a == 0) {
                    cVar.f1089a = 53;
                }
            } else if (cVar.f1089a == 53) {
                cVar.f1089a = 0;
            }
        }
    }

    @Nullable
    public View getCenterView() {
        return this.f1306v;
    }

    public float getCompatElevation() {
        i iVar = this.A;
        return iVar != null ? iVar.k.n : getElevation();
    }

    public float getCornerSize() {
        return this.A.l();
    }

    @DimenRes
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getDefaultMarginVerticalResource() {
        return R$dimen.m3_searchbar_margin_vertical;
    }

    @DrawableRes
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getDefaultNavigationIconResource() {
        return R$drawable.ic_search_black_24;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f1300j.getHint();
    }

    @Px
    public int getMaxWidth() {
        return this.C;
    }

    public int getMenuResId() {
        return this.f1309y;
    }

    public TextView getPlaceholderTextView() {
        return this.k;
    }

    @ColorInt
    public int getStrokeColor() {
        return this.A.k.e.getDefaultColor();
    }

    @Dimension
    public float getStrokeWidth() {
        return this.A.k.k;
    }

    @NonNull
    public CharSequence getText() {
        return this.f1300j.getText();
    }

    public boolean getTextCentered() {
        return this.B;
    }

    @NonNull
    public TextView getTextView() {
        return this.f1300j;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void inflateMenu(int i10) {
        super.inflateMenu(i10);
        this.f1309y = i10;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AppBarLayout appBarLayoutParentIfExists;
        super.onAttachedToWindow();
        d.k0(this, this.A);
        if (this.f1301q && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i10 = marginLayoutParams.leftMargin;
            if (i10 == 0) {
                i10 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i10;
            int i11 = marginLayoutParams.topMargin;
            if (i11 == 0) {
                i11 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i11;
            int i12 = marginLayoutParams.rightMargin;
            if (i12 != 0) {
                dimensionPixelSize = i12;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i13 = marginLayoutParams.bottomMargin;
            if (i13 != 0) {
                dimensionPixelSize2 = i13;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        b();
        if (!this.n || (appBarLayoutParentIfExists = getAppBarLayoutParentIfExists()) == null || this.o == null) {
            return;
        }
        appBarLayoutParentIfExists.B.add(this.F);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists != null) {
            appBarLayoutParentIfExists.B.remove(this.F);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f1306v;
        if (view != null && view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
            int i14 = measuredWidth + measuredWidth2;
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
            int i15 = measuredHeight + measuredHeight2;
            if (getLayoutDirection() == 1) {
                view.layout(getMeasuredWidth() - i14, measuredHeight2, getMeasuredWidth() - measuredWidth2, i15);
            } else {
                view.layout(measuredWidth2, measuredHeight2, i14, i15);
            }
        }
        a();
        TextView textView = this.f1300j;
        if (textView == null || !this.B) {
            return;
        }
        int measuredWidth3 = getMeasuredWidth() / 2;
        FrameLayout frameLayout = this.l;
        int measuredWidth4 = measuredWidth3 - (frameLayout.getMeasuredWidth() / 2);
        int measuredWidth5 = frameLayout.getMeasuredWidth() + measuredWidth4;
        int measuredHeight3 = (getMeasuredHeight() / 2) - (frameLayout.getMeasuredHeight() / 2);
        int measuredHeight4 = frameLayout.getMeasuredHeight() + measuredHeight3;
        boolean z11 = getLayoutDirection() == 1;
        if (this.D == null) {
            this.D = j0.a(this);
        }
        View view2 = this.D;
        if (this.E == null) {
            this.E = j0.b(this);
        }
        ImageButton imageButton = this.E;
        int measuredWidth6 = (frameLayout.getMeasuredWidth() / 2) - (textView.getMeasuredWidth() / 2);
        int measuredWidth7 = textView.getMeasuredWidth() + measuredWidth6;
        int i16 = measuredWidth6 + measuredWidth4;
        int i17 = measuredWidth7 + measuredWidth4;
        View view3 = z11 ? view2 : imageButton;
        if (z11) {
            view2 = imageButton;
        }
        int iMax = view3 != null ? Math.max(view3.getRight() - i16, 0) : 0;
        int i18 = i16 + iMax;
        int i19 = i17 + iMax;
        int iMax2 = view2 != null ? Math.max(i19 - view2.getLeft(), 0) : 0;
        int i20 = i18 - iMax2;
        int i21 = i19 - iMax2;
        int iMax3 = ((iMax - iMax2) + Math.max(Math.max(getPaddingLeft() - i20, getContentInsetLeft() - i20), 0)) - Math.max(Math.max(i21 - (getMeasuredWidth() - getPaddingRight()), i21 - (getMeasuredWidth() - getContentInsetRight())), 0);
        frameLayout.layout(measuredWidth4 + iMax3, measuredHeight3, measuredWidth5 + iMax3, measuredHeight4);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12 = this.C;
        if (i12 >= 0 && i12 < View.MeasureSpec.getSize(i10)) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.C, View.MeasureSpec.getMode(i10));
        }
        super.onMeasure(i10, i11);
        View view = this.f1306v;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setText(aVar.f1311j);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        CharSequence text = getText();
        aVar.f1311j = text == null ? null : text.toString();
        return aVar;
    }

    public void setCenterView(@Nullable View view) {
        View view2 = this.f1306v;
        if (view2 != null) {
            removeView(view2);
            this.f1306v = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f1310z = z10;
        b();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        i iVar = this.A;
        if (iVar != null) {
            iVar.q(f);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f1300j.setHint(charSequence);
    }

    public void setLiftOnScroll(boolean z10) {
        this.n = z10;
        z2.a aVar = this.F;
        if (!z10) {
            AppBarLayout appBarLayoutParentIfExists = getAppBarLayoutParentIfExists();
            if (appBarLayoutParentIfExists != null) {
                appBarLayoutParentIfExists.B.remove(aVar);
                return;
            }
            return;
        }
        AppBarLayout appBarLayoutParentIfExists2 = getAppBarLayoutParentIfExists();
        if (appBarLayoutParentIfExists2 == null || this.o == null) {
            return;
        }
        appBarLayoutParentIfExists2.B.add(aVar);
    }

    public void setMaxWidth(@Px int i10) {
        if (this.C != i10) {
            this.C = i10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        int iB;
        if (this.f1304t && drawable != null) {
            Integer num = this.f1307w;
            if (num != null) {
                iB = num.intValue();
            } else {
                iB = m2.a.b(this, drawable == this.f1303s ? R$attr.colorOnSurfaceVariant : R$attr.colorOnSurface);
            }
            drawable = DrawableCompat.wrap(drawable.mutate());
            drawable.setTint(iB);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f1305u) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        this.f1302r.getClass();
    }

    public void setPlaceholderText(String str) {
        this.k.setText(str);
    }

    public void setStrokeColor(@ColorInt int i10) {
        if (getStrokeColor() != i10) {
            this.A.x(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(@Dimension float f) {
        if (getStrokeWidth() != f) {
            i iVar = this.A;
            iVar.k.k = f;
            iVar.invalidateSelf();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f1300j.setText(charSequence);
        this.k.setText(charSequence);
    }

    public void setTextCentered(boolean z10) {
        this.B = z10;
        TextView textView = this.f1300j;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z10) {
            layoutParams.gravity = 1;
            textView.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            textView.setGravity(0);
        }
        textView.setLayoutParams(layoutParams);
        this.k.setLayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        public boolean p;

        public ScrollingViewBehavior() {
            this.p = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.onDependentViewChanged(coordinatorLayout, view, view2);
            if (!this.p && (view2 instanceof AppBarLayout)) {
                this.p = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.p = false;
        }
    }

    public SearchBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialSearchBarStyle);
    }

    public void setHint(@StringRes int i10) {
        this.f1300j.setHint(i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        boolean z10;
        int i11 = G;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1309y = -1;
        this.F = new z2.a(this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                    throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
                }
            } else {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            }
        }
        Drawable drawable = AppCompatResources.getDrawable(context2, getDefaultNavigationIconResource());
        this.f1303s = drawable;
        m0 m0Var = new m0(13);
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.f1302r = m0Var;
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.SearchBar, i10, i11, new int[0]);
        n nVarA = n.c(context2, attributeSet, i10, i11).a();
        int color = typedArrayD.getColor(R$styleable.SearchBar_backgroundTint, 0);
        this.m = color;
        this.o = x2.d.a(context2, typedArrayD, R$styleable.SearchBar_liftOnScrollColor);
        float dimension = typedArrayD.getDimension(R$styleable.SearchBar_elevation, 0.0f);
        this.f1301q = typedArrayD.getBoolean(R$styleable.SearchBar_defaultMarginsEnabled, true);
        this.f1310z = typedArrayD.getBoolean(R$styleable.SearchBar_defaultScrollFlagsEnabled, true);
        boolean z11 = typedArrayD.getBoolean(R$styleable.SearchBar_hideNavigationIcon, false);
        this.f1305u = typedArrayD.getBoolean(R$styleable.SearchBar_forceDefaultNavigationOnClickListener, false);
        this.f1304t = typedArrayD.getBoolean(R$styleable.SearchBar_tintNavigationIcon, true);
        if (typedArrayD.hasValue(R$styleable.SearchBar_navigationIconTint)) {
            this.f1307w = Integer.valueOf(typedArrayD.getColor(R$styleable.SearchBar_navigationIconTint, -1));
        }
        int resourceId = typedArrayD.getResourceId(R$styleable.SearchBar_android_textAppearance, -1);
        String string = typedArrayD.getString(R$styleable.SearchBar_android_text);
        String string2 = typedArrayD.getString(R$styleable.SearchBar_android_hint);
        float dimension2 = typedArrayD.getDimension(R$styleable.SearchBar_strokeWidth, -1.0f);
        int color2 = typedArrayD.getColor(R$styleable.SearchBar_strokeColor, 0);
        this.B = typedArrayD.getBoolean(R$styleable.SearchBar_textCentered, false);
        this.n = typedArrayD.getBoolean(R$styleable.SearchBar_liftOnScroll, false);
        this.C = typedArrayD.getDimensionPixelSize(R$styleable.SearchBar_android_maxWidth, -1);
        typedArrayD.recycle();
        if (z11) {
            z10 = true;
        } else {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawable);
            z10 = true;
            setNavigationIconDecorative(true);
        }
        setClickable(z10);
        setFocusable(z10);
        LayoutInflater.from(context2).inflate(R$layout.mtrl_search_bar, this);
        this.p = z10;
        TextView textView = (TextView) findViewById(R$id.open_search_bar_text_view);
        this.f1300j = textView;
        TextView textView2 = (TextView) findViewById(R$id.open_search_bar_placeholder_text_view);
        this.k = textView2;
        this.l = (FrameLayout) findViewById(R$id.open_search_bar_text_view_container);
        setElevation(dimension);
        if (resourceId != -1) {
            TextViewCompat.setTextAppearance(textView, resourceId);
            TextViewCompat.setTextAppearance(textView2, resourceId);
        }
        setText(string);
        setHint(string2);
        setTextCentered(this.B);
        i iVar = new i(nVarA);
        this.A = iVar;
        iVar.n(getContext());
        this.A.q(dimension);
        if (dimension2 >= 0.0f) {
            i iVar2 = this.A;
            iVar2.k.k = dimension2;
            iVar2.invalidateSelf();
            iVar2.x(ColorStateList.valueOf(color2));
        }
        int iB = m2.a.b(this, R.attr.colorControlHighlight);
        this.A.r(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iB);
        i iVar3 = this.A;
        setBackground(new RippleDrawable(colorStateListValueOf, iVar3, iVar3));
    }

    public void setText(@StringRes int i10) {
        this.f1300j.setText(i10);
        this.k.setText(i10);
    }
}
