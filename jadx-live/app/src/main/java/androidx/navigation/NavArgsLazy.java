package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.NavArgs;
import d9.l;
import d9.y;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.s;
import pa.e;
import s9.a;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavArgsLazy<Args extends NavArgs> implements l {
    private final a argumentProducer;
    private Args cached;
    private final c navArgsClass;

    public NavArgsLazy(c navArgsClass, a argumentProducer) {
        s.h(navArgsClass, "navArgsClass");
        s.h(argumentProducer, "argumentProducer");
        this.navArgsClass = navArgsClass;
        this.argumentProducer = argumentProducer;
    }

    @Override // d9.l
    public boolean isInitialized() {
        return this.cached != null;
    }

    @Override // d9.l
    public Args getValue() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Args args = this.cached;
        if (args != null) {
            return args;
        }
        Bundle bundle = (Bundle) this.argumentProducer.invoke();
        Method method = NavArgsLazyKt.getMethodMap().get(this.navArgsClass);
        if (method == null) {
            Class clsC = e.C(this.navArgsClass);
            Class<Bundle>[] methodSignature = NavArgsLazyKt.getMethodSignature();
            method = clsC.getMethod("fromBundle", (Class[]) Arrays.copyOf(methodSignature, methodSignature.length));
            NavArgsLazyKt.getMethodMap().put(this.navArgsClass, method);
            s.c(method, "navArgsClass.java.getMet…hod\n                    }");
        }
        Object objInvoke = method.invoke(null, bundle);
        if (objInvoke == null) {
            throw new y("null cannot be cast to non-null type Args");
        }
        Args args2 = (Args) objInvoke;
        this.cached = args2;
        return args2;
    }
}
