package com.google.android.material.timepicker;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1450j;
    public final /* synthetic */ MaterialTimePicker k;

    public /* synthetic */ h(MaterialTimePicker materialTimePicker, int i10) {
        this.f1450j = i10;
        this.k = materialTimePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1450j) {
            case 0:
                MaterialTimePicker materialTimePicker = this.k;
                Iterator it = materialTimePicker.f1431j.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                materialTimePicker.dismiss();
                break;
            case 1:
                MaterialTimePicker materialTimePicker2 = this.k;
                Iterator it2 = materialTimePicker2.k.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                materialTimePicker2.dismiss();
                break;
            default:
                MaterialTimePicker materialTimePicker3 = this.k;
                materialTimePicker3.C = materialTimePicker3.C == 0 ? 1 : 0;
                materialTimePicker3.b(materialTimePicker3.A);
                break;
        }
    }
}
