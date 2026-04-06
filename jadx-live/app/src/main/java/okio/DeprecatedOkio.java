package okio;

import d9.e;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.OpenOption;
import java.util.Arrays;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: okio.-DeprecatedOkio, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e
public final class DeprecatedOkio {
    public static final DeprecatedOkio INSTANCE = new DeprecatedOkio();

    private DeprecatedOkio() {
    }

    @e
    public final Sink appendingSink(File file) {
        s.g(file, "file");
        return Okio.appendingSink(file);
    }

    @e
    public final Sink blackhole() {
        return Okio.blackhole();
    }

    @e
    public final BufferedSink buffer(Sink sink) {
        s.g(sink, "sink");
        return Okio.buffer(sink);
    }

    @e
    public final Sink sink(File file) {
        s.g(file, "file");
        return Okio__JvmOkioKt.sink$default(file, false, 1, null);
    }

    @e
    public final Source source(File file) {
        s.g(file, "file");
        return Okio.source(file);
    }

    @e
    public final BufferedSource buffer(Source source) {
        s.g(source, "source");
        return Okio.buffer(source);
    }

    @e
    public final Sink sink(OutputStream outputStream) {
        s.g(outputStream, "outputStream");
        return Okio.sink(outputStream);
    }

    @e
    public final Source source(InputStream inputStream) {
        s.g(inputStream, "inputStream");
        return Okio.source(inputStream);
    }

    @e
    public final Sink sink(java.nio.file.Path path, OpenOption... options) {
        s.g(path, "path");
        s.g(options, "options");
        return Okio.sink(path, (OpenOption[]) Arrays.copyOf(options, options.length));
    }

    @e
    public final Source source(java.nio.file.Path path, OpenOption... options) {
        s.g(path, "path");
        s.g(options, "options");
        return Okio.source(path, (OpenOption[]) Arrays.copyOf(options, options.length));
    }

    @e
    public final Sink sink(java.net.Socket socket) {
        s.g(socket, "socket");
        return Okio.sink(socket);
    }

    @e
    public final Source source(java.net.Socket socket) {
        s.g(socket, "socket");
        return Okio.source(socket);
    }
}
