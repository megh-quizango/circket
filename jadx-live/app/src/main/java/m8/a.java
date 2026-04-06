package m8;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2639j;

    public a(int i10) {
        this.f2639j = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new ArrayList(this.f2639j);
    }
}
