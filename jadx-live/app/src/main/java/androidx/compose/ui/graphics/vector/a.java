package androidx.compose.ui.graphics.vector;

import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.fragment.app.Fragment;
import androidx.media3.common.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import androidx.savedstate.SavedStateReaderKt;
import d9.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static void A(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static void B(HashMap map, String str, Integer num, int i10, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i10));
    }

    public static PathBuilder C(float f, float f8, float f10, float f11) {
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(f, f8);
        pathBuilder.lineTo(f10, f11);
        return pathBuilder;
    }

    public static List D(PathBuilder pathBuilder, float f, float f8, float f10, float f11) {
        pathBuilder.lineTo(f, f8);
        pathBuilder.lineTo(f10, f11);
        pathBuilder.close();
        return pathBuilder.getNodes();
    }

    public static /* synthetic */ boolean a(int i10) {
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4 || i10 == 5) {
            return true;
        }
        throw null;
    }

    public static int b(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static int c(int i10, int i11, String str) {
        return str.length() + i10 + i11;
    }

    public static long d(Placeable.PlacementScope placementScope, Placeable placeable, Placeable placeable2, long j10) {
        placementScope.handleMotionFrameOfReferencePlacement(placeable);
        return IntOffset.m6971plusqkQi6aY(j10, placeable2.apparentToRealOffset);
    }

    public static PathBuilder e(float f, float f8, float f10, float f11) {
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(f, f8);
        pathBuilder.lineToRelative(f10, f11);
        return pathBuilder;
    }

    public static i f(String str) {
        SavedStateReaderKt.keyOrValueNotFoundError(str);
        return new i();
    }

    public static Object g(ArrayList arrayList, int i10) {
        return arrayList.get(arrayList.size() - i10);
    }

    public static String h(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String i(long j10, String str, StringBuilder sb) {
        sb.append(j10);
        sb.append(str);
        return sb.toString();
    }

    public static String j(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String k(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String l(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String m(StringBuilder sb, String str, int i10) {
        sb.append(str);
        sb.append(i10);
        return sb.toString();
    }

    public static String n(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder p(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static List q(PathBuilder pathBuilder, float f, float f8, float f10, float f11) {
        pathBuilder.lineToRelative(f, f8);
        pathBuilder.lineToRelative(f10, f11);
        pathBuilder.close();
        return pathBuilder.getNodes();
    }

    public static x r(Class cls, String str, String str2, int i10, n0 n0Var) {
        x xVar = new x(cls, str, str2, i10);
        n0Var.getClass();
        return xVar;
    }

    public static void s(int i10, int i11, int i12, HashMap map, String str) {
        map.put(str, Integer.valueOf(Color.rgb(i10, i11, i12)));
    }

    public static void t(int i10, String str, String str2) {
        Log.w(str2, str + i10);
    }

    public static void u(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    public static void v(PathBuilder pathBuilder, float f, float f8, float f10) {
        pathBuilder.lineTo(f, f8);
        pathBuilder.verticalLineToRelative(f10);
        pathBuilder.close();
    }

    public static void w(PathBuilder pathBuilder, float f, float f8, float f10, float f11) {
        pathBuilder.moveTo(f, f8);
        pathBuilder.horizontalLineToRelative(f10);
        pathBuilder.verticalLineToRelative(f11);
    }

    public static /* synthetic */ void x(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z10 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z10) {
                    executorService.shutdownNow();
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public static void y(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }

    public static void z(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }
}
