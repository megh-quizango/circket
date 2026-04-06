.class public final Ls8/s6;
.super Ls8/h6;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final l:Lg8/v;

.field public final m:J

.field public final n:Ljava/util/concurrent/TimeUnit;

.field public final o:I


# direct methods
.method public constructor <init>(IJLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls8/h6;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Ls8/s6;->l:Lg8/v;

    .line 5
    .line 6
    iput p1, p0, Ls8/s6;->o:I

    .line 7
    .line 8
    iput-wide p2, p0, Ls8/s6;->m:J

    .line 9
    .line 10
    iput-object p4, p0, Ls8/s6;->n:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lb9/g;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/s6;->l:Lg8/v;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ls8/s6;->n:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    invoke-static {v1}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    invoke-direct {v0, p1, v2, v3, v1}, Lb9/g;-><init>(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final e()Ls8/l6;
    .locals 8

    .line 1
    iget-object v0, p0, Ls8/s6;->l:Lg8/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/s6;->n:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    invoke-static {v0}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-wide v2, p0, Ls8/s6;->m:J

    .line 13
    .line 14
    sub-long/2addr v0, v2

    .line 15
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ls8/l6;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ls8/l6;

    .line 26
    .line 27
    :goto_0
    move-object v7, v3

    .line 28
    move-object v3, v2

    .line 29
    move-object v2, v7

    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v4, v2, Ls8/l6;->j:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v4, Lb9/g;

    .line 36
    .line 37
    iget-object v5, v4, Lb9/g;->a:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object v6, Lx8/l;->j:Lx8/l;

    .line 40
    .line 41
    if-ne v5, v6, :cond_1

    .line 42
    .line 43
    return-object v3

    .line 44
    :cond_1
    instance-of v5, v5, Lx8/k;

    .line 45
    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iget-wide v4, v4, Lb9/g;->b:J

    .line 50
    .line 51
    cmp-long v4, v4, v0

    .line 52
    .line 53
    if-gtz v4, :cond_3

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Ls8/l6;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    :goto_1
    return-object v3
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb9/g;

    .line 2
    .line 3
    iget-object p1, p1, Lb9/g;->a:Ljava/lang/Object;

    .line 4
    .line 5
    return-object p1
.end method

.method public final g()V
    .locals 9

    .line 1
    iget-object v0, p0, Ls8/s6;->l:Lg8/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/s6;->n:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    invoke-static {v0}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-wide v2, p0, Ls8/s6;->m:J

    .line 13
    .line 14
    sub-long/2addr v0, v2

    .line 15
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ls8/l6;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ls8/l6;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    move-object v8, v3

    .line 29
    move-object v3, v2

    .line 30
    move-object v2, v8

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    iget v5, p0, Ls8/h6;->k:I

    .line 34
    .line 35
    iget v6, p0, Ls8/s6;->o:I

    .line 36
    .line 37
    if-le v5, v6, :cond_0

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    if-le v5, v6, :cond_0

    .line 41
    .line 42
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    add-int/lit8 v5, v5, -0x1

    .line 45
    .line 46
    iput v5, p0, Ls8/h6;->k:I

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ls8/l6;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object v6, v2, Ls8/l6;->j:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v6, Lb9/g;

    .line 58
    .line 59
    iget-wide v6, v6, Lb9/g;->b:J

    .line 60
    .line 61
    cmp-long v6, v6, v0

    .line 62
    .line 63
    if-gtz v6, :cond_1

    .line 64
    .line 65
    add-int/lit8 v4, v4, 0x1

    .line 66
    .line 67
    add-int/lit8 v5, v5, -0x1

    .line 68
    .line 69
    iput v5, p0, Ls8/h6;->k:I

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    check-cast v3, Ls8/l6;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    if-eqz v4, :cond_2

    .line 79
    .line 80
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    return-void
.end method

.method public final h()V
    .locals 9

    .line 1
    iget-object v0, p0, Ls8/s6;->l:Lg8/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/s6;->n:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    invoke-static {v0}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-wide v2, p0, Ls8/s6;->m:J

    .line 13
    .line 14
    sub-long/2addr v0, v2

    .line 15
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ls8/l6;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ls8/l6;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    move-object v8, v3

    .line 29
    move-object v3, v2

    .line 30
    move-object v2, v8

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget v5, p0, Ls8/h6;->k:I

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    if-le v5, v6, :cond_0

    .line 37
    .line 38
    iget-object v6, v2, Ls8/l6;->j:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v6, Lb9/g;

    .line 41
    .line 42
    iget-wide v6, v6, Lb9/g;->b:J

    .line 43
    .line 44
    cmp-long v6, v6, v0

    .line 45
    .line 46
    if-gtz v6, :cond_0

    .line 47
    .line 48
    add-int/lit8 v4, v4, 0x1

    .line 49
    .line 50
    add-int/lit8 v5, v5, -0x1

    .line 51
    .line 52
    iput v5, p0, Ls8/h6;->k:I

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Ls8/l6;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    if-eqz v4, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method
