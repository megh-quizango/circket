.class public final Ls8/y2;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/c;
.implements Li8/b;
.implements Lg8/i;
.implements Lg8/x;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/y2;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/y2;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_2
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onComplete()V
    .locals 6

    .line 1
    iget v0, p0, Ls8/y2;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/d3;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/d3;->k:Lg8/r;

    .line 11
    .line 12
    iget-object v2, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    .line 14
    iget-object v3, v0, Ls8/d3;->m:Li8/a;

    .line 15
    .line 16
    invoke-virtual {v3, p0}, Li8/a;->c(Li8/b;)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_5

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_5

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    move v3, v4

    .line 40
    :cond_0
    iget-object v2, v0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lu8/d;

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2}, Lu8/d;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    :cond_1
    iget-object v0, v0, Ls8/d3;->o:Lx8/c;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    invoke-interface {v1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_4

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    invoke-virtual {v0}, Ls8/d3;->a()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_5
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_6

    .line 96
    .line 97
    invoke-virtual {v0}, Ls8/d3;->a()V

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_0
    return-void

    .line 101
    :pswitch_0
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 102
    .line 103
    check-cast v0, Ls8/b3;

    .line 104
    .line 105
    iget-object v1, v0, Ls8/b3;->n:Li8/a;

    .line 106
    .line 107
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Ls8/b3;->onComplete()V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :pswitch_1
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 115
    .line 116
    check-cast v0, Ls8/z2;

    .line 117
    .line 118
    iget-object v1, v0, Ls8/z2;->n:Li8/a;

    .line 119
    .line 120
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Ls8/z2;->onComplete()V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, Ls8/y2;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/d3;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/d3;->m:Li8/a;

    .line 11
    .line 12
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, Ls8/d3;->o:Lx8/c;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {v2, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-boolean p1, v0, Ls8/d3;->l:Z

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-object p1, v0, Ls8/d3;->r:Li8/b;

    .line 31
    .line 32
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Li8/a;->dispose()V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object p1, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Ls8/d3;->a()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_0
    return-void

    .line 57
    :pswitch_0
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 58
    .line 59
    check-cast v0, Ls8/d3;

    .line 60
    .line 61
    iget-object v1, v0, Ls8/d3;->m:Li8/a;

    .line 62
    .line 63
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 64
    .line 65
    .line 66
    iget-object v2, v0, Ls8/d3;->o:Lx8/c;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    invoke-static {v2, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    iget-boolean p1, v0, Ls8/d3;->l:Z

    .line 78
    .line 79
    if-nez p1, :cond_3

    .line 80
    .line 81
    iget-object p1, v0, Ls8/d3;->r:Li8/b;

    .line 82
    .line 83
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Li8/a;->dispose()V

    .line 87
    .line 88
    .line 89
    :cond_3
    iget-object p1, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_5

    .line 99
    .line 100
    invoke-virtual {v0}, Ls8/d3;->a()V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_4
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    :cond_5
    :goto_1
    return-void

    .line 108
    :pswitch_1
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 109
    .line 110
    check-cast v0, Ls8/b3;

    .line 111
    .line 112
    iget-object v1, v0, Ls8/b3;->n:Li8/a;

    .line 113
    .line 114
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, p1}, Ls8/b3;->onError(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_2
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    check-cast v0, Ls8/z2;

    .line 124
    .line 125
    iget-object v1, v0, Ls8/z2;->n:Li8/a;

    .line 126
    .line 127
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, p1}, Ls8/z2;->onError(Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    nop

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/y2;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_2
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Ls8/y2;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/d3;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/d3;->m:Li8/a;

    .line 11
    .line 12
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_4

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_4

    .line 28
    .line 29
    iget-object v3, v0, Ls8/d3;->k:Lg8/r;

    .line 30
    .line 31
    invoke-interface {v3, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    move v1, v2

    .line 43
    :cond_0
    iget-object p1, v0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lu8/d;

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1}, Lu8/d;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    :cond_1
    iget-object p1, v0, Ls8/d3;->o:Lx8/c;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-static {p1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    iget-object v0, v0, Ls8/d3;->k:Lg8/r;

    .line 73
    .line 74
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_2
    iget-object p1, v0, Ls8/d3;->k:Lg8/r;

    .line 79
    .line 80
    invoke-interface {p1}, Lg8/r;->onComplete()V

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_7

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    iget-object v1, v0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 92
    .line 93
    :goto_0
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lu8/d;

    .line 98
    .line 99
    if-eqz v2, :cond_5

    .line 100
    .line 101
    :goto_1
    move-object v3, v2

    .line 102
    goto :goto_2

    .line 103
    :cond_5
    new-instance v2, Lu8/d;

    .line 104
    .line 105
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-direct {v2, v3}, Lu8/d;-><init>(I)V

    .line 110
    .line 111
    .line 112
    :cond_6
    const/4 v3, 0x0

    .line 113
    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_8

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :goto_2
    monitor-enter v3

    .line 121
    :try_start_0
    invoke-virtual {v3, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    iget-object p1, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_7

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_7
    invoke-virtual {v0}, Ls8/d3;->a()V

    .line 138
    .line 139
    .line 140
    :goto_3
    return-void

    .line 141
    :catchall_0
    move-exception p1

    .line 142
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    throw p1

    .line 144
    :cond_8
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    if-eqz v3, :cond_6

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :pswitch_0
    iget-object v0, p0, Ls8/y2;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 152
    .line 153
    check-cast v0, Ls8/d3;

    .line 154
    .line 155
    iget-object v1, v0, Ls8/d3;->m:Li8/a;

    .line 156
    .line 157
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-nez v1, :cond_d

    .line 165
    .line 166
    const/4 v1, 0x0

    .line 167
    const/4 v2, 0x1

    .line 168
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-eqz v3, :cond_d

    .line 173
    .line 174
    iget-object v3, v0, Ls8/d3;->k:Lg8/r;

    .line 175
    .line 176
    invoke-interface {v3, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object p1, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-nez p1, :cond_9

    .line 186
    .line 187
    move v1, v2

    .line 188
    :cond_9
    iget-object p1, v0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 189
    .line 190
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Lu8/d;

    .line 195
    .line 196
    if-eqz v1, :cond_c

    .line 197
    .line 198
    if-eqz p1, :cond_a

    .line 199
    .line 200
    invoke-virtual {p1}, Lu8/d;->isEmpty()Z

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    if-eqz p1, :cond_c

    .line 205
    .line 206
    :cond_a
    iget-object p1, v0, Ls8/d3;->o:Lx8/c;

    .line 207
    .line 208
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    invoke-static {p1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    if-eqz p1, :cond_b

    .line 216
    .line 217
    iget-object v0, v0, Ls8/d3;->k:Lg8/r;

    .line 218
    .line 219
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 220
    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_b
    iget-object p1, v0, Ls8/d3;->k:Lg8/r;

    .line 224
    .line 225
    invoke-interface {p1}, Lg8/r;->onComplete()V

    .line 226
    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_c
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-nez p1, :cond_10

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :cond_d
    iget-object v1, v0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 237
    .line 238
    :goto_4
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    check-cast v2, Lu8/d;

    .line 243
    .line 244
    if-eqz v2, :cond_e

    .line 245
    .line 246
    :goto_5
    move-object v3, v2

    .line 247
    goto :goto_6

    .line 248
    :cond_e
    new-instance v2, Lu8/d;

    .line 249
    .line 250
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    invoke-direct {v2, v3}, Lu8/d;-><init>(I)V

    .line 255
    .line 256
    .line 257
    :cond_f
    const/4 v3, 0x0

    .line 258
    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_11

    .line 263
    .line 264
    goto :goto_5

    .line 265
    :goto_6
    monitor-enter v3

    .line 266
    :try_start_2
    invoke-virtual {v3, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 270
    iget-object p1, v0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 271
    .line 272
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    if-eqz p1, :cond_10

    .line 280
    .line 281
    goto :goto_7

    .line 282
    :cond_10
    invoke-virtual {v0}, Ls8/d3;->a()V

    .line 283
    .line 284
    .line 285
    :goto_7
    return-void

    .line 286
    :catchall_1
    move-exception p1

    .line 287
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 288
    throw p1

    .line 289
    :cond_11
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    if-eqz v3, :cond_f

    .line 294
    .line 295
    goto :goto_4

    .line 296
    nop

    .line 297
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
