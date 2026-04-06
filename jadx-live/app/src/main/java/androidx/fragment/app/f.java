package androidx.fragment.app;

import android.content.Intent;
import android.content.res.Configuration;
import androidx.core.util.Consumer;
import androidx.work.InitializationExceptionHandler;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f509j;
    public final /* synthetic */ Object k;

    public /* synthetic */ f(Object obj, int i10) {
        this.f509j = i10;
        this.k = obj;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        switch (this.f509j) {
            case 0:
                ((FragmentActivity) this.k).lambda$init$1((Configuration) obj);
                break;
            case 1:
                ((FragmentActivity) this.k).lambda$init$2((Intent) obj);
                break;
            default:
                ((InitializationExceptionHandler) this.k).handleException((Throwable) obj);
                break;
        }
    }
}
