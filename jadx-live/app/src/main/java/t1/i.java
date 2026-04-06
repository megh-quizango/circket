package t1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import g3.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n1.x;
import u1.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements v1.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3650j;
    public final /* synthetic */ Object k;

    public /* synthetic */ i(Object obj, int i10) {
        this.f3650j = i10;
        this.k = obj;
    }

    @Override // v1.b
    public final Object execute() {
        SQLiteDatabase sQLiteDatabaseA;
        int i10 = this.f3650j;
        Object obj = this.k;
        switch (i10) {
            case 0:
                o oVar = (o) ((u1.c) obj);
                oVar.getClass();
                int i11 = q1.b.e;
                q1.a aVar = new q1.a();
                aVar.k = null;
                aVar.l = new ArrayList();
                aVar.m = null;
                aVar.n = "";
                HashMap map = new HashMap();
                sQLiteDatabaseA = oVar.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    q1.b bVar = (q1.b) o.h(sQLiteDatabaseA.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new androidx.media3.exoplayer.hls.a(oVar, map, aVar, 12));
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return bVar;
                } finally {
                }
            case 1:
                o oVar2 = (o) ((u1.d) obj);
                long jA = oVar2.k.a() - oVar2.m.d;
                sQLiteDatabaseA = oVar2.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jA)};
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            oVar2.e(cursorRawQuery.getInt(0), q1.d.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseA.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                    return Integer.valueOf(iDelete);
                } finally {
                }
            default:
                l lVar = (l) obj;
                sQLiteDatabaseA = ((o) lVar.b).a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    List list = (List) o.h(sQLiteDatabaseA.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new z(8));
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        lVar.c.b((x) it.next(), 1);
                    }
                    return null;
                } finally {
                }
        }
    }
}
