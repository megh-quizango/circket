package z3;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.Activity.FirstPageActivity;
import o3.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4086j;
    public final /* synthetic */ FirstPageActivity k;

    public /* synthetic */ b(FirstPageActivity firstPageActivity, int i10) {
        this.f4086j = i10;
        this.k = firstPageActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4086j) {
            case 0:
                p4.j.a(this.k, new x(this, 13), true);
                break;
            case 1:
                p4.j.a(this.k, new x(this, 15), true);
                break;
            default:
                p4.j.a(this.k, new x(this, 17), true);
                break;
        }
    }
}
