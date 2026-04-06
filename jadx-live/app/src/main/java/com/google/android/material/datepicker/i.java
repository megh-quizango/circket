package com.google.android.material.datepicker;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1243j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public /* synthetic */ i(Object obj, int i10, int i11) {
        this.f1243j = i11;
        this.l = obj;
        this.k = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1243j) {
            case 0:
                ((MaterialCalendar) this.l).f1215r.smoothScrollToPosition(this.k);
                break;
            default:
                ((v2.f) this.l).i(this.k);
                break;
        }
    }
}
