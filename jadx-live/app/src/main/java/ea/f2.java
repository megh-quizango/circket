package ea;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends CancellationException {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient i1 f1940j;

    public f2(String str, i1 i1Var) {
        super(str);
        this.f1940j = i1Var;
    }

    public f2(String str) {
        this(str, null);
    }
}
