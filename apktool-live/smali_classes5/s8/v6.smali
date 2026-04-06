.class public final Ls8/v6;
.super Ly8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll8/f;


# static fields
.field public static final n:Ls0/m0;


# instance fields
.field public final j:Lg8/l;

.field public final k:Ljava/util/concurrent/atomic/AtomicReference;

.field public final l:Ls8/i6;

.field public final m:Ls8/q6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls0/m0;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ls0/m0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls8/v6;->n:Ls0/m0;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ls8/q6;Lg8/l;Ljava/util/concurrent/atomic/AtomicReference;Ls8/i6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/v6;->m:Ls8/q6;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/v6;->j:Lg8/l;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/v6;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    iput-object p4, p0, Ls8/v6;->l:Ls8/i6;

    .line 11
    .line 12
    return-void
.end method

.method public static e(Lg8/l;Ls8/i6;)Ls8/v6;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ls8/q6;

    .line 7
    .line 8
    invoke-direct {v1, v0, p1}, Ls8/q6;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Ls8/i6;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Ls8/v6;

    .line 12
    .line 13
    invoke-direct {v2, v1, p0, v0, p1}, Ls8/v6;-><init>(Ls8/q6;Lg8/l;Ljava/util/concurrent/atomic/AtomicReference;Ls8/i6;)V

    .line 14
    .line 15
    .line 16
    return-object v2
.end method


# virtual methods
.method public final a(Li8/b;)V
    .locals 2

    .line 1
    check-cast p1, Ls8/p6;

    .line 2
    .line 3
    :cond_0
    iget-object v0, p0, Ls8/v6;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eq v0, p1, :cond_0

    .line 18
    .line 19
    return-void
.end method

.method public final d(Lk8/f;)V
    .locals 5

    .line 1
    :goto_0
    iget-object v0, p0, Ls8/v6;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ls8/p6;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v2, v1, Ls8/p6;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sget-object v3, Ls8/p6;->o:[Ls8/j6;

    .line 18
    .line 19
    if-ne v2, v3, :cond_2

    .line 20
    .line 21
    :cond_0
    iget-object v2, p0, Ls8/v6;->l:Ls8/i6;

    .line 22
    .line 23
    invoke-interface {v2}, Ls8/i6;->call()Ls8/n6;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Ls8/p6;

    .line 28
    .line 29
    invoke-direct {v3, v2}, Ls8/p6;-><init>(Ls8/n6;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {v0, v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_6

    .line 37
    .line 38
    move-object v1, v3

    .line 39
    :cond_2
    iget-object v0, v1, Ls8/p6;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x1

    .line 46
    const/4 v4, 0x0

    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0, v4, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    move v2, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    move v2, v4

    .line 58
    :goto_1
    :try_start_0
    invoke-interface {p1, v1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_4

    .line 62
    .line 63
    iget-object p1, p0, Ls8/v6;->j:Lg8/l;

    .line 64
    .line 65
    invoke-interface {p1, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    return-void

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    if-eqz v2, :cond_5

    .line 71
    .line 72
    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 73
    .line 74
    .line 75
    :cond_5
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p1}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    throw p1

    .line 83
    :cond_6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-eq v2, v1, :cond_1

    .line 88
    .line 89
    goto :goto_0
.end method

.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/v6;->m:Ls8/q6;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ls8/q6;->subscribe(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
