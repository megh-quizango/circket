.class public final Lp3/r0;
.super Lp3/s0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final transient l:I

.field public final transient m:I

.field public final synthetic n:Lp3/s0;


# direct methods
.method public constructor <init>(Lp3/s0;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/r0;->n:Lp3/s0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lp3/r0;->l:I

    .line 7
    .line 8
    iput p3, p0, Lp3/r0;->m:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/r0;->n:Lp3/s0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp3/n0;->c()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()I
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/r0;->n:Lp3/s0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp3/n0;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lp3/r0;->l:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget v1, p0, Lp3/r0;->m:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    return v0
.end method

.method public final e()I
    .locals 2

    .line 1
    iget-object v0, p0, Lp3/r0;->n:Lp3/s0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp3/n0;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lp3/r0;->l:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lp3/r0;->m:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/bumptech/glide/d;->t(II)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lp3/r0;->l:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    iget-object v0, p0, Lp3/r0;->n:Lp3/s0;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lp3/s0;->l(I)Lp3/q0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public final listIterator()Ljava/util/ListIterator;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lp3/s0;->l(I)Lp3/q0;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lp3/s0;->l(I)Lp3/q0;

    move-result-object p1

    return-object p1
.end method

.method public final r(II)Lp3/s0;
    .locals 1

    .line 1
    iget v0, p0, Lp3/r0;->m:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lcom/bumptech/glide/d;->y(III)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lp3/r0;->l:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    add-int/2addr p2, v0

    .line 10
    iget-object v0, p0, Lp3/r0;->n:Lp3/s0;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lp3/s0;->r(II)Lp3/s0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, Lp3/r0;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lp3/r0;->r(II)Lp3/s0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
