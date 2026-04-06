package com.google.firebase.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.GetTokenResult;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface InternalTokenProvider {
    @NonNull
    @KeepForSdk
    Task<GetTokenResult> getAccessToken(boolean z10);

    @Nullable
    @KeepForSdk
    String getUid();
}
