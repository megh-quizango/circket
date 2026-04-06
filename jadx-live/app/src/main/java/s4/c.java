package s4;

import android.content.DialogInterface;
import com.nabinbhandari.android.permissions.PermissionsActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3247j;
    public final /* synthetic */ PermissionsActivity k;

    public /* synthetic */ c(PermissionsActivity permissionsActivity, int i10) {
        this.f3247j = i10;
        this.k = permissionsActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i10 = this.f3247j;
        PermissionsActivity permissionsActivity = this.k;
        switch (i10) {
            case 0:
                a aVar = PermissionsActivity.n;
                permissionsActivity.a();
                break;
            default:
                a aVar2 = PermissionsActivity.n;
                permissionsActivity.a();
                break;
        }
    }
}
