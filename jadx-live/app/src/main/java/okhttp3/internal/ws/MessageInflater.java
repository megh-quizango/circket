package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.s;
import okio.Buffer;
import okio.InflaterSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class MessageInflater implements Closeable {
    private final Buffer deflatedBytes = new Buffer();
    private Inflater inflater;
    private InflaterSource inflaterSource;
    private final boolean noContextTakeover;

    public MessageInflater(boolean z10) {
        this.noContextTakeover = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InflaterSource inflaterSource = this.inflaterSource;
        if (inflaterSource != null) {
            inflaterSource.close();
        }
        this.inflaterSource = null;
        this.inflater = null;
    }

    public final void inflate(Buffer buffer) throws IOException {
        s.g(buffer, "buffer");
        if (this.deflatedBytes.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Inflater inflater = this.inflater;
        if (inflater == null) {
            inflater = new Inflater(true);
            this.inflater = inflater;
        }
        InflaterSource inflaterSource = this.inflaterSource;
        if (inflaterSource == null) {
            inflaterSource = new InflaterSource((Source) this.deflatedBytes, inflater);
            this.inflaterSource = inflaterSource;
        }
        if (this.noContextTakeover) {
            inflater.reset();
        }
        this.deflatedBytes.writeAll(buffer);
        this.deflatedBytes.writeInt(65535);
        long size = this.deflatedBytes.size() + inflater.getBytesRead();
        do {
            inflaterSource.readOrInflate(buffer, Long.MAX_VALUE);
            if (inflater.getBytesRead() >= size) {
                break;
            }
        } while (!inflater.finished());
        if (inflater.getBytesRead() < size) {
            this.deflatedBytes.clear();
            inflaterSource.close();
            this.inflaterSource = null;
            this.inflater = null;
        }
    }
}
