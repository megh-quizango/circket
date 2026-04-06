.class public final Lu/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lu/b;


# instance fields
.field public final j:Lf0/a;

.field public k:F


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, Lu/d;->k:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lf0/a;

    .line 14
    .line 15
    iput-object p1, p0, Lu/d;->j:Lf0/a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final b(F)Z
    .locals 1

    .line 1
    iget v0, p0, Lu/d;->k:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iput p1, p0, Lu/d;->k:F

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final c()Lf0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lu/d;->j:Lf0/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d(F)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lu/d;->j:Lf0/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lf0/a;->c()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public final g()F
    .locals 1

    .line 1
    iget-object v0, p0, Lu/d;->j:Lf0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf0/a;->b()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h()F
    .locals 1

    .line 1
    iget-object v0, p0, Lu/d;->j:Lf0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf0/a;->a()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
