.class public final synthetic Lokhttp3/internal/http2/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lokhttp3/internal/http2/Http2Connection;

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lokhttp3/internal/http2/Http2Connection;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lokhttp3/internal/http2/c;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lokhttp3/internal/http2/c;->k:Lokhttp3/internal/http2/Http2Connection;

    .line 4
    .line 5
    iput p2, p0, Lokhttp3/internal/http2/c;->l:I

    .line 6
    .line 7
    iput-object p3, p0, Lokhttp3/internal/http2/c;->m:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lokhttp3/internal/http2/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lokhttp3/internal/http2/c;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/util/List;

    .line 9
    .line 10
    iget-object v1, p0, Lokhttp3/internal/http2/c;->k:Lokhttp3/internal/http2/Http2Connection;

    .line 11
    .line 12
    iget v2, p0, Lokhttp3/internal/http2/c;->l:I

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, Lokhttp3/internal/http2/Http2Connection;->a(Lokhttp3/internal/http2/Http2Connection;ILjava/util/List;)Ld9/r0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :pswitch_0
    iget-object v0, p0, Lokhttp3/internal/http2/c;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lokhttp3/internal/http2/ErrorCode;

    .line 22
    .line 23
    iget-object v1, p0, Lokhttp3/internal/http2/c;->k:Lokhttp3/internal/http2/Http2Connection;

    .line 24
    .line 25
    iget v2, p0, Lokhttp3/internal/http2/c;->l:I

    .line 26
    .line 27
    invoke-static {v1, v2, v0}, Lokhttp3/internal/http2/Http2Connection;->b(Lokhttp3/internal/http2/Http2Connection;ILokhttp3/internal/http2/ErrorCode;)Ld9/r0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :pswitch_1
    iget-object v0, p0, Lokhttp3/internal/http2/c;->m:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lokhttp3/internal/http2/ErrorCode;

    .line 35
    .line 36
    iget-object v1, p0, Lokhttp3/internal/http2/c;->k:Lokhttp3/internal/http2/Http2Connection;

    .line 37
    .line 38
    iget v2, p0, Lokhttp3/internal/http2/c;->l:I

    .line 39
    .line 40
    invoke-static {v1, v2, v0}, Lokhttp3/internal/http2/Http2Connection;->h(Lokhttp3/internal/http2/Http2Connection;ILokhttp3/internal/http2/ErrorCode;)Ld9/r0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
