package androidx.room;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f787j;
    public final /* synthetic */ QueryInterceptorDatabase k;
    public final /* synthetic */ String l;

    public /* synthetic */ d(QueryInterceptorDatabase queryInterceptorDatabase, String str, int i10) {
        this.f787j = i10;
        this.k = queryInterceptorDatabase;
        this.l = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f787j) {
            case 0:
                QueryInterceptorDatabase.query$lambda$6(this.k, this.l);
                break;
            default:
                QueryInterceptorDatabase.execSQL$lambda$10(this.k, this.l);
                break;
        }
    }
}
