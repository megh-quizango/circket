.class public final Ls8/l5;
.super Ly8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/l;

.field public final k:Ljava/util/concurrent/atomic/AtomicReference;

.field public final l:Ls8/k5;


# direct methods
.method public constructor <init>(Ls8/k5;Lg8/l;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/l5;->l:Ls8/k5;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/l5;->j:Lg8/l;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/l5;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d(Lk8/f;)V
    .locals 4

    .line 1
    :goto_0
    iget-object v0, p0, Ls8/l5;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ls8/j5;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v2, v1, Ls8/j5;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sget-object v3, Ls8/j5;->o:[Ls8/i5;

    .line 18
    .line 19
    if-ne v2, v3, :cond_2

    .line 20
    .line 21
    :cond_0
    new-instance v2, Ls8/j5;

    .line 22
    .line 23
    invoke-direct {v2, v0}, Ls8/j5;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_5

    .line 31
    .line 32
    move-object v1, v2

    .line 33
    :cond_2
    iget-object v0, v1, Ls8/j5;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x0

    .line 40
    if-nez v2, :cond_3

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-virtual {v0, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    move v3, v2

    .line 50
    :cond_3
    :try_start_0
    invoke-interface {p1, v1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    iget-object p1, p0, Ls8/l5;->j:Lg8/l;

    .line 56
    .line 57
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 58
    .line 59
    .line 60
    :cond_4
    return-void

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    throw p1

    .line 70
    :cond_5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-eq v3, v1, :cond_1

    .line 75
    .line 76
    goto :goto_0
.end method

.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/l5;->l:Ls8/k5;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ls8/k5;->subscribe(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
