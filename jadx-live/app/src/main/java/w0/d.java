package w0;

import android.util.Log;
import j0.m;
import java.io.File;
import java.io.IOException;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d implements m {
    @Override // j0.c
    public final boolean a(Object obj, File file, j0.j jVar) throws Throwable {
        try {
            f1.c.d(((i0.f) ((i) ((c) ((i0) obj).get()).f3940j.b).f3945a).d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    @Override // j0.m
    public final int b(j0.j jVar) {
        return 1;
    }
}
