.class public final Ls8/f6;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final m:Lx8/c;

.field public final n:Lc9/c;

.field public final o:Ljava/util/concurrent/atomic/AtomicReference;

.field public final p:Lg8/p;

.field public volatile q:Z

.field public final r:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lg8/r;Lc9/c;Lg8/p;I)V
    .locals 0

    .line 1
    iput p4, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch p4, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ls8/f6;->k:Lg8/r;

    .line 10
    .line 11
    iput-object p2, p0, Ls8/f6;->n:Lc9/c;

    .line 12
    .line 13
    iput-object p3, p0, Ls8/f6;->p:Lg8/p;

    .line 14
    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Ls8/f6;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    .line 22
    new-instance p1, Lx8/c;

    .line 23
    .line 24
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Ls8/f6;->m:Lx8/c;

    .line 28
    .line 29
    new-instance p1, Ls8/e6;

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    invoke-direct {p1, p0, p2}, Ls8/e6;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    .line 37
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_0
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Ls8/f6;->k:Lg8/r;

    .line 49
    .line 50
    iput-object p2, p0, Ls8/f6;->n:Lc9/c;

    .line 51
    .line 52
    iput-object p3, p0, Ls8/f6;->p:Lg8/p;

    .line 53
    .line 54
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Ls8/f6;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 60
    .line 61
    new-instance p1, Lx8/c;

    .line 62
    .line 63
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Ls8/f6;->m:Lx8/c;

    .line 67
    .line 68
    new-instance p1, Ls8/e6;

    .line 69
    .line 70
    const/4 p2, 0x1

    .line 71
    invoke-direct {p1, p0, p2}, Ls8/e6;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 75
    .line 76
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 82
    .line 83
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/f6;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Li8/b;

    .line 21
    .line 22
    invoke-static {v0}, Ll8/c;->b(Li8/b;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-boolean v0, p0, Ls8/f6;->q:Z

    .line 30
    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Ls8/f6;->q:Z

    .line 35
    .line 36
    iget-object v0, p0, Ls8/f6;->p:Lg8/p;

    .line 37
    .line 38
    invoke-interface {v0, p0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v0, p0, Ls8/f6;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    :cond_3
    :goto_0
    return-void

    .line 50
    :pswitch_0
    iget-object v0, p0, Ls8/f6;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_7

    .line 57
    .line 58
    :cond_4
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Li8/b;

    .line 65
    .line 66
    invoke-static {v0}, Ll8/c;->b(Li8/b;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_5
    iget-boolean v0, p0, Ls8/f6;->q:Z

    .line 74
    .line 75
    if-nez v0, :cond_6

    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    iput-boolean v0, p0, Ls8/f6;->q:Z

    .line 79
    .line 80
    iget-object v0, p0, Ls8/f6;->p:Lg8/p;

    .line 81
    .line 82
    invoke-interface {v0, p0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 83
    .line 84
    .line 85
    :cond_6
    iget-object v0, p0, Ls8/f6;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_4

    .line 92
    .line 93
    :cond_7
    :goto_1
    return-void

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    check-cast v0, Ls8/e6;

    .line 14
    .line 15
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    .line 21
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    check-cast v0, Ls8/e6;

    .line 27
    .line 28
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    check-cast v0, Ls8/e6;

    .line 9
    .line 10
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Ls8/f6;->k:Lg8/r;

    .line 14
    .line 15
    iget-object v1, p0, Ls8/f6;->m:Lx8/c;

    .line 16
    .line 17
    invoke-static {v0, p0, v1}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {v0, v1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Ls8/f6;->q:Z

    .line 29
    .line 30
    iget-object v1, p0, Ls8/f6;->n:Lc9/c;

    .line 31
    .line 32
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v1, v0}, Lc9/c;->onNext(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Ls8/f6;->q:Z

    .line 14
    .line 15
    iget-object v0, p0, Ls8/f6;->n:Lc9/c;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lc9/c;->onNext(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Ls8/f6;->r:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    check-cast v0, Ls8/e6;

    .line 24
    .line 25
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ls8/f6;->k:Lg8/r;

    .line 29
    .line 30
    iget-object v1, p0, Ls8/f6;->m:Lx8/c;

    .line 31
    .line 32
    invoke-static {v0, p1, p0, v1}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/f6;->k:Lg8/r;

    .line 7
    .line 8
    iget-object v1, p0, Ls8/f6;->m:Lx8/c;

    .line 9
    .line 10
    invoke-static {v0, p1, p0, v1}, Lp9/a;->D(Lg8/r;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Ls8/f6;->k:Lg8/r;

    .line 15
    .line 16
    iget-object v1, p0, Ls8/f6;->m:Lx8/c;

    .line 17
    .line 18
    invoke-static {v0, p1, p0, v1}, Lp9/a;->D(Lg8/r;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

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

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/f6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
