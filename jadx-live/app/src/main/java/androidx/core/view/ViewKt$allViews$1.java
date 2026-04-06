package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@k9.e(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {410, 412}, m = "invokeSuspend")
public final class ViewKt$allViews$1 extends k9.i implements s9.e {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, i9.e<? super ViewKt$allViews$1> eVar) {
        super(2, eVar);
        this.$this_allViews = view;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, eVar);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // s9.e
    public final Object invoke(aa.j jVar, i9.e<? super r0> eVar) {
        return ((ViewKt$allViews$1) create(jVar, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            com.bumptech.glide.d.p0(obj);
            aa.j jVar = (aa.j) this.L$0;
            View view = this.$this_allViews;
            this.L$0 = jVar;
            this.label = 1;
            jVar.a(this, view);
            return aVar;
        }
        r0 r0Var = r0.f1833a;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            return r0Var;
        }
        aa.j jVar2 = (aa.j) this.L$0;
        com.bumptech.glide.d.p0(obj);
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            aa.h descendants = ViewGroupKt.getDescendants((ViewGroup) view2);
            this.L$0 = null;
            this.label = 2;
            jVar2.getClass();
            Object objB = jVar2.b(descendants.iterator(), this);
            if (objB != aVar) {
                objB = r0Var;
            }
            if (objB == aVar) {
                return aVar;
            }
        }
        return r0Var;
    }
}
