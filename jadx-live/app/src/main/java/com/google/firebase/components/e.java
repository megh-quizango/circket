package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.inject.Provider;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1476j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f1476j = i10;
        this.l = obj;
        this.k = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1476j) {
            case 0:
                ((OptionalProvider) this.l).set((Provider) this.k);
                break;
            case 1:
                ((LazySet) this.l).add((Provider) this.k);
                break;
            default:
                EventBus.lambda$publish$0((Map.Entry) this.l, (Event) this.k);
                break;
        }
    }
}
