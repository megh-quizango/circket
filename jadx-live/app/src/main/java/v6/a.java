package v6;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private boolean isDeniedByLifecycleCallback;
    private boolean isOneSignalPayload;
    private boolean isWorkManagerProcessing;

    public final boolean isProcessed() {
        return !this.isOneSignalPayload || this.isDeniedByLifecycleCallback || this.isWorkManagerProcessing;
    }

    public final boolean isWorkManagerProcessing() {
        return this.isWorkManagerProcessing;
    }

    public final void setDeniedByLifecycleCallback(boolean z10) {
        this.isDeniedByLifecycleCallback = z10;
    }

    public final void setOneSignalPayload(boolean z10) {
        this.isOneSignalPayload = z10;
    }

    public final void setWorkManagerProcessing(boolean z10) {
        this.isWorkManagerProcessing = z10;
    }
}
