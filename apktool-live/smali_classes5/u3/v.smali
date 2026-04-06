.class public final Lu3/v;
.super Lu3/d0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final l:Lu3/x;

.field public final synthetic m:Lu3/w;

.field public final n:Lh0/a;

.field public final synthetic o:Lu3/w;


# direct methods
.method public constructor <init>(Lu3/w;Lh0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu3/v;->o:Lu3/w;

    .line 2
    .line 3
    iput-object p1, p0, Lu3/v;->m:Lu3/w;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lu3/x;->j:Lu3/x;

    .line 9
    .line 10
    iput-object p1, p0, Lu3/v;->l:Lu3/x;

    .line 11
    .line 12
    iput-object p2, p0, Lu3/v;->n:Lh0/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lu3/v;->m:Lu3/w;

    .line 3
    .line 4
    iput-object v0, v1, Lu3/w;->v:Lu3/v;

    .line 5
    .line 6
    instance-of v0, p1, Ljava/util/concurrent/ExecutionException;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Ljava/util/concurrent/ExecutionException;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v1, p1}, Lu3/p;->m(Ljava/lang/Throwable;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {v1, p1}, Lu3/p;->cancel(Z)Z

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {v1, p1}, Lu3/p;->m(Ljava/lang/Throwable;)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lu3/v;->m:Lu3/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lu3/w;->v:Lu3/v;

    .line 5
    .line 6
    iget-object v0, p0, Lu3/v;->o:Lu3/w;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lu3/p;->l(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lu3/v;->m:Lu3/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lu3/p;->isDone()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lu3/v;->n:Lh0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh0/a;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lu3/v;->n:Lh0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
