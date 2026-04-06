.class public final Ls8/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public final j:Ls8/j;

.field public final k:Lg8/p;

.field public l:Ljava/lang/Object;

.field public m:Z

.field public n:Z

.field public o:Ljava/lang/Throwable;

.field public p:Z


# direct methods
.method public constructor <init>(Lg8/p;Ls8/j;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ls8/i;->m:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Ls8/i;->n:Z

    .line 8
    .line 9
    iput-object p1, p0, Ls8/i;->k:Lg8/p;

    .line 10
    .line 11
    iput-object p2, p0, Ls8/i;->j:Ls8/j;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 6

    .line 1
    iget-object v0, p0, Ls8/i;->o:Ljava/lang/Throwable;

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    iget-boolean v0, p0, Ls8/i;->m:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-boolean v0, p0, Ls8/i;->n:Z

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    iget-object v0, p0, Ls8/i;->j:Ls8/j;

    .line 17
    .line 18
    iget-object v3, v0, Ls8/j;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    iget-boolean v4, p0, Ls8/i;->p:Z

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    iput-boolean v2, p0, Ls8/i;->p:Z

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 27
    .line 28
    .line 29
    new-instance v4, Ls8/w4;

    .line 30
    .line 31
    iget-object v5, p0, Ls8/i;->k:Lg8/p;

    .line 32
    .line 33
    invoke-direct {v4, v5}, Ls8/w4;-><init>(Lg8/p;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :try_start_0
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 40
    .line 41
    .line 42
    iget-object v3, v0, Ls8/j;->k:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/util/concurrent/ArrayBlockingQueue;->take()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lg8/k;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    iget-object v0, v3, Lg8/k;->a:Ljava/lang/Object;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    instance-of v4, v0, Lx8/k;

    .line 55
    .line 56
    if-nez v4, :cond_3

    .line 57
    .line 58
    iput-boolean v1, p0, Ls8/i;->n:Z

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    instance-of v1, v0, Lx8/k;

    .line 63
    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const/4 v0, 0x0

    .line 68
    :goto_0
    iput-object v0, p0, Ls8/i;->l:Ljava/lang/Object;

    .line 69
    .line 70
    return v2

    .line 71
    :cond_3
    iput-boolean v1, p0, Ls8/i;->m:Z

    .line 72
    .line 73
    if-nez v0, :cond_4

    .line 74
    .line 75
    return v1

    .line 76
    :cond_4
    invoke-virtual {v3}, Lg8/k;->a()Ljava/lang/Throwable;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Ls8/i;->o:Ljava/lang/Throwable;

    .line 81
    .line 82
    invoke-static {v0}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    throw v0

    .line 87
    :catch_0
    move-exception v1

    .line 88
    invoke-virtual {v0}, Lz8/c;->dispose()V

    .line 89
    .line 90
    .line 91
    iput-object v1, p0, Ls8/i;->o:Ljava/lang/Throwable;

    .line 92
    .line 93
    invoke-static {v1}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    throw v0

    .line 98
    :cond_5
    return v2

    .line 99
    :cond_6
    invoke-static {v0}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    throw v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/i;->o:Ljava/lang/Throwable;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ls8/i;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Ls8/i;->n:Z

    .line 13
    .line 14
    iget-object v0, p0, Ls8/i;->l:Ljava/lang/Object;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 18
    .line 19
    const-string v1, "No more elements"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :cond_1
    invoke-static {v0}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    throw v0
.end method

.method public final remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Read only iterator"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
