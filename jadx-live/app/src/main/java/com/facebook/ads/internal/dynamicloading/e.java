package com.facebook.ads.internal.dynamicloading;

import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1040a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ Method h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Method f1041i;

    public e(ArrayList arrayList, HashMap map, ArrayList arrayList2, ArrayList arrayList3, HashMap map2, ArrayList arrayList4, ArrayList arrayList5, Method method, Method method2) {
        this.f1040a = arrayList;
        this.b = map;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = map2;
        this.f = arrayList4;
        this.g = arrayList5;
        this.h = method;
        this.f1041i = method2;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        HashMap map;
        boolean zIsPrimitive = method.getReturnType().isPrimitive();
        HashMap map2 = this.b;
        int i10 = 0;
        if (zIsPrimitive) {
            if (!method.getReturnType().equals(Void.TYPE)) {
                return Array.get(Array.newInstance(method.getReturnType(), 1), 0);
            }
            ArrayList arrayList = this.f1040a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                if (DynamicLoaderFallback.equalsMethods(method, (Method) obj2) && DynamicLoaderFallback.reportError(obj, map2)) {
                    break;
                }
            }
            ArrayList arrayList2 = this.c;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                if (DynamicLoaderFallback.equalsMethods(method, (Method) obj3) && DynamicLoaderFallback.reportError(obj, map2)) {
                    return null;
                }
            }
            return null;
        }
        if (method.getReturnType().equals(String.class)) {
            return "";
        }
        Object objNewProxyInstance = method.getReturnType().equals(obj.getClass().getInterfaces()[0]) ? obj : Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{method.getReturnType()}, this);
        ArrayList arrayList3 = this.d;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (true) {
            map = this.e;
            if (i12 >= size3) {
                break;
            }
            Object obj4 = arrayList3.get(i12);
            i12++;
            if (DynamicLoaderFallback.equalsMethods(method, (Method) obj4)) {
                DynamicLoaderFallback.sApiProxyToAdListenersMap.put(map.get(obj), (AdListener) objArr[0]);
                break;
            }
        }
        ArrayList arrayList4 = this.f;
        int size4 = arrayList4.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj5 = arrayList4.get(i13);
            i13++;
            if (DynamicLoaderFallback.equalsMethods(method, (Method) obj5)) {
                map.put(objNewProxyInstance, obj);
            }
        }
        ArrayList arrayList5 = this.g;
        int size5 = arrayList5.size();
        int i14 = 0;
        while (i14 < size5) {
            Object obj6 = arrayList5.get(i14);
            i14++;
            if (DynamicLoaderFallback.equalsMethods(method, (Method) obj6)) {
                for (Object obj7 : objArr) {
                    if (obj7 instanceof Ad) {
                        map2.put(objNewProxyInstance, (Ad) obj7);
                    }
                }
            }
        }
        if (DynamicLoaderFallback.equalsMethods(method, this.h)) {
            map2.put(objArr[1], (Ad) objArr[0]);
        }
        if (DynamicLoaderFallback.equalsMethods(method, this.f1041i)) {
            map2.put(objArr[1], (Ad) objArr[0]);
        }
        return objNewProxyInstance;
    }
}
