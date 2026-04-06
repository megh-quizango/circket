package h9;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f2236j;

    /* JADX WARN: Multi-variable type inference failed */
    public a(s9.a aVar) {
        this.f2236j = (t) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.t, s9.a] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.f2236j.invoke();
    }
}
