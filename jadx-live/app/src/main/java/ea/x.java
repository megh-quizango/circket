package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x {
    public static final i9.j a(i9.j jVar, i9.j jVar2, boolean z10) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) jVar.fold(bool, new androidx.compose.ui.text.e(26))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) jVar2.fold(bool, new androidx.compose.ui.text.e(26))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return jVar.plus(jVar2);
        }
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        l0Var.f2480j = jVar2;
        androidx.compose.ui.text.e eVar = new androidx.compose.ui.text.e(27);
        i9.k kVar = i9.k.f2339j;
        i9.j jVar3 = (i9.j) jVar.fold(kVar, eVar);
        if (zBooleanValue2) {
            l0Var.f2480j = ((i9.j) l0Var.f2480j).fold(kVar, new androidx.compose.ui.text.e(28));
        }
        return jVar3.plus((i9.j) l0Var.f2480j);
    }

    public static final i9.j b(c0 c0Var, i9.j jVar) {
        i9.j jVarA = a(c0Var.getCoroutineContext(), jVar, true);
        la.d dVar = p0.f1961a;
        return (jVarA == dVar || jVarA.get(i9.f.f2338j) != null) ? jVarA : jVarA.plus(dVar);
    }

    public static final j2 c(i9.e eVar, i9.j jVar, Object obj) {
        j2 j2Var = null;
        if ((eVar instanceof k9.d) && jVar.get(k2.f1951j) != null) {
            k9.d callerFrame = (k9.d) eVar;
            while (true) {
                if ((callerFrame instanceof m0) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof j2) {
                    j2Var = (j2) callerFrame;
                    break;
                }
            }
            if (j2Var != null) {
                j2Var.e0(jVar, obj);
            }
        }
        return j2Var;
    }
}
