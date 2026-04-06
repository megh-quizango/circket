package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Stable;
import d9.r0;
import e9.a0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public final class ComposableLambdaNImpl implements ComposableLambdaN {
    public static final int $stable = 0;
    private Object _block;
    private final int arity;
    private final int key;
    private RecomposeScope scope;
    private List<RecomposeScope> scopes;
    private final boolean tracked;

    public ComposableLambdaNImpl(int i10, boolean z10, int i11) {
        this.key = i10;
        this.tracked = z10;
        this.arity = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 invoke$lambda$0(Object[] objArr, int i10, ComposableLambdaNImpl composableLambdaNImpl, Composer composer, int i11) {
        Object[] array = a0.I(objArr, y9.h.h(0, i10)).toArray(new Object[0]);
        Object obj = objArr[i10 + 1];
        s.e(obj, "null cannot be cast to non-null type kotlin.Int");
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags(((Integer) obj).intValue());
        int length = (objArr.length - i10) - 2;
        Object[] objArr2 = new Object[length];
        for (int i12 = 0; i12 < length; i12++) {
            Object obj2 = objArr[i10 + 2 + i12];
            s.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            objArr2[i12] = Integer.valueOf(RecomposeScopeImplKt.updateChangedFlags(((Integer) obj2).intValue()));
        }
        o0 o0Var = new o0(4);
        o0Var.b(array);
        o0Var.a(composer);
        o0Var.a(Integer.valueOf(iUpdateChangedFlags | 1));
        o0Var.b(objArr2);
        ArrayList arrayList = o0Var.f2482a;
        composableLambdaNImpl.invoke(arrayList.toArray(new Object[arrayList.size()]));
        return r0.f1833a;
    }

    private final int realParamCount(int i10) {
        int i11 = i10 - 2;
        for (int i12 = 1; i12 * 10 < i11; i12++) {
            i11--;
        }
        return i11;
    }

    private final void trackRead(Composer composer) {
        RecomposeScope recomposeScope;
        if (!this.tracked || (recomposeScope = composer.getRecomposeScope()) == null) {
            return;
        }
        composer.recordUsed(recomposeScope);
        if (ComposableLambdaKt.replacableWith(this.scope, recomposeScope)) {
            this.scope = recomposeScope;
            return;
        }
        List<RecomposeScope> list = this.scopes;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.scopes = arrayList;
            arrayList.add(recomposeScope);
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (ComposableLambdaKt.replacableWith(list.get(i10), recomposeScope)) {
                list.set(i10, recomposeScope);
                return;
            }
        }
        list.add(recomposeScope);
    }

    private final void trackWrite() {
        if (this.tracked) {
            RecomposeScope recomposeScope = this.scope;
            if (recomposeScope != null) {
                recomposeScope.invalidate();
                this.scope = null;
            }
            List<RecomposeScope> list = this.scopes;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    list.get(i10).invalidate();
                }
                list.clear();
            }
        }
    }

    @Override // androidx.compose.runtime.internal.ComposableLambdaN, kotlin.jvm.internal.n
    public int getArity() {
        return this.arity;
    }

    public final int getKey() {
        return this.key;
    }

    @Override // androidx.compose.runtime.internal.ComposableLambdaN
    public Object invoke(Object... objArr) {
        int iRealParamCount = realParamCount(objArr.length);
        Object obj = objArr[iRealParamCount];
        s.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.Composer");
        Object[] array = a0.I(objArr, y9.h.h(0, objArr.length - 1)).toArray(new Object[0]);
        Object obj2 = objArr[objArr.length - 1];
        s.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        Composer composerStartRestartGroup = ((Composer) obj).startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        int iDifferentBits = iIntValue | (composerStartRestartGroup.changed(this) ? ComposableLambdaKt.differentBits(iRealParamCount) : ComposableLambdaKt.sameBits(iRealParamCount));
        Object obj3 = this._block;
        s.e(obj3, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        o0 o0Var = new o0(2);
        o0Var.b(array);
        o0Var.a(Integer.valueOf(iDifferentBits));
        ArrayList arrayList = o0Var.f2482a;
        Object objInvoke = ((ComposableLambdaN) obj3).invoke(arrayList.toArray(new Object[arrayList.size()]));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new androidx.compose.runtime.g(objArr, iRealParamCount, this));
        }
        return objInvoke;
    }

    public final void update(Object obj) {
        if (s.b(obj, this._block)) {
            return;
        }
        boolean z10 = this._block == null;
        s.e(obj, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        this._block = (ComposableLambdaN) obj;
        if (z10) {
            return;
        }
        trackWrite();
    }
}
