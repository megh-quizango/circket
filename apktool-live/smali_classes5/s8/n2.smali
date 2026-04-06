.class public final Ls8/n2;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:Ljava/lang/Object;

.field public final m:Z


# direct methods
.method public constructor <init>(Lg8/p;JLjava/lang/Object;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "J",
            "Ljava/lang/Object;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/n2;->k:J

    .line 5
    .line 6
    iput-object p4, p0, Ls8/n2;->l:Ljava/lang/Object;

    .line 7
    .line 8
    iput-boolean p5, p0, Ls8/n2;->m:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/m2;

    .line 6
    .line 7
    iget-object v5, p0, Ls8/n2;->l:Ljava/lang/Object;

    .line 8
    .line 9
    iget-boolean v6, p0, Ls8/n2;->m:Z

    .line 10
    .line 11
    iget-wide v3, p0, Ls8/n2;->k:J

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Ls8/m2;-><init>(Lg8/r;JLjava/lang/Object;Z)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
