package com.google.firebase.platforminfo;

import androidx.annotation.Nullable;
import d9.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    @Nullable
    public static String detectVersion() {
        try {
            return k.n.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
