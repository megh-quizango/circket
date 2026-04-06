package g3;

import com.google.android.material.internal.CheckableImageButton;
import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends q {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(p pVar, int i10) {
        super(pVar);
        this.e = i10;
    }

    @Override // g3.q
    public void q() {
        switch (this.e) {
            case 0:
                p pVar = this.b;
                pVar.f2146x = null;
                CheckableImageButton checkableImageButton = pVar.p;
                checkableImageButton.setOnLongClickListener(null);
                f0.W(checkableImageButton, null);
                break;
        }
    }
}
