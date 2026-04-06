package n1;

import java.util.concurrent.Executors;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Provider {
    @Override // javax.inject.Provider
    public final Object get() {
        return new v(Executors.newSingleThreadExecutor());
    }
}
