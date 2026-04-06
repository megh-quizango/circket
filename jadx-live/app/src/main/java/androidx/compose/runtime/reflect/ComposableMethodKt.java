package androidx.compose.runtime.reflect;

import androidx.compose.runtime.Composer;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import e9.e0;
import e9.w0;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableMethodKt {
    private static final int BITS_PER_INT = 31;

    public static final ComposableMethod asComposableMethod(Method method) {
        ComposableInfo composableInfo = getComposableInfo(method);
        if (composableInfo.isComposable()) {
            return new ComposableMethod(method, composableInfo);
        }
        return null;
    }

    private static final int changedParamCount(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        return (int) Math.ceil(((double) (i10 + i11)) / 10.0d);
    }

    private static final int defaultParamCount(int i10) {
        return (int) Math.ceil(((double) i10) / 31.0d);
    }

    private static final <T> T[] dup(T t2, int i10) {
        f fVarH = h.h(0, i10);
        ArrayList arrayList = new ArrayList(e0.n(fVarH, 10));
        Iterator<T> it = fVarH.iterator();
        while (it.hasNext()) {
            ((w0) it).nextInt();
            arrayList.add(t2);
        }
        s.n();
        throw null;
    }

    private static final ComposableInfo getComposableInfo(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (s.b(parameterTypes[length], Composer.class)) {
                    break;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
            length = -1;
        } else {
            length = -1;
        }
        if (length == -1) {
            return new ComposableInfo(false, method.getParameterTypes().length, 0, 0);
        }
        int iChangedParamCount = changedParamCount(length, !Modifier.isStatic(method.getModifiers()) ? 1 : 0);
        int i11 = length + 1 + iChangedParamCount;
        int length2 = method.getParameterTypes().length;
        int iDefaultParamCount = length2 != i11 ? defaultParamCount(length) : 0;
        return new ComposableInfo(i11 + iDefaultParamCount == length2, length, iChangedParamCount, iDefaultParamCount);
    }

    public static final ComposableMethod getDeclaredComposableMethod(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Method declaredMethod;
        Class cls2 = Integer.TYPE;
        int iChangedParamCount = changedParamCount(clsArr.length, 0);
        try {
            o0 o0Var = new o0(3);
            ArrayList arrayList = o0Var.f2482a;
            o0Var.b(clsArr);
            o0Var.a(Composer.class);
            f fVarH = h.h(0, iChangedParamCount);
            ArrayList arrayList2 = new ArrayList(e0.n(fVarH, 10));
            Iterator it = fVarH.iterator();
            while (it.hasNext()) {
                ((w0) it).nextInt();
                arrayList2.add(cls2);
            }
            o0Var.b(arrayList2.toArray(new Class[0]));
            declaredMethod = cls.getDeclaredMethod(str, (Class[]) arrayList.toArray(new Class[arrayList.size()]));
        } catch (ReflectiveOperationException unused) {
            int iDefaultParamCount = defaultParamCount(clsArr.length);
            try {
                o0 o0Var2 = new o0(4);
                ArrayList arrayList3 = o0Var2.f2482a;
                o0Var2.b(clsArr);
                o0Var2.a(Composer.class);
                f fVarH2 = h.h(0, iChangedParamCount);
                ArrayList arrayList4 = new ArrayList(e0.n(fVarH2, 10));
                Iterator it2 = fVarH2.iterator();
                while (it2.hasNext()) {
                    ((w0) it2).nextInt();
                    arrayList4.add(cls2);
                }
                o0Var2.b(arrayList4.toArray(new Class[0]));
                f fVarH3 = h.h(0, iDefaultParamCount);
                ArrayList arrayList5 = new ArrayList(e0.n(fVarH3, 10));
                Iterator it3 = fVarH3.iterator();
                while (it3.hasNext()) {
                    ((w0) it3).nextInt();
                    arrayList5.add(cls2);
                }
                o0Var2.b(arrayList5.toArray(new Class[0]));
                declaredMethod = cls.getDeclaredMethod(str, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused2) {
                declaredMethod = null;
            }
        }
        if (declaredMethod != null) {
            ComposableMethod composableMethodAsComposableMethod = asComposableMethod(declaredMethod);
            s.d(composableMethodAsComposableMethod);
            return composableMethodAsComposableMethod;
        }
        throw new NoSuchMethodException(cls.getName() + '.' + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object getDefaultValue(Class<?> cls) {
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                }
                return null;
            case 104431:
                return !name.equals("int") ? null : 0;
            case 3039496:
                return !name.equals("byte") ? null : (byte) 0;
            case 3052374:
                return !name.equals("char") ? null : (char) 0;
            case 3327612:
                return !name.equals("long") ? null : 0L;
            case 64711720:
                if (name.equals(TypedValues.Custom.S_BOOLEAN)) {
                    return Boolean.FALSE;
                }
                return null;
            case 97526364:
                if (name.equals(TypedValues.Custom.S_FLOAT)) {
                    return Float.valueOf(0.0f);
                }
                return null;
            case 109413500:
                return !name.equals("short") ? null : (short) 0;
            default:
                return null;
        }
    }
}
