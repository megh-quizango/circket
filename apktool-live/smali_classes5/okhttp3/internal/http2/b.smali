.class public final synthetic Lokhttp3/internal/http2/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:Lokhttp3/internal/http2/Http2Connection;

.field public final synthetic k:I

.field public final synthetic l:J


# direct methods
.method public synthetic constructor <init>(Lokhttp3/internal/http2/Http2Connection;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lokhttp3/internal/http2/b;->j:Lokhttp3/internal/http2/Http2Connection;

    .line 5
    .line 6
    iput p2, p0, Lokhttp3/internal/http2/b;->k:I

    .line 7
    .line 8
    iput-wide p3, p0, Lokhttp3/internal/http2/b;->l:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lokhttp3/internal/http2/b;->k:I

    .line 2
    .line 3
    iget-wide v1, p0, Lokhttp3/internal/http2/b;->l:J

    .line 4
    .line 5
    iget-object v3, p0, Lokhttp3/internal/http2/b;->j:Lokhttp3/internal/http2/Http2Connection;

    .line 6
    .line 7
    invoke-static {v3, v0, v1, v2}, Lokhttp3/internal/http2/Http2Connection;->c(Lokhttp3/internal/http2/Http2Connection;IJ)Ld9/r0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
