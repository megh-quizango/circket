.class public final La0/h;
.super La0/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final D:Lt/e;

.field public final E:La0/b;

.field public final F:Lu/h;


# direct methods
.method public constructor <init>(Lr/w;La0/f;La0/b;Lr/i;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, La0/a;-><init>(Lr/w;La0/f;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, La0/h;->E:La0/b;

    .line 5
    .line 6
    new-instance p3, Lz/t;

    .line 7
    .line 8
    iget-object p2, p2, La0/f;->a:Ljava/util/List;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const-string v1, "__container"

    .line 12
    .line 13
    invoke-direct {p3, v1, p2, v0}, Lz/t;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Lt/e;

    .line 17
    .line 18
    invoke-direct {p2, p1, p0, p3, p4}, Lt/e;-><init>(Lr/w;La0/a;Lz/t;Lr/i;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, La0/h;->D:Lt/e;

    .line 22
    .line 23
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 24
    .line 25
    invoke-virtual {p2, p1, p1}, Lt/e;->b(Ljava/util/List;Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, La0/a;->p:La0/f;

    .line 29
    .line 30
    iget-object p1, p1, La0/f;->x:Lc0/i;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    new-instance p2, Lu/h;

    .line 35
    .line 36
    invoke-direct {p2, p0, p0, p1}, Lu/h;-><init>(Lu/a;La0/a;Lc0/i;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, La0/h;->F:Lu/h;

    .line 40
    .line 41
    :cond_0
    return-void
.end method


# virtual methods
.method public final e(Lf0/c;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, La0/a;->e(Lf0/c;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lr/a0;->a:Landroid/graphics/PointF;

    .line 5
    .line 6
    const/4 v0, 0x5

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, La0/h;->F:Lu/h;

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object p2, v1, Lu/h;->c:Lu/f;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object v0, Lr/a0;->E:Ljava/lang/Float;

    .line 24
    .line 25
    if-ne p2, v0, :cond_1

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Lu/h;->c(Lf0/c;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    sget-object v0, Lr/a0;->F:Ljava/lang/Float;

    .line 34
    .line 35
    if-ne p2, v0, :cond_2

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    iget-object p2, v1, Lu/h;->e:Lu/i;

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    sget-object v0, Lr/a0;->G:Ljava/lang/Float;

    .line 46
    .line 47
    if-ne p2, v0, :cond_3

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    iget-object p2, v1, Lu/h;->f:Lu/i;

    .line 52
    .line 53
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    sget-object v0, Lr/a0;->H:Ljava/lang/Float;

    .line 58
    .line 59
    if-ne p2, v0, :cond_4

    .line 60
    .line 61
    if-eqz v1, :cond_4

    .line 62
    .line 63
    iget-object p2, v1, Lu/h;->g:Lu/i;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    return-void
.end method

.method public final f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, La0/h;->D:Lt/e;

    .line 5
    .line 6
    iget-object v0, p0, La0/a;->n:Landroid/graphics/Matrix;

    .line 7
    .line 8
    invoke-virtual {p2, p1, v0, p3}, Lt/e;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, La0/h;->F:Lu/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p2, p3}, Lu/h;->b(Landroid/graphics/Matrix;I)Le0/b;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    :cond_0
    iget-object v0, p0, La0/h;->D:Lt/e;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Lt/e;->c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final k()Lz/a;
    .locals 1

    .line 1
    iget-object v0, p0, La0/a;->p:La0/f;

    .line 2
    .line 3
    iget-object v0, v0, La0/f;->w:Lz/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, La0/h;->E:La0/b;

    .line 9
    .line 10
    iget-object v0, v0, La0/a;->p:La0/f;

    .line 11
    .line 12
    iget-object v0, v0, La0/f;->w:Lz/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public final o(Lx/f;ILjava/util/ArrayList;Lx/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, La0/h;->D:Lt/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lt/e;->d(Lx/f;ILjava/util/ArrayList;Lx/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
