.class public final Ls8/e3;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;

.field public final l:Z


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/e3;->k:Lk8/n;

    .line 5
    .line 6
    iput-boolean p3, p0, Ls8/e3;->l:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/d3;

    .line 6
    .line 7
    iget-boolean v2, p0, Ls8/e3;->l:Z

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    iget-object v4, p0, Ls8/e3;->k:Lk8/n;

    .line 11
    .line 12
    invoke-direct {v1, v3, p1, v4, v2}, Ls8/d3;-><init>(ILg8/r;Lk8/n;Z)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
