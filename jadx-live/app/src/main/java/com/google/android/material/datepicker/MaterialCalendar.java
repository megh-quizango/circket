package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$integer;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialCalendar<S> extends x {
    public int k;
    public b l;
    public f m;
    public r n;
    public int o;
    public d p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RecyclerView f1214q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f1215r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f1216s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f1217t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f1218u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f1219v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MaterialButton f1220w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public AccessibilityManager f1221x;

    public final void b(r rVar) {
        v vVar = (v) this.f1215r.getAdapter();
        int iD = vVar.f1255a.f1235j.d(rVar);
        AccessibilityManager accessibilityManager = this.f1221x;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iD2 = iD - vVar.f1255a.f1235j.d(this.n);
            boolean z10 = Math.abs(iD2) > 3;
            boolean z11 = iD2 > 0;
            this.n = rVar;
            if (z10 && z11) {
                this.f1215r.scrollToPosition(iD - 3);
                this.f1215r.post(new i(this, iD, 0));
            } else if (z10) {
                this.f1215r.scrollToPosition(iD + 3);
                this.f1215r.post(new i(this, iD, 0));
            } else {
                this.f1215r.post(new i(this, iD, 0));
            }
        } else {
            this.n = rVar;
            this.f1215r.scrollToPosition(iD);
        }
        d(iD);
    }

    public final void c(int i10) {
        this.o = i10;
        if (i10 == 2) {
            this.f1214q.getLayoutManager().scrollToPosition(this.n.l - ((d0) this.f1214q.getAdapter()).f1239a.l.f1235j.l);
            this.f1218u.setVisibility(0);
            this.f1219v.setVisibility(8);
            this.f1216s.setVisibility(8);
            this.f1217t.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            this.f1218u.setVisibility(8);
            this.f1219v.setVisibility(0);
            this.f1216s.setVisibility(0);
            this.f1217t.setVisibility(0);
            b(this.n);
        }
    }

    public final void d(int i10) {
        this.f1217t.setEnabled(i10 + 1 < this.f1215r.getAdapter().getItemCount());
        this.f1216s.setEnabled(i10 - 1 >= 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.k = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.l = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.m = (f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.n = (r) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.k);
        this.p = new d(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f1221x = (AccessibilityManager) requireContext().getSystemService("accessibility");
        r rVar = this.l.f1235j;
        if (MaterialDatePicker.d(contextThemeWrapper, R.attr.windowFullscreen)) {
            i10 = R$layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = R$layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i12 = s.m;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding) * (i12 - 1)) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i12) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(R$id.mtrl_calendar_days_of_week);
        ViewCompat.setAccessibilityDelegate(gridView, new j(0));
        int i13 = this.l.n;
        gridView.setAdapter((ListAdapter) (i13 > 0 ? new g(i13) : new g()));
        gridView.setNumColumns(rVar.m);
        gridView.setEnabled(false);
        this.f1215r = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_months);
        this.f1215r.setLayoutManager(new k(this, getContext(), i11, i11));
        this.f1215r.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.l, this.m, new l(this));
        this.f1215r.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R$integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
        this.f1214q = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f1214q.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f1214q.setAdapter(new d0(this));
            this.f1214q.addItemDecoration(new m(this));
        }
        View viewFindViewById = viewInflate.findViewById(R$id.month_navigation_fragment_toggle);
        b bVar = vVar.f1255a;
        if (viewFindViewById != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R$id.month_navigation_fragment_toggle);
            this.f1220w = materialButton;
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            ViewCompat.setAccessibilityDelegate(this.f1220w, new n(this));
            View viewFindViewById2 = viewInflate.findViewById(R$id.month_navigation_previous);
            this.f1216s = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById3 = viewInflate.findViewById(R$id.month_navigation_next);
            this.f1217t = viewFindViewById3;
            viewFindViewById3.setTag("NAVIGATION_NEXT_TAG");
            this.f1218u = viewInflate.findViewById(R$id.mtrl_calendar_year_selector_frame);
            this.f1219v = viewInflate.findViewById(R$id.mtrl_calendar_day_selector_frame);
            c(1);
            this.f1220w.setText(this.n.c());
            this.f1215r.addOnScrollListener(new o(this, vVar));
            int i14 = 1;
            this.f1220w.setOnClickListener(new b4.a(this, i14));
            this.f1217t.setOnClickListener(new h(this, vVar, i14));
            this.f1216s.setOnClickListener(new h(this, vVar, 0));
            d(bVar.f1235j.d(this.n));
        }
        if (!MaterialDatePicker.d(contextThemeWrapper, R.attr.windowFullscreen)) {
            new PagerSnapHelper().attachToRecyclerView(this.f1215r);
        }
        this.f1215r.scrollToPosition(bVar.f1235j.d(this.n));
        ViewCompat.setAccessibilityDelegate(this.f1215r, new j(1));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.k);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.l);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.m);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.n);
    }
}
