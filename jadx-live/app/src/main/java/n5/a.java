package n5;

import android.content.DialogInterface;
import com.onesignal.notifications.internal.registration.impl.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2711j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2711j = i10;
        this.k = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2711j) {
            case 0:
                d.show$lambda$0((c) this.k, dialogInterface, i10);
                break;
            case 1:
                d.show$lambda$1((c) this.k, dialogInterface, i10);
                break;
            default:
                a.b.invokeSuspend$lambda$1((com.onesignal.notifications.internal.registration.impl.a) this.k, dialogInterface, i10);
                break;
        }
    }
}
