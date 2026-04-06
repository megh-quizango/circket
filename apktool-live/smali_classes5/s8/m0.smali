.class public final Ls8/m0;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Ls8/n0;

.field public l:Lf1/i;

.field public m:I

.field public n:J

.field public volatile o:Z


# direct methods
.method public constructor <init>(Lg8/r;Ls8/n0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/m0;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/m0;->k:Ls8/n0;

    .line 7
    .line 8
    iget-object p1, p2, Ls8/n0;->o:Lf1/i;

    .line 9
    .line 10
    iput-object p1, p0, Ls8/m0;->l:Lf1/i;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Ls8/m0;->o:Z

    .line 2
    .line 3
    if-nez v0, :cond_7

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ls8/m0;->o:Z

    .line 7
    .line 8
    iget-object v1, p0, Ls8/m0;->k:Ls8/n0;

    .line 9
    .line 10
    iget-object v1, v1, Ls8/n0;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    :goto_0
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, [Ls8/m0;

    .line 17
    .line 18
    array-length v3, v2

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto :goto_4

    .line 22
    :cond_0
    const/4 v4, 0x0

    .line 23
    move v5, v4

    .line 24
    :goto_1
    if-ge v5, v3, :cond_2

    .line 25
    .line 26
    aget-object v6, v2, v5

    .line 27
    .line 28
    if-ne v6, p0, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/4 v5, -0x1

    .line 35
    :goto_2
    if-gez v5, :cond_3

    .line 36
    .line 37
    goto :goto_4

    .line 38
    :cond_3
    if-ne v3, v0, :cond_4

    .line 39
    .line 40
    sget-object v3, Ls8/n0;->t:[Ls8/m0;

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_4
    add-int/lit8 v6, v3, -0x1

    .line 44
    .line 45
    new-array v6, v6, [Ls8/m0;

    .line 46
    .line 47
    invoke-static {v2, v4, v6, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v4, v5, 0x1

    .line 51
    .line 52
    sub-int/2addr v3, v5

    .line 53
    sub-int/2addr v3, v0

    .line 54
    invoke-static {v2, v4, v6, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 55
    .line 56
    .line 57
    move-object v3, v6

    .line 58
    :cond_5
    :goto_3
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_6

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_6
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eq v4, v2, :cond_5

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_7
    :goto_4
    return-void
.end method
