package l3;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends h {
    public final /* synthetic */ TaskCompletionSource k;
    public final /* synthetic */ k3.f l;
    public final /* synthetic */ n m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, k3.f fVar) {
        super(taskCompletionSource);
        this.k = taskCompletionSource2;
        this.l = fVar;
        this.m = nVar;
    }

    @Override // l3.h
    public final void a() {
        synchronized (this.m.f) {
            try {
                final n nVar = this.m;
                final TaskCompletionSource taskCompletionSource = this.k;
                nVar.e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: l3.j
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        n nVar2 = nVar;
                        TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                        synchronized (nVar2.f) {
                            nVar2.e.remove(taskCompletionSource2);
                        }
                    }
                });
                if (this.m.k.getAndIncrement() > 0) {
                    this.m.b.a("Already connected to the service.", new Object[0]);
                }
                n.b(this.m, this.l);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
