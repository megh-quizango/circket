.class public final Ls8/l1;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/l1;->k:Lk8/n;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/k1;

    .line 6
    .line 7
    new-instance v2, Lz8/e;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Ls8/l1;->k:Lk8/n;

    .line 13
    .line 14
    invoke-direct {v1, v2, p1}, Ls8/k1;-><init>(Lz8/e;Lk8/n;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
