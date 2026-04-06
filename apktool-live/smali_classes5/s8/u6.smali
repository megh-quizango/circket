.class public final Ls8/u6;
.super Ljava/util/ArrayList;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls8/n6;


# instance fields
.field public volatile j:I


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
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p1, Ls8/j6;->k:Lg8/r;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    :cond_1
    iget-boolean v2, p1, Ls8/j6;->m:Z

    .line 12
    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_2
    iget v2, p0, Ls8/u6;->j:I

    .line 17
    .line 18
    iget-object v3, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 19
    .line 20
    check-cast v3, Ljava/lang/Integer;

    .line 21
    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    goto :goto_0

    .line 29
    :cond_3
    const/4 v3, 0x0

    .line 30
    :goto_0
    if-ge v3, v2, :cond_7

    .line 31
    .line 32
    invoke-virtual {p0, v3}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    sget-object v5, Lx8/l;->j:Lx8/l;

    .line 37
    .line 38
    if-ne v4, v5, :cond_4

    .line 39
    .line 40
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_4
    instance-of v5, v4, Lx8/k;

    .line 45
    .line 46
    if-eqz v5, :cond_5

    .line 47
    .line 48
    check-cast v4, Lx8/k;

    .line 49
    .line 50
    iget-object p1, v4, Lx8/k;->j:Ljava/lang/Throwable;

    .line 51
    .line 52
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_5
    invoke-interface {v0, v4}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-boolean v4, p1, Ls8/j6;->m:Z

    .line 60
    .line 61
    if-eqz v4, :cond_6

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_7
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iput-object v2, p1, Ls8/j6;->l:Ljava/io/Serializable;

    .line 72
    .line 73
    neg-int v1, v1

    .line 74
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_1

    .line 79
    .line 80
    :goto_1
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
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    iget p1, p0, Ls8/u6;->j:I

    .line 10
    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    iput p1, p0, Ls8/u6;->j:I

    .line 14
    .line 15
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    iget p1, p0, Ls8/u6;->j:I

    .line 5
    .line 6
    add-int/lit8 p1, p1, 0x1

    .line 7
    .line 8
    iput p1, p0, Ls8/u6;->j:I

    .line 9
    .line 10
    return-void
.end method

.method public final complete()V
    .locals 1

    .line 1
    sget-object v0, Lx8/l;->j:Lx8/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget v0, p0, Ls8/u6;->j:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    iput v0, p0, Ls8/u6;->j:I

    .line 11
    .line 12
    return-void
.end method
