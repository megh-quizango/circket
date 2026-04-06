.class public final Ls8/ka;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Ls8/ja;

.field public final k:I

.field public l:Z


# direct methods
.method public constructor <init>(Ls8/ja;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/ka;->j:Ls8/ja;

    .line 5
    .line 6
    iput p2, p0, Ls8/ka;->k:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/ka;->j:Ls8/ja;

    .line 2
    .line 3
    iget v1, p0, Ls8/ka;->k:I

    .line 4
    .line 5
    iget-boolean v2, p0, Ls8/ka;->l:Z

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iput-boolean v2, v0, Ls8/ja;->p:Z

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ls8/ja;->a(I)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Ls8/ja;->j:Lg8/r;

    .line 16
    .line 17
    iget-object v2, v0, Ls8/ja;->o:Lx8/c;

    .line 18
    .line 19
    invoke-static {v1, v0, v2}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/ka;->j:Ls8/ja;

    .line 2
    .line 3
    iget v1, p0, Ls8/ka;->k:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iput-boolean v2, v0, Ls8/ja;->p:Z

    .line 7
    .line 8
    iget-object v2, v0, Ls8/ja;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    invoke-static {v2}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ls8/ja;->a(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Ls8/ja;->j:Lg8/r;

    .line 17
    .line 18
    iget-object v2, v0, Ls8/ja;->o:Lx8/c;

    .line 19
    .line 20
    invoke-static {v1, p1, v0, v2}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ls8/ka;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ls8/ka;->l:Z

    .line 7
    .line 8
    :cond_0
    iget v0, p0, Ls8/ka;->k:I

    .line 9
    .line 10
    iget-object v1, p0, Ls8/ka;->j:Ls8/ja;

    .line 11
    .line 12
    iget-object v1, v1, Ls8/ja;->m:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 13
    .line 14
    invoke-virtual {v1, v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method
