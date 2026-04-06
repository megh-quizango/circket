package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R$string;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends a {
    public final /* synthetic */ int b;
    public final /* synthetic */ Resources c;
    public final /* synthetic */ k d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Context context, int i10, Resources resources, k kVar, int i11) {
        super(context, i10);
        this.b = i11;
        this.c = resources;
        this.d = kVar;
    }

    @Override // com.google.android.material.timepicker.a, androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        switch (this.b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                StringBuilder sb = new StringBuilder();
                sb.append(this.c.getString(R$string.material_timepicker_hour));
                sb.append(" ");
                Resources resources = view.getResources();
                k kVar = this.d;
                sb.append(resources.getString(kVar.l == 1 ? R$string.material_hour_24h_suffix : R$string.material_hour_suffix, String.valueOf(kVar.b())));
                accessibilityNodeInfoCompat.setContentDescription(sb.toString());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setContentDescription(this.c.getString(R$string.material_timepicker_minute) + " " + view.getResources().getString(R$string.material_minute_suffix, String.valueOf(this.d.n)));
                break;
        }
    }
}
