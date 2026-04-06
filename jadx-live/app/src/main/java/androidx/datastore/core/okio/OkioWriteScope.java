package androidx.datastore.core.okio;

import androidx.datastore.core.WriteScope;
import k9.c;
import k9.e;
import kotlin.jvm.internal.s;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class OkioWriteScope<T> extends OkioReadScope<T> implements WriteScope<T> {

    /* JADX INFO: renamed from: androidx.datastore.core.okio.OkioWriteScope$writeData$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.datastore.core.okio.OkioWriteScope", f = "OkioStorage.kt", l = {216}, m = "writeData")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ OkioWriteScope<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OkioWriteScope<T> okioWriteScope, i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
            this.this$0 = okioWriteScope;
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.writeData(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioWriteScope(FileSystem fileSystem, Path path, OkioSerializer<T> serializer) {
        super(fileSystem, path, serializer);
        s.g(fileSystem, "fileSystem");
        s.g(path, "path");
        s.g(serializer, "serializer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098 A[Catch: all -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00a4, blocks: (B:44:0x0098, B:52:0x00a6, B:19:0x0054), top: B:69:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6 A[Catch: all -> 0x00a4, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00a4, blocks: (B:44:0x0098, B:52:0x00a6, B:19:0x0054), top: B:69:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, okio.FileHandle] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [okio.FileHandle] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // androidx.datastore.core.WriteScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object writeData(T r10, i9.e<? super d9.r0> r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof androidx.datastore.core.okio.OkioWriteScope.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            androidx.datastore.core.okio.OkioWriteScope$writeData$1 r0 = (androidx.datastore.core.okio.OkioWriteScope.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.okio.OkioWriteScope$writeData$1 r0 = new androidx.datastore.core.okio.OkioWriteScope$writeData$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            d9.r0 r3 = d9.r0.f1833a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 != r4) goto L38
            java.lang.Object r10 = r0.L$2
            java.io.Closeable r10 = (java.io.Closeable) r10
            java.lang.Object r1 = r0.L$1
            okio.FileHandle r1 = (okio.FileHandle) r1
            java.lang.Object r0 = r0.L$0
            java.io.Closeable r0 = (java.io.Closeable) r0
            com.bumptech.glide.d.p0(r11)     // Catch: java.lang.Throwable -> L36
            goto L72
        L36:
            r11 = move-exception
            goto L85
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            com.bumptech.glide.d.p0(r11)
            r9.checkClose()
            okio.FileSystem r11 = r9.getFileSystem()
            okio.Path r2 = r9.getPath()
            okio.FileHandle r11 = r11.openReadWrite(r2)
            r6 = 0
            okio.Sink r2 = okio.FileHandle.sink$default(r11, r6, r4, r5)     // Catch: java.lang.Throwable -> La4
            okio.BufferedSink r2 = okio.Okio.buffer(r2)     // Catch: java.lang.Throwable -> La4
            androidx.datastore.core.okio.OkioSerializer r6 = r9.getSerializer()     // Catch: java.lang.Throwable -> L81
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L81
            r0.L$1 = r11     // Catch: java.lang.Throwable -> L81
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L81
            r0.label = r4     // Catch: java.lang.Throwable -> L81
            java.lang.Object r10 = r6.writeTo(r10, r2, r0)     // Catch: java.lang.Throwable -> L81
            if (r10 != r1) goto L6f
            return r1
        L6f:
            r0 = r11
            r1 = r0
            r10 = r2
        L72:
            r1.flush()     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L7d
            r10.close()     // Catch: java.lang.Throwable -> L7b
            goto L7d
        L7b:
            r10 = move-exception
            goto L7e
        L7d:
            r10 = r5
        L7e:
            r11 = r0
            r0 = r3
            goto L96
        L81:
            r10 = move-exception
            r0 = r11
            r11 = r10
            r10 = r2
        L85:
            if (r10 == 0) goto L93
            r10.close()     // Catch: java.lang.Throwable -> L8b
            goto L93
        L8b:
            r10 = move-exception
            d9.g.a(r11, r10)     // Catch: java.lang.Throwable -> L90
            goto L93
        L90:
            r10 = move-exception
            r11 = r0
            goto La7
        L93:
            r10 = r11
            r11 = r0
            r0 = r5
        L96:
            if (r10 != 0) goto La6
            kotlin.jvm.internal.s.d(r0)     // Catch: java.lang.Throwable -> La4
            if (r11 == 0) goto La2
            r11.close()     // Catch: java.lang.Throwable -> La1
            goto La2
        La1:
            r5 = move-exception
        La2:
            r10 = r3
            goto Lb4
        La4:
            r10 = move-exception
            goto La7
        La6:
            throw r10     // Catch: java.lang.Throwable -> La4
        La7:
            if (r11 == 0) goto Lb1
            r11.close()     // Catch: java.lang.Throwable -> Lad
            goto Lb1
        Lad:
            r11 = move-exception
            d9.g.a(r10, r11)
        Lb1:
            r8 = r5
            r5 = r10
            r10 = r8
        Lb4:
            if (r5 != 0) goto Lba
            kotlin.jvm.internal.s.d(r10)
            return r3
        Lba:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.okio.OkioWriteScope.writeData(java.lang.Object, i9.e):java.lang.Object");
    }
}
