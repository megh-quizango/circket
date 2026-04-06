package androidx.media3.common.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements ThreadFactory {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f566j;
    public final /* synthetic */ String k;

    public /* synthetic */ f(String str, int i10) {
        this.f566j = i10;
        this.k = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f566j) {
            case 0:
                return Util.lambda$newSingleThreadExecutor$3(this.k, runnable);
            default:
                return Util.lambda$newSingleThreadScheduledExecutor$4(this.k, runnable);
        }
    }
}
