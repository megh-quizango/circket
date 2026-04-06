.class public final Ls8/n4;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln8/d;


# instance fields
.field public final j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/n4;->j:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/n4;->j:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    new-instance v0, Ls8/j7;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/n4;->j:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ls8/j7;-><init>(Lg8/r;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ls8/j7;->run()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
