package com.onesignal.common.events;

import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import i9.e;
import ja.p;
import k9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a implements c {
    private Object callback;

    /* JADX INFO: renamed from: com.onesignal.common.events.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0156a extends j implements s9.c {
        final /* synthetic */ s9.c $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0156a(s9.c cVar, e<? super C0156a> eVar) {
            super(1, eVar);
            this.$callback = cVar;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return a.this.new C0156a(this.$callback, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((C0156a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            if (a.this.callback != null) {
                s9.c cVar = this.$callback;
                Object obj2 = a.this.callback;
                s.d(obj2);
                cVar.invoke(obj2);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements s9.e {
        final /* synthetic */ s9.e $callback;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s9.e eVar, a aVar, e<? super b> eVar2) {
            super(2, eVar2);
            this.$callback = eVar;
            this.this$0 = aVar;
        }

        @Override // k9.a
        public final e<r0> create(Object obj, e<?> eVar) {
            return new b(this.$callback, this.this$0, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, e<? super r0> eVar) {
            return ((b) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                s9.e eVar = this.$callback;
                Object obj2 = this.this$0.callback;
                s.d(obj2);
                this.label = 1;
                if (eVar.invoke(obj2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    public final void fire(s9.c callback) {
        s.g(callback, "callback");
        Object obj = this.callback;
        if (obj != null) {
            s.d(obj);
            callback.invoke(obj);
        }
    }

    public final void fireOnMain(s9.c callback) {
        s.g(callback, "callback");
        com.onesignal.common.threading.b.suspendifyOnMain(new C0156a(callback, null));
    }

    @Override // com.onesignal.common.events.c
    public boolean getHasCallback() {
        return this.callback != null;
    }

    @Override // com.onesignal.common.events.c
    public void set(Object obj) {
        this.callback = obj;
    }

    public final Object suspendingFire(s9.e eVar, e<? super r0> eVar2) {
        Object obj = this.callback;
        r0 r0Var = r0.f1833a;
        if (obj != null) {
            s.d(obj);
            Object objInvoke = eVar.invoke(obj, eVar2);
            if (objInvoke == j9.a.f2417j) {
                return objInvoke;
            }
        }
        return r0Var;
    }

    public final Object suspendingFireOnMain(s9.e eVar, e<? super r0> eVar2) {
        if (this.callback != null) {
            la.d dVar = p0.f1961a;
            Object objJ0 = f0.j0(p.f2435a, new b(eVar, this, null), eVar2);
            if (objJ0 == j9.a.f2417j) {
                return objJ0;
            }
        }
        return r0.f1833a;
    }
}
