package okhttp3.internal.publicsuffix;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import okio.FileSystem;
import okio.Path;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ResourcePublicSuffixList extends BasePublicSuffixList {
    public static final Companion Companion = new Companion(null);
    public static final Path PUBLIC_SUFFIX_RESOURCE = Path.Companion.get$default(Path.Companion, "okhttp3/internal/publicsuffix/PublicSuffixDatabase.list", false, 1, (Object) null);
    private final FileSystem fileSystem;
    private final Path path;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResourcePublicSuffixList() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final FileSystem getFileSystem() {
        return this.fileSystem;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    public Source listSource() {
        return this.fileSystem.source(getPath());
    }

    public ResourcePublicSuffixList(Path path, FileSystem fileSystem) {
        s.g(path, "path");
        s.g(fileSystem, "fileSystem");
        this.path = path;
        this.fileSystem = fileSystem;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    public Path getPath() {
        return this.path;
    }

    public /* synthetic */ ResourcePublicSuffixList(Path path, FileSystem fileSystem, int i10, k kVar) {
        this((i10 & 1) != 0 ? PUBLIC_SUFFIX_RESOURCE : path, (i10 & 2) != 0 ? FileSystem.RESOURCES : fileSystem);
    }
}
