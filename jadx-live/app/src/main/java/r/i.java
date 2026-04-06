package r;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public SparseArrayCompat h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LongSparseArray f3009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f3010j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f3008a = new e0();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        e0.e.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = e0.l.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                y yVar = (y) entry.getValue();
                float f = this.e / fC;
                y yVar2 = new y((int) (yVar.f3040a * f), (int) (yVar.b * f), yVar.c, yVar.d, yVar.e);
                Bitmap bitmap = yVar.f;
                if (bitmap != null) {
                    yVar2.f = Bitmap.createScaledBitmap(bitmap, yVar2.f3040a, yVar2.b, true);
                }
                map.put(str, yVar2);
            }
        }
        this.e = fC;
        return this.d;
    }

    public final x.i d(String str) {
        int size = this.g.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.i iVar = (x.i) this.g.get(i10);
            String str2 = iVar.f3971a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return iVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.f3010j;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            sb.append(((a0.f) obj).a("\t"));
        }
        return sb.toString();
    }
}
