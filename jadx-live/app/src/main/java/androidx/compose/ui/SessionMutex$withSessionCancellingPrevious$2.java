package androidx.compose.ui;

import androidx.compose.ui.SessionMutex;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.i1;
import j9.a;
import java.util.concurrent.atomic.AtomicReference;
import k9.e;
import k9.j;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", l = {61, 63}, m = "invokeSuspend")
public final class SessionMutex$withSessionCancellingPrevious$2 extends j implements s9.e {
    final /* synthetic */ AtomicReference<SessionMutex.Session<T>> $arg0;
    final /* synthetic */ s9.e $session;
    final /* synthetic */ c $sessionInitializer;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionMutex$withSessionCancellingPrevious$2(c cVar, AtomicReference<SessionMutex.Session<T>> atomicReference, s9.e eVar, i9.e<? super SessionMutex$withSessionCancellingPrevious$2> eVar2) {
        super(2, eVar2);
        this.$sessionInitializer = cVar;
        this.$arg0 = atomicReference;
        this.$session = eVar;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        SessionMutex$withSessionCancellingPrevious$2 sessionMutex$withSessionCancellingPrevious$2 = new SessionMutex$withSessionCancellingPrevious$2(this.$sessionInitializer, this.$arg0, this.$session, eVar);
        sessionMutex$withSessionCancellingPrevious$2.L$0 = obj;
        return sessionMutex$withSessionCancellingPrevious$2;
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super R> eVar) {
        return ((SessionMutex$withSessionCancellingPrevious$2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // k9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SessionMutex.Session session;
        i1 job;
        SessionMutex.Session session2;
        AtomicReference<SessionMutex.Session<T>> atomicReference;
        AtomicReference<SessionMutex.Session<T>> atomicReference2;
        a aVar = a.f2417j;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                d.p0(obj);
                c0 c0Var = (c0) this.L$0;
                session = new SessionMutex.Session(f0.x(c0Var.getCoroutineContext()), this.$sessionInitializer.invoke(c0Var));
                SessionMutex.Session session3 = (SessionMutex.Session) this.$arg0.getAndSet((SessionMutex.Session<T>) session);
                if (session3 != null && (job = session3.getJob()) != null) {
                    this.L$0 = session;
                    this.label = 1;
                    if (f0.l(job, this) != aVar) {
                    }
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    session2 = (SessionMutex.Session) this.L$0;
                    try {
                        d.p0(obj);
                        atomicReference2 = this.$arg0;
                        while (!atomicReference2.compareAndSet((SessionMutex.Session<T>) session2, null) && atomicReference2.get() == session2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        atomicReference = this.$arg0;
                        while (!atomicReference.compareAndSet((SessionMutex.Session<T>) session2, null) && atomicReference.get() == session2) {
                        }
                        throw th;
                    }
                }
                session = (SessionMutex.Session) this.L$0;
                d.p0(obj);
            }
            s9.e eVar = this.$session;
            Object value = session.getValue();
            this.L$0 = session;
            this.label = 2;
            obj = eVar.invoke(value, this);
            if (obj != aVar) {
                session2 = session;
                atomicReference2 = this.$arg0;
                while (!atomicReference2.compareAndSet((SessionMutex.Session<T>) session2, null)) {
                }
                return obj;
            }
            return aVar;
        } catch (Throwable th2) {
            th = th2;
            session2 = session;
            atomicReference = this.$arg0;
            while (!atomicReference.compareAndSet((SessionMutex.Session<T>) session2, null)) {
            }
            throw th;
        }
    }
}
