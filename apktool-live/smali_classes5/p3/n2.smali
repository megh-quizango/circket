.class public final Lp3/n2;
.super Lp3/i1;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final transient m:Lp3/x0;

.field public final transient n:Lp3/o2;


# direct methods
.method public constructor <init>(Lp3/x0;Lp3/o2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp3/n2;->m:Lp3/x0;

    .line 5
    .line 6
    iput-object p2, p0, Lp3/n2;->n:Lp3/o2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Lp3/s0;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/n2;->n:Lp3/o2;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b(I[Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/n2;->n:Lp3/o2;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lp3/s0;->b(I[Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/n2;->m:Lp3/x0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lp3/x0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final g()Lp3/c3;
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/n2;->n:Lp3/o2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lp3/s0;->l(I)Lp3/q0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/n2;->m:Lp3/x0;

    .line 2
    .line 3
    check-cast v0, Lp3/p2;

    .line 4
    .line 5
    iget v0, v0, Lp3/p2;->o:I

    .line 6
    .line 7
    return v0
.end method
