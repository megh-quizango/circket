.class public final synthetic Lokhttp3/internal/http2/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;

.field public final synthetic k:Z

.field public final synthetic l:Lokhttp3/internal/http2/Settings;


# direct methods
.method public synthetic constructor <init>(Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;ZLokhttp3/internal/http2/Settings;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lokhttp3/internal/http2/f;->j:Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;

    .line 5
    .line 6
    iput-boolean p2, p0, Lokhttp3/internal/http2/f;->k:Z

    .line 7
    .line 8
    iput-object p3, p0, Lokhttp3/internal/http2/f;->l:Lokhttp3/internal/http2/Settings;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/http2/f;->k:Z

    .line 2
    .line 3
    iget-object v1, p0, Lokhttp3/internal/http2/f;->l:Lokhttp3/internal/http2/Settings;

    .line 4
    .line 5
    iget-object v2, p0, Lokhttp3/internal/http2/f;->j:Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;->d(Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;ZLokhttp3/internal/http2/Settings;)Ld9/r0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
