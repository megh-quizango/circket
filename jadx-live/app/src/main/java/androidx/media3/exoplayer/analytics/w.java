package androidx.media3.exoplayer.analytics;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements ListenerSet.Event, Continuation, v1.b, u1.m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f595j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ w(ConfigFetchHandler configFetchHandler, long j10, HashMap map) {
        this.k = configFetchHandler;
        this.f595j = j10;
        this.l = map;
    }

    @Override // u1.m
    public Object apply(Object obj) {
        String str = (String) this.k;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i10 = ((q1.d) this.l).f2920j;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i10)});
        try {
            boolean z10 = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j10 = this.f595j;
            if (z10) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i10)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i10));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // v1.b
    public Object execute() {
        t1.j jVar = (t1.j) this.k;
        n1.x xVar = (n1.x) this.l;
        u1.d dVar = jVar.c;
        long jA = jVar.g.a() + this.f595j;
        u1.o oVar = (u1.o) dVar;
        oVar.getClass();
        oVar.c(new androidx.media3.exoplayer.upstream.experimental.a(jA, xVar));
        return null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onRenderedFirstFrame((AnalyticsListener.EventTime) this.k, this.l, this.f595j);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return ((ConfigFetchHandler) this.k).lambda$fetch$0(this.f595j, (HashMap) this.l, task);
    }

    public /* synthetic */ w(Object obj, Object obj2, long j10) {
        this.k = obj;
        this.l = obj2;
        this.f595j = j10;
    }
}
