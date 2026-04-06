package com.onesignal.core.services;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.bumptech.glide.d;
import com.onesignal.debug.internal.logging.b;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class SyncJobService extends JobService {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements c {
        final /* synthetic */ l0 $backgroundService;
        final /* synthetic */ JobParameters $jobParameters;
        int label;
        final /* synthetic */ SyncJobService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0 l0Var, SyncJobService syncJobService, JobParameters jobParameters, e<? super a> eVar) {
            super(1, eVar);
            this.$backgroundService = l0Var;
            this.this$0 = syncJobService;
            this.$jobParameters = jobParameters;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return new a(this.$backgroundService, this.this$0, this.$jobParameters, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                e5.a aVar2 = (e5.a) this.$backgroundService.f2480j;
                this.label = 1;
                if (aVar2.runBackgroundServices(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            b.debug$default("LollipopSyncRunnable:JobFinished needsJobReschedule: " + ((e5.a) this.$backgroundService.f2480j).getNeedsJobReschedule(), null, 2, null);
            boolean needsJobReschedule = ((e5.a) this.$backgroundService.f2480j).getNeedsJobReschedule();
            ((e5.a) this.$backgroundService.f2480j).setNeedsJobReschedule(false);
            this.this$0.jobFinished(this.$jobParameters, needsJobReschedule);
            return r0.f1833a;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        s.g(jobParameters, "jobParameters");
        if (!t4.d.b(this)) {
            return false;
        }
        l0 l0Var = new l0();
        l0Var.f2480j = t4.d.a().getService(e5.a.class);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new a(l0Var, this, jobParameters, null), 1, null);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        s.g(jobParameters, "jobParameters");
        boolean zCancelRunBackgroundServices = ((e5.a) t4.d.a().getService(e5.a.class)).cancelRunBackgroundServices();
        b.debug$default("SyncJobService onStopJob called, system conditions not available reschedule: " + zCancelRunBackgroundServices, null, 2, null);
        return zCancelRunBackgroundServices;
    }
}
