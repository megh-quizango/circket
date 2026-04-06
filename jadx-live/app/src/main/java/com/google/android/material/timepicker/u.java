package com.google.android.material.timepicker;

import android.view.View;
import com.google.android.material.R$id;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1463j;
    public final /* synthetic */ Object k;

    public /* synthetic */ u(Object obj, int i10) {
        this.f1463j = i10;
        this.k = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1463j) {
            case 0:
                m mVar = ((TimePickerView) this.k).p;
                if (mVar != null) {
                    mVar.b(((Integer) view.getTag(R$id.selection_type)).intValue(), true);
                }
                break;
            default:
                ((s) this.k).a(((Integer) view.getTag(R$id.selection_type)).intValue());
                break;
        }
    }
}
