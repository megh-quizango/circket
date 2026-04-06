package com.google.firebase.database.android;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.database.core.TokenProvider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements OnSuccessListener, OnFailureListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1509j;
    public final /* synthetic */ TokenProvider.GetTokenCompletionListener k;

    public /* synthetic */ b(TokenProvider.GetTokenCompletionListener getTokenCompletionListener, int i10) {
        this.f1509j = i10;
        this.k = getTokenCompletionListener;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        switch (this.f1509j) {
            case 1:
                AndroidAppCheckTokenProvider.lambda$getToken$2(this.k, exc);
                break;
            default:
                AndroidAuthTokenProvider.lambda$getToken$2(this.k, exc);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f1509j) {
            case 0:
                AndroidAppCheckTokenProvider.lambda$getToken$1(this.k, (AppCheckTokenResult) obj);
                break;
            default:
                AndroidAuthTokenProvider.lambda$getToken$1(this.k, (GetTokenResult) obj);
                break;
        }
    }
}
