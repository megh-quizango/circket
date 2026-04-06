package androidx.compose.ui.modifier;

import d9.e;
import d9.q;
import e9.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ModifierLocalModifierNodeKt {
    public static final ModifierLocalMap modifierLocalMapOf(ModifierLocal<?> modifierLocal, ModifierLocal<?> modifierLocal2, ModifierLocal<?>... modifierLocalArr) {
        q qVar = new q(modifierLocal, null);
        o0 o0Var = new o0(2);
        o0Var.a(new q(modifierLocal2, null));
        ArrayList arrayList = new ArrayList(modifierLocalArr.length);
        for (ModifierLocal<?> modifierLocal3 : modifierLocalArr) {
            arrayList.add(new q(modifierLocal3, null));
        }
        o0Var.b(arrayList.toArray(new q[0]));
        ArrayList arrayList2 = o0Var.f2482a;
        return new MultiLocalMap(qVar, (q[]) arrayList2.toArray(new q[arrayList2.size()]));
    }

    public static final ModifierLocalMap modifierLocalMapOf() {
        return EmptyMap.INSTANCE;
    }

    public static final <T> ModifierLocalMap modifierLocalMapOf(ModifierLocal<T> modifierLocal) {
        return new SingleLocalMap(modifierLocal);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> ModifierLocalMap modifierLocalMapOf(q qVar) {
        SingleLocalMap singleLocalMap = new SingleLocalMap((ModifierLocal) qVar.f1832j);
        singleLocalMap.mo5675set$ui_release((ModifierLocal) qVar.f1832j, qVar.k);
        return singleLocalMap;
    }

    public static final ModifierLocalMap modifierLocalMapOf(q qVar, q qVar2, q... qVarArr) {
        o0 o0Var = new o0(2);
        o0Var.a(qVar2);
        o0Var.b(qVarArr);
        ArrayList arrayList = o0Var.f2482a;
        return new MultiLocalMap(qVar, (q[]) arrayList.toArray(new q[arrayList.size()]));
    }

    @e
    public static final ModifierLocalMap modifierLocalMapOf(ModifierLocal... modifierLocalArr) {
        int length = modifierLocalArr.length;
        if (length == 0) {
            return EmptyMap.INSTANCE;
        }
        if (length != 1) {
            q qVar = new q(a0.z(modifierLocalArr), null);
            List listX = a0.x(1, modifierLocalArr);
            ArrayList arrayList = new ArrayList(listX.size());
            int size = listX.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new q((ModifierLocal) listX.get(i10), null));
            }
            q[] qVarArr = (q[]) arrayList.toArray(new q[0]);
            return new MultiLocalMap(qVar, (q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        }
        return new SingleLocalMap((ModifierLocal) a0.z(modifierLocalArr));
    }

    @e
    public static final /* synthetic */ ModifierLocalMap modifierLocalMapOf(q... qVarArr) {
        int length = qVarArr.length;
        if (length == 0) {
            return EmptyMap.INSTANCE;
        }
        if (length != 1) {
            q qVar = (q) a0.z(qVarArr);
            q[] qVarArr2 = (q[]) a0.x(1, qVarArr).toArray(new q[0]);
            return new MultiLocalMap(qVar, (q[]) Arrays.copyOf(qVarArr2, qVarArr2.length));
        }
        return new MultiLocalMap((q) a0.z(qVarArr), new q[0]);
    }
}
