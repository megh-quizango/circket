package com.google.android.material.timepicker;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1449j;
    public final /* synthetic */ Object k;

    public /* synthetic */ g(Object obj, int i10) {
        this.f1449j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1449j) {
            case 0:
                Object obj = ((MaterialTimePicker) this.k).f1433r;
                if (obj instanceof s) {
                    ((s) obj).b();
                }
                break;
            default:
                ((j) this.k).b();
                break;
        }
    }
}
