package e0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1880a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1880a) {
            case 0:
                return new PathMeasure();
            case 1:
                return new Path();
            case 2:
                return new Path();
            case 3:
                return new float[4];
            default:
                return new Random();
        }
    }
}
