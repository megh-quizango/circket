package p0;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements e {
    @Override // p0.e
    public final Class a() {
        return InputStream.class;
    }

    @Override // p0.e
    public final Object b(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }
}
