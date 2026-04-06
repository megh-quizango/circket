package androidx.room;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f789j;
    public final /* synthetic */ QueryInterceptorStatement k;

    public /* synthetic */ f(QueryInterceptorStatement queryInterceptorStatement, int i10) {
        this.f789j = i10;
        this.k = queryInterceptorStatement;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f789j) {
            case 0:
                QueryInterceptorStatement.simpleQueryForLong$lambda$3(this.k);
                break;
            case 1:
                QueryInterceptorStatement.executeInsert$lambda$2(this.k);
                break;
            case 2:
                QueryInterceptorStatement.simpleQueryForString$lambda$4(this.k);
                break;
            case 3:
                QueryInterceptorStatement.execute$lambda$0(this.k);
                break;
            default:
                QueryInterceptorStatement.executeUpdateDelete$lambda$1(this.k);
                break;
        }
    }
}
