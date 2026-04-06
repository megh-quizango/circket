package t1;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import n1.x;
import t1.e;
import u1.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3645a;
    public final u1.d b;
    public final e c;

    public d(Context context, u1.d dVar, e eVar) {
        this.f3645a = context;
        this.b = dVar;
        this.c = eVar;
    }

    @Override // t1.n
    public final void a(x xVar, int i10, boolean z10) {
        Context context = this.f3645a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(xVar.a().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(x1.a.a(xVar.c())).array());
        if (xVar.b() != null) {
            adler32.update(xVar.b());
        }
        int value = (int) adler32.getValue();
        if (!z10) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i11 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i11 >= i10) {
                        pa.e.q("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", xVar);
                        return;
                    }
                }
            }
        }
        Cursor cursorRawQuery = ((o) this.b).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{xVar.a(), String.valueOf(x1.a.a(xVar.c()))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            k1.f fVarC = xVar.c();
            e eVar = this.c;
            builder.setMinimumLatency(eVar.b(fVarC, jLongValue, i10));
            Set setB = ((e.b) eVar.c().get(fVarC)).b();
            if (setB.contains(f.f3647j)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (setB.contains(f.l)) {
                builder.setRequiresCharging(true);
            }
            if (setB.contains(f.k)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i10);
            persistableBundle.putString("backendName", xVar.a());
            persistableBundle.putInt("priority", x1.a.a(xVar.c()));
            if (xVar.b() != null) {
                persistableBundle.putString("extras", Base64.encodeToString(xVar.b(), 0));
            }
            builder.setExtras(persistableBundle);
            pa.e.r("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", xVar, Integer.valueOf(value), Long.valueOf(eVar.b(xVar.c(), jLongValue, i10)), Long.valueOf(jLongValue), Integer.valueOf(i10));
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // t1.n
    public final void b(x xVar, int i10) {
        a(xVar, i10, false);
    }
}
