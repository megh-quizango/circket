package okio;

import aa.h;
import d9.g;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import okio.Path;
import okio.internal.ResourceFileSystem;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FileSystem implements Closeable {
    public static final Companion Companion = new Companion(null);
    public static final FileSystem RESOURCES;
    public static final FileSystem SYSTEM;
    public static final Path SYSTEM_TEMPORARY_DIRECTORY;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final FileSystem get(java.nio.file.FileSystem fileSystem) {
            s.g(fileSystem, "<this>");
            return new NioFileSystemWrappingFileSystem(fileSystem);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, s9.c] */
    /* JADX INFO: renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m7502write$default(FileSystem fileSystem, Path file, boolean z10, c writerAction, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        s.g(file, "file");
        s.g(writerAction, "writerAction");
        BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(file, z10));
        Object th = null;
        try {
            Object objInvoke = writerAction.invoke(bufferedSinkBuffer);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = objInvoke;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th4) {
                    g.a(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }

    static {
        FileSystem jvmSystemFileSystem;
        try {
            Class.forName("java.nio.file.Files");
            jvmSystemFileSystem = new NioSystemFileSystem();
        } catch (ClassNotFoundException unused) {
            jvmSystemFileSystem = new JvmSystemFileSystem();
        }
        SYSTEM = jvmSystemFileSystem;
        Path.Companion companion = Path.Companion;
        String property = System.getProperty("java.io.tmpdir");
        s.f(property, "getProperty(...)");
        SYSTEM_TEMPORARY_DIRECTORY = Path.Companion.get$default(companion, property, false, 1, (Object) null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        s.f(classLoader, "getClassLoader(...)");
        RESOURCES = new ResourceFileSystem(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ Sink appendingSink$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.appendingSink(path, z10);
    }

    public static /* synthetic */ void createDirectories$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.createDirectories(path, z10);
    }

    public static /* synthetic */ void createDirectory$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.createDirectory(path, z10);
    }

    public static /* synthetic */ void delete$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.delete(path, z10);
    }

    public static /* synthetic */ void deleteRecursively$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.deleteRecursively(path, z10);
    }

    public static final FileSystem get(java.nio.file.FileSystem fileSystem) {
        return Companion.get(fileSystem);
    }

    public static /* synthetic */ h listRecursively$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.listRecursively(path, z10);
    }

    public static /* synthetic */ FileHandle openReadWrite$default(FileSystem fileSystem, Path path, boolean z10, boolean z11, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return fileSystem.openReadWrite(path, z10, z11);
    }

    public static /* synthetic */ Sink sink$default(FileSystem fileSystem, Path path, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.sink(path, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, s9.c] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX INFO: renamed from: -read, reason: not valid java name */
    public final <T> T m7503read(Path file, c readerAction) throws IOException {
        s.g(file, "file");
        s.g(readerAction, "readerAction");
        BufferedSource bufferedSourceBuffer = Okio.buffer(source(file));
        T t2 = null;
        try {
            Object objInvoke = readerAction.invoke(bufferedSourceBuffer);
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    */
                /*
                    this = this;
                    java.lang.String r0 = "file"
                    kotlin.jvm.internal.s.g(r3, r0)
                    java.lang.String r0 = "readerAction"
                    kotlin.jvm.internal.s.g(r4, r0)
                    okio.Source r3 = r2.source(r3)
                    okio.BufferedSource r3 = okio.Okio.buffer(r3)
                    r0 = 0
                    java.lang.Object r4 = r4.invoke(r3)     // Catch: java.lang.Throwable -> L22
                    if (r3 == 0) goto L1e
                    r3.close()     // Catch: java.lang.Throwable -> L1d
                    goto L1e
                L1d:
                    r0 = move-exception
                L1e:
                    r1 = r0
                    r0 = r4
                    r4 = r1
                    goto L2d
                L22:
                    r4 = move-exception
                    if (r3 == 0) goto L2d
                    r3.close()     // Catch: java.lang.Throwable -> L29
                    goto L2d
                L29:
                    r3 = move-exception
                    d9.g.a(r4, r3)
                L2d:
                    if (r4 != 0) goto L30
                    return r0
                L30:
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: okio.FileSystem.m7503read(okio.Path, s9.c):java.lang.Object");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, s9.c] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX INFO: renamed from: -write, reason: not valid java name */
            public final <T> T m7504write(Path file, boolean z10, c writerAction) throws IOException {
                s.g(file, "file");
                s.g(writerAction, "writerAction");
                BufferedSink bufferedSinkBuffer = Okio.buffer(sink(file, z10));
                T t2 = null;
                try {
                    Object objInvoke = writerAction.invoke(bufferedSinkBuffer);
                    if (bufferedSinkBuffer != null) {
                        try {
                            bufferedSinkBuffer.close();
                        } catch (Throwable 
                        /*  JADX ERROR: Method code generation error
                            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            */
                        /*
                            this = this;
                            java.lang.String r0 = "file"
                            kotlin.jvm.internal.s.g(r3, r0)
                            java.lang.String r0 = "writerAction"
                            kotlin.jvm.internal.s.g(r5, r0)
                            okio.Sink r3 = r2.sink(r3, r4)
                            okio.BufferedSink r3 = okio.Okio.buffer(r3)
                            r4 = 0
                            java.lang.Object r5 = r5.invoke(r3)     // Catch: java.lang.Throwable -> L22
                            if (r3 == 0) goto L1e
                            r3.close()     // Catch: java.lang.Throwable -> L1d
                            goto L1e
                        L1d:
                            r4 = move-exception
                        L1e:
                            r1 = r5
                            r5 = r4
                            r4 = r1
                            goto L2d
                        L22:
                            r5 = move-exception
                            if (r3 == 0) goto L2d
                            r3.close()     // Catch: java.lang.Throwable -> L29
                            goto L2d
                        L29:
                            r3 = move-exception
                            d9.g.a(r5, r3)
                        L2d:
                            if (r5 != 0) goto L30
                            return r4
                        L30:
                            throw r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: okio.FileSystem.m7504write(okio.Path, boolean, s9.c):java.lang.Object");
                    }

                    public final Sink appendingSink(Path file) throws IOException {
                        s.g(file, "file");
                        return appendingSink(file, false);
                    }

                    public abstract Sink appendingSink(Path path, boolean z10) throws IOException;

                    public abstract void atomicMove(Path path, Path path2) throws IOException;

                    public abstract Path canonicalize(Path path) throws IOException;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                    }

                    public void copy(Path source, Path target) throws IOException {
                        s.g(source, "source");
                        s.g(target, "target");
                        okio.internal.FileSystem.commonCopy(this, source, target);
                    }

                    public final void createDirectories(Path dir, boolean z10) throws IOException {
                        s.g(dir, "dir");
                        okio.internal.FileSystem.commonCreateDirectories(this, dir, z10);
                    }

                    public final void createDirectory(Path dir) throws IOException {
                        s.g(dir, "dir");
                        createDirectory(dir, false);
                    }

                    public abstract void createDirectory(Path path, boolean z10) throws IOException;

                    public abstract void createSymlink(Path path, Path path2) throws IOException;

                    public final void delete(Path path) throws IOException {
                        s.g(path, "path");
                        delete(path, false);
                    }

                    public abstract void delete(Path path, boolean z10) throws IOException;

                    public void deleteRecursively(Path fileOrDirectory, boolean z10) throws IOException {
                        s.g(fileOrDirectory, "fileOrDirectory");
                        okio.internal.FileSystem.commonDeleteRecursively(this, fileOrDirectory, z10);
                    }

                    public final boolean exists(Path path) throws IOException {
                        s.g(path, "path");
                        return okio.internal.FileSystem.commonExists(this, path);
                    }

                    public abstract List<Path> list(Path path) throws IOException;

                    public abstract List<Path> listOrNull(Path path);

                    public h listRecursively(Path dir, boolean z10) {
                        s.g(dir, "dir");
                        return okio.internal.FileSystem.commonListRecursively(this, dir, z10);
                    }

                    public final FileMetadata metadata(Path path) throws IOException {
                        s.g(path, "path");
                        return okio.internal.FileSystem.commonMetadata(this, path);
                    }

                    public abstract FileMetadata metadataOrNull(Path path) throws IOException;

                    public abstract FileHandle openReadOnly(Path path) throws IOException;

                    public final FileHandle openReadWrite(Path file) throws IOException {
                        s.g(file, "file");
                        return openReadWrite(file, false, false);
                    }

                    public abstract FileHandle openReadWrite(Path path, boolean z10, boolean z11) throws IOException;

                    public final Sink sink(Path file) throws IOException {
                        s.g(file, "file");
                        return sink(file, false);
                    }

                    public abstract Sink sink(Path path, boolean z10) throws IOException;

                    public abstract Source source(Path path) throws IOException;

                    public final void createDirectories(Path dir) throws IOException {
                        s.g(dir, "dir");
                        createDirectories(dir, false);
                    }

                    public final void deleteRecursively(Path fileOrDirectory) throws IOException {
                        s.g(fileOrDirectory, "fileOrDirectory");
                        deleteRecursively(fileOrDirectory, false);
                    }

                    public final h listRecursively(Path dir) {
                        s.g(dir, "dir");
                        return listRecursively(dir, false);
                    }
                }
