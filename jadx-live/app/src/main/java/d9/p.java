package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends Error {
    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String message) {
        super(message);
        kotlin.jvm.internal.s.g(message, "message");
    }

    public /* synthetic */ p(String str, int i10, kotlin.jvm.internal.k kVar) {
        this((i10 & 1) != 0 ? "An operation is not implemented." : str);
    }
}
