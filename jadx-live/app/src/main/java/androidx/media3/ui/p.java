package androidx.media3.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f766j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ KeyEvent.Callback l;

    public /* synthetic */ p(Object obj, KeyEvent.Callback callback, int i10) {
        this.f766j = i10;
        this.k = obj;
        this.l = callback;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f766j) {
            case 0:
                ((TrackSelectionDialogBuilder) this.k).lambda$setUpDialogView$1((TrackSelectionView) this.l, dialogInterface, i10);
                break;
            default:
                com.onesignal.notifications.internal.registration.impl.a.access$openPlayStoreToApp((com.onesignal.notifications.internal.registration.impl.a) this.k, (Activity) this.l);
                break;
        }
    }
}
