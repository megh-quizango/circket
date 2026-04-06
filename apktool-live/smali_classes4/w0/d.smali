.class public Lw0/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/io/File;Lj0/j;)Z
    .locals 0

    .line 1
    check-cast p1, Ll0/i0;

    .line 2
    .line 3
    invoke-interface {p1}, Ll0/i0;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lw0/c;

    .line 8
    .line 9
    :try_start_0
    iget-object p1, p1, Lw0/c;->j:Lr2/d;

    .line 10
    .line 11
    iget-object p1, p1, Lr2/d;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lw0/i;

    .line 14
    .line 15
    iget-object p1, p1, Lw0/i;->a:Li0/b;

    .line 16
    .line 17
    check-cast p1, Li0/f;

    .line 18
    .line 19
    iget-object p1, p1, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1, p2}, Lf1/c;->d(Ljava/nio/ByteBuffer;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :catch_0
    move-exception p1

    .line 31
    const/4 p2, 0x5

    .line 32
    const-string p3, "GifEncoder"

    .line 33
    .line 34
    invoke-static {p3, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    const-string p2, "Failed to encode GIF drawable data"

    .line 41
    .line 42
    invoke-static {p3, p2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 43
    .line 44
    .line 45
    :cond_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public final b(Lj0/j;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
