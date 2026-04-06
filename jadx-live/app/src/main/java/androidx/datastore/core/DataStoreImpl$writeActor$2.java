package androidx.datastore.core;

import androidx.datastore.core.Message;
import d9.r0;
import ea.r;
import ea.v;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DataStoreImpl$writeActor$2 extends t implements e {
    public static final DataStoreImpl$writeActor$2 INSTANCE = new DataStoreImpl$writeActor$2();

    public DataStoreImpl$writeActor$2() {
        super(2);
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Message.Update) obj, (Throwable) obj2);
        return r0.f1833a;
    }

    public final void invoke(Message.Update<T> msg, Throwable th) {
        s.g(msg, "msg");
        r ack = msg.getAck();
        if (th == null) {
            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        ea.s sVar = (ea.s) ack;
        sVar.getClass();
        sVar.N(new v(th, false, 2, null));
    }
}
