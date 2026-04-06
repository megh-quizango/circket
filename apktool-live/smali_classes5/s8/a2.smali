.class public final Ls8/a2;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>(Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/z1;

    .line 6
    .line 7
    invoke-direct {v1}, Ls8/z1;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, v1, Ls8/z1;->k:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
