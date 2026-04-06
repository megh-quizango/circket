package m2;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import x2.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static int a(Context context, int i10, int i11) {
        Integer numValueOf;
        TypedValue typedValueA = c.a(context, i10);
        if (typedValueA != null) {
            int i12 = typedValueA.resourceId;
            numValueOf = Integer.valueOf(i12 != 0 ? ContextCompat.getColor(context, i12) : typedValueA.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i11;
    }

    public static int b(View view, int i10) {
        Context context = view.getContext();
        TypedValue typedValueC = c.c(view.getContext(), i10, view.getClass().getCanonicalName());
        int i11 = typedValueC.resourceId;
        return i11 != 0 ? ContextCompat.getColor(context, i11) : typedValueC.data;
    }

    public static boolean c(int i10) {
        return i10 != 0 && ColorUtils.calculateLuminance(i10) > 0.5d;
    }

    public static int d(float f, int i10, int i11) {
        return ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i11, Math.round(Color.alpha(i11) * f)), i10);
    }
}
