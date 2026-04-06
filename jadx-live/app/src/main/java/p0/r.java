package p0;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements q {
    @Override // p0.q
    public final Class a() {
        return InputStream.class;
    }

    @Override // p0.q
    public final Object b(File file) {
        return new FileInputStream(file);
    }

    @Override // p0.q
    public final void c(Object obj) throws IOException {
        ((InputStream) obj).close();
    }
}
