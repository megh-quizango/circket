.class public final synthetic Landroidx/compose/ui/text/platform/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:J

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/compose/ui/text/platform/b;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/compose/ui/text/platform/b;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iput-wide p2, p0, Landroidx/compose/ui/text/platform/b;->k:J

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/compose/ui/text/platform/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/ui/text/platform/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lokhttp3/internal/ws/RealWebSocket;

    .line 9
    .line 10
    iget-wide v1, p0, Landroidx/compose/ui/text/platform/b;->k:J

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Lokhttp3/internal/ws/RealWebSocket;->d(Lokhttp3/internal/ws/RealWebSocket;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :pswitch_0
    iget-object v0, p0, Landroidx/compose/ui/text/platform/b;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lokhttp3/internal/http2/Http2Connection;

    .line 24
    .line 25
    iget-wide v1, p0, Landroidx/compose/ui/text/platform/b;->k:J

    .line 26
    .line 27
    invoke-static {v0, v1, v2}, Lokhttp3/internal/http2/Http2Connection;->e(Lokhttp3/internal/http2/Http2Connection;J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    :pswitch_1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/b;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Landroidx/compose/ui/graphics/Brush;

    .line 39
    .line 40
    iget-wide v1, p0, Landroidx/compose/ui/text/platform/b;->k:J

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/text/platform/AndroidTextPaint;->a(Landroidx/compose/ui/graphics/Brush;J)Landroid/graphics/Shader;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
