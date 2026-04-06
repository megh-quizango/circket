package androidx.datastore.core;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class State<T> {
    private final int version;

    public /* synthetic */ State(int i10, k kVar) {
        this(i10);
    }

    public final int getVersion() {
        return this.version;
    }

    private State(int i10) {
        this.version = i10;
    }
}
