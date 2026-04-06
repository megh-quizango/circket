package okio;

import e9.a1;
import e9.m0;
import e9.q0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class FileMetadata {
    private final Long createdAtMillis;
    private final Map<c, Object> extras;
    private final boolean isDirectory;
    private final boolean isRegularFile;
    private final Long lastAccessedAtMillis;
    private final Long lastModifiedAtMillis;
    private final Long size;
    private final Path symlinkTarget;

    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileMetadata copy$default(FileMetadata fileMetadata, boolean z10, boolean z11, Path path, Long l, Long l4, Long l10, Long l11, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = fileMetadata.isRegularFile;
        }
        if ((i10 & 2) != 0) {
            z11 = fileMetadata.isDirectory;
        }
        if ((i10 & 4) != 0) {
            path = fileMetadata.symlinkTarget;
        }
        if ((i10 & 8) != 0) {
            l = fileMetadata.size;
        }
        if ((i10 & 16) != 0) {
            l4 = fileMetadata.createdAtMillis;
        }
        if ((i10 & 32) != 0) {
            l10 = fileMetadata.lastModifiedAtMillis;
        }
        if ((i10 & 64) != 0) {
            l11 = fileMetadata.lastAccessedAtMillis;
        }
        if ((i10 & 128) != 0) {
            map = fileMetadata.extras;
        }
        Long l12 = l11;
        Map map2 = map;
        Long l13 = l4;
        Long l14 = l10;
        return fileMetadata.copy(z10, z11, path, l, l13, l14, l12, map2);
    }

    public final FileMetadata copy(boolean z10, boolean z11, Path path, Long l, Long l4, Long l10, Long l11, Map<c, ? extends Object> extras) {
        s.g(extras, "extras");
        return new FileMetadata(z10, z11, path, l, l4, l10, l11, extras);
    }

    public final <T> T extra(c type) {
        s.g(type, "type");
        T t2 = (T) this.extras.get(type);
        if (t2 == null) {
            return null;
        }
        j jVar = (j) type;
        if (jVar.d(t2)) {
            return t2;
        }
        throw new ClassCastException("Value cannot be cast to " + jVar.b());
    }

    public final Long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public final Map<c, Object> getExtras() {
        return this.extras;
    }

    public final Long getLastAccessedAtMillis() {
        return this.lastAccessedAtMillis;
    }

    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Path getSymlinkTarget() {
        return this.symlinkTarget;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isRegularFile() {
        return this.isRegularFile;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.isRegularFile) {
            arrayList.add("isRegularFile");
        }
        if (this.isDirectory) {
            arrayList.add("isDirectory");
        }
        if (this.size != null) {
            arrayList.add("byteCount=" + this.size.longValue());
        }
        if (this.createdAtMillis != null) {
            arrayList.add("createdAt=" + this.createdAtMillis.longValue());
        }
        if (this.lastModifiedAtMillis != null) {
            arrayList.add("lastModifiedAt=" + this.lastModifiedAtMillis.longValue());
        }
        if (this.lastAccessedAtMillis != null) {
            arrayList.add("lastAccessedAt=" + this.lastAccessedAtMillis.longValue());
        }
        if (!this.extras.isEmpty()) {
            arrayList.add("extras=" + this.extras);
        }
        return m0.G(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    public FileMetadata(boolean z10, boolean z11, Path path, Long l, Long l4, Long l10, Long l11, Map<c, ? extends Object> extras) {
        s.g(extras, "extras");
        this.isRegularFile = z10;
        this.isDirectory = z11;
        this.symlinkTarget = path;
        this.size = l;
        this.createdAtMillis = l4;
        this.lastModifiedAtMillis = l10;
        this.lastAccessedAtMillis = l11;
        this.extras = a1.j(extras);
    }

    public /* synthetic */ FileMetadata(boolean z10, boolean z11, Path path, Long l, Long l4, Long l10, Long l11, Map map, int i10, k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : path, (i10 & 8) != 0 ? null : l, (i10 & 16) != 0 ? null : l4, (i10 & 32) != 0 ? null : l10, (i10 & 64) != 0 ? null : l11, (i10 & 128) != 0 ? q0.f1917j : map);
    }
}
