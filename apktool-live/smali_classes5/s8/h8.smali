.class public final Ls8/h8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;

.field public final l:I

.field public final m:Z


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            "IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/h8;->k:Lk8/n;

    .line 5
    .line 6
    iput p3, p0, Ls8/h8;->l:I

    .line 7
    .line 8
    iput-boolean p4, p0, Ls8/h8;->m:Z

    .line 9
    .line 10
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
    iget-object v1, p0, Ls8/h8;->k:Lk8/n;

    .line 6
    .line 7
    invoke-static {v0, p1, v1}, Lp9/a;->Q(Lg8/p;Lg8/r;Lk8/n;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v2, Ls8/g8;

    .line 15
    .line 16
    iget v3, p0, Ls8/h8;->l:I

    .line 17
    .line 18
    iget-boolean v4, p0, Ls8/h8;->m:Z

    .line 19
    .line 20
    invoke-direct {v2, v3, p1, v1, v4}, Ls8/g8;-><init>(ILg8/r;Lk8/n;Z)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
