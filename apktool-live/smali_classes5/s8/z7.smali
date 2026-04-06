.class public final Ls8/z7;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Ll8/a;

.field public final k:Ls8/a8;

.field public final l:Lz8/e;

.field public m:Li8/b;


# direct methods
.method public constructor <init>(Ll8/a;Ls8/a8;Lz8/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/z7;->j:Ll8/a;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/z7;->k:Ls8/a8;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/z7;->l:Lz8/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/z7;->k:Ls8/a8;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Ls8/a8;->m:Z

    .line 5
    .line 6
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/z7;->j:Ll8/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll8/a;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z7;->l:Lz8/e;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lz8/e;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Ls8/z7;->m:Li8/b;

    .line 2
    .line 3
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ls8/z7;->k:Ls8/a8;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p1, Ls8/a8;->m:Z

    .line 10
    .line 11
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/z7;->m:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Ls8/z7;->m:Li8/b;

    .line 10
    .line 11
    iget-object v0, p0, Ls8/z7;->j:Ll8/a;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1, p1}, Ll8/a;->a(ILi8/b;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
