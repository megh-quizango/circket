package a4;

import android.view.View;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f140j;
    public final /* synthetic */ k k;

    public j(k kVar, int i10) {
        this.k = kVar;
        this.f140j = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FlowManage.showRewardedVideoView(this.k.b, new g(this, 1));
    }
}
