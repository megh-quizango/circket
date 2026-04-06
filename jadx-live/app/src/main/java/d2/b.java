package d2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.android.material.R$dimen;
import java.util.ArrayList;
import v2.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends j {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f1783k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f1784l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f1785m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f1786n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f1787o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ArrayList f1788p0;

    public b(@NonNull Context context) {
        super(context);
        this.f1788p0 = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f1783k0 = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_max_width);
        this.f1784l0 = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_min_width);
        this.f1785m0 = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_max_width);
        this.f1786n0 = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // v2.j
    public final a e(Context context) {
        return new a(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                if (getLayoutDirection() == 1) {
                    int i17 = i14 - measuredWidth;
                    childAt.layout(i17 - childAt.getMeasuredWidth(), 0, i17, i15);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i15);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.b.onMeasure(int, int):void");
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.f1787o0 = z10;
    }
}
