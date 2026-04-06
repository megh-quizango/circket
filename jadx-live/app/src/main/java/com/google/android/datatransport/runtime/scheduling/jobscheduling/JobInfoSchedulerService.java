package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.browser.trusted.c;
import k1.f;
import n1.a0;
import n1.l;
import t1.h;
import t1.j;
import x1.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 21)
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f1063j = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        a0.b(getApplicationContext());
        l lVar = new l();
        lVar.c = f.f2449j;
        if (string == null) {
            throw new NullPointerException("Null backendName");
        }
        lVar.f2682a = string;
        lVar.c = a.b(i10);
        if (string2 != null) {
            lVar.b = Base64.decode(string2, 0);
        }
        j jVar = a0.a().d;
        jVar.e.execute(new h(jVar, lVar.a(), i11, new c(24, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
