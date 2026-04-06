package androidx.graphics.shapes;

import androidx.collection.FloatList;
import e9.w0;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.s;
import y9.e;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FloatMappingKt {
    public static final float linearMap(FloatList xValues, FloatList yValues, float f) {
        s.g(xValues, "xValues");
        s.g(yValues, "yValues");
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f).toString());
        }
        Iterator it = h.h(0, xValues._size).iterator();
        while (it.hasNext()) {
            int iNextInt = ((w0) it).nextInt();
            int i10 = iNextInt + 1;
            if (progressInRange(f, xValues.get(iNextInt), xValues.get(i10 % xValues.getSize()))) {
                int size = i10 % xValues.getSize();
                float fPositiveModulo = Utils.positiveModulo(xValues.get(size) - xValues.get(iNextInt), 1.0f);
                return Utils.positiveModulo((Utils.positiveModulo(yValues.get(size) - yValues.get(iNextInt), 1.0f) * (fPositiveModulo < 0.001f ? 0.5f : Utils.positiveModulo(f - xValues.get(iNextInt), 1.0f) / fPositiveModulo)) + yValues.get(iNextInt), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final boolean progressInRange(float f, float f8, float f10) {
        return f10 >= f8 ? f8 <= f && f <= f10 : f >= f8 || f <= f10;
    }

    public static final void validateProgress(FloatList p) {
        int i10;
        s.g(p, "p");
        Boolean boolValueOf = Boolean.TRUE;
        float[] fArr = p.content;
        int i11 = p._size;
        int i12 = 0;
        while (true) {
            boolean z10 = true;
            if (i12 >= i11) {
                break;
            }
            float f = fArr[i12];
            if (!boolValueOf.booleanValue() || 0.0f > f || f > 1.0f) {
                z10 = false;
            }
            boolValueOf = Boolean.valueOf(z10);
            i12++;
        }
        if (!boolValueOf.booleanValue()) {
            throw new IllegalArgumentException(("FloatMapping - Progress outside of range: " + FloatList.joinToString$default(p, null, null, null, 0, null, 31, null)).toString());
        }
        Iterable iterableH = h.h(1, p.getSize());
        if ((iterableH instanceof Collection) && ((Collection) iterableH).isEmpty()) {
            i10 = 0;
        } else {
            e it = iterableH.iterator();
            i10 = 0;
            while (it.l) {
                int iNextInt = it.nextInt();
                if (p.get(iNextInt) < p.get(iNextInt - 1) && (i10 = i10 + 1) < 0) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
            }
        }
        if (i10 <= 1) {
            return;
        }
        throw new IllegalArgumentException(("FloatMapping - Progress wraps more than once: " + FloatList.joinToString$default(p, null, null, null, 0, null, 31, null)).toString());
    }
}
