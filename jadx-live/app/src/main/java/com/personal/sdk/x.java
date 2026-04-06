package com.personal.sdk;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a0 f1758j;

    public x(a0 a0Var) {
        this.f1758j = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSplashActivity.dialog.dismiss();
        this.f1758j.o.finishAffinity();
    }
}
