package e2;

import android.R;
import android.content.res.TypedArray;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1887j;
    public final /* synthetic */ com.google.android.material.bottomsheet.e k;

    public /* synthetic */ e(com.google.android.material.bottomsheet.e eVar, int i10) {
        this.f1887j = i10;
        this.k = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1887j) {
            case 0:
                com.google.android.material.bottomsheet.e eVar = this.k;
                if (eVar.n && eVar.isShowing()) {
                    if (!eVar.p) {
                        TypedArray typedArrayObtainStyledAttributes = eVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        eVar.o = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        eVar.p = true;
                    }
                    if (eVar.o) {
                        eVar.cancel();
                    }
                    break;
                }
                break;
            default:
                this.k.dismiss();
                break;
        }
    }
}
