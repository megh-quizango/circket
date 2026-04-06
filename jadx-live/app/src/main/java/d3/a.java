package d3;

import android.os.Handler;
import android.os.Message;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1789j;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f1789j) {
            case 0:
                int i10 = message.what;
                if (i10 == 0) {
                    message.obj.getClass();
                    throw new ClassCastException();
                }
                if (i10 != 1) {
                    return false;
                }
                message.obj.getClass();
                throw new ClassCastException();
            default:
                if (message.what != 1) {
                    return false;
                }
                ((i0) message.obj).recycle();
                return true;
        }
    }
}
