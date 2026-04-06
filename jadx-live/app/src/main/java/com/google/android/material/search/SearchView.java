package com.google.android.material.search;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.BackEventCompat;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.onesignal.inAppMessages.internal.display.impl.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import s2.i0;
import s2.j0;
import s2.o0;
import u2.f;
import u2.i;
import z2.c;
import z2.d;
import z2.e;
import z2.g;
import z2.h;
import z2.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.AttachedBehavior, u2.b {
    public static final int N = R$style.Widget_Material3_SearchView;
    public final boolean A;
    public final p2.a B;
    public final LinkedHashSet C;
    public SearchBar D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public final int I;
    public boolean J;
    public boolean K;
    public h L;
    public HashMap M;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f1312j;
    public final ClippableRoundedCornerLayout k;
    public final View l;
    public final View m;
    public final FrameLayout n;
    public final FrameLayout o;
    public final MaterialToolbar p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Toolbar f1313q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f1314r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f1315s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final EditText f1316t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageButton f1317u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View f1318v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TouchObserverFrameLayout f1319w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1320x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f1321y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f1322z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.D != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AbsSavedState {
        public static final Parcelable.Creator<a> CREATOR = new b();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f1323j;
        public int k;

        public a(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f1323j);
            parcel.writeInt(this.k);
        }

        public a(Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1323j = parcel.readString();
            this.k = parcel.readInt();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ void e(SearchView searchView, WindowInsetsCompat windowInsetsCompat) {
        int i10 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()).top;
        searchView.setUpStatusBarSpacer(i10);
        if (searchView.K) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(i10 > 0);
    }

    @Nullable
    private Window getActivityWindow() {
        Activity activity;
        Context context = getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.D;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R$dimen.m3_searchview_elevation);
    }

    @Px
    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.m.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        View view;
        p2.a aVar = this.B;
        if (aVar == null || (view = this.l) == null) {
            return;
        }
        view.setBackgroundColor(aVar.a(f, this.I));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.n;
            frameLayout.addView(layoutInflaterFrom.inflate(i10, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(@Px int i10) {
        View view = this.m;
        if (view.getLayoutParams().height != i10) {
            view.getLayoutParams().height = i10;
            view.requestLayout();
        }
    }

    @Override // u2.b
    public final void a() {
        if (i() || this.D == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        k kVar = this.f1321y;
        i iVar = kVar.n;
        SearchBar searchBar = kVar.p;
        if (iVar.a() != null) {
            AnimatorSet animatorSetB = iVar.b(searchBar);
            View view = iVar.b;
            if (view instanceof ClippableRoundedCornerLayout) {
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) view;
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new u2.h(), clippableRoundedCornerLayout.getCornerRadii(), iVar.c());
                valueAnimatorOfObject.addUpdateListener(new j(clippableRoundedCornerLayout, 4));
                animatorSetB.playTogether(valueAnimatorOfObject);
            }
            animatorSetB.setDuration(iVar.e);
            animatorSetB.start();
            iVar.f3762i = 0.0f;
            iVar.f3763j = null;
            iVar.k = null;
        }
        AnimatorSet animatorSet = kVar.o;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        kVar.o = null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f1320x) {
            this.f1319w.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // u2.b
    public final void b(BackEventCompat backEventCompat) {
        SearchBar searchBar;
        if (i() || (searchBar = this.D) == null) {
            return;
        }
        searchBar.setPlaceholderText(this.f1316t.getText().toString());
        k kVar = this.f1321y;
        i iVar = kVar.n;
        SearchBar searchBar2 = kVar.p;
        iVar.f = backEventCompat;
        float touchY = backEventCompat.getTouchY();
        View view = iVar.b;
        iVar.f3763j = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        if (searchBar2 != null) {
            iVar.k = o0.a(view, searchBar2);
        }
        iVar.f3762i = touchY;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    @Override // u2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(androidx.activity.BackEventCompat r26) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchView.c(androidx.activity.BackEventCompat):void");
    }

    @Override // u2.b
    public final void d() {
        if (i()) {
            return;
        }
        k kVar = this.f1321y;
        i iVar = kVar.n;
        BackEventCompat backEventCompat = iVar.f;
        iVar.f = null;
        if (Build.VERSION.SDK_INT < 34 || this.D == null || backEventCompat == null) {
            g();
            return;
        }
        long totalDuration = kVar.l().getTotalDuration();
        i iVar2 = kVar.n;
        AnimatorSet animatorSetB = iVar2.b(kVar.p);
        animatorSetB.setDuration(totalDuration);
        animatorSetB.start();
        iVar2.f3762i = 0.0f;
        iVar2.f3763j = null;
        iVar2.k = null;
        if (kVar.o != null) {
            kVar.c(false).start();
            kVar.o.resume();
        }
        kVar.o = null;
    }

    public final void f() {
        this.f1316t.post(new c(this, 1));
    }

    public final void g() {
        if (this.L.equals(h.k) || this.L.equals(h.f4080j)) {
            return;
        }
        SearchBar searchBar = this.D;
        k kVar = this.f1321y;
        if (searchBar == null || !searchBar.isAttachedToWindow()) {
            kVar.l();
            return;
        }
        this.D.setPlaceholderText(this.f1316t.getText().toString());
        SearchBar searchBar2 = this.D;
        Objects.requireNonNull(kVar);
        searchBar2.post(new d(kVar, 0));
    }

    @VisibleForTesting
    public i getBackHelper() {
        return this.f1321y.n;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public h getCurrentTransitionState() {
        return this.L;
    }

    @DrawableRes
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getDefaultNavigationIconResource() {
        return R$drawable.ic_arrow_back_black_24;
    }

    @NonNull
    public EditText getEditText() {
        return this.f1316t;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f1316t.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f1314r;
    }

    @Nullable
    public CharSequence getSearchPrefixText() {
        return this.f1314r.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.E;
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f1316t.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.p;
    }

    public final boolean h() {
        return this.E == 48;
    }

    public final boolean i() {
        return this.L.equals(h.k) || this.L.equals(h.f4080j);
    }

    public final void j() {
        if (this.H) {
            this.f1316t.postDelayed(new c(this, 0), 100L);
        }
    }

    public final void k(h hVar, boolean z10) {
        if (this.L.equals(hVar)) {
            return;
        }
        h hVar2 = h.k;
        if (z10) {
            if (hVar == h.m) {
                setModalForAccessibility(true);
            } else if (hVar == hVar2) {
                setModalForAccessibility(false);
            }
        }
        this.L = hVar;
        Iterator it = new LinkedHashSet(this.C).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        n(hVar);
        SearchBar searchBar = this.D;
        if (searchBar == null || hVar != hVar2) {
            return;
        }
        searchBar.sendAccessibilityEvent(8);
    }

    public final void l() {
        if (this.L.equals(h.m)) {
            return;
        }
        h hVar = this.L;
        h hVar2 = h.l;
        if (hVar.equals(hVar2)) {
            return;
        }
        k kVar = this.f1321y;
        SearchView searchView = kVar.f4083a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = kVar.c;
        if (kVar.p == null) {
            if (searchView.h()) {
                searchView.postDelayed(new c(searchView, 3), 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            clippableRoundedCornerLayout.post(new d(kVar, 2));
            return;
        }
        EditText editText = kVar.f4085j;
        if (searchView.h()) {
            searchView.j();
        }
        searchView.setTransitionState(hVar2);
        Toolbar toolbar = kVar.g;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (kVar.p.getMenuResId() == -1 || !searchView.G) {
            toolbar.setVisibility(8);
        } else {
            toolbar.inflateMenu(kVar.p.getMenuResId());
            ActionMenuView actionMenuViewA = j0.a(toolbar);
            if (actionMenuViewA != null) {
                for (int i10 = 0; i10 < actionMenuViewA.getChildCount(); i10++) {
                    View childAt = actionMenuViewA.getChildAt(i10);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setFocusableInTouchMode(false);
                }
            }
            toolbar.setVisibility(0);
        }
        editText.setText(kVar.p.getText());
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        clippableRoundedCornerLayout.post(new d(kVar, 1));
    }

    public final void m(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.k.getId()) != null) {
                    m((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.M.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    childAt.setImportantForAccessibility(4);
                } else {
                    HashMap map = this.M;
                    if (map != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.M.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    public final void n(h hVar) {
        if (this.D == null || !this.A) {
            return;
        }
        boolean zEquals = hVar.equals(h.m);
        f fVar = this.f1322z;
        if (zEquals) {
            fVar.a(false);
        } else if (hVar.equals(h.k)) {
            fVar.b();
        }
    }

    public final void o() {
        ImageButton imageButtonB = j0.b(this.p);
        if (imageButtonB == null) {
            return;
        }
        int i10 = this.k.getVisibility() == 0 ? 1 : 0;
        Drawable drawableUnwrap = DrawableCompat.unwrap(imageButtonB.getDrawable());
        if (drawableUnwrap instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawableUnwrap).setProgress(i10);
        }
        if (drawableUnwrap instanceof s2.f) {
            ((s2.f) drawableUnwrap).a(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bumptech.glide.d.l0(this);
        h currentTransitionState = getCurrentTransitionState();
        if (currentTransitionState == h.m) {
            setModalForAccessibility(true);
        } else if (currentTransitionState == h.k) {
            setModalForAccessibility(false);
        }
        n(currentTransitionState);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setModalForAccessibility(false);
        this.f1322z.b();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.E = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setText(aVar.f1323j);
        setVisible(aVar.k == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        aVar.f1323j = text == null ? null : text.toString();
        aVar.k = this.k.getVisibility();
        return aVar;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.F = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.H = z10;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f1316t.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.G = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.M = new HashMap(viewGroup.getChildCount());
        }
        m(viewGroup, z10);
        if (z10) {
            return;
        }
        this.M = null;
    }

    public void setOnMenuItemClickListener(@Nullable Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
        this.p.setOnMenuItemClickListener(onMenuItemClickListener);
    }

    public void setSearchPrefixText(@Nullable CharSequence charSequence) {
        TextView textView = this.f1314r;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setStatusBarSpacerEnabled(boolean z10) {
        this.K = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(@Nullable CharSequence charSequence) {
        this.f1316t.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.p.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(@NonNull h hVar) {
        k(hVar, true);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setUseWindowInsetsController(boolean z10) {
        this.J = z10;
    }

    public void setVisible(boolean z10) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.k;
        boolean z11 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z10 ? 0 : 8);
        o();
        k(z10 ? h.m : h.k, z11 != z10);
    }

    public void setupWithSearchBar(@Nullable SearchBar searchBar) {
        this.D = searchBar;
        this.f1321y.p = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new z2.b(this, 1));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new c(this, 2));
                    this.f1316t.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.p;
        if (materialToolbar != null && !(DrawableCompat.unwrap(materialToolbar.getNavigationIcon()) instanceof DrawerArrowDrawable)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.D == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableWrap = DrawableCompat.wrap(AppCompatResources.getDrawable(getContext(), defaultNavigationIconResource).mutate());
                if (materialToolbar.getNavigationIconTint() != null) {
                    drawableWrap.setTint(materialToolbar.getNavigationIconTint().intValue());
                }
                DrawableCompat.setLayoutDirection(drawableWrap, getLayoutDirection());
                materialToolbar.setNavigationIcon(new s2.f(this.D.getNavigationIcon(), drawableWrap));
                o();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        n(getCurrentTransitionState());
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialSearchViewStyle);
    }

    public void setHint(@StringRes int i10) {
        this.f1316t.setHint(i10);
    }

    public void setText(@StringRes int i10) {
        this.f1316t.setText(i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = N;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1322z = new f(this);
        this.C = new LinkedHashSet();
        this.E = 16;
        this.L = h.k;
        Context context2 = getContext();
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.SearchView, i10, i11, new int[0]);
        this.I = typedArrayD.getColor(R$styleable.SearchView_backgroundTint, 0);
        int resourceId = typedArrayD.getResourceId(R$styleable.SearchView_headerLayout, -1);
        int resourceId2 = typedArrayD.getResourceId(R$styleable.SearchView_android_textAppearance, -1);
        String string = typedArrayD.getString(R$styleable.SearchView_android_text);
        String string2 = typedArrayD.getString(R$styleable.SearchView_android_hint);
        String string3 = typedArrayD.getString(R$styleable.SearchView_searchPrefixText);
        boolean z10 = typedArrayD.getBoolean(R$styleable.SearchView_useDrawerArrowDrawable, false);
        this.F = typedArrayD.getBoolean(R$styleable.SearchView_animateNavigationIcon, true);
        this.G = typedArrayD.getBoolean(R$styleable.SearchView_animateMenuItems, true);
        boolean z11 = typedArrayD.getBoolean(R$styleable.SearchView_hideNavigationIcon, false);
        this.H = typedArrayD.getBoolean(R$styleable.SearchView_autoShowKeyboard, true);
        this.A = typedArrayD.getBoolean(R$styleable.SearchView_backHandlingEnabled, true);
        typedArrayD.recycle();
        LayoutInflater.from(context2).inflate(R$layout.mtrl_search_view, this);
        this.f1320x = true;
        this.f1312j = findViewById(R$id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R$id.open_search_view_root);
        this.k = clippableRoundedCornerLayout;
        this.l = findViewById(R$id.open_search_view_background);
        View viewFindViewById = findViewById(R$id.open_search_view_status_bar_spacer);
        this.m = viewFindViewById;
        this.n = (FrameLayout) findViewById(R$id.open_search_view_header_container);
        this.o = (FrameLayout) findViewById(R$id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R$id.open_search_view_toolbar);
        this.p = materialToolbar;
        this.f1313q = (Toolbar) findViewById(R$id.open_search_view_dummy_toolbar);
        this.f1314r = (TextView) findViewById(R$id.open_search_view_search_prefix);
        this.f1315s = (LinearLayout) findViewById(R$id.open_search_view_text_container);
        EditText editText = (EditText) findViewById(R$id.open_search_view_edit_text);
        this.f1316t = editText;
        ImageButton imageButton = (ImageButton) findViewById(R$id.open_search_view_clear_button);
        this.f1317u = imageButton;
        View viewFindViewById2 = findViewById(R$id.open_search_view_divider);
        this.f1318v = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R$id.open_search_view_content_container);
        this.f1319w = touchObserverFrameLayout;
        this.f1321y = new k(this);
        this.B = new p2.a(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new z2.f());
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            TextViewCompat.setTextAppearance(editText, resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z11) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            materialToolbar.setNavigationOnClickListener(new z2.b(this, 2));
            if (z10) {
                DrawerArrowDrawable drawerArrowDrawable = new DrawerArrowDrawable(getContext());
                drawerArrowDrawable.setColor(m2.a.b(this, R$attr.colorOnSurface));
                materialToolbar.setNavigationIcon(drawerArrowDrawable);
            }
        }
        imageButton.setOnClickListener(new z2.b(this, 0));
        editText.addTextChangedListener(new g(this));
        touchObserverFrameLayout.setOnTouchListener(new g3.i(this, 1));
        o0.b(materialToolbar, new e(this));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById2, new androidx.compose.foundation.text.b(marginLayoutParams, marginLayoutParams.leftMargin, marginLayoutParams.rightMargin));
        setUpStatusBarSpacer(getStatusBarHeight());
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new e(this));
    }
}
