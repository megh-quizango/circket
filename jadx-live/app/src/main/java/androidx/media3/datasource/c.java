package androidx.media3.datasource;

import androidx.media3.datasource.DefaultHttpDataSource;
import java.util.Map;
import o3.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f570j;

    public /* synthetic */ c(int i10) {
        this.f570j = i10;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        switch (this.f570j) {
            case 0:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Map.Entry) obj);
            case 1:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$keySet$0((String) obj);
            default:
                return HttpDataSource.lambda$static$0((String) obj);
        }
    }
}
