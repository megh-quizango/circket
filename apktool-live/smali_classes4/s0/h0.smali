.class public Ls0/h0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/l;


# instance fields
.field public final a:Ls0/s;

.field public final b:Lm0/b;


# direct methods
.method public constructor <init>(Ls0/s;Lm0/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls0/h0;->a:Ls0/s;

    .line 5
    .line 6
    iput-object p2, p0, Ls0/h0;->b:Lm0/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lj0/j;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    iget-object p1, p0, Ls0/h0;->a:Ls0/s;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Ll0/i0;
    .locals 11

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    instance-of v0, p1, Ls0/f0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Ls0/f0;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Ls0/f0;

    .line 13
    .line 14
    iget-object v1, p0, Ls0/h0;->b:Lm0/b;

    .line 15
    .line 16
    invoke-direct {v0, p1, v1}, Ls0/f0;-><init>(Ljava/io/InputStream;Lm0/b;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    move v1, p1

    .line 21
    move-object p1, v0

    .line 22
    :goto_0
    sget-object v2, Lf1/f;->l:Ljava/util/ArrayDeque;

    .line 23
    .line 24
    monitor-enter v2

    .line 25
    :try_start_0
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lf1/f;

    .line 30
    .line 31
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    new-instance v0, Lf1/f;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/io/InputStream;-><init>()V

    .line 37
    .line 38
    .line 39
    :cond_1
    move-object v3, v0

    .line 40
    iput-object p1, v3, Lf1/f;->j:Ls0/f0;

    .line 41
    .line 42
    new-instance v0, Lf1/n;

    .line 43
    .line 44
    invoke-direct {v0, v3}, Lf1/n;-><init>(Ljava/io/InputStream;)V

    .line 45
    .line 46
    .line 47
    new-instance v9, Ld0/c;

    .line 48
    .line 49
    const/16 v4, 0x17

    .line 50
    .line 51
    invoke-direct {v9, v4, p1, v3}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 v10, 0x0

    .line 55
    :try_start_1
    iget-object v4, p0, Ls0/h0;->a:Ls0/s;

    .line 56
    .line 57
    new-instance v5, Ll0/h;

    .line 58
    .line 59
    iget-object v6, v4, Ls0/s;->d:Ljava/util/List;

    .line 60
    .line 61
    iget-object v7, v4, Ls0/s;->c:Lm0/b;

    .line 62
    .line 63
    invoke-direct {v5, v0, v6, v7}, Ll0/h;-><init>(Lf1/n;Ljava/util/List;Lm0/b;)V

    .line 64
    .line 65
    .line 66
    move v6, p2

    .line 67
    move v7, p3

    .line 68
    move-object v8, p4

    .line 69
    invoke-virtual/range {v4 .. v9}, Ls0/s;->a(Ll0/h;IILj0/j;Ls0/r;)Ls0/f;

    .line 70
    .line 71
    .line 72
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    iput-object v10, v3, Lf1/f;->k:Ljava/io/IOException;

    .line 74
    .line 75
    iput-object v10, v3, Lf1/f;->j:Ls0/f0;

    .line 76
    .line 77
    monitor-enter v2

    .line 78
    :try_start_2
    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    invoke-virtual {p1}, Ls0/f0;->release()V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-object p2

    .line 88
    :catchall_0
    move-exception v0

    .line 89
    move-object p1, v0

    .line 90
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    throw p1

    .line 92
    :catchall_1
    move-exception v0

    .line 93
    move-object p2, v0

    .line 94
    iput-object v10, v3, Lf1/f;->k:Ljava/io/IOException;

    .line 95
    .line 96
    iput-object v10, v3, Lf1/f;->j:Ls0/f0;

    .line 97
    .line 98
    sget-object p3, Lf1/f;->l:Ljava/util/ArrayDeque;

    .line 99
    .line 100
    monitor-enter p3

    .line 101
    :try_start_4
    invoke-virtual {p3, v3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    monitor-exit p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 105
    if-eqz v1, :cond_3

    .line 106
    .line 107
    invoke-virtual {p1}, Ls0/f0;->release()V

    .line 108
    .line 109
    .line 110
    :cond_3
    throw p2

    .line 111
    :catchall_2
    move-exception v0

    .line 112
    move-object p1, v0

    .line 113
    :try_start_5
    monitor-exit p3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 114
    throw p1

    .line 115
    :catchall_3
    move-exception v0

    .line 116
    move-object p1, v0

    .line 117
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 118
    throw p1
.end method
