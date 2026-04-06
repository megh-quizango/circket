package p0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements com.bumptech.glide.load.data.e {
    public static final String[] m = {"_data"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2818j;
    public final Object k;
    public final Object l;

    public /* synthetic */ y(int i10, Object obj, Object obj2) {
        this.f2818j = i10;
        this.k = obj;
        this.l = obj2;
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f2818j) {
            case 0:
                return File.class;
            default:
                return ((e) this.l).a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        int i10 = this.f2818j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f2818j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        switch (this.f2818j) {
        }
        return j0.a.f2360j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, com.bumptech.glide.load.data.d dVar) {
        switch (this.f2818j) {
            case 0:
                Cursor cursorQuery = ((Context) this.k).getContentResolver().query((Uri) this.l, m, null, null, null);
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    dVar.f(new File(string));
                    return;
                }
                dVar.c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.l)));
                return;
            default:
                dVar.f(((e) this.l).b((byte[]) this.k));
                return;
        }
    }
}
