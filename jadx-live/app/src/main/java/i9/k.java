package i9;

import java.io.Serializable;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements j, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f2339j = new k();

    @Override // i9.j
    public final Object fold(Object obj, s9.e operation) {
        s.g(operation, "operation");
        return obj;
    }

    @Override // i9.j
    public final h get(i key) {
        s.g(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // i9.j
    public final j minusKey(i key) {
        s.g(key, "key");
        return this;
    }

    @Override // i9.j
    public final j plus(j context) {
        s.g(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
