package androidx.activity.compose;

import androidx.activity.BackEventCompat;
import androidx.activity.compose.internal.BackHandlerCompat;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.i1;
import ga.n;
import ha.p;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ComposePredictiveBackHandler extends BackHandlerCompat {
    private ga.h activeChannel;
    private i1 activeJob;
    private s9.e currentOnBack;
    private boolean isPredictiveBack;
    private final c0 scope;

    /* JADX INFO: renamed from: androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1", f = "PredictiveBackHandler.kt", l = {227}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends k9.j implements s9.e {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1$1", f = "PredictiveBackHandler.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C00011 extends k9.j implements s9.f {
            final /* synthetic */ h0 $completed;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00011(h0 h0Var, i9.e<? super C00011> eVar) {
                super(3, eVar);
                this.$completed = h0Var;
            }

            @Override // s9.f
            public final Object invoke(ha.k kVar, Throwable th, i9.e<? super r0> eVar) {
                return new C00011(this.$completed, eVar).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                this.$completed.f2474j = true;
                return r0.f1833a;
            }
        }

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return ComposePredictiveBackHandler.this.new AnonymousClass1(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                if (ComposePredictiveBackHandler.this.isBackEnabled()) {
                    h0 h0Var2 = new h0();
                    s9.e currentOnBack = ComposePredictiveBackHandler.this.getCurrentOnBack();
                    ga.h hVar = ComposePredictiveBackHandler.this.activeChannel;
                    s.d(hVar);
                    p pVar = new p(new ha.e(hVar, true, null, 0, null, 28, null), new C00011(h0Var2, null));
                    this.L$0 = h0Var2;
                    this.label = 1;
                    if (currentOnBack.invoke(pVar, this) == aVar) {
                        return aVar;
                    }
                    h0Var = h0Var2;
                }
                return r0.f1833a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (h0) this.L$0;
            com.bumptech.glide.d.p0(obj);
            if (!h0Var.f2474j) {
                throw new IllegalStateException("You must collect the progress flow");
            }
            return r0.f1833a;
        }
    }

    public ComposePredictiveBackHandler(c0 c0Var, PredictiveBackHandlerInfo predictiveBackHandlerInfo) {
        super(predictiveBackHandlerInfo);
        this.scope = c0Var;
        this.currentOnBack = new ComposePredictiveBackHandler$currentOnBack$1(null);
    }

    private final void launchNewGesture() {
        this.activeChannel = com.bumptech.glide.d.a(-2, 4, ga.a.f2184j);
        this.activeJob = f0.J(this.scope, null, new AnonymousClass1(null), 3);
    }

    public final s9.e getCurrentOnBack() {
        return this.currentOnBack;
    }

    public final c0 getScope() {
        return this.scope;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public boolean isBackEnabled() {
        return super.isBackEnabled();
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackCancelled() {
        ga.h hVar = this.activeChannel;
        if (hVar != null) {
            hVar.cancel(new CancellationException("onBack cancelled"));
        }
        i1 i1Var = this.activeJob;
        if (i1Var != null) {
            i1Var.cancel(null);
        }
        this.activeChannel = null;
        this.activeJob = null;
        this.isPredictiveBack = false;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackCompleted() {
        if (this.activeChannel != null && !this.isPredictiveBack) {
            onBackCancelled();
        }
        if (this.activeChannel == null) {
            this.isPredictiveBack = false;
            launchNewGesture();
        }
        ga.h hVar = this.activeChannel;
        if (hVar != null) {
            hVar.n(null);
        }
        this.isPredictiveBack = false;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackProgressed(BackEventCompat backEventCompat) {
        ga.h hVar = this.activeChannel;
        if (hVar != null) {
            hVar.h(backEventCompat);
            ga.l lVar = n.b;
        }
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackStarted(BackEventCompat backEventCompat) {
        onBackCancelled();
        if (isBackEnabled()) {
            this.isPredictiveBack = true;
            launchNewGesture();
        }
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void setBackEnabled(boolean z10) {
        i1 i1Var;
        if (!z10 && super.isBackEnabled() && (i1Var = this.activeJob) != null && !i1Var.isActive()) {
            onBackCancelled();
        }
        super.setBackEnabled(z10);
    }

    public final void setCurrentOnBack(s9.e eVar) {
        this.currentOnBack = eVar;
    }
}
