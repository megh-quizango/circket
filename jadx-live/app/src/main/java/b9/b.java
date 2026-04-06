package b9;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f898j;

    public /* synthetic */ b(int i10) {
        this.f898j = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f898j) {
            case 0:
                return a.f897a;
            case 1:
                return c.f899a;
            case 2:
                return d.f900a;
            case 3:
                return e.f901a;
            default:
                return null;
        }
    }
}
