.class public final Lp3/c2;
.super Lp3/r;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp3/p1;


# instance fields
.field public final n:Lp3/p1;

.field public final o:Lo3/x;


# direct methods
.method public constructor <init>(Lp3/p1;Lo3/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lp3/c2;->n:Lp3/p1;

    .line 8
    .line 9
    iput-object p2, p0, Lp3/c2;->o:Lo3/x;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->b()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/activity/compose/b;

    .line 8
    .line 9
    const/16 v2, 0x1c

    .line 10
    .line 11
    invoke-direct {v1, p0, v2}, Landroidx/activity/compose/b;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lp3/y1;

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, Lp3/y1;-><init>(Ljava/util/Map;Lp3/x1;)V

    .line 17
    .line 18
    .line 19
    return-object v2
.end method

.method public final e()Ljava/util/Collection;
    .locals 2

    .line 1
    new-instance v0, Lp3/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lp3/q;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final f()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final g()Ljava/util/Collection;
    .locals 4

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->a()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lp3/u1;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, Lp3/c2;->o:Lo3/x;

    .line 11
    .line 12
    invoke-direct {v1, v3, v2}, Lp3/u1;-><init>(Lp3/x1;I)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lp3/w;

    .line 16
    .line 17
    invoke-direct {v2, v0, v1}, Lp3/w;-><init>(Ljava/util/Collection;Lp3/u1;)V

    .line 18
    .line 19
    .line 20
    return-object v2
.end method

.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lp3/c2;->get(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final get(Ljava/lang/Object;)Ljava/util/List;
    .locals 3

    .line 2
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    invoke-interface {v0, p1}, Lp3/z1;->get(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object v0

    .line 3
    check-cast v0, Ljava/util/List;

    .line 4
    new-instance v1, Lp3/t1;

    iget-object v2, p0, Lp3/c2;->o:Lo3/x;

    invoke-direct {v1, v2, p1}, Lp3/t1;-><init>(Lo3/x;Ljava/lang/Object;)V

    .line 5
    invoke-static {v0, v1}, Lp3/v;->v(Ljava/util/List;Lo3/l;)Ljava/util/AbstractList;

    move-result-object p1

    return-object p1
.end method

.method public final h()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->a()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lp3/u1;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    iget-object v3, p0, Lp3/c2;->o:Lo3/x;

    .line 15
    .line 16
    invoke-direct {v1, v3, v2}, Lp3/u1;-><init>(Lp3/x1;I)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lp3/l1;

    .line 20
    .line 21
    invoke-direct {v2, v0, v1}, Lp3/l1;-><init>(Ljava/util/Iterator;Lo3/l;)V

    .line 22
    .line 23
    .line 24
    return-object v2
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lp3/c2;->get(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1, p2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/c2;->n:Lp3/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lp3/z1;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
