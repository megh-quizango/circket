.class public final Ls8/e5;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/v;

.field public final l:Z

.field public final m:I


# direct methods
.method public constructor <init>(Lg8/p;Lg8/v;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/v;",
            "ZI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/e5;->k:Lg8/v;

    .line 5
    .line 6
    iput-boolean p3, p0, Ls8/e5;->l:Z

    .line 7
    .line 8
    iput p4, p0, Ls8/e5;->m:I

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
    iget-object v1, p0, Ls8/e5;->k:Lg8/v;

    .line 6
    .line 7
    instance-of v2, v1, Lv8/w;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {v1}, Lg8/v;->b()Lg8/v$a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Ls8/d5;

    .line 20
    .line 21
    iget-boolean v3, p0, Ls8/e5;->l:Z

    .line 22
    .line 23
    iget v4, p0, Ls8/e5;->m:I

    .line 24
    .line 25
    invoke-direct {v2, p1, v1, v3, v4}, Ls8/d5;-><init>(Lg8/r;Lg8/v$a;ZI)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
