package com.google.firebase.messaging;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements OnSuccessListener, FirebaseInstanceIdInternal.NewTokenListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1536j;
    public final /* synthetic */ FirebaseMessaging k;

    public /* synthetic */ h(FirebaseMessaging firebaseMessaging, int i10) {
        this.f1536j = i10;
        this.k = firebaseMessaging;
    }

    @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
    public void onNewToken(String str) {
        this.k.lambda$new$1(str);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f1536j) {
            case 0:
                this.k.lambda$new$3((TopicsSubscriber) obj);
                break;
            case 1:
            default:
                this.k.lambda$handleProxiedNotificationData$5((CloudMessage) obj);
                break;
            case 2:
                this.k.lambda$setNotificationDelegationEnabled$6((Void) obj);
                break;
        }
    }
}
