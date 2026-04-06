.class public final Ls8/o3;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/g;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public k:Lza/b;


# direct methods
.method public constructor <init>(Lg8/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/o3;->j:Lg8/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lza/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/o3;->k:Lza/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lw8/b;->b(Lza/b;Lza/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Ls8/o3;->k:Lza/b;

    .line 10
    .line 11
    iget-object v0, p0, Ls8/o3;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    const-wide v0, 0x7fffffffffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Lza/b;->request(J)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/o3;->k:Lza/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lza/b;->cancel()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lw8/b;->j:Lw8/b;

    .line 7
    .line 8
    iput-object v0, p0, Ls8/o3;->k:Lza/b;

    .line 9
    .line 10
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/o3;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/o3;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/o3;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
