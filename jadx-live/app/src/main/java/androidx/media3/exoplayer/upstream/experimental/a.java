package androidx.media3.exoplayer.upstream.experimental;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.database.connection.PersistentConnectionImpl;
import java.util.Deque;
import n1.x;
import u1.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction, OnFailureListener, m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f725j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(long j10, Object obj) {
        this.f725j = j10;
        this.k = obj;
    }

    @Override // u1.m
    public Object apply(Object obj) {
        x xVar = (x) this.k;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f725j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{xVar.a(), String.valueOf(x1.a.a(xVar.c()))}) < 1) {
            contentValues.put("backend_name", xVar.a());
            contentValues.put("priority", Integer.valueOf(x1.a.a(xVar.c())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((PersistentConnectionImpl) this.k).lambda$tryScheduleReconnect$2(this.f725j, exc);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction
    public boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getAgeBasedEvictionFunction$1(this.f725j, (Clock) this.k, deque);
    }

    public /* synthetic */ a(PersistentConnectionImpl persistentConnectionImpl, long j10) {
        this.k = persistentConnectionImpl;
        this.f725j = j10;
    }
}
