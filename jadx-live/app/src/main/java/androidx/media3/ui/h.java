package androidx.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f760a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f760a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        switch (this.f760a) {
            case 0:
                ((PlayerControlViewLayoutManager) this.b).onLayoutChange(view, i10, i11, i12, i13, i14, i15, i16, i17);
                break;
            default:
                ((PlayerControlView) this.b).onLayoutChange(view, i10, i11, i12, i13, i14, i15, i16, i17);
                break;
        }
    }
}
