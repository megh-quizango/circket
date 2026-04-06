package androidx.media3.datasource;

import androidx.media3.datasource.DataSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements DataSource.Factory {
    @Override // androidx.media3.datasource.DataSource.Factory
    public final DataSource createDataSource() {
        return PlaceholderDataSource.b();
    }
}
