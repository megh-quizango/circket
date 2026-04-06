package androidx.datastore.core.okio;

import kotlin.jvm.internal.t;
import okio.Path;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class OkioStorage$canonicalPath$2 extends t implements a {
    final /* synthetic */ OkioStorage<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioStorage$canonicalPath$2(OkioStorage<T> okioStorage) {
        super(0);
        this.this$0 = okioStorage;
    }

    @Override // s9.a
    public final Path invoke() {
        Path path = (Path) ((OkioStorage) this.this$0).producePath.invoke();
        boolean zIsAbsolute = path.isAbsolute();
        OkioStorage<T> okioStorage = this.this$0;
        if (zIsAbsolute) {
            return path.normalized();
        }
        throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + ((OkioStorage) okioStorage).producePath + ", instead got " + path).toString());
    }
}
