.class public final Ls8/g;
.super Lz8/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public volatile k:Ljava/lang/Object;


# virtual methods
.method public final onComplete()V
    .locals 1

    .line 1
    sget-object v0, Lx8/l;->j:Lx8/l;

    .line 2
    .line 3
    iput-object v0, p0, Ls8/g;->k:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    new-instance v0, Lx8/k;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lx8/k;-><init>(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Ls8/g;->k:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
