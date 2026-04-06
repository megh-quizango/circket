package okhttp3.internal.connection;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class AddressPolicy {
    public final long backoffDelayMillis;
    public final int backoffJitterMillis;
    public final int minimumConcurrentCalls;

    public AddressPolicy() {
        this(0, 0L, 0, 7, null);
    }

    public AddressPolicy(int i10, long j10, int i11) {
        this.minimumConcurrentCalls = i10;
        this.backoffDelayMillis = j10;
        this.backoffJitterMillis = i11;
    }

    public /* synthetic */ AddressPolicy(int i10, long j10, int i11, int i12, k kVar) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 60000L : j10, (i12 & 4) != 0 ? 100 : i11);
    }
}
