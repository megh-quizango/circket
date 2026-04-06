.class public final Ls8/x6;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/d;


# direct methods
.method public constructor <init>(Lg8/l;Lk8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/x6;->k:Lk8/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    new-instance v0, Ll8/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ll8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ls8/w6;

    .line 10
    .line 11
    iget-object v2, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lg8/p;

    .line 14
    .line 15
    iget-object v3, p0, Ls8/x6;->k:Lk8/d;

    .line 16
    .line 17
    invoke-direct {v1, p1, v3, v0, v2}, Ls8/w6;-><init>(Lg8/r;Lk8/d;Ll8/g;Lg8/p;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ls8/w6;->a()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
