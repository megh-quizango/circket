package m0;

import android.graphics.Bitmap;
import android.os.Build;
import f1.q;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f2588a = new p();
    public final d0.c b = new d0.c(10);
    public final HashMap c = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f2589a;
        public int b;
        public Bitmap.Config c;

        public a(p pVar) {
            this.f2589a = pVar;
        }

        @Override // m0.m
        public final void a() {
            this.f2589a.d(this);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.b == aVar.b && q.b(this.c, aVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = this.b * 31;
            Bitmap.Config config = this.c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public final String toString() {
            return o.c(this.b, this.c);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(q.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iD = q.d(config) * i10 * i11;
        p pVar = this.f2588a;
        m mVarE = (m) ((ArrayDeque) pVar.b).poll();
        if (mVarE == null) {
            mVarE = pVar.e();
        }
        a aVar = (a) mVarE;
        aVar.b = iD;
        aVar.c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i12 = n.f2587a[config.ordinal()];
            configArr = i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? new Bitmap.Config[]{config} : h : g : f : d;
        } else {
            configArr = e;
        }
        int length = configArr.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i13];
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iD));
            if (num == null || num.intValue() > iD * 8) {
                i13++;
            } else if (num.intValue() != iD || (config2 != null ? !config2.equals(config) : config != null)) {
                pVar.d(aVar);
                int iIntValue = num.intValue();
                m mVarE2 = (m) ((ArrayDeque) pVar.b).poll();
                if (mVarE2 == null) {
                    mVarE2 = pVar.e();
                }
                aVar = (a) mVarE2;
                aVar.b = iIntValue;
                aVar.c = config2;
            }
        }
        Bitmap bitmap = (Bitmap) this.b.i(aVar);
        if (bitmap != null) {
            a(Integer.valueOf(aVar.b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = q.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        p pVar = this.f2588a;
        m mVarE = (m) ((ArrayDeque) pVar.b).poll();
        if (mVarE == null) {
            mVarE = pVar.e();
        }
        a aVar = (a) mVarE;
        aVar.b = iC;
        aVar.c = config;
        this.b.n(aVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(aVar.b));
        navigableMapD.put(Integer.valueOf(aVar.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbY = androidx.compose.foundation.b.y("SizeConfigStrategy{groupedMap=");
        sbY.append(this.b);
        sbY.append(", sortedSizes=(");
        HashMap map = this.c;
        for (Map.Entry entry : map.entrySet()) {
            sbY.append(entry.getKey());
            sbY.append('[');
            sbY.append(entry.getValue());
            sbY.append("], ");
        }
        if (!map.isEmpty()) {
            sbY.replace(sbY.length() - 2, sbY.length(), "");
        }
        sbY.append(")}");
        return sbY.toString();
    }
}
