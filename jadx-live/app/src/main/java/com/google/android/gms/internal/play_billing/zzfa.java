package com.google.android.gms.internal.play_billing;

import androidx.compose.foundation.b;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfa extends IOException {
    public zzfa() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzfa(long j10, long j11, int i10, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbX = b.x(j10, "Pos: ", ", limit: ");
        sbX.append(j11);
        sbX.append(", len: ");
        sbX.append(i10);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbX.toString()), th);
    }

    public zzfa(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
