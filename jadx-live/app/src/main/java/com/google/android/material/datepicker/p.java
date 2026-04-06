package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1250j;
    public final /* synthetic */ View k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;

    public p(View view, int i10, int i11, int i12, int i13) {
        this.f1250j = i10;
        this.k = view;
        this.l = i11;
        this.m = i12;
        this.n = i13;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        View view2 = this.k;
        int i10 = this.f1250j;
        if (i10 >= 0) {
            view2.getLayoutParams().height = i10 + insets.top;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(this.l + insets.left, this.m + insets.top, this.n + insets.right, view2.getPaddingBottom());
        return windowInsetsCompat;
    }
}
