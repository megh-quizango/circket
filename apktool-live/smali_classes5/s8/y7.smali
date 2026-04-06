.class public final Ls8/y7;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;

.field public final n:I

.field public final o:Z


# direct methods
.method public constructor <init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/y7;->k:J

    .line 5
    .line 6
    iput-object p4, p0, Ls8/y7;->l:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Ls8/y7;->m:Lg8/v;

    .line 9
    .line 10
    iput p6, p0, Ls8/y7;->n:I

    .line 11
    .line 12
    iput-boolean p7, p0, Ls8/y7;->o:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 9

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/x7;

    .line 6
    .line 7
    iget v7, p0, Ls8/y7;->n:I

    .line 8
    .line 9
    iget-boolean v8, p0, Ls8/y7;->o:Z

    .line 10
    .line 11
    iget-wide v3, p0, Ls8/y7;->k:J

    .line 12
    .line 13
    iget-object v5, p0, Ls8/y7;->l:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iget-object v6, p0, Ls8/y7;->m:Lg8/v;

    .line 16
    .line 17
    move-object v2, p1

    .line 18
    invoke-direct/range {v1 .. v8}, Ls8/x7;-><init>(Lg8/r;JLjava/util/concurrent/TimeUnit;Lg8/v;IZ)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
