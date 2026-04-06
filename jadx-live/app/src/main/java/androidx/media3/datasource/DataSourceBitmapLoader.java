package androidx.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import o3.a0;
import u3.f0;
import u3.g0;
import u3.h0;
import u3.k0;
import u3.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final a0 DEFAULT_EXECUTOR_SERVICE = com.bumptech.glide.d.b0(new a());
    private final DataSource.Factory dataSourceFactory;
    private final g0 listeningExecutorService;
    private final boolean makeShared;
    private final int maximumOutputDimension;

    @Nullable
    private final BitmapFactory.Options options;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Builder {
        private final Context context;

        @Nullable
        private DataSource.Factory dataSourceFactory;

        @Nullable
        private g0 listeningExecutorService;
        private boolean makeShared;
        private int maximumOutputDimension = -1;

        @Nullable
        private BitmapFactory.Options options;

        public Builder(Context context) {
            this.context = context;
        }

        public DataSourceBitmapLoader build() {
            return new DataSourceBitmapLoader(this);
        }

        public Builder setBitmapFactoryOptions(@Nullable BitmapFactory.Options options) {
            this.options = options;
            return this;
        }

        public Builder setDataSourceFactory(DataSource.Factory factory) {
            this.dataSourceFactory = factory;
            return this;
        }

        public Builder setExecutorService(g0 g0Var) {
            this.listeningExecutorService = g0Var;
            return this;
        }

        public Builder setMakeShared(boolean z10) {
            this.makeShared = z10;
            return this;
        }

        public Builder setMaximumOutputDimension(int i10) {
            this.maximumOutputDimension = i10;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$decodeBitmap$1(byte[] bArr) throws Exception {
        return maybeAsShared(this.makeShared, BitmapUtil.decode(bArr, bArr.length, this.options, this.maximumOutputDimension));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadBitmap$2(Uri uri) throws Exception {
        return load(this.dataSourceFactory.createDataSource(), uri, this.options, this.maximumOutputDimension, this.makeShared);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 lambda$static$0() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        return executorServiceNewSingleThreadExecutor instanceof g0 ? (g0) executorServiceNewSingleThreadExecutor : executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new k0((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new h0(executorServiceNewSingleThreadExecutor);
    }

    private static Bitmap load(DataSource dataSource, Uri uri, @Nullable BitmapFactory.Options options, int i10, boolean z10) throws IOException {
        try {
            dataSource.open(new DataSpec(uri));
            byte[] toEnd = DataSourceUtil.readToEnd(dataSource);
            return maybeAsShared(z10, BitmapUtil.decode(toEnd, toEnd.length, options, i10));
        } finally {
            dataSource.close();
        }
    }

    private static Bitmap maybeAsShared(boolean z10, Bitmap bitmap) {
        return z10 ? BitmapUtil.makeShared(bitmap) : bitmap;
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public f0 decodeBitmap(byte[] bArr) {
        return ((q) this.listeningExecutorService).a(new b(0, this, bArr));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public f0 loadBitmap(Uri uri) {
        return ((q) this.listeningExecutorService).a(new b(1, this, uri));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }

    @Deprecated
    public DataSourceBitmapLoader(Context context) {
        this(new Builder(context));
    }

    @Deprecated
    public DataSourceBitmapLoader(Context context, int i10) {
        this(new Builder(context).setMaximumOutputDimension(i10));
    }

    @Deprecated
    public DataSourceBitmapLoader(g0 g0Var, DataSource.Factory factory) {
        this(g0Var, factory, null);
    }

    @Deprecated
    public DataSourceBitmapLoader(g0 g0Var, DataSource.Factory factory, @Nullable BitmapFactory.Options options) {
        this(g0Var, factory, options, -1);
    }

    @Deprecated
    public DataSourceBitmapLoader(g0 g0Var, DataSource.Factory factory, @Nullable BitmapFactory.Options options, int i10) {
        this.listeningExecutorService = g0Var;
        this.dataSourceFactory = factory;
        this.options = options;
        this.maximumOutputDimension = i10;
        this.makeShared = false;
    }

    private DataSourceBitmapLoader(Builder builder) {
        DataSource.Factory factory;
        g0 g0Var;
        if (builder.dataSourceFactory != null) {
            factory = builder.dataSourceFactory;
        } else {
            factory = new DefaultDataSource.Factory(builder.context);
        }
        this.dataSourceFactory = factory;
        if (builder.listeningExecutorService != null) {
            g0Var = builder.listeningExecutorService;
        } else {
            g0Var = (g0) DEFAULT_EXECUTOR_SERVICE.get();
            g0Var.getClass();
        }
        this.listeningExecutorService = g0Var;
        this.options = builder.options;
        this.maximumOutputDimension = builder.maximumOutputDimension;
        this.makeShared = builder.makeShared;
    }
}
