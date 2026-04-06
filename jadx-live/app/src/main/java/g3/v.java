package g3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends ArrayAdapter {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f2166j;
    public ColorStateList k;
    public final /* synthetic */ w l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Context context, int i10, String[] strArr) {
        super(context, i10, strArr);
        this.l = wVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        w wVar = this.l;
        ColorStateList colorStateList2 = wVar.f2168q;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.k = colorStateList;
        if (wVar.p != 0 && wVar.f2168q != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{ColorUtils.compositeColors(wVar.f2168q.getColorForState(iArr3, 0), wVar.p), ColorUtils.compositeColors(wVar.f2168q.getColorForState(iArr2, 0), wVar.p), wVar.p});
        }
        this.f2166j = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            w wVar = this.l;
            Drawable rippleDrawable = null;
            if (wVar.getText().toString().contentEquals(textView.getText()) && wVar.p != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(wVar.p);
                if (this.k != null) {
                    colorDrawable.setTintList(this.f2166j);
                    rippleDrawable = new RippleDrawable(this.k, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
