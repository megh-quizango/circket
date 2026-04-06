package androidx.compose.material3;

import androidx.compose.ui.focus.FocusManager;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SearchBarDefaults$InputField$5$1", f = "SearchBar.android.kt", l = {571}, m = "invokeSuspend")
public final class SearchBarDefaults$InputField$5$1 extends j implements s9.e {
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ boolean $shouldClearFocus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarDefaults$InputField$5$1(boolean z10, FocusManager focusManager, i9.e<? super SearchBarDefaults$InputField$5$1> eVar) {
        super(2, eVar);
        this.$shouldClearFocus = z10;
        this.$focusManager = focusManager;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new SearchBarDefaults$InputField$5$1(this.$shouldClearFocus, this.$focusManager, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((SearchBarDefaults$InputField$5$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            if (this.$shouldClearFocus) {
                this.label = 1;
                if (f0.o(100L, this) == aVar) {
                    return aVar;
                }
            }
            return r0.f1833a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d.p0(obj);
        FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
        return r0.f1833a;
    }
}
