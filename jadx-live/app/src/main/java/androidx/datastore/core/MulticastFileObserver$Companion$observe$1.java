package androidx.datastore.core;

import androidx.datastore.core.MulticastFileObserver;
import com.bumptech.glide.d;
import ea.r0;
import ga.i;
import ga.w;
import java.io.File;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "androidx.datastore.core.MulticastFileObserver$Companion$observe$1", f = "MulticastFileObserver.android.kt", l = {84, 85}, m = "invokeSuspend")
public final class MulticastFileObserver$Companion$observe$1 extends j implements s9.e {
    final /* synthetic */ File $file;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: androidx.datastore.core.MulticastFileObserver$Companion$observe$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.a {
        final /* synthetic */ r0 $disposeListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(r0 r0Var) {
            super(0);
            this.$disposeListener = r0Var;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m7116invoke();
            return d9.r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m7116invoke() {
            this.$disposeListener.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MulticastFileObserver$Companion$observe$1(File file, i9.e<? super MulticastFileObserver$Companion$observe$1> eVar) {
        super(2, eVar);
        this.$file = file;
    }

    @Override // k9.a
    public final i9.e<d9.r0> create(Object obj, i9.e<?> eVar) {
        MulticastFileObserver$Companion$observe$1 multicastFileObserver$Companion$observe$1 = new MulticastFileObserver$Companion$observe$1(this.$file, eVar);
        multicastFileObserver$Companion$observe$1.L$0 = obj;
        return multicastFileObserver$Companion$observe$1;
    }

    @Override // s9.e
    public final Object invoke(w wVar, i9.e<? super d9.r0> eVar) {
        return ((MulticastFileObserver$Companion$observe$1) create(wVar, eVar)).invokeSuspend(d9.r0.f1833a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        r0 r0VarObserve;
        w wVar;
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        d9.r0 r0Var = d9.r0.f1833a;
        if (i10 == 0) {
            d.p0(obj);
            w wVar2 = (w) this.L$0;
            MulticastFileObserver$Companion$observe$1$flowObserver$1 multicastFileObserver$Companion$observe$1$flowObserver$1 = new MulticastFileObserver$Companion$observe$1$flowObserver$1(this.$file, wVar2);
            MulticastFileObserver.Companion companion = MulticastFileObserver.Companion;
            File parentFile = this.$file.getParentFile();
            s.d(parentFile);
            r0VarObserve = companion.observe(parentFile, multicastFileObserver$Companion$observe$1$flowObserver$1);
            this.L$0 = wVar2;
            this.L$1 = r0VarObserve;
            this.label = 1;
            if (((i) wVar2).m.e(this, r0Var) != aVar) {
                wVar = wVar2;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            return r0Var;
        }
        r0VarObserve = (r0) this.L$1;
        w wVar3 = (w) this.L$0;
        d.p0(obj);
        wVar = wVar3;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(r0VarObserve);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        return d.f(wVar, anonymousClass1, this) == aVar ? aVar : r0Var;
    }
}
