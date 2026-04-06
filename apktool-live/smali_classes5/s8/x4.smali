.class public final Ls8/x4;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Ljava/util/concurrent/atomic/AtomicReference;

.field public final l:Lr8/a;

.field public final m:Lx8/c;

.field public volatile n:Z

.field public volatile o:Z


# direct methods
.method public constructor <init>(Lg8/r;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/x4;->j:Lg8/r;

    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Ls8/x4;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    new-instance p1, Lr8/a;

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-direct {p1, p0, v0}, Lr8/a;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ls8/x4;->l:Lr8/a;

    .line 20
    .line 21
    new-instance p1, Lx8/c;

    .line 22
    .line 23
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Ls8/x4;->m:Lx8/c;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/x4;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x4;->l:Lr8/a;

    .line 7
    .line 8
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ls8/x4;->n:Z

    .line 3
    .line 4
    iget-boolean v0, p0, Ls8/x4;->o:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Ls8/x4;->j:Lg8/r;

    .line 9
    .line 10
    iget-object v1, p0, Ls8/x4;->m:Lx8/c;

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/x4;->l:Lr8/a;

    .line 2
    .line 3
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x4;->j:Lg8/r;

    .line 7
    .line 8
    iget-object v1, p0, Ls8/x4;->m:Lx8/c;

    .line 9
    .line 10
    invoke-static {v0, p1, p0, v1}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/x4;->j:Lg8/r;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/x4;->m:Lx8/c;

    .line 4
    .line 5
    invoke-static {v0, p1, p0, v1}, Lp9/a;->D(Lg8/r;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/x4;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
