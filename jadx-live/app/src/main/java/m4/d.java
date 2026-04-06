package m4;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentSummary;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2636j;
    public final /* synthetic */ FragmentSummary k;

    public /* synthetic */ d(FragmentSummary fragmentSummary, int i10) {
        this.f2636j = i10;
        this.k = fragmentSummary;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2636j) {
            case 0:
                this.k.b();
                break;
            default:
                this.k.b();
                break;
        }
    }
}
