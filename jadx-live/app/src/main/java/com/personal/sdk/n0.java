package com.personal.sdk;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements b1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1739a;
    public final /* synthetic */ RelativeLayout b;

    public n0(ViewGroup viewGroup, RelativeLayout relativeLayout) {
        this.f1739a = viewGroup;
        this.b = relativeLayout;
    }

    @Override // b1.f
    public final void a(Object obj) {
        this.b.setVisibility(8);
    }

    @Override // b1.f
    public final void b() {
        ViewGroup viewGroup = this.f1739a;
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        this.b.setVisibility(0);
    }
}
