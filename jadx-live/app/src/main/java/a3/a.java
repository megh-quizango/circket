package a3;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f129i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f130j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f131a;
    public final Paint b;
    public final Paint c;
    public int d;
    public int e;
    public int f;
    public final Path g;
    public final Paint h;

    public a() {
        this(ViewCompat.MEASURED_STATE_MASK);
    }

    public final void a(int i10) {
        this.d = ColorUtils.setAlphaComponent(i10, 68);
        this.e = ColorUtils.setAlphaComponent(i10, 20);
        this.f = ColorUtils.setAlphaComponent(i10, 0);
        this.f131a.setColor(this.d);
    }

    public a(int i10) {
        this.g = new Path();
        Paint paint = new Paint();
        this.h = paint;
        this.f131a = new Paint();
        a(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint2);
    }
}
