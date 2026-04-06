package s4;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.nabinbhandari.android.permissions.PermissionsActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3246j;
    public final /* synthetic */ PermissionsActivity k;

    public /* synthetic */ b(PermissionsActivity permissionsActivity, int i10) {
        this.f3246j = i10;
        this.k = permissionsActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f3246j;
        PermissionsActivity permissionsActivity = this.k;
        switch (i11) {
            case 0:
                if (i10 != -1) {
                    a aVar = PermissionsActivity.n;
                    permissionsActivity.a();
                } else {
                    permissionsActivity.requestPermissions(PermissionsActivity.b(permissionsActivity.k), 6937);
                }
                break;
            case 1:
                a aVar2 = PermissionsActivity.n;
                permissionsActivity.a();
                break;
            default:
                permissionsActivity.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", permissionsActivity.getPackageName(), null)), 6739);
                break;
        }
    }
}
