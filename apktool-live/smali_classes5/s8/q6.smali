.class public final Ls8/q6;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/p;


# instance fields
.field public final j:Ljava/util/concurrent/atomic/AtomicReference;

.field public final k:Ls8/i6;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;Ls8/i6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q6;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/q6;->k:Ls8/i6;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribe(Lg8/r;)V
    .locals 6

    .line 1
    :goto_0
    iget-object v0, p0, Ls8/q6;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ls8/p6;

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Ls8/q6;->k:Ls8/i6;

    .line 12
    .line 13
    invoke-interface {v0}, Ls8/i6;->call()Ls8/n6;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ls8/p6;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Ls8/p6;-><init>(Ls8/n6;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Ls8/q6;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    move-object v0, v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_1
    new-instance v1, Ls8/j6;

    .line 41
    .line 42
    invoke-direct {v1, v0, p1}, Ls8/j6;-><init>(Ls8/p6;Lg8/r;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, v1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, v0, Ls8/p6;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 49
    .line 50
    :goto_2
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, [Ls8/j6;

    .line 55
    .line 56
    sget-object v3, Ls8/p6;->o:[Ls8/j6;

    .line 57
    .line 58
    if-ne v2, v3, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    array-length v3, v2

    .line 62
    add-int/lit8 v4, v3, 0x1

    .line 63
    .line 64
    new-array v4, v4, [Ls8/j6;

    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    invoke-static {v2, v5, v4, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 68
    .line 69
    .line 70
    aput-object v1, v4, v3

    .line 71
    .line 72
    :cond_4
    invoke-virtual {p1, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_6

    .line 77
    .line 78
    :goto_3
    iget-boolean p1, v1, Ls8/j6;->m:Z

    .line 79
    .line 80
    if-eqz p1, :cond_5

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ls8/p6;->a(Ls8/j6;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_5
    iget-object p1, v0, Ls8/p6;->j:Ls8/n6;

    .line 87
    .line 88
    invoke-interface {p1, v1}, Ls8/n6;->a(Ls8/j6;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_6
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-eq v3, v2, :cond_4

    .line 97
    .line 98
    goto :goto_2
.end method
