package androidx.compose.runtime.internal;

import androidx.compose.runtime.ComposeCompilerApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DecoyKt {
    @ComposeCompilerApi
    public static final Void illegalDecoyCallException(String str) {
        throw new IllegalStateException(a5.a.k("Function ", str, " should have been replaced by compiler."));
    }
}
