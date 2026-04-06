package d3;

import android.os.Handler;
import android.os.Message;
import com.bumptech.glide.load.data.i;
import w0.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1795j;
    public final /* synthetic */ Object k;

    public /* synthetic */ f(Object obj, int i10) {
        this.f1795j = i10;
        this.k = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f1795j) {
            case 0:
                if (message.what != 0) {
                    return false;
                }
                i iVar = (i) this.k;
                if (message.obj != null) {
                    throw new ClassCastException();
                }
                synchronized (iVar.f1014j) {
                    throw null;
                }
            default:
                w0.i iVar2 = (w0.i) this.k;
                int i10 = message.what;
                if (i10 == 1) {
                    iVar2.b((g) message.obj);
                    return true;
                }
                if (i10 == 2) {
                    iVar2.d.k((g) message.obj);
                }
                return false;
        }
    }
}
