.class public final Ls8/na;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Ls8/ma;

.field public final k:Lu8/d;

.field public volatile l:Z

.field public m:Ljava/lang/Throwable;

.field public final n:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Ls8/ma;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ls8/na;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    iput-object p1, p0, Ls8/na;->j:Ls8/ma;

    .line 12
    .line 13
    new-instance p1, Lu8/d;

    .line 14
    .line 15
    invoke-direct {p1, p2}, Lu8/d;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Ls8/na;->k:Lu8/d;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ls8/na;->l:Z

    .line 3
    .line 4
    iget-object v0, p0, Ls8/na;->j:Ls8/ma;

    .line 5
    .line 6
    invoke-virtual {v0}, Ls8/ma;->b()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/na;->m:Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Ls8/na;->l:Z

    .line 5
    .line 6
    iget-object p1, p0, Ls8/na;->j:Ls8/ma;

    .line 7
    .line 8
    invoke-virtual {p1}, Ls8/ma;->b()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/na;->k:Lu8/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ls8/na;->j:Ls8/ma;

    .line 7
    .line 8
    invoke-virtual {p1}, Ls8/ma;->b()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/na;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
