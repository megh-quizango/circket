package p0;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements q {
    @Override // p0.q
    public final Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // p0.q
    public final Object b(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // p0.q
    public final void c(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }
}
