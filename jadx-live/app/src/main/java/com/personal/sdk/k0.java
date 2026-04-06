package com.personal.sdk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f1731j;
    public final /* synthetic */ Activity k;

    public k0(String str, Activity activity) {
        this.f1731j = str;
        this.k = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.k.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f1731j)));
        } catch (ActivityNotFoundException unused) {
        }
    }
}
