package androidx.room;

import androidx.sqlite.db.SupportSQLiteQuery;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f788j;
    public final /* synthetic */ QueryInterceptorDatabase k;
    public final /* synthetic */ SupportSQLiteQuery l;
    public final /* synthetic */ QueryInterceptorProgram m;

    public /* synthetic */ e(QueryInterceptorDatabase queryInterceptorDatabase, SupportSQLiteQuery supportSQLiteQuery, QueryInterceptorProgram queryInterceptorProgram, int i10) {
        this.f788j = i10;
        this.k = queryInterceptorDatabase;
        this.l = supportSQLiteQuery;
        this.m = queryInterceptorProgram;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f788j) {
            case 0:
                QueryInterceptorDatabase.query$lambda$8(this.k, this.l, this.m);
                break;
            default:
                QueryInterceptorDatabase.query$lambda$9(this.k, this.l, this.m);
                break;
        }
    }
}
