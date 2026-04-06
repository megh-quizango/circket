package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p0.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class n implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f1017j;
    public final int k;
    public HttpURLConnection l;
    public InputStream m;
    public volatile boolean n;

    public n(s sVar, int i10) {
        this.f1017j = sVar;
        this.k = i10;
    }

    public static int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        InputStream inputStream = this.m;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.l = null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.n = true;
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        return j0.a.k;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, d dVar) {
        s sVar = this.f1017j;
        int i10 = f1.k.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                dVar.f(f(sVar.d(), 0, null, sVar.b.a()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + f1.k.a(jElapsedRealtimeNanos));
                }
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                dVar.c(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + f1.k.a(jElapsedRealtimeNanos));
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + f1.k.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
    }

    public final InputStream f(URL url, int i10, URL url2, Map map) throws j0.d {
        if (i10 >= 5) {
            throw new j0.d("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new j0.d("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i11 = this.k;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i11);
            httpURLConnection.setReadTimeout(i11);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.l = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.m = this.l.getInputStream();
                if (this.n) {
                    return null;
                }
                int iC = c(this.l);
                int i12 = iC / 100;
                if (i12 == 2) {
                    HttpURLConnection httpURLConnection2 = this.l;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.m = new f1.e(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.m = httpURLConnection2.getInputStream();
                        }
                        return this.m;
                    } catch (IOException e) {
                        throw new j0.d("Failed to obtain InputStream", c(httpURLConnection2), e);
                    }
                }
                if (i12 != 3) {
                    if (iC == -1) {
                        throw new j0.d(iC);
                    }
                    try {
                        throw new j0.d(this.l.getResponseMessage(), iC);
                    } catch (IOException e10) {
                        throw new j0.d("Failed to get a response message", iC, e10);
                    }
                }
                String headerField = this.l.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new j0.d("Received empty or null redirect url", iC);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    b();
                    return f(url3, i10 + 1, url, map);
                } catch (MalformedURLException e11) {
                    throw new j0.d(a5.a.j("Bad redirect url: ", headerField), iC, e11);
                }
            } catch (IOException e12) {
                throw new j0.d("Failed to connect or obtain data", c(this.l), e12);
            }
        } catch (IOException e13) {
            throw new j0.d("URL.openConnection threw", 0, e13);
        }
    }
}
