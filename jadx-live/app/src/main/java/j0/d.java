package j0;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends IOException {
    public d(int i10) {
        this("Http request failed", i10);
    }

    @Deprecated
    public d(String str) {
        this(str, -1);
    }

    public d(String str, int i10) {
        this(str, i10, null);
    }

    public d(String str, int i10, @Nullable Throwable th) {
        super(str + ", status code: " + i10, th);
    }
}
