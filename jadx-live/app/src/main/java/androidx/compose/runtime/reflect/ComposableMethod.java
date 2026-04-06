package androidx.compose.runtime.reflect;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import e9.d0;
import e9.e0;
import e9.t;
import e9.w0;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.s;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ComposableMethod {
    public static final int $stable = 8;
    private final ComposableInfo composableInfo;
    private final Method method;

    public ComposableMethod(Method method, ComposableInfo composableInfo) {
        this.method = method;
        this.composableInfo = composableInfo;
    }

    public final Method asMethod() {
        return this.method;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ComposableMethod) {
            return s.b(this.method, ((ComposableMethod) obj).method);
        }
        return false;
    }

    public final int getParameterCount() {
        return this.composableInfo.getRealParamsCount();
    }

    public final Class<?>[] getParameterTypes() {
        return (Class[]) t.q(0, this.composableInfo.getRealParamsCount(), this.method.getParameterTypes());
    }

    public final Parameter[] getParameters() {
        return (Parameter[]) t.q(0, this.composableInfo.getRealParamsCount(), this.method.getParameters());
    }

    public int hashCode() {
        return this.method.hashCode();
    }

    public final Object invoke(Composer composer, Object obj, Object... objArr) {
        Object defaultValue;
        ComposableInfo composableInfo = this.composableInfo;
        int iComponent2 = composableInfo.component2();
        int iComponent3 = composableInfo.component3();
        int iComponent4 = composableInfo.component4();
        int length = this.method.getParameterTypes().length;
        int i10 = iComponent2 + 1;
        int i11 = iComponent3 + i10;
        int i12 = 0;
        Object[] objArr2 = new Integer[iComponent4];
        for (int i13 = 0; i13 < iComponent4; i13++) {
            int i14 = i13 * 31;
            f fVarH = h.h(i14, Math.min(i14 + 31, iComponent2));
            ArrayList arrayList = new ArrayList(e0.n(fVarH, 10));
            Iterator it = fVarH.iterator();
            while (it.hasNext()) {
                int iNextInt = ((w0) it).nextInt();
                arrayList.add(Integer.valueOf((iNextInt >= objArr.length || objArr[iNextInt] == null) ? 1 : 0));
            }
            int size = arrayList.size();
            int iIntValue = 0;
            int i15 = 0;
            int i16 = 0;
            while (i16 < size) {
                Object obj2 = arrayList.get(i16);
                i16++;
                int i17 = i15 + 1;
                if (i15 < 0) {
                    d0.m();
                    throw null;
                }
                iIntValue |= ((Number) obj2).intValue() << i15;
                i15 = i17;
            }
            objArr2[i13] = Integer.valueOf(iIntValue);
        }
        Object[] objArr3 = new Object[length];
        while (i12 < length) {
            if (i12 >= 0 && i12 < iComponent2) {
                defaultValue = (i12 < 0 || i12 >= objArr.length) ? ComposableMethodKt.getDefaultValue(this.method.getParameterTypes()[i12]) : objArr[i12];
            } else if (i12 == iComponent2) {
                defaultValue = composer;
            } else if (i12 == i10 || (iComponent2 + 2 <= i12 && i12 < i11)) {
                defaultValue = 0;
            } else {
                if (i11 > i12 || i12 >= length) {
                    throw new IllegalStateException("Unexpected index");
                }
                defaultValue = objArr2[i12 - i11];
            }
            objArr3[i12] = defaultValue;
            i12++;
        }
        return this.method.invoke(obj, Arrays.copyOf(objArr3, length));
    }
}
