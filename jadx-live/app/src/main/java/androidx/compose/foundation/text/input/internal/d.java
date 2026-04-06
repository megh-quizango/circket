package androidx.compose.foundation.text.input.internal;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f244j;
    public final /* synthetic */ IntConsumer k;
    public final /* synthetic */ int l;

    public /* synthetic */ d(IntConsumer intConsumer, int i10, int i11) {
        this.f244j = i11;
        this.k = intConsumer;
        this.l = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f244j) {
            case 0:
                this.k.accept(this.l);
                break;
            default:
                this.k.accept(this.l);
                break;
        }
    }
}
