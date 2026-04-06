package androidx.media3.exoplayer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f615j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d0(Object obj, int i10, int i11) {
        this.f615j = i11;
        this.l = obj;
        this.k = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f615j) {
            case 0:
                ((ExoPlayerImplInternal) this.l).lambda$setScrubbingModeEnabledInternal$2(this.k);
                break;
            default:
                ((StreamVolumeManager) this.l).lambda$new$0(this.k);
                break;
        }
    }
}
