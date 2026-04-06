package androidx.navigationevent;

import android.window.OnBackInvokedCallback;
import u2.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f769a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f769a = i10;
        this.b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f769a) {
            case 0:
                ((OnBackInvokedInput) this.b).dispatchOnBackCompleted();
                break;
            default:
                ((b) this.b).d();
                break;
        }
    }
}
