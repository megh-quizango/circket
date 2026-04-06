.class public final Lf9/b$a$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/ListIterator;
.implements Lt9/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/b$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final j:Lf9/b$a;

.field public k:I

.field public l:I

.field public m:I


# direct methods
.method public constructor <init>(Lf9/b$a;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf9/b$a;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "list"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 10
    .line 11
    iput p2, p0, Lf9/b$a$a;->k:I

    .line 12
    .line 13
    const/4 p2, -0x1

    .line 14
    iput p2, p0, Lf9/b$a$a;->l:I

    .line 15
    .line 16
    invoke-static {p1}, Lf9/b$a;->a(Lf9/b$a;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Lf9/b$a$a;->m:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 2
    .line 3
    iget-object v0, v0, Lf9/b$a;->n:Lf9/b;

    .line 4
    .line 5
    invoke-static {v0}, Lf9/b;->a(Lf9/b;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lf9/b$a$a;->m:I

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public final add(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lf9/b$a$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 5
    .line 6
    add-int/lit8 v1, v0, 0x1

    .line 7
    .line 8
    iput v1, p0, Lf9/b$a$a;->k:I

    .line 9
    .line 10
    iget-object v1, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 11
    .line 12
    invoke-virtual {v1, v0, p1}, Lf9/b$a;->add(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    iput p1, p0, Lf9/b$a$a;->l:I

    .line 17
    .line 18
    invoke-static {v1}, Lf9/b$a;->a(Lf9/b$a;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lf9/b$a$a;->m:I

    .line 23
    .line 24
    return-void
.end method

.method public final hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 2
    .line 3
    iget-object v1, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 4
    .line 5
    iget v1, v1, Lf9/b$a;->l:I

    .line 6
    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final hasPrevious()Z
    .locals 1

    .line 1
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lf9/b$a$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 5
    .line 6
    iget-object v1, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 7
    .line 8
    iget v2, v1, Lf9/b$a;->l:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_0

    .line 11
    .line 12
    add-int/lit8 v2, v0, 0x1

    .line 13
    .line 14
    iput v2, p0, Lf9/b$a$a;->k:I

    .line 15
    .line 16
    iput v0, p0, Lf9/b$a$a;->l:I

    .line 17
    .line 18
    iget-object v2, v1, Lf9/b$a;->j:[Ljava/lang/Object;

    .line 19
    .line 20
    iget v1, v1, Lf9/b$a;->k:I

    .line 21
    .line 22
    add-int/2addr v1, v0

    .line 23
    aget-object v0, v2, v1

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public final nextIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public final previous()Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lf9/b$a$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 5
    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    iput v0, p0, Lf9/b$a$a;->k:I

    .line 11
    .line 12
    iput v0, p0, Lf9/b$a$a;->l:I

    .line 13
    .line 14
    iget-object v1, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 15
    .line 16
    iget-object v2, v1, Lf9/b$a;->j:[Ljava/lang/Object;

    .line 17
    .line 18
    iget v1, v1, Lf9/b$a;->k:I

    .line 19
    .line 20
    add-int/2addr v1, v0

    .line 21
    aget-object v0, v2, v1

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public final previousIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lf9/b$a$a;->k:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    return v0
.end method

.method public final remove()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lf9/b$a$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/b$a$a;->l:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Lf9/b$a;->removeAt(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lf9/b$a$a;->l:I

    .line 15
    .line 16
    iput v0, p0, Lf9/b$a$a;->k:I

    .line 17
    .line 18
    iput v1, p0, Lf9/b$a$a;->l:I

    .line 19
    .line 20
    invoke-static {v2}, Lf9/b$a;->a(Lf9/b$a;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lf9/b$a$a;->m:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "Call next() or previous() before removing element from the iterator."

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public final set(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lf9/b$a$a;->a()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/b$a$a;->l:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lf9/b$a$a;->j:Lf9/b$a;

    .line 10
    .line 11
    invoke-virtual {v1, v0, p1}, Lf9/b$a;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "Call next() or previous() before replacing element from the iterator."

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method
