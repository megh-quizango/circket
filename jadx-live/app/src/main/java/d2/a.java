package d2;

import android.content.Context;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import v2.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a extends f {
    public a(@NonNull Context context) {
        super(context);
    }

    @Override // v2.f
    @DimenRes
    public int getItemDefaultMarginResId() {
        return R$dimen.design_bottom_navigation_margin;
    }

    @Override // v2.f
    @LayoutRes
    public int getItemLayoutResId() {
        return R$layout.design_bottom_navigation_item;
    }
}
