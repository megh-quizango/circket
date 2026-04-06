package androidx.room;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f786j;
    public final /* synthetic */ QueryInterceptorDatabase k;

    public /* synthetic */ c(QueryInterceptorDatabase queryInterceptorDatabase, int i10) {
        this.f786j = i10;
        this.k = queryInterceptorDatabase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f786j) {
            case 0:
                QueryInterceptorDatabase.endTransaction$lambda$4(this.k);
                break;
            case 1:
                QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive$lambda$3(this.k);
                break;
            case 2:
                QueryInterceptorDatabase.beginTransaction$lambda$0(this.k);
                break;
            case 3:
                QueryInterceptorDatabase.setTransactionSuccessful$lambda$5(this.k);
                break;
            case 4:
                QueryInterceptorDatabase.beginTransactionNonExclusive$lambda$1(this.k);
                break;
            default:
                QueryInterceptorDatabase.beginTransactionWithListener$lambda$2(this.k);
                break;
        }
    }
}
