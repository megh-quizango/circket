.class public final Ls8/k5;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/p;


# instance fields
.field public final j:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/k5;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribe(Lg8/r;)V
    .locals 8

    .line 1
    new-instance v0, Ls8/i5;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ls8/i5;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    :goto_0
    iget-object p1, p0, Ls8/k5;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ls8/j5;

    .line 16
    .line 17
    sget-object v2, Ls8/j5;->o:[Ls8/i5;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v3, v1, Ls8/j5;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-ne v3, v2, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    move-object v4, v1

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_1
    new-instance v3, Ls8/j5;

    .line 33
    .line 34
    invoke-direct {v3, p1}, Ls8/j5;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    invoke-virtual {p1, v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_7

    .line 42
    .line 43
    move-object v4, v3

    .line 44
    :goto_2
    iget-object v5, v4, Ls8/j5;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    :goto_3
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    move-object v6, p1

    .line 51
    check-cast v6, [Ls8/i5;

    .line 52
    .line 53
    if-ne v6, v2, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    array-length p1, v6

    .line 57
    add-int/lit8 v1, p1, 0x1

    .line 58
    .line 59
    new-array v7, v1, [Ls8/i5;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-static {v6, v1, v7, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 63
    .line 64
    .line 65
    aput-object v0, v7, p1

    .line 66
    .line 67
    :cond_4
    invoke-virtual {v5, v6, v7}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_6

    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    invoke-virtual {v0, p1, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_5

    .line 79
    .line 80
    invoke-virtual {v4, v0}, Ls8/j5;->a(Ls8/i5;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    return-void

    .line 84
    :cond_6
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eq p1, v6, :cond_4

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_7
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    if-eq v4, v1, :cond_2

    .line 96
    .line 97
    goto :goto_0
.end method
