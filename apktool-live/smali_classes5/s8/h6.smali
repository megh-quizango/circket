.class public abstract Ls8/h6;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls8/n6;


# instance fields
.field public j:Ls8/l6;

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ls8/l6;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ls8/l6;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ls8/h6;->j:Ls8/l6;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Ls8/j6;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :cond_1
    iget-object v1, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 10
    .line 11
    check-cast v1, Ls8/l6;

    .line 12
    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Ls8/h6;->e()Ls8/l6;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 20
    .line 21
    :cond_2
    :goto_0
    iget-boolean v2, p1, Ls8/j6;->m:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    iput-object v3, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 27
    .line 28
    return-void

    .line 29
    :cond_3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ls8/l6;

    .line 34
    .line 35
    if-eqz v2, :cond_6

    .line 36
    .line 37
    iget-object v1, v2, Ls8/l6;->j:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Ls8/h6;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v4, p1, Ls8/j6;->k:Lg8/r;

    .line 44
    .line 45
    sget-object v5, Lx8/l;->j:Lx8/l;

    .line 46
    .line 47
    if-ne v1, v5, :cond_4

    .line 48
    .line 49
    invoke-interface {v4}, Lg8/r;->onComplete()V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    instance-of v5, v1, Lx8/k;

    .line 54
    .line 55
    if-eqz v5, :cond_5

    .line 56
    .line 57
    check-cast v1, Lx8/k;

    .line 58
    .line 59
    iget-object v0, v1, Lx8/k;->j:Ljava/lang/Throwable;

    .line 60
    .line 61
    invoke-interface {v4, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    iput-object v3, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    invoke-interface {v4, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v1, v2

    .line 71
    goto :goto_0

    .line 72
    :cond_6
    iput-object v1, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 73
    .line 74
    neg-int v0, v0

    .line 75
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    :goto_2
    return-void
.end method

.method public final b(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    new-instance v0, Lx8/k;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lx8/k;-><init>(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Ls8/h6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Ls8/l6;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Ls8/l6;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Ls8/h6;->j:Ls8/l6;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Ls8/h6;->j:Ls8/l6;

    .line 21
    .line 22
    iget p1, p0, Ls8/h6;->k:I

    .line 23
    .line 24
    add-int/lit8 p1, p1, 0x1

    .line 25
    .line 26
    iput p1, p0, Ls8/h6;->k:I

    .line 27
    .line 28
    invoke-virtual {p0}, Ls8/h6;->h()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Ls8/h6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ls8/l6;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Ls8/l6;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ls8/h6;->j:Ls8/l6;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Ls8/h6;->j:Ls8/l6;

    .line 16
    .line 17
    iget p1, p0, Ls8/h6;->k:I

    .line 18
    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 20
    .line 21
    iput p1, p0, Ls8/h6;->k:I

    .line 22
    .line 23
    invoke-virtual {p0}, Ls8/h6;->g()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final complete()V
    .locals 2

    .line 1
    sget-object v0, Lx8/l;->j:Lx8/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ls8/h6;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ls8/l6;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Ls8/l6;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Ls8/h6;->j:Ls8/l6;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Ls8/h6;->j:Ls8/l6;

    .line 18
    .line 19
    iget v0, p0, Ls8/h6;->k:I

    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    iput v0, p0, Ls8/h6;->k:I

    .line 24
    .line 25
    invoke-virtual {p0}, Ls8/h6;->h()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p1
.end method

.method public e()Ls8/l6;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ls8/l6;

    .line 6
    .line 7
    return-object v0
.end method

.method public f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    return-object p1
.end method

.method public abstract g()V
.end method

.method public h()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ls8/l6;

    .line 6
    .line 7
    iget-object v1, v0, Ls8/l6;->j:Ljava/lang/Object;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Ls8/l6;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, v2}, Ls8/l6;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
