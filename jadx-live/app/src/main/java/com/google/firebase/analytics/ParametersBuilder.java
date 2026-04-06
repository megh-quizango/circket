package com.google.firebase.analytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(@NonNull String key, double d) {
        s.g(key, "key");
        this.zza.putDouble(key, d);
    }

    public final void param(@NonNull String key, long j10) {
        s.g(key, "key");
        this.zza.putLong(key, j10);
    }

    public final void param(@NonNull String key, @NonNull Bundle value) {
        s.g(key, "key");
        s.g(value, "value");
        this.zza.putBundle(key, value);
    }

    public final void param(@NonNull String key, @NonNull String value) {
        s.g(key, "key");
        s.g(value, "value");
        this.zza.putString(key, value);
    }

    public final void param(@NonNull String key, @NonNull Bundle[] value) {
        s.g(key, "key");
        s.g(value, "value");
        this.zza.putParcelableArray(key, value);
    }
}
