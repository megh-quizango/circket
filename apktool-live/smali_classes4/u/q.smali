.class public Lu/q;
.super Lu/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final i:Lf0/d;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lf0/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lu/e;-><init>(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lf0/d;

    .line 5
    .line 6
    invoke-direct {p1}, Lf0/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lu/q;->i:Lf0/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final g(Lf0/a;F)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p1, Lf0/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p1, Lf0/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    move-object v5, v0

    .line 10
    check-cast v5, Lf0/d;

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Lf0/d;

    .line 14
    .line 15
    iget-object v2, p0, Lu/e;->e:Lf0/c;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget v3, p1, Lf0/a;->g:F

    .line 20
    .line 21
    iget-object p1, p1, Lf0/a;->h:Ljava/lang/Float;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {p0}, Lu/e;->e()F

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    iget v9, p0, Lu/e;->d:F

    .line 32
    .line 33
    move v7, p2

    .line 34
    invoke-virtual/range {v2 .. v9}, Lf0/c;->b(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lf0/d;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_0
    move v7, p2

    .line 44
    :cond_1
    iget p1, v5, Lf0/d;->a:F

    .line 45
    .line 46
    iget p2, v6, Lf0/d;->a:F

    .line 47
    .line 48
    invoke-static {p1, p2, v7}, Le0/i;->f(FFF)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    iget p2, v5, Lf0/d;->b:F

    .line 53
    .line 54
    iget v0, v6, Lf0/d;->b:F

    .line 55
    .line 56
    invoke-static {p2, v0, v7}, Le0/i;->f(FFF)F

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    iget-object v0, p0, Lu/q;->i:Lf0/d;

    .line 61
    .line 62
    iput p1, v0, Lf0/d;->a:F

    .line 63
    .line 64
    iput p2, v0, Lf0/d;->b:F

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string p2, "Missing values for keyframe."

    .line 70
    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method
