.class public final Ls8/z5;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ly8/a;

.field public final k:I

.field public final l:J

.field public final m:Ljava/util/concurrent/TimeUnit;

.field public final n:Lg8/v;

.field public o:Ls8/x5;


# direct methods
.method public constructor <init>(Ly8/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly8/a;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    const/4 v6, 0x0

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Ls8/z5;-><init>(Ly8/a;IJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    return-void
.end method

.method public constructor <init>(Ly8/a;IJLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly8/a;",
            "IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 3
    iput-object p1, p0, Ls8/z5;->j:Ly8/a;

    .line 4
    iput p2, p0, Ls8/z5;->k:I

    .line 5
    iput-wide p3, p0, Ls8/z5;->l:J

    .line 6
    iput-object p5, p0, Ls8/z5;->m:Ljava/util/concurrent/TimeUnit;

    .line 7
    iput-object p6, p0, Ls8/z5;->n:Lg8/v;

    return-void
.end method


# virtual methods
.method public final d(Ls8/x5;)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ls8/z5;->j:Ly8/a;

    .line 3
    .line 4
    instance-of v0, v0, Ls8/l5;

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    const-wide/16 v3, 0x1

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Ls8/z5;->o:Ls8/x5;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    if-ne v0, p1, :cond_0

    .line 18
    .line 19
    iput-object v5, p0, Ls8/z5;->o:Ls8/x5;

    .line 20
    .line 21
    iget-object v0, p1, Ls8/x5;->k:Ll8/g;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 26
    .line 27
    .line 28
    iput-object v5, p1, Ls8/x5;->k:Ll8/g;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    :goto_0
    iget-wide v5, p1, Ls8/x5;->l:J

    .line 34
    .line 35
    sub-long/2addr v5, v3

    .line 36
    iput-wide v5, p1, Ls8/x5;->l:J

    .line 37
    .line 38
    cmp-long v0, v5, v1

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    iget-object v0, p0, Ls8/z5;->j:Ly8/a;

    .line 43
    .line 44
    instance-of v1, v0, Li8/b;

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    check-cast v0, Li8/b;

    .line 49
    .line 50
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    instance-of v1, v0, Ll8/f;

    .line 55
    .line 56
    if-eqz v1, :cond_5

    .line 57
    .line 58
    check-cast v0, Ll8/f;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Li8/b;

    .line 65
    .line 66
    invoke-interface {v0, p1}, Ll8/f;->a(Li8/b;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    iget-object v0, p0, Ls8/z5;->o:Ls8/x5;

    .line 71
    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    if-ne v0, p1, :cond_5

    .line 75
    .line 76
    iget-object v0, p1, Ls8/x5;->k:Ll8/g;

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 81
    .line 82
    .line 83
    iput-object v5, p1, Ls8/x5;->k:Ll8/g;

    .line 84
    .line 85
    :cond_3
    iget-wide v6, p1, Ls8/x5;->l:J

    .line 86
    .line 87
    sub-long/2addr v6, v3

    .line 88
    iput-wide v6, p1, Ls8/x5;->l:J

    .line 89
    .line 90
    cmp-long v0, v6, v1

    .line 91
    .line 92
    if-nez v0, :cond_5

    .line 93
    .line 94
    iput-object v5, p0, Ls8/z5;->o:Ls8/x5;

    .line 95
    .line 96
    iget-object v0, p0, Ls8/z5;->j:Ly8/a;

    .line 97
    .line 98
    instance-of v1, v0, Li8/b;

    .line 99
    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    check-cast v0, Li8/b;

    .line 103
    .line 104
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    instance-of v1, v0, Ll8/f;

    .line 109
    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    check-cast v0, Ll8/f;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Li8/b;

    .line 119
    .line 120
    invoke-interface {v0, p1}, Ll8/f;->a(Li8/b;)V

    .line 121
    .line 122
    .line 123
    :cond_5
    :goto_1
    monitor-exit p0

    .line 124
    return-void

    .line 125
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    throw p1
.end method

.method public final e(Ls8/x5;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p1, Ls8/x5;->l:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Ls8/z5;->o:Ls8/x5;

    .line 11
    .line 12
    if-ne p1, v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Ls8/z5;->o:Ls8/x5;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Li8/b;

    .line 22
    .line 23
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Ls8/z5;->j:Ly8/a;

    .line 27
    .line 28
    instance-of v2, v1, Li8/b;

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    check-cast v1, Li8/b;

    .line 33
    .line 34
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    instance-of v2, v1, Ll8/f;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    iput-boolean v0, p1, Ls8/x5;->n:Z

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    check-cast v1, Ll8/f;

    .line 51
    .line 52
    invoke-interface {v1, v0}, Ll8/f;->a(Li8/b;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    :goto_0
    monitor-exit p0

    .line 56
    return-void

    .line 57
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    throw p1
.end method

.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ls8/z5;->o:Ls8/x5;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ls8/x5;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls8/x5;-><init>(Ls8/z5;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Ls8/z5;->o:Ls8/x5;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    :goto_0
    iget-wide v1, v0, Ls8/x5;->l:J

    .line 17
    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    cmp-long v3, v1, v3

    .line 21
    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    iget-object v3, v0, Ls8/x5;->k:Ll8/g;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-static {v3}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, v0, Ls8/x5;->l:J

    .line 35
    .line 36
    iget-boolean v3, v0, Ls8/x5;->m:Z

    .line 37
    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    iget v3, p0, Ls8/z5;->k:I

    .line 41
    .line 42
    int-to-long v3, v3

    .line 43
    cmp-long v1, v1, v3

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    iput-boolean v1, v0, Ls8/x5;->m:Z

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const/4 v1, 0x0

    .line 52
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    iget-object v2, p0, Ls8/z5;->j:Ly8/a;

    .line 54
    .line 55
    new-instance v3, Ls8/y5;

    .line 56
    .line 57
    invoke-direct {v3, p1, p0, v0}, Ls8/y5;-><init>(Lg8/r;Ls8/z5;Ls8/x5;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v3}, Lg8/l;->subscribe(Lg8/r;)V

    .line 61
    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    iget-object p1, p0, Ls8/z5;->j:Ly8/a;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Ly8/a;->d(Lk8/f;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void

    .line 71
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    throw p1
.end method
