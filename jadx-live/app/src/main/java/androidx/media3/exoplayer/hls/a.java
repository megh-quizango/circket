package androidx.media3.exoplayer.hls;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.core.os.CancellationSignal;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.transition.FragmentTransitionSupport;
import androidx.transition.Transition;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import n1.q;
import n1.r;
import n1.x;
import u1.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Consumer, DefaultTrackSelector.TrackInfo.Factory, CancellationSignal.OnCancelListener, Continuation, OnSuccessListener, v1.b, u1.m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f635j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i10) {
        this.f635j = i10;
        this.l = obj;
        this.k = obj2;
        this.m = obj3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f635j) {
            case 0:
                HlsInterstitialsAdsLoader.lambda$handleContentTimelineChanged$1((AdsMediaSource) this.l, this.k, (Timeline) this.m, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            case 1:
                ((HlsInterstitialsAdsLoader.Listener) obj).onStart((MediaItem) this.l, this.k, (AdViewProvider) this.m);
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.l).lambda$upstreamDiscarded$4((MediaSource.MediaPeriodId) this.k, (MediaLoadData) this.m, (MediaSourceEventListener) obj);
                break;
        }
    }

    @Override // u1.m
    public Object apply(Object obj) throws Throwable {
        Cursor cursor;
        String str;
        long jInsert;
        q1.d dVar;
        int i10 = this.f635j;
        String str2 = "bytes";
        int i11 = 5;
        int i12 = 4;
        int i13 = 3;
        q1.d dVar2 = q1.d.CACHE_FULL;
        int i14 = 2;
        Object obj2 = this.m;
        Object obj3 = this.k;
        int i15 = 0;
        o oVar = (o) this.l;
        switch (i10) {
            case 10:
                ArrayList arrayList = (ArrayList) obj3;
                x xVar = (x) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j10 = cursor2.getLong(0);
                    boolean z10 = cursor2.getInt(7) != 0;
                    n1.i iVar = new n1.i();
                    iVar.f = new HashMap();
                    String string = cursor2.getString(1);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    iVar.f2675a = string;
                    iVar.d = Long.valueOf(cursor2.getLong(i14));
                    iVar.e = Long.valueOf(cursor2.getLong(3));
                    if (z10) {
                        String string2 = cursor2.getString(4);
                        iVar.c = new q(string2 == null ? o.o : new k1.c(string2), cursor2.getBlob(5));
                        str = str2;
                    } else {
                        String string3 = cursor2.getString(4);
                        k1.c cVar = string3 == null ? o.o : new k1.c(string3);
                        Cursor cursorQuery = oVar.a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                                break;
                            }
                            byte[] bArr = new byte[length];
                            int i16 = 0;
                            int length2 = 0;
                            while (i16 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i16);
                                String str3 = str2;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                    length2 += bArr2.length;
                                    i16++;
                                    cursorQuery = cursor;
                                    str2 = str3;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            str = str2;
                            cursorQuery.close();
                            iVar.c = new q(cVar, bArr);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        iVar.b = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        iVar.g = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        iVar.h = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        iVar.f2676i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        iVar.f2677j = cursor2.getBlob(11);
                    }
                    arrayList.add(new u1.b(j10, xVar, iVar.c()));
                    str2 = str;
                    i14 = 2;
                }
                return null;
            case 11:
                r rVar = (r) obj3;
                x xVar2 = (x) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = oVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * oVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                u1.a aVar = oVar.m;
                if (jSimpleQueryForLong >= aVar.f3746a) {
                    oVar.e(1L, dVar2, rVar.k());
                    return -1L;
                }
                Long lB = o.b(sQLiteDatabase, xVar2);
                if (lB != null) {
                    jInsert = lB.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", xVar2.a());
                    contentValues.put("priority", Integer.valueOf(x1.a.a(xVar2.c())));
                    contentValues.put("next_request_ms", (Integer) 0);
                    if (xVar2.b() != null) {
                        contentValues.put("extras", Base64.encodeToString(xVar2.b(), 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i17 = aVar.e;
                byte[] bArr3 = rVar.d().b;
                boolean z11 = bArr3.length <= i17;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", rVar.k());
                contentValues2.put("timestamp_ms", Long.valueOf(rVar.e()));
                contentValues2.put("uptime_ms", Long.valueOf(rVar.l()));
                contentValues2.put("payload_encoding", rVar.d().f2689a.f2448a);
                contentValues2.put("code", rVar.c());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z11));
                contentValues2.put("payload", z11 ? bArr3 : new byte[0]);
                contentValues2.put("product_id", rVar.i());
                contentValues2.put("pseudonymous_id", rVar.j());
                contentValues2.put("experiment_ids_clear_blob", rVar.f());
                contentValues2.put("experiment_ids_encrypted_blob", rVar.g());
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z11) {
                    int iCeil = (int) Math.ceil(((double) bArr3.length) / ((double) i17));
                    for (int i18 = 1; i18 <= iCeil; i18++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, (i18 - 1) * i17, Math.min(i18 * i17, bArr3.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i18));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(rVar.b()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                HashMap map = (HashMap) obj3;
                q1.a aVar2 = (q1.a) obj2;
                ArrayList arrayList3 = (ArrayList) aVar2.l;
                Cursor cursor3 = (Cursor) obj;
                oVar.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i15);
                    int i19 = cursor3.getInt(1);
                    q1.d dVar3 = q1.d.REASON_UNKNOWN;
                    if (i19 != 0) {
                        if (i19 == 1) {
                            dVar3 = q1.d.MESSAGE_TOO_OLD;
                        } else if (i19 == 2) {
                            dVar = dVar2;
                        } else if (i19 == i13) {
                            dVar3 = q1.d.PAYLOAD_TOO_BIG;
                        } else if (i19 == i12) {
                            dVar3 = q1.d.MAX_RETRIES_REACHED;
                        } else if (i19 == i11) {
                            dVar3 = q1.d.INVALID_PAYLOD;
                        } else if (i19 == 6) {
                            dVar3 = q1.d.SERVER_ERROR;
                        } else {
                            pa.e.q("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i19));
                        }
                        dVar = dVar3;
                    } else {
                        dVar = dVar3;
                    }
                    long j11 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new q1.e(j11, dVar));
                    i15 = 0;
                    i11 = 5;
                    i12 = 4;
                    i13 = 3;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i20 = q1.f.c;
                    new ArrayList();
                    arrayList3.add(new q1.f((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jA = oVar.k.a();
                SQLiteDatabase sQLiteDatabaseA = oVar.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        q1.h hVar = new q1.h(cursorRawQuery.getLong(0), jA);
                        cursorRawQuery.close();
                        sQLiteDatabaseA.setTransactionSuccessful();
                        sQLiteDatabaseA.endTransaction();
                        aVar2.k = hVar;
                        aVar2.m = new q1.c(new q1.g(oVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * oVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), u1.a.f.f3746a));
                        aVar2.n = (String) oVar.n.get();
                        return new q1.b((q1.h) aVar2.k, Collections.unmodifiableList(arrayList3), (q1.c) aVar2.m, (String) aVar2.n);
                    } catch (Throwable th3) {
                        cursorRawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    sQLiteDatabaseA.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i10, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectTextTrack$4((DefaultTrackSelector.Parameters) this.l, (String) this.k, (String) this.m, i10, trackGroup, iArr);
    }

    @Override // v1.b
    public Object execute() {
        s1.a aVar = (s1.a) this.l;
        x xVar = (x) this.k;
        r rVar = (r) this.m;
        o oVar = (o) aVar.d;
        oVar.getClass();
        pa.e.r("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", xVar.c(), rVar.k(), xVar.a());
        long jLongValue = ((Long) oVar.c(new a(oVar, rVar, xVar, 11))).longValue();
        if (jLongValue >= 1) {
            new u1.b(jLongValue, xVar, rVar);
        }
        aVar.f3167a.b(xVar, 1);
        return null;
    }

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public void onCancel() {
        FragmentTransitionSupport.lambda$setListenerForTransitionEnd$0((Runnable) this.l, (Transition) this.k, (Runnable) this.m);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((RolloutsStateSubscriptionsHandler) this.l).lambda$registerRolloutsStateSubscriber$1((Task) this.k, (RolloutsStateSubscriber) this.m, (ConfigContainer) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f635j) {
            case 5:
                return CrashlyticsTasks.lambda$race$0((TaskCompletionSource) this.l, (AtomicBoolean) this.k, (CancellationTokenSource) this.m, task);
            case 6:
                return ((FirebaseRemoteConfig) this.l).lambda$activate$2((Task) this.k, (Task) this.m, task);
            default:
                return ((ConfigRealtimeHttpClient) this.l).lambda$createRealtimeConnection$0((Task) this.k, (Task) this.m, task);
        }
    }
}
