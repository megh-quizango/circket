.class public Lx0/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lx0/e;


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
.method public final a(Ll0/i0;Lj0/j;)Ll0/i0;
    .locals 4

    .line 1
    invoke-interface {p1}, Ll0/i0;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lw0/c;

    .line 6
    .line 7
    iget-object p1, p1, Lw0/c;->j:Lr2/d;

    .line 8
    .line 9
    iget-object p1, p1, Lr2/d;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lw0/i;

    .line 12
    .line 13
    iget-object p1, p1, Lw0/i;->a:Li0/b;

    .line 14
    .line 15
    check-cast p1, Li0/f;

    .line 16
    .line 17
    iget-object p1, p1, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance p2, Lt0/b;

    .line 24
    .line 25
    sget-object v0, Lf1/c;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/nio/Buffer;->isReadOnly()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->hasArray()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    new-instance v0, Lf1/b;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v1, v0, Lf1/b;->c:Ljava/io/Serializable;

    .line 57
    .line 58
    iput v2, v0, Lf1/b;->a:I

    .line 59
    .line 60
    iput v3, v0, Lf1/b;->b:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const/4 v0, 0x0

    .line 64
    :goto_0
    if-eqz v0, :cond_1

    .line 65
    .line 66
    iget v1, v0, Lf1/b;->a:I

    .line 67
    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    iget v1, v0, Lf1/b;->b:I

    .line 71
    .line 72
    iget-object v0, v0, Lf1/b;->c:Ljava/io/Serializable;

    .line 73
    .line 74
    check-cast v0, [B

    .line 75
    .line 76
    array-length v0, v0

    .line 77
    if-ne v1, v0, :cond_1

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    new-array v0, v0, [B

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Ljava/nio/ByteBuffer;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 102
    .line 103
    .line 104
    move-object p1, v0

    .line 105
    :goto_1
    invoke-direct {p2, p1}, Lt0/b;-><init>([B)V

    .line 106
    .line 107
    .line 108
    return-object p2
.end method
