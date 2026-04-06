package com.google.firebase.crashlytics;

import com.google.firebase.crashlytics.CustomKeysAndValues;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class KeyValueBuilder {
    private final CustomKeysAndValues.Builder builder;

    private KeyValueBuilder(CustomKeysAndValues.Builder builder) {
        this.builder = builder;
    }

    public final CustomKeysAndValues build$com_google_firebase_firebase_crashlytics() {
        CustomKeysAndValues customKeysAndValuesBuild = this.builder.build();
        s.f(customKeysAndValuesBuild, "build(...)");
        return customKeysAndValuesBuild;
    }

    public final void key(String key, boolean z10) {
        s.g(key, "key");
        this.builder.putBoolean(key, z10);
    }

    public final void key(String key, double d) {
        s.g(key, "key");
        this.builder.putDouble(key, d);
    }

    public KeyValueBuilder() {
        this(new CustomKeysAndValues.Builder());
    }

    public final void key(String key, float f) {
        s.g(key, "key");
        this.builder.putFloat(key, f);
    }

    public final void key(String key, int i10) {
        s.g(key, "key");
        this.builder.putInt(key, i10);
    }

    public final void key(String key, long j10) {
        s.g(key, "key");
        this.builder.putLong(key, j10);
    }

    public final void key(String key, String value) {
        s.g(key, "key");
        s.g(value, "value");
        this.builder.putString(key, value);
    }
}
