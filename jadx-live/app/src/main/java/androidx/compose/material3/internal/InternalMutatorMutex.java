package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.Stable;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.h1;
import ea.i1;
import i9.h;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import na.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public final class InternalMutatorMutex {
    public static final int $stable = 0;
    private final AtomicReference<Mutator> currentMutator = new AtomicReference<>(null);
    private final na.a mutex = c.a();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Mutator {
        private final i1 job;
        private final MutatePriority priority;

        public Mutator(MutatePriority mutatePriority, i1 i1Var) {
            this.priority = mutatePriority;
            this.job = i1Var;
        }

        public final boolean canInterrupt(Mutator mutator) {
            return this.priority.compareTo(mutator.priority) >= 0;
        }

        public final void cancel() {
            this.job.cancel(null);
        }

        public final i1 getJob() {
            return this.job;
        }

        public final MutatePriority getPriority() {
            return this.priority;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.internal.InternalMutatorMutex$mutate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {180, 103}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ s9.c $block;
        final /* synthetic */ MutatePriority $priority;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ InternalMutatorMutex this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, s9.c cVar, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$priority = mutatePriority;
            this.this$0 = internalMutatorMutex;
            this.$block = cVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$priority, this.this$0, this.$block, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super R> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            Mutator mutator;
            InternalMutatorMutex internalMutatorMutex;
            s9.c cVar;
            na.a aVar;
            Throwable th;
            InternalMutatorMutex internalMutatorMutex2;
            Mutator mutator2;
            na.a aVar2;
            AtomicReference atomicReference;
            AtomicReference atomicReference2;
            j9.a aVar3 = j9.a.f2417j;
            ?? r1 = this.label;
            try {
                try {
                    if (r1 == 0) {
                        d.p0(obj);
                        c0 c0Var = (c0) this.L$0;
                        MutatePriority mutatePriority = this.$priority;
                        h hVar = c0Var.getCoroutineContext().get(h1.f1945j);
                        s.d(hVar);
                        Mutator mutator3 = new Mutator(mutatePriority, (i1) hVar);
                        this.this$0.tryMutateOrCancel(mutator3);
                        na.a aVar4 = this.this$0.mutex;
                        s9.c cVar2 = this.$block;
                        InternalMutatorMutex internalMutatorMutex3 = this.this$0;
                        this.L$0 = mutator3;
                        this.L$1 = aVar4;
                        this.L$2 = cVar2;
                        this.L$3 = internalMutatorMutex3;
                        this.label = 1;
                        na.b bVar = (na.b) aVar4;
                        if (bVar.d(this) != aVar3) {
                            mutator = mutator3;
                            internalMutatorMutex = internalMutatorMutex3;
                            cVar = cVar2;
                            aVar = bVar;
                        }
                        return aVar3;
                    }
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.L$2;
                        na.a aVar5 = (na.a) this.L$1;
                        mutator2 = (Mutator) this.L$0;
                        try {
                            d.p0(obj);
                            aVar2 = aVar5;
                            atomicReference2 = internalMutatorMutex2.currentMutator;
                            while (!atomicReference2.compareAndSet(mutator2, null) && atomicReference2.get() == mutator2) {
                            }
                            ((na.b) aVar2).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = internalMutatorMutex2.currentMutator;
                            while (!atomicReference.compareAndSet(mutator2, null) && atomicReference.get() == mutator2) {
                            }
                            throw th;
                        }
                    }
                    internalMutatorMutex = (InternalMutatorMutex) this.L$3;
                    cVar = (s9.c) this.L$2;
                    na.a aVar6 = (na.a) this.L$1;
                    mutator = (Mutator) this.L$0;
                    d.p0(obj);
                    aVar = aVar6;
                    this.L$0 = mutator;
                    this.L$1 = aVar;
                    this.L$2 = internalMutatorMutex;
                    this.L$3 = null;
                    this.label = 2;
                    Object objInvoke = cVar.invoke(this);
                    if (objInvoke != aVar3) {
                        internalMutatorMutex2 = internalMutatorMutex;
                        aVar2 = aVar;
                        obj = objInvoke;
                        mutator2 = mutator;
                        atomicReference2 = internalMutatorMutex2.currentMutator;
                        while (!atomicReference2.compareAndSet(mutator2, null)) {
                        }
                        ((na.b) aVar2).f(null);
                        return obj;
                    }
                    return aVar3;
                } catch (Throwable th3) {
                    th = th3;
                    internalMutatorMutex2 = internalMutatorMutex;
                    mutator2 = mutator;
                    atomicReference = internalMutatorMutex2.currentMutator;
                    while (!atomicReference.compareAndSet(mutator2, null)) {
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                ((na.b) r1).f(null);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", l = {180, 142}, m = "invokeSuspend")
    public static final class C05992 extends j implements s9.e {
        final /* synthetic */ s9.e $block;
        final /* synthetic */ MutatePriority $priority;
        final /* synthetic */ T $receiver;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ InternalMutatorMutex this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05992(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, s9.e eVar, T t2, i9.e<? super C05992> eVar2) {
            super(2, eVar2);
            this.$priority = mutatePriority;
            this.this$0 = internalMutatorMutex;
            this.$block = eVar;
            this.$receiver = t2;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C05992 c05992 = new C05992(this.$priority, this.this$0, this.$block, this.$receiver, eVar);
            c05992.L$0 = obj;
            return c05992;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super R> eVar) {
            return ((C05992) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            s9.e eVar;
            Mutator mutator;
            InternalMutatorMutex internalMutatorMutex;
            Object obj2;
            na.a aVar;
            Throwable th;
            InternalMutatorMutex internalMutatorMutex2;
            Mutator mutator2;
            na.a aVar2;
            AtomicReference atomicReference;
            AtomicReference atomicReference2;
            j9.a aVar3 = j9.a.f2417j;
            ?? r1 = this.label;
            try {
                try {
                    if (r1 == 0) {
                        d.p0(obj);
                        c0 c0Var = (c0) this.L$0;
                        MutatePriority mutatePriority = this.$priority;
                        h hVar = c0Var.getCoroutineContext().get(h1.f1945j);
                        s.d(hVar);
                        Mutator mutator3 = new Mutator(mutatePriority, (i1) hVar);
                        this.this$0.tryMutateOrCancel(mutator3);
                        na.a aVar4 = this.this$0.mutex;
                        eVar = this.$block;
                        Object obj3 = this.$receiver;
                        InternalMutatorMutex internalMutatorMutex3 = this.this$0;
                        this.L$0 = mutator3;
                        this.L$1 = aVar4;
                        this.L$2 = eVar;
                        this.L$3 = obj3;
                        this.L$4 = internalMutatorMutex3;
                        this.label = 1;
                        na.b bVar = (na.b) aVar4;
                        if (bVar.d(this) != aVar3) {
                            mutator = mutator3;
                            internalMutatorMutex = internalMutatorMutex3;
                            obj2 = obj3;
                            aVar = bVar;
                        }
                        return aVar3;
                    }
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.L$2;
                        na.a aVar5 = (na.a) this.L$1;
                        mutator2 = (Mutator) this.L$0;
                        try {
                            d.p0(obj);
                            aVar2 = aVar5;
                            atomicReference2 = internalMutatorMutex2.currentMutator;
                            while (!atomicReference2.compareAndSet(mutator2, null) && atomicReference2.get() == mutator2) {
                            }
                            ((na.b) aVar2).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = internalMutatorMutex2.currentMutator;
                            while (!atomicReference.compareAndSet(mutator2, null)) {
                            }
                            throw th;
                        }
                    }
                    internalMutatorMutex = (InternalMutatorMutex) this.L$4;
                    obj2 = this.L$3;
                    eVar = (s9.e) this.L$2;
                    na.a aVar6 = (na.a) this.L$1;
                    mutator = (Mutator) this.L$0;
                    d.p0(obj);
                    aVar = aVar6;
                    this.L$0 = mutator;
                    this.L$1 = aVar;
                    this.L$2 = internalMutatorMutex;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                    Object objInvoke = eVar.invoke(obj2, this);
                    if (objInvoke != aVar3) {
                        internalMutatorMutex2 = internalMutatorMutex;
                        aVar2 = aVar;
                        obj = objInvoke;
                        mutator2 = mutator;
                        atomicReference2 = internalMutatorMutex2.currentMutator;
                        while (!atomicReference2.compareAndSet(mutator2, null)) {
                        }
                        ((na.b) aVar2).f(null);
                        return obj;
                    }
                    return aVar3;
                } catch (Throwable th3) {
                    th = th3;
                    internalMutatorMutex2 = internalMutatorMutex;
                    mutator2 = mutator;
                    atomicReference = internalMutatorMutex2.currentMutator;
                    while (!atomicReference.compareAndSet(mutator2, null) && atomicReference.get() == mutator2) {
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                ((na.b) r1).f(null);
                throw th4;
            }
        }
    }

    public static /* synthetic */ Object mutate$default(InternalMutatorMutex internalMutatorMutex, MutatePriority mutatePriority, s9.c cVar, i9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return internalMutatorMutex.mutate(mutatePriority, cVar, eVar);
    }

    public static /* synthetic */ Object mutateWith$default(InternalMutatorMutex internalMutatorMutex, Object obj, MutatePriority mutatePriority, s9.e eVar, i9.e eVar2, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return internalMutatorMutex.mutateWith(obj, mutatePriority, eVar, eVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryMutateOrCancel(Mutator mutator) {
        while (true) {
            Mutator mutator2 = this.currentMutator.get();
            if (mutator2 != null && !mutator.canInterrupt(mutator2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            AtomicReference<Mutator> atomicReference = this.currentMutator;
            while (!atomicReference.compareAndSet(mutator2, mutator)) {
                if (atomicReference.get() != mutator2) {
                    break;
                }
            }
            if (mutator2 != null) {
                mutator2.cancel();
                return;
            }
            return;
        }
    }

    public final <R> Object mutate(MutatePriority mutatePriority, s9.c cVar, i9.e<? super R> eVar) {
        return d.B(new AnonymousClass2(mutatePriority, this, cVar, null), eVar);
    }

    public final <T, R> Object mutateWith(T t2, MutatePriority mutatePriority, s9.e eVar, i9.e<? super R> eVar2) {
        return d.B(new C05992(mutatePriority, this, eVar, t2, null), eVar2);
    }

    public final boolean tryMutate(s9.a aVar) {
        boolean zE = ((na.b) this.mutex).e(null);
        if (!zE) {
            return zE;
        }
        try {
            aVar.invoke();
            return zE;
        } finally {
            ((na.b) this.mutex).f(null);
        }
    }
}
