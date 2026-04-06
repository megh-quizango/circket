.class public final Ls8/o8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:J

.field public final m:Ljava/util/concurrent/TimeUnit;

.field public final n:Lg8/v;

.field public final o:I

.field public final p:Z


# direct methods
.method public constructor <init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "JJ",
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
    iput-wide p2, p0, Ls8/o8;->k:J

    .line 5
    .line 6
    iput-wide p4, p0, Ls8/o8;->l:J

    .line 7
    .line 8
    iput-object p6, p0, Ls8/o8;->m:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p7, p0, Ls8/o8;->n:Lg8/v;

    .line 11
    .line 12
    iput p8, p0, Ls8/o8;->o:I

    .line 13
    .line 14
    iput-boolean p9, p0, Ls8/o8;->p:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 11

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/n8;

    .line 6
    .line 7
    iget v9, p0, Ls8/o8;->o:I

    .line 8
    .line 9
    iget-boolean v10, p0, Ls8/o8;->p:Z

    .line 10
    .line 11
    iget-wide v3, p0, Ls8/o8;->k:J

    .line 12
    .line 13
    iget-wide v5, p0, Ls8/o8;->l:J

    .line 14
    .line 15
    iget-object v7, p0, Ls8/o8;->m:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    iget-object v8, p0, Ls8/o8;->n:Lg8/v;

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    invoke-direct/range {v1 .. v10}, Ls8/n8;-><init>(Lg8/r;JJLjava/util/concurrent/TimeUnit;Lg8/v;IZ)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
