.class public final Ls8/c0;
.super Lo8/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final synthetic p:I

.field public final q:Ljava/util/concurrent/Callable;

.field public r:Li8/b;

.field public s:Ljava/util/Collection;

.field public final t:Ljava/lang/Object;

.field public u:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lz8/e;Ljava/util/concurrent/Callable;Lg8/p;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/c0;->p:I

    .line 1
    new-instance v0, Lu8/b;

    invoke-direct {v0}, Lu8/b;-><init>()V

    invoke-direct {p0, p1, v0}, Lo8/p;-><init>(Lg8/r;Ln8/e;)V

    .line 2
    iput-object p2, p0, Ls8/c0;->q:Ljava/util/concurrent/Callable;

    .line 3
    iput-object p3, p0, Ls8/c0;->t:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lz8/e;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/c0;->p:I

    .line 4
    new-instance v0, Lu8/b;

    invoke-direct {v0}, Lu8/b;-><init>()V

    invoke-direct {p0, p1, v0}, Lo8/p;-><init>(Lg8/r;Ln8/e;)V

    .line 5
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Ls8/c0;->u:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Ls8/c0;->q:Ljava/util/concurrent/Callable;

    .line 7
    iput-object p3, p0, Ls8/c0;->t:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/c0;->p:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lo8/p;->m:Z

    .line 12
    .line 13
    iget-object v0, p0, Ls8/c0;->u:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Ls8/e0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lz8/c;->dispose()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Ls8/c0;->r:Li8/b;

    .line 21
    .line 22
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 32
    .line 33
    invoke-interface {v0}, Ln8/f;->clear()V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :pswitch_0
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, p0, Lo8/p;->m:Z

    .line 43
    .line 44
    iget-object v0, p0, Ls8/c0;->r:Li8/b;

    .line 45
    .line 46
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Ls8/c0;->u:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 63
    .line 64
    invoke-interface {v0}, Ln8/f;->clear()V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final l0(Lg8/r;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Ls8/c0;->p:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p2, Ljava/util/Collection;

    .line 7
    .line 8
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast p2, Ljava/util/Collection;

    .line 15
    .line 16
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 17
    .line 18
    invoke-interface {p1, p2}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/c0;->p:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object v1, p0, Lo8/p;->l:Ln8/e;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 26
    .line 27
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 34
    .line 35
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 36
    .line 37
    invoke-static {v0, v1, p0, p0}, Lpa/e;->v(Ln8/e;Lg8/r;Li8/b;Lo8/p;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void

    .line 41
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw v0

    .line 43
    :pswitch_0
    monitor-enter p0

    .line 44
    :try_start_2
    iget-object v0, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    goto :goto_2

    .line 50
    :catchall_1
    move-exception v0

    .line 51
    goto :goto_3

    .line 52
    :cond_2
    const/4 v1, 0x0

    .line 53
    iput-object v1, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 54
    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    iget-object v1, p0, Lo8/p;->l:Ln8/e;

    .line 57
    .line 58
    invoke-interface {v1, v0}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 63
    .line 64
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 71
    .line 72
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 73
    .line 74
    invoke-static {v0, v1, p0, p0}, Lpa/e;->v(Ln8/e;Lg8/r;Li8/b;Lo8/p;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    :goto_2
    return-void

    .line 78
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 79
    throw v0

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/c0;->p:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls8/c0;->dispose()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    invoke-virtual {p0}, Ls8/c0;->dispose()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/c0;->p:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    :goto_0
    return-void

    .line 20
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :pswitch_0
    monitor-enter p0

    .line 23
    :try_start_1
    iget-object v0, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    monitor-exit p0

    .line 28
    goto :goto_2

    .line 29
    :catchall_1
    move-exception p1

    .line 30
    goto :goto_3

    .line 31
    :cond_1
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    monitor-exit p0

    .line 35
    :goto_2
    return-void

    .line 36
    :goto_3
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    throw p1

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 4

    .line 1
    iget v0, p0, Ls8/c0;->p:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/c0;->r:Li8/b;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput-object p1, p0, Ls8/c0;->r:Li8/b;

    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, Ls8/c0;->q:Ljava/util/concurrent/Callable;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "The buffer supplied is null"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    iput-object v0, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 30
    .line 31
    new-instance p1, Ls8/e0;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-direct {p1, p0, v0}, Ls8/e0;-><init>(Lo8/p;I)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Ls8/c0;->u:Ljava/lang/Object;

    .line 38
    .line 39
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 40
    .line 41
    invoke-interface {v0, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 42
    .line 43
    .line 44
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 45
    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    iget-object v0, p0, Ls8/c0;->t:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lg8/p;

    .line 51
    .line 52
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    iput-boolean v1, p0, Lo8/p;->m:Z

    .line 62
    .line 63
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 67
    .line 68
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    :goto_0
    return-void

    .line 72
    :pswitch_0
    iget-object v0, p0, Ls8/c0;->r:Li8/b;

    .line 73
    .line 74
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    iput-object p1, p0, Ls8/c0;->r:Li8/b;

    .line 81
    .line 82
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 83
    .line 84
    const/4 v1, 0x1

    .line 85
    :try_start_1
    iget-object v2, p0, Ls8/c0;->q:Ljava/util/concurrent/Callable;

    .line 86
    .line 87
    invoke-interface {v2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v3, "The buffer supplied is null"

    .line 92
    .line 93
    invoke-static {v2, v3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    check-cast v2, Ljava/util/Collection;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 97
    .line 98
    iput-object v2, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 99
    .line 100
    :try_start_2
    iget-object v2, p0, Ls8/c0;->t:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v2, Ljava/util/concurrent/Callable;

    .line 103
    .line 104
    invoke-interface {v2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    const-string v3, "The boundary ObservableSource supplied is null"

    .line 109
    .line 110
    invoke-static {v2, v3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    check-cast v2, Lg8/p;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 114
    .line 115
    new-instance p1, Ls8/b0;

    .line 116
    .line 117
    const/4 v1, 0x0

    .line 118
    invoke-direct {p1, p0, v1}, Ls8/b0;-><init>(Ljava/lang/Object;I)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Ls8/c0;->u:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 124
    .line 125
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v0, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 129
    .line 130
    .line 131
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 132
    .line 133
    if-nez v0, :cond_1

    .line 134
    .line 135
    invoke-interface {v2, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :catchall_1
    move-exception v2

    .line 140
    invoke-static {v2}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    iput-boolean v1, p0, Lo8/p;->m:Z

    .line 144
    .line 145
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 146
    .line 147
    .line 148
    invoke-static {v2, v0}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :catchall_2
    move-exception v2

    .line 153
    invoke-static {v2}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    iput-boolean v1, p0, Lo8/p;->m:Z

    .line 157
    .line 158
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 159
    .line 160
    .line 161
    invoke-static {v2, v0}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 162
    .line 163
    .line 164
    :cond_1
    :goto_1
    return-void

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public q0()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/c0;->q:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The buffer supplied is null"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 13
    .line 14
    :try_start_1
    iget-object v1, p0, Ls8/c0;->t:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Ljava/util/concurrent/Callable;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "The boundary ObservableSource supplied is null"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v1, Lg8/p;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    .line 29
    new-instance v2, Ls8/b0;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-direct {v2, p0, v3}, Ls8/b0;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    iget-object v3, p0, Ls8/c0;->u:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    .line 39
    invoke-static {v3, v2}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-object v3, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 47
    .line 48
    if-nez v3, :cond_0

    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iput-object v0, p0, Ls8/c0;->s:Ljava/util/Collection;

    .line 55
    .line 56
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v3, p0}, Lo8/p;->o0(Ljava/lang/Object;Li8/b;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 65
    throw v0

    .line 66
    :cond_1
    return-void

    .line 67
    :catchall_1
    move-exception v0

    .line 68
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    iput-boolean v1, p0, Lo8/p;->m:Z

    .line 73
    .line 74
    iget-object v1, p0, Ls8/c0;->r:Li8/b;

    .line 75
    .line 76
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 80
    .line 81
    invoke-interface {v1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :catchall_2
    move-exception v0

    .line 86
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Ls8/c0;->dispose()V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 93
    .line 94
    invoke-interface {v1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method
