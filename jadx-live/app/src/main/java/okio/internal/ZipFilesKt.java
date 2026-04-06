package okio.internal;

import androidx.compose.ui.text.f;
import ba.a0;
import ba.y;
import d9.q;
import d9.r0;
import e9.a1;
import e9.m0;
import e9.z0;
import java.io.IOException;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Path;
import okio.ZipFileSystem;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ZipFilesKt {
    private static final int BIT_FLAG_ENCRYPTED = 1;
    private static final int BIT_FLAG_UNSUPPORTED_MASK = 1;
    private static final int CENTRAL_FILE_HEADER_SIGNATURE = 33639248;
    public static final int COMPRESSION_METHOD_DEFLATED = 8;
    public static final int COMPRESSION_METHOD_STORED = 0;
    private static final int END_OF_CENTRAL_DIRECTORY_SIGNATURE = 101010256;
    private static final int HEADER_ID_EXTENDED_TIMESTAMP = 21589;
    private static final int HEADER_ID_NTFS_EXTRA = 10;
    private static final int HEADER_ID_ZIP64_EXTENDED_INFO = 1;
    private static final int LOCAL_FILE_HEADER_SIGNATURE = 67324752;
    private static final long MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE = 4294967295L;
    private static final int ZIP64_EOCD_RECORD_SIGNATURE = 101075792;
    private static final int ZIP64_LOCATOR_SIGNATURE = 117853008;

    private static final Map<Path, ZipEntry> buildIndex(List<ZipEntry> list) {
        Path path = Path.Companion.get$default(Path.Companion, "/", false, 1, (Object) null);
        q[] qVarArr = {new q(path, new ZipEntry(path, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(z0.a(1));
        a1.h(linkedHashMap, qVarArr);
        for (ZipEntry zipEntry : m0.P(list, new Comparator() { // from class: okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t10) {
                return g9.a.a(((ZipEntry) t2).getCanonicalPath(), ((ZipEntry) t10).getCanonicalPath());
            }
        })) {
            if (((ZipEntry) linkedHashMap.put(zipEntry.getCanonicalPath(), zipEntry)) == null) {
                while (true) {
                    Path pathParent = zipEntry.getCanonicalPath().parent();
                    if (pathParent != null) {
                        ZipEntry zipEntry2 = (ZipEntry) linkedHashMap.get(pathParent);
                        if (zipEntry2 != null) {
                            zipEntry2.getChildren().add(zipEntry.getCanonicalPath());
                            break;
                        }
                        ZipEntry zipEntry3 = new ZipEntry(pathParent, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                        linkedHashMap.put(pathParent, zipEntry3);
                        zipEntry3.getChildren().add(zipEntry.getCanonicalPath());
                        zipEntry = zipEntry3;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final Long dosDateTimeToEpochMillis(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(_ZlibJvmKt.datePartsToEpochMillis(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    public static final long filetimeToEpochMillis(long j10) {
        return (j10 / ((long) 10000)) - 11644473600000L;
    }

    private static final String getHex(int i10) {
        ba.a.a(16);
        String string = Integer.toString(i10, 16);
        s.f(string, "toString(...)");
        return "0x".concat(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9 A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:13:0x0064, B:15:0x006d, B:18:0x007e, B:42:0x00d9, B:36:0x00ce, B:43:0x00da, B:44:0x00e1, B:33:0x00c9, B:19:0x0086, B:21:0x008f, B:30:0x00a0, B:31:0x00c6), top: B:113:0x0064, outer: #4, inners: #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff A[Catch: all -> 0x00f7, TryCatch #4 {all -> 0x00f7, blocks: (B:3:0x001b, B:5:0x0029, B:6:0x0032, B:10:0x0050, B:12:0x005c, B:61:0x00ff, B:55:0x00f3, B:62:0x0100, B:88:0x015e, B:92:0x016d, B:85:0x0158, B:95:0x0170, B:98:0x017c, B:99:0x0183, B:100:0x0184, B:101:0x0187, B:102:0x0188, B:103:0x019d, B:52:0x00ee, B:13:0x0064, B:15:0x006d, B:18:0x007e, B:42:0x00d9, B:36:0x00ce, B:43:0x00da, B:44:0x00e1, B:33:0x00c9, B:19:0x0086, B:21:0x008f, B:30:0x00a0, B:31:0x00c6, B:82:0x0153, B:63:0x0111, B:66:0x0119, B:68:0x0129, B:70:0x0135, B:73:0x013c, B:74:0x0140, B:75:0x0147, B:7:0x003a, B:9:0x0043), top: B:118:0x001b, inners: #0, #1, #3, #6, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015e A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #4 {all -> 0x00f7, blocks: (B:3:0x001b, B:5:0x0029, B:6:0x0032, B:10:0x0050, B:12:0x005c, B:61:0x00ff, B:55:0x00f3, B:62:0x0100, B:88:0x015e, B:92:0x016d, B:85:0x0158, B:95:0x0170, B:98:0x017c, B:99:0x0183, B:100:0x0184, B:101:0x0187, B:102:0x0188, B:103:0x019d, B:52:0x00ee, B:13:0x0064, B:15:0x006d, B:18:0x007e, B:42:0x00d9, B:36:0x00ce, B:43:0x00da, B:44:0x00e1, B:33:0x00c9, B:19:0x0086, B:21:0x008f, B:30:0x00a0, B:31:0x00c6, B:82:0x0153, B:63:0x0111, B:66:0x0119, B:68:0x0129, B:70:0x0135, B:73:0x013c, B:74:0x0140, B:75:0x0147, B:7:0x003a, B:9:0x0043), top: B:118:0x001b, inners: #0, #1, #3, #6, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016d A[Catch: all -> 0x00f7, TRY_ENTER, TryCatch #4 {all -> 0x00f7, blocks: (B:3:0x001b, B:5:0x0029, B:6:0x0032, B:10:0x0050, B:12:0x005c, B:61:0x00ff, B:55:0x00f3, B:62:0x0100, B:88:0x015e, B:92:0x016d, B:85:0x0158, B:95:0x0170, B:98:0x017c, B:99:0x0183, B:100:0x0184, B:101:0x0187, B:102:0x0188, B:103:0x019d, B:52:0x00ee, B:13:0x0064, B:15:0x006d, B:18:0x007e, B:42:0x00d9, B:36:0x00ce, B:43:0x00da, B:44:0x00e1, B:33:0x00c9, B:19:0x0086, B:21:0x008f, B:30:0x00a0, B:31:0x00c6, B:82:0x0153, B:63:0x0111, B:66:0x0119, B:68:0x0129, B:70:0x0135, B:73:0x013c, B:74:0x0140, B:75:0x0147, B:7:0x003a, B:9:0x0043), top: B:118:0x001b, inners: #0, #1, #3, #6, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final okio.ZipFileSystem openZip(okio.Path r18, okio.FileSystem r19, s9.c r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ZipFilesKt.openZip(okio.Path, okio.FileSystem, s9.c):okio.ZipFileSystem");
    }

    public static /* synthetic */ ZipFileSystem openZip$default(Path path, FileSystem fileSystem, c cVar, int i10, Object obj) throws IOException {
        if ((i10 & 4) != 0) {
            cVar = new f(14);
        }
        return openZip(path, fileSystem, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean openZip$lambda$0(ZipEntry it) {
        s.g(it, "it");
        return true;
    }

    public static final ZipEntry readCentralDirectoryZipEntry(final BufferedSource bufferedSource) throws IOException {
        s.g(bufferedSource, "<this>");
        int intLe = bufferedSource.readIntLe();
        if (intLe != CENTRAL_FILE_HEADER_SIGNATURE) {
            throw new IOException("bad zip: expected " + getHex(CENTRAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(intLe));
        }
        bufferedSource.skip(4L);
        short shortLe = bufferedSource.readShortLe();
        int i10 = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + getHex(i10));
        }
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        int shortLe3 = bufferedSource.readShortLe() & 65535;
        int shortLe4 = bufferedSource.readShortLe() & 65535;
        long intLe2 = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        final k0 k0Var = new k0();
        k0Var.f2478j = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        final k0 k0Var2 = new k0();
        k0Var2.f2478j = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        int shortLe5 = bufferedSource.readShortLe() & 65535;
        int shortLe6 = bufferedSource.readShortLe() & 65535;
        int shortLe7 = bufferedSource.readShortLe() & 65535;
        bufferedSource.skip(8L);
        final k0 k0Var3 = new k0();
        k0Var3.f2478j = ((long) bufferedSource.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        String utf8 = bufferedSource.readUtf8(shortLe5);
        if (a0.u(utf8, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = k0Var2.f2478j == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE ? 8 : 0L;
        if (k0Var.f2478j == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
            j10 += (long) 8;
        }
        if (k0Var3.f2478j == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
            j10 += (long) 8;
        }
        final long j11 = j10;
        final l0 l0Var = new l0();
        final l0 l0Var2 = new l0();
        final l0 l0Var3 = new l0();
        final h0 h0Var = new h0();
        readExtra(bufferedSource, shortLe6, new e() { // from class: okio.internal.b
            @Override // s9.e
            public final Object invoke(Object obj, Object obj2) {
                return ZipFilesKt.readCentralDirectoryZipEntry$lambda$1(h0Var, j11, k0Var2, bufferedSource, k0Var, k0Var3, l0Var, l0Var2, l0Var3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j11 <= 0 || h0Var.f2474j) {
            return new ZipEntry(Path.Companion.get$default(Path.Companion, "/", false, 1, (Object) null).resolve(utf8), y.k(utf8, "/", false), bufferedSource.readUtf8(shortLe7), intLe2, k0Var.f2478j, k0Var2.f2478j, shortLe2, k0Var3.f2478j, shortLe4, shortLe3, (Long) l0Var.f2480j, (Long) l0Var2.f2480j, (Long) l0Var3.f2480j, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 readCentralDirectoryZipEntry$lambda$1(h0 h0Var, long j10, k0 k0Var, BufferedSource bufferedSource, k0 k0Var2, k0 k0Var3, l0 l0Var, l0 l0Var2, l0 l0Var3, int i10, long j11) throws IOException {
        if (i10 != 1) {
            if (i10 == 10) {
                if (j11 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                bufferedSource.skip(4L);
                readExtra(bufferedSource, (int) (j11 - 4), new a(l0Var, bufferedSource, l0Var2, l0Var3));
            }
        } else {
            if (h0Var.f2474j) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            h0Var.f2474j = true;
            if (j11 < j10) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            long longLe = k0Var.f2478j;
            if (longLe == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
                longLe = bufferedSource.readLongLe();
            }
            k0Var.f2478j = longLe;
            k0Var2.f2478j = k0Var2.f2478j == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE ? bufferedSource.readLongLe() : 0L;
            k0Var3.f2478j = k0Var3.f2478j == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE ? bufferedSource.readLongLe() : 0L;
        }
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 readCentralDirectoryZipEntry$lambda$1$0(l0 l0Var, BufferedSource bufferedSource, l0 l0Var2, l0 l0Var3, int i10, long j10) throws IOException {
        if (i10 == 1) {
            if (l0Var.f2480j != null) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
            if (j10 != 24) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
            }
            l0Var.f2480j = Long.valueOf(bufferedSource.readLongLe());
            l0Var2.f2480j = Long.valueOf(bufferedSource.readLongLe());
            l0Var3.f2480j = Long.valueOf(bufferedSource.readLongLe());
        }
        return r0.f1833a;
    }

    private static final EocdRecord readEocdRecord(BufferedSource bufferedSource) throws IOException {
        int shortLe = bufferedSource.readShortLe() & 65535;
        int shortLe2 = bufferedSource.readShortLe() & 65535;
        long shortLe3 = bufferedSource.readShortLe() & 65535;
        if (shortLe3 != (bufferedSource.readShortLe() & 65535) || shortLe != 0 || shortLe2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        bufferedSource.skip(4L);
        return new EocdRecord(shortLe3, MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE & ((long) bufferedSource.readIntLe()), bufferedSource.readShortLe() & 65535);
    }

    private static final void readExtra(BufferedSource bufferedSource, int i10, e eVar) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int shortLe = bufferedSource.readShortLe() & 65535;
            long shortLe2 = ((long) bufferedSource.readShortLe()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            long j11 = j10 - ((long) 4);
            if (j11 < shortLe2) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            bufferedSource.require(shortLe2);
            long size = bufferedSource.getBuffer().size();
            eVar.invoke(Integer.valueOf(shortLe), Long.valueOf(shortLe2));
            long size2 = (bufferedSource.getBuffer().size() + shortLe2) - size;
            if (size2 < 0) {
                throw new IOException(a5.a.h(shortLe, "unsupported zip: too many bytes processed for "));
            }
            if (size2 > 0) {
                bufferedSource.getBuffer().skip(size2);
            }
            j10 = j11 - shortLe2;
        }
    }

    public static final ZipEntry readLocalHeader(BufferedSource bufferedSource, ZipEntry centralDirectoryZipEntry) throws IOException {
        s.g(bufferedSource, "<this>");
        s.g(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        ZipEntry orSkipLocalHeader = readOrSkipLocalHeader(bufferedSource, centralDirectoryZipEntry);
        s.d(orSkipLocalHeader);
        return orSkipLocalHeader;
    }

    private static final ZipEntry readOrSkipLocalHeader(BufferedSource bufferedSource, ZipEntry zipEntry) throws IOException {
        int intLe = bufferedSource.readIntLe();
        if (intLe != LOCAL_FILE_HEADER_SIGNATURE) {
            throw new IOException("bad zip: expected " + getHex(LOCAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(intLe));
        }
        bufferedSource.skip(2L);
        short shortLe = bufferedSource.readShortLe();
        int i10 = shortLe & 65535;
        if ((shortLe & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + getHex(i10));
        }
        bufferedSource.skip(18L);
        long shortLe2 = ((long) bufferedSource.readShortLe()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        int shortLe3 = bufferedSource.readShortLe() & 65535;
        bufferedSource.skip(shortLe2);
        if (zipEntry == null) {
            bufferedSource.skip(shortLe3);
            return null;
        }
        l0 l0Var = new l0();
        l0 l0Var2 = new l0();
        l0 l0Var3 = new l0();
        readExtra(bufferedSource, shortLe3, new a(bufferedSource, l0Var, l0Var2, l0Var3));
        return zipEntry.copy$okio((Integer) l0Var.f2480j, (Integer) l0Var2.f2480j, (Integer) l0Var3.f2480j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 readOrSkipLocalHeader$lambda$0(BufferedSource bufferedSource, l0 l0Var, l0 l0Var2, l0 l0Var3, int i10, long j10) throws IOException {
        if (i10 == HEADER_ID_EXTENDED_TIMESTAMP) {
            if (j10 < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            byte b = bufferedSource.readByte();
            boolean z10 = (b & 1) == 1;
            boolean z11 = (b & 2) == 2;
            boolean z12 = (b & 4) == 4;
            long j11 = z10 ? 5L : 1L;
            if (z11) {
                j11 += 4;
            }
            if (z12) {
                j11 += 4;
            }
            if (j10 < j11) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z10) {
                l0Var.f2480j = Integer.valueOf(bufferedSource.readIntLe());
            }
            if (z11) {
                l0Var2.f2480j = Integer.valueOf(bufferedSource.readIntLe());
            }
            if (z12) {
                l0Var3.f2480j = Integer.valueOf(bufferedSource.readIntLe());
            }
        }
        return r0.f1833a;
    }

    private static final EocdRecord readZip64EocdRecord(BufferedSource bufferedSource, EocdRecord eocdRecord) throws IOException {
        bufferedSource.skip(12L);
        int intLe = bufferedSource.readIntLe();
        int intLe2 = bufferedSource.readIntLe();
        long longLe = bufferedSource.readLongLe();
        if (longLe != bufferedSource.readLongLe() || intLe != 0 || intLe2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        bufferedSource.skip(8L);
        return new EocdRecord(longLe, bufferedSource.readLongLe(), eocdRecord.getCommentByteCount());
    }

    public static final void skipLocalHeader(BufferedSource bufferedSource) throws IOException {
        s.g(bufferedSource, "<this>");
        readOrSkipLocalHeader(bufferedSource, null);
    }
}
