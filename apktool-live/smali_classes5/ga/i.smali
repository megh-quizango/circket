.class public Lga/i;
.super Lea/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lga/h;


# instance fields
.field public final m:Lga/h;


# direct methods
.method public constructor <init>(Li9/j;Lga/h;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/j;",
            "Lga/h;",
            "ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p3, p4}, Lea/a;-><init>(Li9/j;ZZ)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lga/i;->m:Lga/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final cancel(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lea/n1;->isCancelled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    new-instance p1, Lea/j1;

    .line 11
    .line 12
    invoke-virtual {p0}, Lea/a;->y()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p1, v0, v1, p0}, Lea/j1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lea/i1;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0, p1}, Lga/i;->w(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final e(Li9/e;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lga/z;->e(Li9/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final f(Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lga/y;->f(Li9/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lga/z;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final iterator()Lga/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lga/y;->iterator()Lga/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final k()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lga/y;->k()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final l(Lga/u;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lga/z;->l(Lga/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lga/z;->n(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final r()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0}, Lga/z;->r()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final w(Ljava/util/concurrent/CancellationException;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lga/y;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lea/n1;->v(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
