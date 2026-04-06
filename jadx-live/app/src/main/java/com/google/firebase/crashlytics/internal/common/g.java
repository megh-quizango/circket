package com.google.firebase.crashlytics.internal.common;

import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1497j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ long l;
    public final /* synthetic */ Object m;

    public /* synthetic */ g(VideoRendererEventListener.EventDispatcher eventDispatcher, Object obj, long j10) {
        this.f1497j = 2;
        this.k = eventDispatcher;
        this.m = obj;
        this.l = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1497j) {
            case 0:
                ((CrashlyticsCore) this.k).lambda$log$2(this.l, (String) this.m);
                break;
            case 1:
                ((CrashlyticsCore) this.k).lambda$log$3(this.l, (String) this.m);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.k).lambda$renderedFirstFrame$6(this.m, this.l);
                break;
        }
    }

    public /* synthetic */ g(CrashlyticsCore crashlyticsCore, long j10, String str, int i10) {
        this.f1497j = i10;
        this.k = crashlyticsCore;
        this.l = j10;
        this.m = str;
    }
}
