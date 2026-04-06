package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.source.SingleSampleMediaSource;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f693j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f693j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f693j) {
            case 0:
                return ProgressiveMediaSource.Factory.lambda$setDownloadExecutor$1((a0) this.k, (Consumer) this.l);
            case 1:
                return SingleSampleMediaSource.Factory.lambda$setDownloadExecutor$0((a0) this.k, (Consumer) this.l);
            default:
                return ((DefaultMediaSourceFactory.DelegateFactoryLoader) this.k).lambda$loadSupplier$4((DataSource.Factory) this.l);
        }
    }
}
