package androidx.sqlite.db;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface SupportSQLiteProgram extends Closeable {
    void bindBlob(int i10, byte[] bArr);

    void bindDouble(int i10, double d);

    void bindLong(int i10, long j10);

    void bindNull(int i10);

    void bindString(int i10, String str);

    void clearBindings();
}
