.class public final Ls8/w3;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;
.implements Ls8/x3;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Lu8/d;

.field public final m:Li8/a;

.field public final n:Ljava/util/LinkedHashMap;

.field public final o:Ljava/util/LinkedHashMap;

.field public final p:Ljava/util/concurrent/atomic/AtomicReference;

.field public final q:Lk8/n;

.field public final r:Lk8/n;

.field public final s:Lk8/c;

.field public final t:Ljava/util/concurrent/atomic/AtomicInteger;

.field public u:I

.field public v:I

.field public volatile w:Z


# direct methods
.method public constructor <init>(Lg8/r;Lk8/n;Lk8/n;Lk8/c;I)V
    .locals 0

    .line 1
    iput p5, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch p5, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ls8/w3;->k:Lg8/r;

    .line 10
    .line 11
    new-instance p1, Li8/a;

    .line 12
    .line 13
    invoke-direct {p1}, Li8/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Ls8/w3;->m:Li8/a;

    .line 17
    .line 18
    new-instance p1, Lu8/d;

    .line 19
    .line 20
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 21
    .line 22
    .line 23
    move-result p5

    .line 24
    invoke-direct {p1, p5}, Lu8/d;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Ls8/w3;->l:Lu8/d;

    .line 28
    .line 29
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 37
    .line 38
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 42
    .line 43
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 44
    .line 45
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 49
    .line 50
    iput-object p2, p0, Ls8/w3;->q:Lk8/n;

    .line 51
    .line 52
    iput-object p3, p0, Ls8/w3;->r:Lk8/n;

    .line 53
    .line 54
    iput-object p4, p0, Ls8/w3;->s:Lk8/c;

    .line 55
    .line 56
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 57
    .line 58
    const/4 p2, 0x2

    .line 59
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_0
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Ls8/w3;->k:Lg8/r;

    .line 69
    .line 70
    new-instance p1, Li8/a;

    .line 71
    .line 72
    invoke-direct {p1}, Li8/a;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Ls8/w3;->m:Li8/a;

    .line 76
    .line 77
    new-instance p1, Lu8/d;

    .line 78
    .line 79
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 80
    .line 81
    .line 82
    move-result p5

    .line 83
    invoke-direct {p1, p5}, Lu8/d;-><init>(I)V

    .line 84
    .line 85
    .line 86
    iput-object p1, p0, Ls8/w3;->l:Lu8/d;

    .line 87
    .line 88
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 89
    .line 90
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 94
    .line 95
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 96
    .line 97
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object p1, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 101
    .line 102
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 103
    .line 104
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-object p1, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 108
    .line 109
    iput-object p2, p0, Ls8/w3;->q:Lk8/n;

    .line 110
    .line 111
    iput-object p3, p0, Ls8/w3;->r:Lk8/n;

    .line 112
    .line 113
    iput-object p4, p0, Ls8/w3;->s:Lk8/c;

    .line 114
    .line 115
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 116
    .line 117
    const/4 p2, 0x2

    .line 118
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 119
    .line 120
    .line 121
    iput-object p1, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    return-void

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(ZLs8/y3;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 p1, 0x4

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-virtual {v0, p1, p2}, Lu8/d;->a(Ljava/lang/Number;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1

    .line 34
    :pswitch_0
    monitor-enter p0

    .line 35
    :try_start_2
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    goto :goto_2

    .line 45
    :catchall_1
    move-exception p1

    .line 46
    goto :goto_3

    .line 47
    :cond_1
    const/4 p1, 0x4

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_2
    invoke-virtual {v0, p1, p2}, Lu8/d;->a(Ljava/lang/Number;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 61
    throw p1

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :pswitch_0
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Ls8/z3;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Li8/a;->c(Li8/b;)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Li8/a;->c(Li8/b;)Z

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/w3;->w:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Ls8/w3;->w:Z

    .line 12
    .line 13
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 14
    .line 15
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 25
    .line 26
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :pswitch_0
    iget-boolean v0, p0, Ls8/w3;->w:Z

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Ls8/w3;->w:Z

    .line 37
    .line 38
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 39
    .line 40
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 50
    .line 51
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Ljava/lang/Object;Z)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 p2, 0x2

    .line 20
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    :goto_0
    invoke-virtual {v0, p2, p1}, Lu8/d;->a(Ljava/lang/Number;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1

    .line 34
    :pswitch_0
    monitor-enter p0

    .line 35
    :try_start_2
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 36
    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    goto :goto_2

    .line 45
    :catchall_1
    move-exception p1

    .line 46
    goto :goto_3

    .line 47
    :cond_1
    const/4 p2, 0x2

    .line 48
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    :goto_2
    invoke-virtual {v0, p2, p1}, Lu8/d;->a(Ljava/lang/Number;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    invoke-virtual {p0}, Ls8/w3;->f()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 61
    throw p1

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f()V
    .locals 10

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_5

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 15
    .line 16
    iget-object v1, p0, Ls8/w3;->k:Lg8/r;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    move v3, v2

    .line 20
    :cond_1
    :goto_0
    iget-boolean v4, p0, Ls8/w3;->w:Z

    .line 21
    .line 22
    if-eqz v4, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_2
    iget-object v4, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/lang/Throwable;

    .line 36
    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 43
    .line 44
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Ls8/w3;->g(Lg8/r;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_5

    .line 51
    .line 52
    :cond_3
    iget-object v4, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    const/4 v5, 0x0

    .line 59
    if-nez v4, :cond_4

    .line 60
    .line 61
    move v4, v2

    .line 62
    goto :goto_1

    .line 63
    :cond_4
    move v4, v5

    .line 64
    :goto_1
    invoke-virtual {v0}, Lu8/d;->poll()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Ljava/lang/Integer;

    .line 69
    .line 70
    if-nez v6, :cond_5

    .line 71
    .line 72
    move v7, v2

    .line 73
    goto :goto_2

    .line 74
    :cond_5
    move v7, v5

    .line 75
    :goto_2
    if-eqz v4, :cond_6

    .line 76
    .line 77
    if-eqz v7, :cond_6

    .line 78
    .line 79
    iget-object v0, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 90
    .line 91
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 92
    .line 93
    .line 94
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_5

    .line 98
    .line 99
    :cond_6
    if-eqz v7, :cond_7

    .line 100
    .line 101
    neg-int v3, v3

    .line 102
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-nez v3, :cond_1

    .line 107
    .line 108
    goto/16 :goto_5

    .line 109
    .line 110
    :cond_7
    invoke-virtual {v0}, Lu8/d;->poll()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    const-string v8, "The resultSelector returned a null value"

    .line 119
    .line 120
    if-ne v6, v7, :cond_9

    .line 121
    .line 122
    iget v5, p0, Ls8/w3;->u:I

    .line 123
    .line 124
    add-int/lit8 v6, v5, 0x1

    .line 125
    .line 126
    iput v6, p0, Ls8/w3;->u:I

    .line 127
    .line 128
    iget-object v6, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 129
    .line 130
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    invoke-interface {v6, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :try_start_0
    iget-object v6, p0, Ls8/w3;->q:Lk8/n;

    .line 138
    .line 139
    invoke-interface {v6, v4}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    const-string v7, "The leftEnd returned a null ObservableSource"

    .line 144
    .line 145
    invoke-static {v6, v7}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    check-cast v6, Lg8/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 149
    .line 150
    new-instance v7, Ls8/y3;

    .line 151
    .line 152
    invoke-direct {v7, p0, v2, v5}, Ls8/y3;-><init>(Ls8/x3;ZI)V

    .line 153
    .line 154
    .line 155
    iget-object v5, p0, Ls8/w3;->m:Li8/a;

    .line 156
    .line 157
    invoke-virtual {v5, v7}, Li8/a;->a(Li8/b;)Z

    .line 158
    .line 159
    .line 160
    invoke-interface {v6, v7}, Lg8/p;->subscribe(Lg8/r;)V

    .line 161
    .line 162
    .line 163
    iget-object v5, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 164
    .line 165
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    check-cast v5, Ljava/lang/Throwable;

    .line 170
    .line 171
    if-eqz v5, :cond_8

    .line 172
    .line 173
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 177
    .line 178
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Ls8/w3;->g(Lg8/r;)V

    .line 182
    .line 183
    .line 184
    goto/16 :goto_5

    .line 185
    .line 186
    :cond_8
    iget-object v5, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 187
    .line 188
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-eqz v6, :cond_1

    .line 201
    .line 202
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    :try_start_1
    iget-object v7, p0, Ls8/w3;->s:Lk8/c;

    .line 207
    .line 208
    invoke-interface {v7, v4, v6}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    invoke-static {v6, v8}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 213
    .line 214
    .line 215
    invoke-interface {v1, v6}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    goto :goto_3

    .line 219
    :catchall_0
    move-exception v2

    .line 220
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_5

    .line 224
    .line 225
    :catchall_1
    move-exception v2

    .line 226
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 227
    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_9
    const/4 v7, 0x2

    .line 231
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    if-ne v6, v7, :cond_b

    .line 236
    .line 237
    iget v6, p0, Ls8/w3;->v:I

    .line 238
    .line 239
    add-int/lit8 v7, v6, 0x1

    .line 240
    .line 241
    iput v7, p0, Ls8/w3;->v:I

    .line 242
    .line 243
    iget-object v7, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 244
    .line 245
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    invoke-interface {v7, v9, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    :try_start_2
    iget-object v7, p0, Ls8/w3;->r:Lk8/n;

    .line 253
    .line 254
    invoke-interface {v7, v4}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    const-string v9, "The rightEnd returned a null ObservableSource"

    .line 259
    .line 260
    invoke-static {v7, v9}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    check-cast v7, Lg8/p;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 264
    .line 265
    new-instance v9, Ls8/y3;

    .line 266
    .line 267
    invoke-direct {v9, p0, v5, v6}, Ls8/y3;-><init>(Ls8/x3;ZI)V

    .line 268
    .line 269
    .line 270
    iget-object v5, p0, Ls8/w3;->m:Li8/a;

    .line 271
    .line 272
    invoke-virtual {v5, v9}, Li8/a;->a(Li8/b;)Z

    .line 273
    .line 274
    .line 275
    invoke-interface {v7, v9}, Lg8/p;->subscribe(Lg8/r;)V

    .line 276
    .line 277
    .line 278
    iget-object v5, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 279
    .line 280
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    check-cast v5, Ljava/lang/Throwable;

    .line 285
    .line 286
    if-eqz v5, :cond_a

    .line 287
    .line 288
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 289
    .line 290
    .line 291
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 292
    .line 293
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0, v1}, Ls8/w3;->g(Lg8/r;)V

    .line 297
    .line 298
    .line 299
    goto :goto_5

    .line 300
    :cond_a
    iget-object v5, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 301
    .line 302
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 311
    .line 312
    .line 313
    move-result v6

    .line 314
    if-eqz v6, :cond_1

    .line 315
    .line 316
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    :try_start_3
    iget-object v7, p0, Ls8/w3;->s:Lk8/c;

    .line 321
    .line 322
    invoke-interface {v7, v6, v4}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v6

    .line 326
    invoke-static {v6, v8}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 327
    .line 328
    .line 329
    invoke-interface {v1, v6}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    goto :goto_4

    .line 333
    :catchall_2
    move-exception v2

    .line 334
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 335
    .line 336
    .line 337
    goto :goto_5

    .line 338
    :catchall_3
    move-exception v2

    .line 339
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 340
    .line 341
    .line 342
    :goto_5
    return-void

    .line 343
    :cond_b
    const/4 v5, 0x3

    .line 344
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    if-ne v6, v5, :cond_c

    .line 349
    .line 350
    check-cast v4, Ls8/y3;

    .line 351
    .line 352
    iget-object v5, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 353
    .line 354
    iget v6, v4, Ls8/y3;->l:I

    .line 355
    .line 356
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 357
    .line 358
    .line 359
    move-result-object v6

    .line 360
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    iget-object v5, p0, Ls8/w3;->m:Li8/a;

    .line 364
    .line 365
    invoke-virtual {v5, v4}, Li8/a;->b(Li8/b;)Z

    .line 366
    .line 367
    .line 368
    goto/16 :goto_0

    .line 369
    .line 370
    :cond_c
    check-cast v4, Ls8/y3;

    .line 371
    .line 372
    iget-object v5, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 373
    .line 374
    iget v6, v4, Ls8/y3;->l:I

    .line 375
    .line 376
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 377
    .line 378
    .line 379
    move-result-object v6

    .line 380
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    iget-object v5, p0, Ls8/w3;->m:Li8/a;

    .line 384
    .line 385
    invoke-virtual {v5, v4}, Li8/a;->b(Li8/b;)Z

    .line 386
    .line 387
    .line 388
    goto/16 :goto_0

    .line 389
    .line 390
    :pswitch_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 391
    .line 392
    .line 393
    move-result v0

    .line 394
    if-eqz v0, :cond_d

    .line 395
    .line 396
    goto/16 :goto_c

    .line 397
    .line 398
    :cond_d
    iget-object v0, p0, Ls8/w3;->l:Lu8/d;

    .line 399
    .line 400
    iget-object v1, p0, Ls8/w3;->k:Lg8/r;

    .line 401
    .line 402
    const/4 v2, 0x1

    .line 403
    move v3, v2

    .line 404
    :cond_e
    :goto_6
    iget-boolean v4, p0, Ls8/w3;->w:Z

    .line 405
    .line 406
    if-eqz v4, :cond_f

    .line 407
    .line 408
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 409
    .line 410
    .line 411
    goto/16 :goto_c

    .line 412
    .line 413
    :cond_f
    iget-object v4, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 414
    .line 415
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    check-cast v4, Ljava/lang/Throwable;

    .line 420
    .line 421
    if-eqz v4, :cond_10

    .line 422
    .line 423
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 424
    .line 425
    .line 426
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 427
    .line 428
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0, v1}, Ls8/w3;->g(Lg8/r;)V

    .line 432
    .line 433
    .line 434
    goto/16 :goto_c

    .line 435
    .line 436
    :cond_10
    iget-object v4, p0, Ls8/w3;->t:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 437
    .line 438
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 439
    .line 440
    .line 441
    move-result v4

    .line 442
    const/4 v5, 0x0

    .line 443
    if-nez v4, :cond_11

    .line 444
    .line 445
    move v4, v2

    .line 446
    goto :goto_7

    .line 447
    :cond_11
    move v4, v5

    .line 448
    :goto_7
    invoke-virtual {v0}, Lu8/d;->poll()Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v6

    .line 452
    check-cast v6, Ljava/lang/Integer;

    .line 453
    .line 454
    if-nez v6, :cond_12

    .line 455
    .line 456
    move v7, v2

    .line 457
    goto :goto_8

    .line 458
    :cond_12
    move v7, v5

    .line 459
    :goto_8
    if-eqz v4, :cond_14

    .line 460
    .line 461
    if-eqz v7, :cond_14

    .line 462
    .line 463
    iget-object v0, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 464
    .line 465
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    if-eqz v2, :cond_13

    .line 478
    .line 479
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    check-cast v2, Lc9/f;

    .line 484
    .line 485
    invoke-virtual {v2}, Lc9/f;->onComplete()V

    .line 486
    .line 487
    .line 488
    goto :goto_9

    .line 489
    :cond_13
    iget-object v0, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 490
    .line 491
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 492
    .line 493
    .line 494
    iget-object v0, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 495
    .line 496
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 497
    .line 498
    .line 499
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 500
    .line 501
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 502
    .line 503
    .line 504
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 505
    .line 506
    .line 507
    goto/16 :goto_c

    .line 508
    .line 509
    :cond_14
    if-eqz v7, :cond_15

    .line 510
    .line 511
    neg-int v3, v3

    .line 512
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 513
    .line 514
    .line 515
    move-result v3

    .line 516
    if-nez v3, :cond_e

    .line 517
    .line 518
    goto/16 :goto_c

    .line 519
    .line 520
    :cond_15
    invoke-virtual {v0}, Lu8/d;->poll()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 525
    .line 526
    .line 527
    move-result-object v7

    .line 528
    if-ne v6, v7, :cond_17

    .line 529
    .line 530
    new-instance v5, Lc9/f;

    .line 531
    .line 532
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 533
    .line 534
    .line 535
    move-result v6

    .line 536
    invoke-direct {v5, v6}, Lc9/f;-><init>(I)V

    .line 537
    .line 538
    .line 539
    iget v6, p0, Ls8/w3;->u:I

    .line 540
    .line 541
    add-int/lit8 v7, v6, 0x1

    .line 542
    .line 543
    iput v7, p0, Ls8/w3;->u:I

    .line 544
    .line 545
    iget-object v7, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 546
    .line 547
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 548
    .line 549
    .line 550
    move-result-object v8

    .line 551
    invoke-interface {v7, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    :try_start_4
    iget-object v7, p0, Ls8/w3;->q:Lk8/n;

    .line 555
    .line 556
    invoke-interface {v7, v4}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v7

    .line 560
    const-string v8, "The leftEnd returned a null ObservableSource"

    .line 561
    .line 562
    invoke-static {v7, v8}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    check-cast v7, Lg8/p;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 566
    .line 567
    new-instance v8, Ls8/y3;

    .line 568
    .line 569
    invoke-direct {v8, p0, v2, v6}, Ls8/y3;-><init>(Ls8/x3;ZI)V

    .line 570
    .line 571
    .line 572
    iget-object v6, p0, Ls8/w3;->m:Li8/a;

    .line 573
    .line 574
    invoke-virtual {v6, v8}, Li8/a;->a(Li8/b;)Z

    .line 575
    .line 576
    .line 577
    invoke-interface {v7, v8}, Lg8/p;->subscribe(Lg8/r;)V

    .line 578
    .line 579
    .line 580
    iget-object v6, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 581
    .line 582
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v6

    .line 586
    check-cast v6, Ljava/lang/Throwable;

    .line 587
    .line 588
    if-eqz v6, :cond_16

    .line 589
    .line 590
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 591
    .line 592
    .line 593
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 594
    .line 595
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 596
    .line 597
    .line 598
    invoke-virtual {p0, v1}, Ls8/w3;->g(Lg8/r;)V

    .line 599
    .line 600
    .line 601
    goto/16 :goto_c

    .line 602
    .line 603
    :cond_16
    :try_start_5
    iget-object v6, p0, Ls8/w3;->s:Lk8/c;

    .line 604
    .line 605
    invoke-interface {v6, v4, v5}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v4

    .line 609
    const-string v6, "The resultSelector returned a null value"

    .line 610
    .line 611
    invoke-static {v4, v6}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 612
    .line 613
    .line 614
    invoke-interface {v1, v4}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 615
    .line 616
    .line 617
    iget-object v4, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 618
    .line 619
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 620
    .line 621
    .line 622
    move-result-object v4

    .line 623
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 624
    .line 625
    .line 626
    move-result-object v4

    .line 627
    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 628
    .line 629
    .line 630
    move-result v6

    .line 631
    if-eqz v6, :cond_e

    .line 632
    .line 633
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    invoke-virtual {v5, v6}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 638
    .line 639
    .line 640
    goto :goto_a

    .line 641
    :catchall_4
    move-exception v2

    .line 642
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 643
    .line 644
    .line 645
    goto :goto_c

    .line 646
    :catchall_5
    move-exception v2

    .line 647
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 648
    .line 649
    .line 650
    goto :goto_c

    .line 651
    :cond_17
    const/4 v7, 0x2

    .line 652
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 653
    .line 654
    .line 655
    move-result-object v7

    .line 656
    if-ne v6, v7, :cond_19

    .line 657
    .line 658
    iget v6, p0, Ls8/w3;->v:I

    .line 659
    .line 660
    add-int/lit8 v7, v6, 0x1

    .line 661
    .line 662
    iput v7, p0, Ls8/w3;->v:I

    .line 663
    .line 664
    iget-object v7, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 665
    .line 666
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 667
    .line 668
    .line 669
    move-result-object v8

    .line 670
    invoke-interface {v7, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    :try_start_6
    iget-object v7, p0, Ls8/w3;->r:Lk8/n;

    .line 674
    .line 675
    invoke-interface {v7, v4}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v7

    .line 679
    const-string v8, "The rightEnd returned a null ObservableSource"

    .line 680
    .line 681
    invoke-static {v7, v8}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    check-cast v7, Lg8/p;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 685
    .line 686
    new-instance v8, Ls8/y3;

    .line 687
    .line 688
    invoke-direct {v8, p0, v5, v6}, Ls8/y3;-><init>(Ls8/x3;ZI)V

    .line 689
    .line 690
    .line 691
    iget-object v5, p0, Ls8/w3;->m:Li8/a;

    .line 692
    .line 693
    invoke-virtual {v5, v8}, Li8/a;->a(Li8/b;)Z

    .line 694
    .line 695
    .line 696
    invoke-interface {v7, v8}, Lg8/p;->subscribe(Lg8/r;)V

    .line 697
    .line 698
    .line 699
    iget-object v5, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 700
    .line 701
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 702
    .line 703
    .line 704
    move-result-object v5

    .line 705
    check-cast v5, Ljava/lang/Throwable;

    .line 706
    .line 707
    if-eqz v5, :cond_18

    .line 708
    .line 709
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 710
    .line 711
    .line 712
    iget-object v0, p0, Ls8/w3;->m:Li8/a;

    .line 713
    .line 714
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 715
    .line 716
    .line 717
    invoke-virtual {p0, v1}, Ls8/w3;->g(Lg8/r;)V

    .line 718
    .line 719
    .line 720
    goto :goto_c

    .line 721
    :cond_18
    iget-object v5, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 722
    .line 723
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 724
    .line 725
    .line 726
    move-result-object v5

    .line 727
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 732
    .line 733
    .line 734
    move-result v6

    .line 735
    if-eqz v6, :cond_e

    .line 736
    .line 737
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v6

    .line 741
    check-cast v6, Lc9/f;

    .line 742
    .line 743
    invoke-virtual {v6, v4}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 744
    .line 745
    .line 746
    goto :goto_b

    .line 747
    :catchall_6
    move-exception v2

    .line 748
    invoke-virtual {p0, v2, v1, v0}, Ls8/w3;->h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V

    .line 749
    .line 750
    .line 751
    :goto_c
    return-void

    .line 752
    :cond_19
    const/4 v5, 0x3

    .line 753
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 754
    .line 755
    .line 756
    move-result-object v5

    .line 757
    if-ne v6, v5, :cond_1a

    .line 758
    .line 759
    check-cast v4, Ls8/y3;

    .line 760
    .line 761
    iget-object v5, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 762
    .line 763
    iget v6, v4, Ls8/y3;->l:I

    .line 764
    .line 765
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 766
    .line 767
    .line 768
    move-result-object v6

    .line 769
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v5

    .line 773
    check-cast v5, Lc9/f;

    .line 774
    .line 775
    iget-object v6, p0, Ls8/w3;->m:Li8/a;

    .line 776
    .line 777
    invoke-virtual {v6, v4}, Li8/a;->b(Li8/b;)Z

    .line 778
    .line 779
    .line 780
    if-eqz v5, :cond_e

    .line 781
    .line 782
    invoke-virtual {v5}, Lc9/f;->onComplete()V

    .line 783
    .line 784
    .line 785
    goto/16 :goto_6

    .line 786
    .line 787
    :cond_1a
    const/4 v5, 0x4

    .line 788
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 789
    .line 790
    .line 791
    move-result-object v5

    .line 792
    if-ne v6, v5, :cond_e

    .line 793
    .line 794
    check-cast v4, Ls8/y3;

    .line 795
    .line 796
    iget-object v5, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 797
    .line 798
    iget v6, v4, Ls8/y3;->l:I

    .line 799
    .line 800
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 801
    .line 802
    .line 803
    move-result-object v6

    .line 804
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    iget-object v5, p0, Ls8/w3;->m:Li8/a;

    .line 808
    .line 809
    invoke-virtual {v5, v4}, Li8/a;->b(Li8/b;)Z

    .line 810
    .line 811
    .line 812
    goto/16 :goto_6

    .line 813
    .line 814
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Lg8/r;)V
    .locals 4

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    .line 28
    invoke-static {v0}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Ls8/w3;->n:Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Lc9/f;

    .line 53
    .line 54
    invoke-virtual {v3, v0}, Lc9/f;->onError(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Ls8/w3;->o:Ljava/util/LinkedHashMap;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final h(Ljava/lang/Throwable;Lg8/r;Lu8/d;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/w3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p3}, Lu8/d;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Ls8/w3;->m:Li8/a;

    .line 18
    .line 19
    invoke-virtual {p1}, Li8/a;->dispose()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p2}, Ls8/w3;->g(Lg8/r;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Ls8/w3;->p:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3}, Lu8/d;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Ls8/w3;->m:Li8/a;

    .line 38
    .line 39
    invoke-virtual {p1}, Li8/a;->dispose()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p2}, Ls8/w3;->g(Lg8/r;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
