.class public final Ls8/la;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:[Lg8/p;

.field public final l:Ljava/lang/Iterable;

.field public final m:Lk8/n;


# direct methods
.method public constructor <init>(Lg8/p;Ljava/lang/Iterable;Lk8/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            ")V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Ls8/la;->k:[Lg8/p;

    .line 7
    iput-object p2, p0, Ls8/la;->l:Ljava/lang/Iterable;

    .line 8
    iput-object p3, p0, Ls8/la;->m:Lk8/n;

    return-void
.end method

.method public constructor <init>(Lg8/p;[Lg8/p;Lk8/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "[",
            "Lg8/p;",
            "Lk8/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    iput-object p2, p0, Ls8/la;->k:[Lg8/p;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Ls8/la;->l:Ljava/lang/Iterable;

    .line 4
    iput-object p3, p0, Ls8/la;->m:Lk8/n;

    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/la;->k:[Lg8/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    new-array v0, v0, [Lg8/p;

    .line 9
    .line 10
    :try_start_0
    iget-object v2, p0, Ls8/la;->l:Ljava/lang/Iterable;

    .line 11
    .line 12
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    move v3, v1

    .line 17
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Lg8/p;

    .line 28
    .line 29
    array-length v5, v0

    .line 30
    if-ne v3, v5, :cond_0

    .line 31
    .line 32
    shr-int/lit8 v5, v3, 0x1

    .line 33
    .line 34
    add-int/2addr v5, v3

    .line 35
    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, [Lg8/p;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    :goto_1
    add-int/lit8 v5, v3, 0x1

    .line 45
    .line 46
    aput-object v4, v0, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    move v3, v5

    .line 49
    goto :goto_0

    .line 50
    :goto_2
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    array-length v3, v0

    .line 58
    :cond_2
    if-nez v3, :cond_3

    .line 59
    .line 60
    new-instance v0, Ls8/t4;

    .line 61
    .line 62
    iget-object v1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, Lg8/p;

    .line 65
    .line 66
    new-instance v2, Lo3/x;

    .line 67
    .line 68
    const/16 v3, 0x9

    .line 69
    .line 70
    invoke-direct {v2, p0, v3}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v0, v1, v2}, Ls8/t4;-><init>(Lg8/p;Lk8/n;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, p1}, Ls8/t4;->subscribeActual(Lg8/r;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_3
    new-instance v2, Ls8/ja;

    .line 81
    .line 82
    iget-object v4, p0, Ls8/la;->m:Lk8/n;

    .line 83
    .line 84
    invoke-direct {v2, p1, v4, v3}, Ls8/ja;-><init>(Lg8/r;Lk8/n;I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p1, v2}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, v2, Ls8/ja;->l:[Ls8/ka;

    .line 91
    .line 92
    iget-object v4, v2, Ls8/ja;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 93
    .line 94
    :goto_3
    if-ge v1, v3, :cond_5

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Li8/b;

    .line 101
    .line 102
    invoke-static {v5}, Ll8/c;->b(Li8/b;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-nez v5, :cond_5

    .line 107
    .line 108
    iget-boolean v5, v2, Ls8/ja;->p:Z

    .line 109
    .line 110
    if-eqz v5, :cond_4

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_4
    aget-object v5, v0, v1

    .line 114
    .line 115
    aget-object v6, p1, v1

    .line 116
    .line 117
    invoke-interface {v5, v6}, Lg8/p;->subscribe(Lg8/r;)V

    .line 118
    .line 119
    .line 120
    add-int/lit8 v1, v1, 0x1

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    :goto_4
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p1, Lg8/p;

    .line 126
    .line 127
    invoke-interface {p1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method
