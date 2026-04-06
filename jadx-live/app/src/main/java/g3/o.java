package g3;

import android.util.SparseArray;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f2137a = new SparseArray();
    public final p b;
    public final int c;
    public final int d;

    public o(p pVar, TintTypedArray tintTypedArray) {
        this.b = pVar;
        this.c = tintTypedArray.getResourceId(R$styleable.TextInputLayout_endIconDrawable, 0);
        this.d = tintTypedArray.getResourceId(R$styleable.TextInputLayout_passwordToggleDrawable, 0);
    }
}
