.class public final Landroidx/compose/ui/graphics/BezierKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/BezierKt$WhenMappings;
    }
.end annotation


# static fields
.field private static final Epsilon:D = 1.0E-7

.field private static final FloatEpsilon:F = 1.05E-6f

.field private static final Tau:D = 6.283185307179586


# direct methods
.method public static final synthetic access$writeValidRootInUnitRange(F[FI)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/BezierKt;->writeValidRootInUnitRange(F[FI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final clampValidRootInUnitRange(F)F
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 3
    .line 4
    if-gez v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v0, p0

    .line 8
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpl-float v2, v0, v1

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    move v0, v1

    .line 15
    :cond_1
    sub-float p0, v0, p0

    .line 16
    .line 17
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    const v1, 0x358cedba    # 1.05E-6f

    .line 22
    .line 23
    .line 24
    cmpl-float p0, p0, v1

    .line 25
    .line 26
    if-lez p0, :cond_2

    .line 27
    .line 28
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 29
    .line 30
    return p0

    .line 31
    :cond_2
    return v0
.end method

.method public static final closeTo(DD)Z
    .locals 0

    sub-double/2addr p0, p2

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    move-result-wide p0

    const-wide p2, 0x3e7ad7f29abcaf48L    # 1.0E-7

    cmpg-double p0, p0, p2

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final closeTo(FF)Z
    .locals 0

    sub-float/2addr p0, p1

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    move-result p0

    const p1, 0x358cedba    # 1.05E-6f

    cmpg-float p0, p0, p1

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final computeCubicVerticalBounds(FFFF[FI)J
    .locals 5
    .annotation build Landroidx/annotation/RestrictTo;
        value = {
            .enum Landroidx/annotation/RestrictTo$Scope;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/RestrictTo$Scope;
        }
    .end annotation

    .line 1
    sub-float v0, p1, p0

    .line 2
    .line 3
    const/high16 v1, 0x40400000    # 3.0f

    .line 4
    .line 5
    mul-float/2addr v0, v1

    .line 6
    sub-float v2, p2, p1

    .line 7
    .line 8
    mul-float/2addr v2, v1

    .line 9
    sub-float v3, p3, p2

    .line 10
    .line 11
    mul-float/2addr v3, v1

    .line 12
    invoke-static {v0, v2, v3, p4, p5}, Landroidx/compose/ui/graphics/BezierKt;->findQuadraticRoots(FFF[FI)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    sub-float v0, v2, v0

    .line 17
    .line 18
    const/high16 v4, 0x40000000    # 2.0f

    .line 19
    .line 20
    mul-float/2addr v0, v4

    .line 21
    sub-float/2addr v3, v2

    .line 22
    mul-float/2addr v3, v4

    .line 23
    add-int/2addr p5, v1

    .line 24
    neg-float v2, v0

    .line 25
    sub-float/2addr v3, v0

    .line 26
    div-float/2addr v2, v3

    .line 27
    invoke-static {v2, p4, p5}, Landroidx/compose/ui/graphics/BezierKt;->access$writeValidRootInUnitRange(F[FI)I

    .line 28
    .line 29
    .line 30
    move-result p5

    .line 31
    add-int/2addr p5, v1

    .line 32
    invoke-static {p0, p3}, Ljava/lang/Math;->min(FF)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {p0, p3}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    :goto_0
    if-ge v2, p5, :cond_0

    .line 42
    .line 43
    aget v3, p4, v2

    .line 44
    .line 45
    invoke-static {p0, p1, p2, p3, v3}, Landroidx/compose/ui/graphics/BezierKt;->evaluateCubic(FFFFF)F

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-static {v0, v1}, Landroidx/collection/FloatFloatPair;->constructor-impl(FF)J

    .line 61
    .line 62
    .line 63
    move-result-wide p0

    .line 64
    return-wide p0
.end method

.method public static synthetic computeCubicVerticalBounds$default(FFFF[FIILjava/lang/Object;)J
    .locals 6

    .line 1
    and-int/lit8 p6, p6, 0x20

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p5, 0x0

    .line 6
    :cond_0
    move v0, p0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move v5, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/BezierKt;->computeCubicVerticalBounds(FFFF[FI)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final computeHorizontalBounds(Landroidx/compose/ui/graphics/PathSegment;[FI)J
    .locals 4
    .annotation build Landroidx/annotation/RestrictTo;
        value = {
            .enum Landroidx/annotation/RestrictTo$Scope;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/RestrictTo$Scope;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/ui/graphics/BezierKt;->findDerivativeRoots(Landroidx/compose/ui/graphics/PathSegment;Z[FI)I

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    invoke-static {p0}, Landroidx/compose/ui/graphics/BezierKt;->getEndX(Landroidx/compose/ui/graphics/PathSegment;)F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    aget v2, v2, v1

    .line 26
    .line 27
    invoke-static {p0}, Landroidx/compose/ui/graphics/BezierKt;->getEndX(Landroidx/compose/ui/graphics/PathSegment;)F

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    :goto_0
    if-ge v1, p2, :cond_0

    .line 36
    .line 37
    aget v3, p1, v1

    .line 38
    .line 39
    invoke-static {p0, v3}, Landroidx/compose/ui/graphics/BezierKt;->evaluateX(Landroidx/compose/ui/graphics/PathSegment;F)F

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-static {v0, v2}, Landroidx/collection/FloatFloatPair;->constructor-impl(FF)J

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    return-wide p0
.end method

.method public static synthetic computeHorizontalBounds$default(Landroidx/compose/ui/graphics/PathSegment;[FIILjava/lang/Object;)J
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/BezierKt;->computeHorizontalBounds(Landroidx/compose/ui/graphics/PathSegment;[FI)J

    .line 7
    .line 8
    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final computeVerticalBounds(Landroidx/compose/ui/graphics/PathSegment;[FI)J
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/ui/graphics/BezierKt;->findDerivativeRoots(Landroidx/compose/ui/graphics/PathSegment;Z[FI)I

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x1

    .line 11
    aget v1, v1, v2

    .line 12
    .line 13
    invoke-static {p0}, Landroidx/compose/ui/graphics/BezierKt;->getEndY(Landroidx/compose/ui/graphics/PathSegment;)F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    aget v2, v3, v2

    .line 26
    .line 27
    invoke-static {p0}, Landroidx/compose/ui/graphics/BezierKt;->getEndY(Landroidx/compose/ui/graphics/PathSegment;)F

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    :goto_0
    if-ge v0, p2, :cond_0

    .line 36
    .line 37
    aget v3, p1, v0

    .line 38
    .line 39
    invoke-static {p0, v3}, Landroidx/compose/ui/graphics/BezierKt;->evaluateY(Landroidx/compose/ui/graphics/PathSegment;F)F

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-static {v1, v2}, Landroidx/collection/FloatFloatPair;->constructor-impl(FF)J

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    return-wide p0
.end method

.method public static synthetic computeVerticalBounds$default(Landroidx/compose/ui/graphics/PathSegment;[FIILjava/lang/Object;)J
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/BezierKt;->computeVerticalBounds(Landroidx/compose/ui/graphics/PathSegment;[FI)J

    .line 7
    .line 8
    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final cubicArea(FFFFFFFF)F
    .locals 3

    .line 1
    sub-float v0, p7, p1

    .line 2
    .line 3
    add-float v1, p2, p4

    .line 4
    .line 5
    mul-float/2addr v1, v0

    .line 6
    sub-float v0, p6, p0

    .line 7
    .line 8
    add-float v2, p3, p5

    .line 9
    .line 10
    mul-float/2addr v2, v0

    .line 11
    sub-float/2addr v1, v2

    .line 12
    invoke-static {p0, p4, p3, v1}, La5/a;->a(FFFF)F

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    sub-float v0, p1, p5

    .line 17
    .line 18
    mul-float/2addr v0, p2

    .line 19
    sub-float/2addr p3, v0

    .line 20
    const/high16 p2, 0x40400000    # 3.0f

    .line 21
    .line 22
    div-float/2addr p0, p2

    .line 23
    add-float/2addr p0, p4

    .line 24
    mul-float/2addr p0, p7

    .line 25
    add-float/2addr p0, p3

    .line 26
    div-float/2addr p1, p2

    .line 27
    add-float/2addr p1, p5

    .line 28
    mul-float/2addr p1, p6

    .line 29
    sub-float/2addr p0, p1

    .line 30
    mul-float/2addr p0, p2

    .line 31
    const/high16 p1, 0x41a00000    # 20.0f

    .line 32
    .line 33
    div-float/2addr p0, p1

    .line 34
    return p0
.end method

.method private static final cubicToMonotonicCubics([F[F[F)I
    .locals 7

    .line 1
    invoke-static {p0, p2}, Landroidx/compose/ui/graphics/BezierKt;->findCubicExtremaY([F[F)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    array-length p2, p1

    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    if-ge p2, v2, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    invoke-static {p0, v1, p1, v1, v2}, Le9/t;->i([FI[FII)V

    .line 15
    .line 16
    .line 17
    return v0

    .line 18
    :cond_1
    const/4 v2, 0x0

    .line 19
    move v3, v1

    .line 20
    move v4, v2

    .line 21
    :goto_0
    if-ge v1, v0, :cond_4

    .line 22
    .line 23
    aget v5, p2, v1

    .line 24
    .line 25
    sub-float/2addr v5, v4

    .line 26
    const/high16 v6, 0x3f800000    # 1.0f

    .line 27
    .line 28
    sub-float v4, v6, v4

    .line 29
    .line 30
    div-float/2addr v5, v4

    .line 31
    cmpg-float v4, v5, v2

    .line 32
    .line 33
    if-gez v4, :cond_2

    .line 34
    .line 35
    move v5, v2

    .line 36
    :cond_2
    cmpl-float v4, v5, v6

    .line 37
    .line 38
    if-lez v4, :cond_3

    .line 39
    .line 40
    move v4, v6

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move v4, v5

    .line 43
    :goto_1
    invoke-static {p0, v3, p1, v3, v4}, Landroidx/compose/ui/graphics/BezierKt;->splitCubicAt([FI[FIF)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v3, v3, 0x6

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    move-object p0, p1

    .line 51
    goto :goto_0

    .line 52
    :cond_4
    return v0
.end method

.method public static final cubicWinding([FFF[F[F)I
    .locals 2

    .line 1
    invoke-static {p0, p3, p4}, Landroidx/compose/ui/graphics/BezierKt;->cubicToMonotonicCubics([F[F[F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p4, 0x0

    .line 6
    if-ltz p0, :cond_0

    .line 7
    .line 8
    move v0, p4

    .line 9
    :goto_0
    mul-int/lit8 v1, v0, 0x6

    .line 10
    .line 11
    invoke-static {p3, v1, p1, p2}, Landroidx/compose/ui/graphics/BezierKt;->monotonicCubicWinding([FIFF)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr p4, v1

    .line 16
    if-eq v0, p0, :cond_0

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return p4
.end method

.method public static final evaluateCubic(FFF)F
    .locals 2
    .annotation build Landroidx/annotation/RestrictTo;
        value = {
            .enum Landroidx/annotation/RestrictTo$Scope;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/RestrictTo$Scope;
        }
    .end annotation

    .line 1
    const v0, 0x3eaaaaab

    sub-float v1, p0, p1

    add-float/2addr v1, v0

    const/high16 v0, 0x40000000    # 2.0f

    mul-float/2addr v0, p0

    sub-float/2addr p1, v0

    mul-float/2addr v1, p2

    add-float/2addr v1, p1

    mul-float/2addr v1, p2

    add-float/2addr v1, p0

    const/high16 p0, 0x40400000    # 3.0f

    mul-float/2addr v1, p0

    mul-float/2addr v1, p2

    return v1
.end method

.method private static final evaluateCubic(FFFFF)F
    .locals 2

    .line 2
    sub-float v0, p1, p2

    const/high16 v1, 0x40400000    # 3.0f

    mul-float/2addr v0, v1

    add-float/2addr v0, p3

    sub-float/2addr v0, p0

    const/high16 p3, 0x40000000    # 2.0f

    mul-float/2addr p3, p1

    sub-float/2addr p2, p3

    add-float/2addr p2, p0

    mul-float/2addr p2, v1

    sub-float/2addr p1, p0

    mul-float/2addr p1, v1

    mul-float/2addr v0, p4

    add-float/2addr v0, p2

    mul-float/2addr v0, p4

    add-float/2addr v0, p1

    mul-float/2addr v0, p4

    add-float/2addr v0, p0

    return v0
.end method

.method private static final evaluateLine(FFF)F
    .locals 0

    .line 1
    invoke-static {p1, p0, p2, p0}, La5/a;->a(FFFF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final evaluateQuadratic(FFFF)F
    .locals 2

    .line 1
    sub-float v0, p1, p0

    .line 2
    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 4
    .line 5
    mul-float/2addr v0, v1

    .line 6
    mul-float/2addr p1, v1

    .line 7
    sub-float/2addr p2, p1

    .line 8
    add-float/2addr p2, p0

    .line 9
    mul-float/2addr p2, p3

    .line 10
    add-float/2addr p2, v0

    .line 11
    mul-float/2addr p2, p3

    .line 12
    add-float/2addr p2, p0

    .line 13
    return p2
.end method

.method private static final evaluateX(Landroidx/compose/ui/graphics/PathSegment;F)F
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getType()Landroidx/compose/ui/graphics/PathSegment$Type;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/BezierKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eq p0, v1, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    if-eq p0, v1, :cond_2

    .line 23
    .line 24
    const/4 v3, 0x3

    .line 25
    const/4 v4, 0x4

    .line 26
    if-eq p0, v3, :cond_1

    .line 27
    .line 28
    if-eq p0, v4, :cond_0

    .line 29
    .line 30
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 31
    .line 32
    return p0

    .line 33
    :cond_0
    aget p0, v0, v2

    .line 34
    .line 35
    aget v1, v0, v1

    .line 36
    .line 37
    aget v2, v0, v4

    .line 38
    .line 39
    const/4 v3, 0x6

    .line 40
    aget v0, v0, v3

    .line 41
    .line 42
    invoke-static {p0, v1, v2, v0, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateCubic(FFFFF)F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_1
    aget p0, v0, v2

    .line 48
    .line 49
    aget v1, v0, v1

    .line 50
    .line 51
    aget v0, v0, v4

    .line 52
    .line 53
    invoke-static {p0, v1, v0, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateQuadratic(FFFF)F

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_2
    aget p0, v0, v2

    .line 59
    .line 60
    aget v0, v0, v1

    .line 61
    .line 62
    invoke-static {p0, v0, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateLine(FFF)F

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_3
    aget p0, v0, v2

    .line 68
    .line 69
    return p0
.end method

.method public static final evaluateY(Landroidx/compose/ui/graphics/PathSegment;F)F
    .locals 5
    .annotation build Landroidx/annotation/RestrictTo;
        value = {
            .enum Landroidx/annotation/RestrictTo$Scope;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/RestrictTo$Scope;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getType()Landroidx/compose/ui/graphics/PathSegment$Type;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/BezierKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq p0, v1, :cond_3

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    const/4 v3, 0x3

    .line 22
    if-eq p0, v2, :cond_2

    .line 23
    .line 24
    const/4 v2, 0x5

    .line 25
    if-eq p0, v3, :cond_1

    .line 26
    .line 27
    const/4 v4, 0x4

    .line 28
    if-eq p0, v4, :cond_0

    .line 29
    .line 30
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 31
    .line 32
    return p0

    .line 33
    :cond_0
    aget p0, v0, v1

    .line 34
    .line 35
    aget v1, v0, v3

    .line 36
    .line 37
    aget v2, v0, v2

    .line 38
    .line 39
    const/4 v3, 0x7

    .line 40
    aget v0, v0, v3

    .line 41
    .line 42
    invoke-static {p0, v1, v2, v0, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateCubic(FFFFF)F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_1
    aget p0, v0, v1

    .line 48
    .line 49
    aget v1, v0, v3

    .line 50
    .line 51
    aget v0, v0, v2

    .line 52
    .line 53
    invoke-static {p0, v1, v0, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateQuadratic(FFFF)F

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_2
    aget p0, v0, v1

    .line 59
    .line 60
    aget v0, v0, v3

    .line 61
    .line 62
    invoke-static {p0, v0, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateLine(FFF)F

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_3
    aget p0, v0, v1

    .line 68
    .line 69
    return p0
.end method

.method private static final findCubicExtremaY([F[F)I
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    aget v0, p0, v0

    .line 3
    .line 4
    const/4 v1, 0x3

    .line 5
    aget v1, p0, v1

    .line 6
    .line 7
    const/4 v2, 0x5

    .line 8
    aget v2, p0, v2

    .line 9
    .line 10
    const/4 v3, 0x7

    .line 11
    aget p0, p0, v3

    .line 12
    .line 13
    sub-float/2addr p0, v0

    .line 14
    const/high16 v3, 0x40400000    # 3.0f

    .line 15
    .line 16
    invoke-static {v1, v2, v3, p0}, La5/a;->a(FFFF)F

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    sub-float v3, v0, v1

    .line 21
    .line 22
    sub-float/2addr v3, v1

    .line 23
    sub-float/2addr v3, v2

    .line 24
    const/high16 v2, 0x40000000    # 2.0f

    .line 25
    .line 26
    mul-float/2addr v3, v2

    .line 27
    sub-float/2addr v1, v0

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {p0, v3, v1, p1, v0}, Landroidx/compose/ui/graphics/BezierKt;->findQuadraticRoots(FFF[FI)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method private static final findDerivativeRoots(Landroidx/compose/ui/graphics/PathSegment;Z[FI)I
    .locals 4

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getType()Landroidx/compose/ui/graphics/PathSegment$Type;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/BezierKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p0, v1, p0

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    const/4 v2, 0x4

    .line 21
    if-eq p0, v1, :cond_1

    .line 22
    .line 23
    if-eq p0, v2, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_0
    add-int/lit8 p0, p1, 0x2

    .line 28
    .line 29
    aget p0, v0, p0

    .line 30
    .line 31
    aget v1, v0, p1

    .line 32
    .line 33
    sub-float v1, p0, v1

    .line 34
    .line 35
    const/high16 v2, 0x40400000    # 3.0f

    .line 36
    .line 37
    mul-float/2addr v1, v2

    .line 38
    add-int/lit8 v3, p1, 0x4

    .line 39
    .line 40
    aget v3, v0, v3

    .line 41
    .line 42
    sub-float p0, v3, p0

    .line 43
    .line 44
    mul-float/2addr p0, v2

    .line 45
    add-int/lit8 p1, p1, 0x6

    .line 46
    .line 47
    aget p1, v0, p1

    .line 48
    .line 49
    sub-float/2addr p1, v3

    .line 50
    mul-float/2addr p1, v2

    .line 51
    invoke-static {v1, p0, p1, p2, p3}, Landroidx/compose/ui/graphics/BezierKt;->findQuadraticRoots(FFF[FI)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    sub-float v1, p0, v1

    .line 56
    .line 57
    const/high16 v2, 0x40000000    # 2.0f

    .line 58
    .line 59
    mul-float/2addr v1, v2

    .line 60
    sub-float/2addr p1, p0

    .line 61
    mul-float/2addr p1, v2

    .line 62
    add-int/2addr p3, v0

    .line 63
    neg-float p0, v1

    .line 64
    sub-float/2addr p1, v1

    .line 65
    div-float/2addr p0, p1

    .line 66
    invoke-static {p0, p2, p3}, Landroidx/compose/ui/graphics/BezierKt;->access$writeValidRootInUnitRange(F[FI)I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    add-int/2addr p0, v0

    .line 71
    return p0

    .line 72
    :cond_1
    const/4 p0, 0x2

    .line 73
    int-to-float p0, p0

    .line 74
    add-int/lit8 v1, p1, 0x2

    .line 75
    .line 76
    aget v1, v0, v1

    .line 77
    .line 78
    aget v3, v0, p1

    .line 79
    .line 80
    sub-float v3, v1, v3

    .line 81
    .line 82
    mul-float/2addr v3, p0

    .line 83
    add-int/2addr p1, v2

    .line 84
    aget p1, v0, p1

    .line 85
    .line 86
    sub-float/2addr p1, v1

    .line 87
    mul-float/2addr p1, p0

    .line 88
    neg-float p0, v3

    .line 89
    sub-float/2addr p1, v3

    .line 90
    div-float/2addr p0, p1

    .line 91
    invoke-static {p0, p2, p3}, Landroidx/compose/ui/graphics/BezierKt;->access$writeValidRootInUnitRange(F[FI)I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    return p0
.end method

.method public static final findFirstCubicRoot(FFFF)F
    .locals 21
    .annotation build Landroidx/annotation/RestrictTo;
        value = {
            .enum Landroidx/annotation/RestrictTo$Scope;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/RestrictTo$Scope;
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    float-to-double v3, v0

    .line 8
    float-to-double v5, v1

    .line 9
    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 10
    .line 11
    mul-double/2addr v5, v7

    .line 12
    sub-double v5, v3, v5

    .line 13
    .line 14
    float-to-double v9, v2

    .line 15
    add-double/2addr v5, v9

    .line 16
    const-wide/high16 v9, 0x4008000000000000L    # 3.0

    .line 17
    .line 18
    mul-double/2addr v5, v9

    .line 19
    sub-float v11, v1, v0

    .line 20
    .line 21
    float-to-double v11, v11

    .line 22
    mul-double/2addr v11, v9

    .line 23
    neg-float v0, v0

    .line 24
    float-to-double v13, v0

    .line 25
    sub-float v0, v1, v2

    .line 26
    .line 27
    float-to-double v0, v0

    .line 28
    mul-double/2addr v0, v9

    .line 29
    add-double/2addr v0, v13

    .line 30
    move/from16 v2, p3

    .line 31
    .line 32
    float-to-double v13, v2

    .line 33
    add-double/2addr v0, v13

    .line 34
    const-wide/16 v13, 0x0

    .line 35
    .line 36
    sub-double v15, v0, v13

    .line 37
    .line 38
    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(D)D

    .line 39
    .line 40
    .line 41
    move-result-wide v15

    .line 42
    const-wide v17, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    cmpg-double v2, v15, v17

    .line 48
    .line 49
    const v15, 0x358cedba    # 1.05E-6f

    .line 50
    .line 51
    .line 52
    const/high16 v16, 0x3f800000    # 1.0f

    .line 53
    .line 54
    const/16 v19, 0x0

    .line 55
    .line 56
    const/high16 v20, 0x7fc00000    # Float.NaN

    .line 57
    .line 58
    if-gez v2, :cond_c

    .line 59
    .line 60
    sub-double v0, v5, v13

    .line 61
    .line 62
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    cmpg-double v0, v0, v17

    .line 67
    .line 68
    if-gez v0, :cond_4

    .line 69
    .line 70
    sub-double v0, v11, v13

    .line 71
    .line 72
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 73
    .line 74
    .line 75
    move-result-wide v0

    .line 76
    cmpg-double v0, v0, v17

    .line 77
    .line 78
    if-gez v0, :cond_0

    .line 79
    .line 80
    return v20

    .line 81
    :cond_0
    neg-double v0, v3

    .line 82
    div-double/2addr v0, v11

    .line 83
    double-to-float v0, v0

    .line 84
    cmpg-float v1, v0, v19

    .line 85
    .line 86
    if-gez v1, :cond_1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    move/from16 v19, v0

    .line 90
    .line 91
    :goto_0
    cmpl-float v1, v19, v16

    .line 92
    .line 93
    if-lez v1, :cond_2

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move/from16 v16, v19

    .line 97
    .line 98
    :goto_1
    sub-float v0, v16, v0

    .line 99
    .line 100
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    cmpl-float v0, v0, v15

    .line 105
    .line 106
    if-lez v0, :cond_3

    .line 107
    .line 108
    return v20

    .line 109
    :cond_3
    return v16

    .line 110
    :cond_4
    mul-double v0, v11, v11

    .line 111
    .line 112
    const-wide/high16 v9, 0x4010000000000000L    # 4.0

    .line 113
    .line 114
    mul-double/2addr v9, v5

    .line 115
    mul-double/2addr v9, v3

    .line 116
    sub-double/2addr v0, v9

    .line 117
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 118
    .line 119
    .line 120
    move-result-wide v0

    .line 121
    mul-double/2addr v5, v7

    .line 122
    sub-double v2, v0, v11

    .line 123
    .line 124
    div-double/2addr v2, v5

    .line 125
    double-to-float v2, v2

    .line 126
    cmpg-float v3, v2, v19

    .line 127
    .line 128
    if-gez v3, :cond_5

    .line 129
    .line 130
    move/from16 v3, v19

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_5
    move v3, v2

    .line 134
    :goto_2
    cmpl-float v4, v3, v16

    .line 135
    .line 136
    if-lez v4, :cond_6

    .line 137
    .line 138
    move/from16 v3, v16

    .line 139
    .line 140
    :cond_6
    sub-float v2, v3, v2

    .line 141
    .line 142
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    cmpl-float v2, v2, v15

    .line 147
    .line 148
    if-lez v2, :cond_7

    .line 149
    .line 150
    move/from16 v3, v20

    .line 151
    .line 152
    :cond_7
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_8

    .line 157
    .line 158
    return v3

    .line 159
    :cond_8
    neg-double v2, v11

    .line 160
    sub-double/2addr v2, v0

    .line 161
    div-double/2addr v2, v5

    .line 162
    double-to-float v0, v2

    .line 163
    cmpg-float v1, v0, v19

    .line 164
    .line 165
    if-gez v1, :cond_9

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_9
    move/from16 v19, v0

    .line 169
    .line 170
    :goto_3
    cmpl-float v1, v19, v16

    .line 171
    .line 172
    if-lez v1, :cond_a

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_a
    move/from16 v16, v19

    .line 176
    .line 177
    :goto_4
    sub-float v0, v16, v0

    .line 178
    .line 179
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    cmpl-float v0, v0, v15

    .line 184
    .line 185
    if-lez v0, :cond_b

    .line 186
    .line 187
    return v20

    .line 188
    :cond_b
    return v16

    .line 189
    :cond_c
    div-double/2addr v5, v0

    .line 190
    div-double/2addr v11, v0

    .line 191
    div-double/2addr v3, v0

    .line 192
    mul-double v0, v11, v9

    .line 193
    .line 194
    mul-double v17, v5, v5

    .line 195
    .line 196
    sub-double v0, v0, v17

    .line 197
    .line 198
    const-wide/high16 v17, 0x4022000000000000L    # 9.0

    .line 199
    .line 200
    div-double v0, v0, v17

    .line 201
    .line 202
    mul-double/2addr v7, v5

    .line 203
    mul-double/2addr v7, v5

    .line 204
    mul-double/2addr v7, v5

    .line 205
    mul-double v17, v17, v5

    .line 206
    .line 207
    mul-double v17, v17, v11

    .line 208
    .line 209
    sub-double v7, v7, v17

    .line 210
    .line 211
    const-wide/high16 v11, 0x403b000000000000L    # 27.0

    .line 212
    .line 213
    mul-double/2addr v3, v11

    .line 214
    add-double/2addr v3, v7

    .line 215
    const-wide/high16 v7, 0x404b000000000000L    # 54.0

    .line 216
    .line 217
    div-double/2addr v3, v7

    .line 218
    mul-double v7, v3, v3

    .line 219
    .line 220
    mul-double v11, v0, v0

    .line 221
    .line 222
    mul-double/2addr v11, v0

    .line 223
    add-double/2addr v7, v11

    .line 224
    div-double/2addr v5, v9

    .line 225
    cmpg-double v0, v7, v13

    .line 226
    .line 227
    const/high16 v1, 0x40000000    # 2.0f

    .line 228
    .line 229
    if-gez v0, :cond_1a

    .line 230
    .line 231
    neg-double v7, v11

    .line 232
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 233
    .line 234
    .line 235
    move-result-wide v7

    .line 236
    neg-double v2, v3

    .line 237
    div-double/2addr v2, v7

    .line 238
    const-wide/high16 v11, -0x4010000000000000L    # -1.0

    .line 239
    .line 240
    cmpg-double v0, v2, v11

    .line 241
    .line 242
    if-gez v0, :cond_d

    .line 243
    .line 244
    move-wide v2, v11

    .line 245
    :cond_d
    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    .line 246
    .line 247
    cmpl-double v0, v2, v11

    .line 248
    .line 249
    if-lez v0, :cond_e

    .line 250
    .line 251
    move-wide v2, v11

    .line 252
    :cond_e
    invoke-static {v2, v3}, Ljava/lang/Math;->acos(D)D

    .line 253
    .line 254
    .line 255
    move-result-wide v2

    .line 256
    double-to-float v0, v7

    .line 257
    invoke-static {v0}, Landroidx/compose/ui/util/MathHelpersKt;->fastCbrt(F)F

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    mul-float/2addr v0, v1

    .line 262
    float-to-double v0, v0

    .line 263
    div-double v7, v2, v9

    .line 264
    .line 265
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 266
    .line 267
    .line 268
    move-result-wide v7

    .line 269
    mul-double/2addr v7, v0

    .line 270
    sub-double/2addr v7, v5

    .line 271
    double-to-float v4, v7

    .line 272
    cmpg-float v7, v4, v19

    .line 273
    .line 274
    if-gez v7, :cond_f

    .line 275
    .line 276
    move/from16 v7, v19

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_f
    move v7, v4

    .line 280
    :goto_5
    cmpl-float v8, v7, v16

    .line 281
    .line 282
    if-lez v8, :cond_10

    .line 283
    .line 284
    move/from16 v7, v16

    .line 285
    .line 286
    :cond_10
    sub-float v4, v7, v4

    .line 287
    .line 288
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 289
    .line 290
    .line 291
    move-result v4

    .line 292
    cmpl-float v4, v4, v15

    .line 293
    .line 294
    if-lez v4, :cond_11

    .line 295
    .line 296
    move/from16 v7, v20

    .line 297
    .line 298
    :cond_11
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    if-nez v4, :cond_12

    .line 303
    .line 304
    return v7

    .line 305
    :cond_12
    const-wide v7, 0x401921fb54442d18L    # 6.283185307179586

    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    add-double/2addr v7, v2

    .line 311
    div-double/2addr v7, v9

    .line 312
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 313
    .line 314
    .line 315
    move-result-wide v7

    .line 316
    mul-double/2addr v7, v0

    .line 317
    sub-double/2addr v7, v5

    .line 318
    double-to-float v4, v7

    .line 319
    cmpg-float v7, v4, v19

    .line 320
    .line 321
    if-gez v7, :cond_13

    .line 322
    .line 323
    move/from16 v7, v19

    .line 324
    .line 325
    goto :goto_6

    .line 326
    :cond_13
    move v7, v4

    .line 327
    :goto_6
    cmpl-float v8, v7, v16

    .line 328
    .line 329
    if-lez v8, :cond_14

    .line 330
    .line 331
    move/from16 v7, v16

    .line 332
    .line 333
    :cond_14
    sub-float v4, v7, v4

    .line 334
    .line 335
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    cmpl-float v4, v4, v15

    .line 340
    .line 341
    if-lez v4, :cond_15

    .line 342
    .line 343
    move/from16 v7, v20

    .line 344
    .line 345
    :cond_15
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 346
    .line 347
    .line 348
    move-result v4

    .line 349
    if-nez v4, :cond_16

    .line 350
    .line 351
    return v7

    .line 352
    :cond_16
    const-wide v7, 0x402921fb54442d18L    # 12.566370614359172

    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    add-double/2addr v2, v7

    .line 358
    div-double/2addr v2, v9

    .line 359
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 360
    .line 361
    .line 362
    move-result-wide v2

    .line 363
    mul-double/2addr v2, v0

    .line 364
    sub-double/2addr v2, v5

    .line 365
    double-to-float v0, v2

    .line 366
    cmpg-float v1, v0, v19

    .line 367
    .line 368
    if-gez v1, :cond_17

    .line 369
    .line 370
    goto :goto_7

    .line 371
    :cond_17
    move/from16 v19, v0

    .line 372
    .line 373
    :goto_7
    cmpl-float v1, v19, v16

    .line 374
    .line 375
    if-lez v1, :cond_18

    .line 376
    .line 377
    goto :goto_8

    .line 378
    :cond_18
    move/from16 v16, v19

    .line 379
    .line 380
    :goto_8
    sub-float v0, v16, v0

    .line 381
    .line 382
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 383
    .line 384
    .line 385
    move-result v0

    .line 386
    cmpl-float v0, v0, v15

    .line 387
    .line 388
    if-lez v0, :cond_19

    .line 389
    .line 390
    return v20

    .line 391
    :cond_19
    return v16

    .line 392
    :cond_1a
    if-nez v0, :cond_22

    .line 393
    .line 394
    double-to-float v0, v3

    .line 395
    invoke-static {v0}, Landroidx/compose/ui/util/MathHelpersKt;->fastCbrt(F)F

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    neg-float v0, v0

    .line 400
    mul-float/2addr v1, v0

    .line 401
    double-to-float v2, v5

    .line 402
    sub-float/2addr v1, v2

    .line 403
    cmpg-float v3, v1, v19

    .line 404
    .line 405
    if-gez v3, :cond_1b

    .line 406
    .line 407
    move/from16 v3, v19

    .line 408
    .line 409
    goto :goto_9

    .line 410
    :cond_1b
    move v3, v1

    .line 411
    :goto_9
    cmpl-float v4, v3, v16

    .line 412
    .line 413
    if-lez v4, :cond_1c

    .line 414
    .line 415
    move/from16 v3, v16

    .line 416
    .line 417
    :cond_1c
    sub-float v1, v3, v1

    .line 418
    .line 419
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    cmpl-float v1, v1, v15

    .line 424
    .line 425
    if-lez v1, :cond_1d

    .line 426
    .line 427
    move/from16 v3, v20

    .line 428
    .line 429
    :cond_1d
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    if-nez v1, :cond_1e

    .line 434
    .line 435
    return v3

    .line 436
    :cond_1e
    neg-float v0, v0

    .line 437
    sub-float/2addr v0, v2

    .line 438
    cmpg-float v1, v0, v19

    .line 439
    .line 440
    if-gez v1, :cond_1f

    .line 441
    .line 442
    goto :goto_a

    .line 443
    :cond_1f
    move/from16 v19, v0

    .line 444
    .line 445
    :goto_a
    cmpl-float v1, v19, v16

    .line 446
    .line 447
    if-lez v1, :cond_20

    .line 448
    .line 449
    goto :goto_b

    .line 450
    :cond_20
    move/from16 v16, v19

    .line 451
    .line 452
    :goto_b
    sub-float v0, v16, v0

    .line 453
    .line 454
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    cmpl-float v0, v0, v15

    .line 459
    .line 460
    if-lez v0, :cond_21

    .line 461
    .line 462
    return v20

    .line 463
    :cond_21
    return v16

    .line 464
    :cond_22
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 465
    .line 466
    .line 467
    move-result-wide v0

    .line 468
    neg-double v7, v3

    .line 469
    add-double/2addr v7, v0

    .line 470
    double-to-float v2, v7

    .line 471
    invoke-static {v2}, Landroidx/compose/ui/util/MathHelpersKt;->fastCbrt(F)F

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    add-double/2addr v3, v0

    .line 476
    double-to-float v0, v3

    .line 477
    invoke-static {v0}, Landroidx/compose/ui/util/MathHelpersKt;->fastCbrt(F)F

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    sub-float/2addr v2, v0

    .line 482
    float-to-double v0, v2

    .line 483
    sub-double/2addr v0, v5

    .line 484
    double-to-float v0, v0

    .line 485
    cmpg-float v1, v0, v19

    .line 486
    .line 487
    if-gez v1, :cond_23

    .line 488
    .line 489
    goto :goto_c

    .line 490
    :cond_23
    move/from16 v19, v0

    .line 491
    .line 492
    :goto_c
    cmpl-float v1, v19, v16

    .line 493
    .line 494
    if-lez v1, :cond_24

    .line 495
    .line 496
    goto :goto_d

    .line 497
    :cond_24
    move/from16 v16, v19

    .line 498
    .line 499
    :goto_d
    sub-float v0, v16, v0

    .line 500
    .line 501
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 502
    .line 503
    .line 504
    move-result v0

    .line 505
    cmpl-float v0, v0, v15

    .line 506
    .line 507
    if-lez v0, :cond_25

    .line 508
    .line 509
    return v20

    .line 510
    :cond_25
    return v16
.end method

.method private static final findFirstLineRoot(FF)F
    .locals 2

    .line 1
    neg-float v0, p0

    .line 2
    sub-float/2addr p1, p0

    .line 3
    div-float/2addr v0, p1

    .line 4
    const/4 p0, 0x0

    .line 5
    cmpg-float p1, v0, p0

    .line 6
    .line 7
    if-gez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p0, v0

    .line 11
    :goto_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 12
    .line 13
    cmpl-float v1, p0, p1

    .line 14
    .line 15
    if-lez v1, :cond_1

    .line 16
    .line 17
    move p0, p1

    .line 18
    :cond_1
    sub-float p1, p0, v0

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const v0, 0x358cedba    # 1.05E-6f

    .line 25
    .line 26
    .line 27
    cmpl-float p1, p1, v0

    .line 28
    .line 29
    if-lez p1, :cond_2

    .line 30
    .line 31
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 32
    .line 33
    :cond_2
    return p0
.end method

.method private static final findFirstQuadraticRoot(FFF)F
    .locals 17

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    move/from16 v2, p1

    .line 5
    .line 6
    float-to-double v2, v2

    .line 7
    move/from16 v4, p2

    .line 8
    .line 9
    float-to-double v4, v4

    .line 10
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 11
    .line 12
    mul-double v8, v2, v6

    .line 13
    .line 14
    sub-double v10, v0, v8

    .line 15
    .line 16
    add-double/2addr v10, v4

    .line 17
    const-wide/16 v12, 0x0

    .line 18
    .line 19
    cmpg-double v12, v10, v12

    .line 20
    .line 21
    const v13, 0x358cedba    # 1.05E-6f

    .line 22
    .line 23
    .line 24
    const/high16 v14, 0x3f800000    # 1.0f

    .line 25
    .line 26
    const/4 v15, 0x0

    .line 27
    const/high16 v16, 0x7fc00000    # Float.NaN

    .line 28
    .line 29
    if-nez v12, :cond_4

    .line 30
    .line 31
    cmpg-double v0, v2, v4

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    return v16

    .line 36
    :cond_0
    sub-double v0, v8, v4

    .line 37
    .line 38
    mul-double/2addr v4, v6

    .line 39
    sub-double/2addr v8, v4

    .line 40
    div-double/2addr v0, v8

    .line 41
    double-to-float v0, v0

    .line 42
    cmpg-float v1, v0, v15

    .line 43
    .line 44
    if-gez v1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v15, v0

    .line 48
    :goto_0
    cmpl-float v1, v15, v14

    .line 49
    .line 50
    if-lez v1, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move v14, v15

    .line 54
    :goto_1
    sub-float v0, v14, v0

    .line 55
    .line 56
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    cmpl-float v0, v0, v13

    .line 61
    .line 62
    if-lez v0, :cond_3

    .line 63
    .line 64
    return v16

    .line 65
    :cond_3
    return v14

    .line 66
    :cond_4
    mul-double v6, v2, v2

    .line 67
    .line 68
    mul-double/2addr v4, v0

    .line 69
    sub-double/2addr v6, v4

    .line 70
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 71
    .line 72
    .line 73
    move-result-wide v4

    .line 74
    neg-double v4, v4

    .line 75
    neg-double v0, v0

    .line 76
    add-double/2addr v0, v2

    .line 77
    add-double v2, v4, v0

    .line 78
    .line 79
    neg-double v2, v2

    .line 80
    div-double/2addr v2, v10

    .line 81
    double-to-float v2, v2

    .line 82
    cmpg-float v3, v2, v15

    .line 83
    .line 84
    if-gez v3, :cond_5

    .line 85
    .line 86
    move v3, v15

    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move v3, v2

    .line 89
    :goto_2
    cmpl-float v6, v3, v14

    .line 90
    .line 91
    if-lez v6, :cond_6

    .line 92
    .line 93
    move v3, v14

    .line 94
    :cond_6
    sub-float v2, v3, v2

    .line 95
    .line 96
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    cmpl-float v2, v2, v13

    .line 101
    .line 102
    if-lez v2, :cond_7

    .line 103
    .line 104
    move/from16 v3, v16

    .line 105
    .line 106
    :cond_7
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-nez v2, :cond_8

    .line 111
    .line 112
    return v3

    .line 113
    :cond_8
    sub-double/2addr v4, v0

    .line 114
    div-double/2addr v4, v10

    .line 115
    double-to-float v0, v4

    .line 116
    cmpg-float v1, v0, v15

    .line 117
    .line 118
    if-gez v1, :cond_9

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_9
    move v15, v0

    .line 122
    :goto_3
    cmpl-float v1, v15, v14

    .line 123
    .line 124
    if-lez v1, :cond_a

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_a
    move v14, v15

    .line 128
    :goto_4
    sub-float v0, v14, v0

    .line 129
    .line 130
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    cmpl-float v0, v0, v13

    .line 135
    .line 136
    if-lez v0, :cond_b

    .line 137
    .line 138
    return v16

    .line 139
    :cond_b
    return v14
.end method

.method public static final findFirstRoot(Landroidx/compose/ui/graphics/PathSegment;F)F
    .locals 5
    .annotation build Landroidx/annotation/RestrictTo;
        value = {
            .enum Landroidx/annotation/RestrictTo$Scope;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/RestrictTo$Scope;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getType()Landroidx/compose/ui/graphics/PathSegment$Type;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/BezierKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 16
    .line 17
    const/4 v1, 0x4

    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x0

    .line 20
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 21
    .line 22
    packed-switch p0, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    new-instance p0, Ld9/o;

    .line 26
    .line 27
    invoke-direct {p0}, Ld9/o;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :pswitch_0
    return v4

    .line 32
    :pswitch_1
    aget p0, v0, v3

    .line 33
    .line 34
    sub-float/2addr p0, p1

    .line 35
    aget v2, v0, v2

    .line 36
    .line 37
    sub-float/2addr v2, p1

    .line 38
    aget v1, v0, v1

    .line 39
    .line 40
    sub-float/2addr v1, p1

    .line 41
    const/4 v3, 0x6

    .line 42
    aget v0, v0, v3

    .line 43
    .line 44
    sub-float/2addr v0, p1

    .line 45
    invoke-static {p0, v2, v1, v0}, Landroidx/compose/ui/graphics/BezierKt;->findFirstCubicRoot(FFFF)F

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :pswitch_2
    aget p0, v0, v3

    .line 51
    .line 52
    sub-float/2addr p0, p1

    .line 53
    aget v2, v0, v2

    .line 54
    .line 55
    sub-float/2addr v2, p1

    .line 56
    aget v0, v0, v1

    .line 57
    .line 58
    sub-float/2addr v0, p1

    .line 59
    invoke-static {p0, v2, v0}, Landroidx/compose/ui/graphics/BezierKt;->findFirstQuadraticRoot(FFF)F

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :pswitch_3
    aget p0, v0, v3

    .line 65
    .line 66
    sub-float/2addr p0, p1

    .line 67
    aget v0, v0, v2

    .line 68
    .line 69
    sub-float/2addr v0, p1

    .line 70
    neg-float p1, p0

    .line 71
    sub-float/2addr v0, p0

    .line 72
    div-float/2addr p1, v0

    .line 73
    const/4 p0, 0x0

    .line 74
    cmpg-float v0, p1, p0

    .line 75
    .line 76
    if-gez v0, :cond_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move p0, p1

    .line 80
    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 81
    .line 82
    cmpl-float v1, p0, v0

    .line 83
    .line 84
    if-lez v1, :cond_1

    .line 85
    .line 86
    move p0, v0

    .line 87
    :cond_1
    sub-float p1, p0, p1

    .line 88
    .line 89
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    const v0, 0x358cedba    # 1.05E-6f

    .line 94
    .line 95
    .line 96
    cmpl-float p1, p1, v0

    .line 97
    .line 98
    if-lez p1, :cond_2

    .line 99
    .line 100
    return v4

    .line 101
    :cond_2
    return p0

    .line 102
    :pswitch_4
    return v4

    .line 103
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private static final findLineRoot(FF[FI)I
    .locals 1

    .line 1
    neg-float v0, p0

    .line 2
    sub-float/2addr p1, p0

    .line 3
    div-float/2addr v0, p1

    .line 4
    invoke-static {v0, p2, p3}, Landroidx/compose/ui/graphics/BezierKt;->access$writeValidRootInUnitRange(F[FI)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static synthetic findLineRoot$default(FF[FIILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x8

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    neg-float p4, p0

    .line 7
    sub-float/2addr p1, p0

    .line 8
    div-float/2addr p4, p1

    .line 9
    invoke-static {p4, p2, p3}, Landroidx/compose/ui/graphics/BezierKt;->access$writeValidRootInUnitRange(F[FI)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private static final findQuadraticRoots(FFF[FI)I
    .locals 17

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move/from16 v1, p0

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    float-to-double v3, v1

    .line 8
    move/from16 v1, p1

    .line 9
    .line 10
    float-to-double v5, v1

    .line 11
    move/from16 v1, p2

    .line 12
    .line 13
    float-to-double v7, v1

    .line 14
    const-wide/high16 v9, 0x4000000000000000L    # 2.0

    .line 15
    .line 16
    mul-double v11, v5, v9

    .line 17
    .line 18
    sub-double v13, v3, v11

    .line 19
    .line 20
    add-double/2addr v13, v7

    .line 21
    const-wide/16 v15, 0x0

    .line 22
    .line 23
    cmpg-double v1, v13, v15

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    cmpg-double v1, v5, v7

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    return v0

    .line 33
    :cond_0
    sub-double v3, v11, v7

    .line 34
    .line 35
    mul-double/2addr v7, v9

    .line 36
    sub-double/2addr v11, v7

    .line 37
    div-double/2addr v3, v11

    .line 38
    double-to-float v1, v3

    .line 39
    invoke-static {v1, v0, v2}, Landroidx/compose/ui/graphics/BezierKt;->writeValidRootInUnitRange(F[FI)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    return v0

    .line 44
    :cond_1
    mul-double v9, v5, v5

    .line 45
    .line 46
    mul-double/2addr v7, v3

    .line 47
    sub-double/2addr v9, v7

    .line 48
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 49
    .line 50
    .line 51
    move-result-wide v7

    .line 52
    neg-double v7, v7

    .line 53
    neg-double v3, v3

    .line 54
    add-double/2addr v3, v5

    .line 55
    add-double v5, v7, v3

    .line 56
    .line 57
    neg-double v5, v5

    .line 58
    div-double/2addr v5, v13

    .line 59
    double-to-float v1, v5

    .line 60
    invoke-static {v1, v0, v2}, Landroidx/compose/ui/graphics/BezierKt;->writeValidRootInUnitRange(F[FI)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    sub-double/2addr v7, v3

    .line 65
    div-double/2addr v7, v13

    .line 66
    double-to-float v3, v7

    .line 67
    add-int v4, v2, v1

    .line 68
    .line 69
    invoke-static {v3, v0, v4}, Landroidx/compose/ui/graphics/BezierKt;->writeValidRootInUnitRange(F[FI)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    add-int/2addr v1, v3

    .line 74
    const/4 v3, 0x1

    .line 75
    if-le v1, v3, :cond_3

    .line 76
    .line 77
    aget v3, v0, v2

    .line 78
    .line 79
    add-int/lit8 v4, v2, 0x1

    .line 80
    .line 81
    aget v5, v0, v4

    .line 82
    .line 83
    cmpl-float v6, v3, v5

    .line 84
    .line 85
    if-lez v6, :cond_2

    .line 86
    .line 87
    aput v5, v0, v2

    .line 88
    .line 89
    aput v3, v0, v4

    .line 90
    .line 91
    return v1

    .line 92
    :cond_2
    cmpg-float v0, v3, v5

    .line 93
    .line 94
    if-nez v0, :cond_3

    .line 95
    .line 96
    add-int/lit8 v1, v1, -0x1

    .line 97
    .line 98
    :cond_3
    return v1
.end method

.method public static synthetic findQuadraticRoots$default(FFF[FIILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x10

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/BezierKt;->findQuadraticRoots(FFF[FI)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static final getEndX(Landroidx/compose/ui/graphics/PathSegment;)F
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getType()Landroidx/compose/ui/graphics/PathSegment$Type;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/BezierKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p0, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    const/4 v2, 0x4

    .line 22
    if-eq p0, v1, :cond_0

    .line 23
    .line 24
    if-eq p0, v2, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x5

    .line 27
    if-eq p0, v1, :cond_0

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v1, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x6

    .line 34
    :cond_2
    :goto_0
    aget p0, v0, v1

    .line 35
    .line 36
    return p0
.end method

.method private static final getEndY(Landroidx/compose/ui/graphics/PathSegment;)F
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getType()Landroidx/compose/ui/graphics/PathSegment$Type;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/BezierKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v1, p0

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    const/4 v2, 0x3

    .line 19
    if-eq p0, v1, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    if-eq p0, v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    if-eq p0, v2, :cond_1

    .line 26
    .line 27
    if-eq p0, v1, :cond_0

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v2, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v2, 0x7

    .line 34
    :cond_2
    :goto_0
    aget p0, v0, v2

    .line 35
    .line 36
    return p0
.end method

.method private static final getStartX(Landroidx/compose/ui/graphics/PathSegment;)F
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget p0, p0, v0

    .line 7
    .line 8
    return p0
.end method

.method private static final getStartY(Landroidx/compose/ui/graphics/PathSegment;)F
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/PathSegment;->getPoints()[F

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    aget p0, p0, v0

    .line 7
    .line 8
    return p0
.end method

.method private static final isQuadraticMonotonic(FFF)Z
    .locals 0

    .line 1
    sub-float/2addr p0, p1

    .line 2
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    sub-float/2addr p1, p2

    .line 7
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    add-float/2addr p1, p0

    .line 12
    const/4 p0, 0x0

    .line 13
    cmpg-float p0, p1, p0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    move p0, p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    xor-int/2addr p0, p1

    .line 22
    return p0
.end method

.method public static final lineWinding([FFF)I
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, 0x0

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    return v2

    .line 7
    :cond_0
    aget v0, p0, v2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    aget v3, p0, v1

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    aget v4, p0, v4

    .line 14
    .line 15
    const/4 v5, 0x3

    .line 16
    aget p0, p0, v5

    .line 17
    .line 18
    sub-float v5, p0, v3

    .line 19
    .line 20
    cmpl-float v6, v3, p0

    .line 21
    .line 22
    if-lez v6, :cond_1

    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    move v6, v1

    .line 26
    move v1, v3

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v6, v1

    .line 29
    move v1, p0

    .line 30
    move p0, v3

    .line 31
    :goto_0
    cmpg-float p0, p2, p0

    .line 32
    .line 33
    if-ltz p0, :cond_5

    .line 34
    .line 35
    cmpl-float p0, p2, v1

    .line 36
    .line 37
    if-ltz p0, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    sub-float/2addr v4, v0

    .line 41
    sub-float/2addr p2, v3

    .line 42
    mul-float/2addr p2, v4

    .line 43
    sub-float/2addr p1, v0

    .line 44
    mul-float/2addr p1, v5

    .line 45
    sub-float/2addr p2, p1

    .line 46
    const/4 p0, 0x0

    .line 47
    cmpg-float p0, p2, p0

    .line 48
    .line 49
    if-nez p0, :cond_3

    .line 50
    .line 51
    return v2

    .line 52
    :cond_3
    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    float-to-int p0, p0

    .line 57
    if-ne p0, v6, :cond_4

    .line 58
    .line 59
    return v2

    .line 60
    :cond_4
    return v6

    .line 61
    :cond_5
    :goto_1
    return v2
.end method

.method private static final monotonicCubicWinding([FIFF)I
    .locals 10

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    aget v1, p0, v0

    .line 4
    .line 5
    add-int/lit8 v2, p1, 0x7

    .line 6
    .line 7
    aget v3, p0, v2

    .line 8
    .line 9
    cmpl-float v4, v1, v3

    .line 10
    .line 11
    if-lez v4, :cond_0

    .line 12
    .line 13
    const/4 v4, -0x1

    .line 14
    move v9, v3

    .line 15
    move v3, v1

    .line 16
    move v1, v9

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v4, 0x1

    .line 19
    :goto_0
    cmpg-float v1, p3, v1

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    if-ltz v1, :cond_7

    .line 23
    .line 24
    cmpl-float v1, p3, v3

    .line 25
    .line 26
    if-ltz v1, :cond_1

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_1
    aget v1, p0, p1

    .line 30
    .line 31
    add-int/lit8 v3, p1, 0x2

    .line 32
    .line 33
    aget v3, p0, v3

    .line 34
    .line 35
    add-int/lit8 v6, p1, 0x4

    .line 36
    .line 37
    aget v6, p0, v6

    .line 38
    .line 39
    add-int/lit8 v7, p1, 0x6

    .line 40
    .line 41
    aget v7, p0, v7

    .line 42
    .line 43
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    invoke-static {v3, v8}, Ljava/lang/Math;->min(FF)F

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    invoke-static {v1, v8}, Ljava/lang/Math;->min(FF)F

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    cmpg-float v8, p2, v8

    .line 56
    .line 57
    if-gez v8, :cond_2

    .line 58
    .line 59
    return v5

    .line 60
    :cond_2
    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    invoke-static {v3, v8}, Ljava/lang/Math;->max(FF)F

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    invoke-static {v1, v8}, Ljava/lang/Math;->max(FF)F

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    cmpl-float v8, p2, v8

    .line 73
    .line 74
    if-lez v8, :cond_3

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    aget v0, p0, v0

    .line 78
    .line 79
    add-int/lit8 v8, p1, 0x3

    .line 80
    .line 81
    aget v8, p0, v8

    .line 82
    .line 83
    add-int/lit8 p1, p1, 0x5

    .line 84
    .line 85
    aget p1, p0, p1

    .line 86
    .line 87
    aget p0, p0, v2

    .line 88
    .line 89
    sub-float/2addr v0, p3

    .line 90
    sub-float/2addr v8, p3

    .line 91
    sub-float/2addr p1, p3

    .line 92
    sub-float v2, p0, p3

    .line 93
    .line 94
    invoke-static {v0, v8, p1, v2}, Landroidx/compose/ui/graphics/BezierKt;->findFirstCubicRoot(FFFF)F

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    return v5

    .line 105
    :cond_4
    invoke-static {v1, v3, v6, v7, p1}, Landroidx/compose/ui/graphics/BezierKt;->evaluateCubic(FFFFF)F

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    sub-float v0, p1, p2

    .line 110
    .line 111
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    const v1, 0x358cedba    # 1.05E-6f

    .line 116
    .line 117
    .line 118
    cmpg-float v0, v0, v1

    .line 119
    .line 120
    if-gez v0, :cond_6

    .line 121
    .line 122
    cmpg-float v0, p2, v7

    .line 123
    .line 124
    if-nez v0, :cond_5

    .line 125
    .line 126
    cmpg-float p0, p3, p0

    .line 127
    .line 128
    if-nez p0, :cond_5

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_5
    return v5

    .line 132
    :cond_6
    :goto_1
    cmpg-float p0, p1, p2

    .line 133
    .line 134
    if-gez p0, :cond_7

    .line 135
    .line 136
    :goto_2
    return v4

    .line 137
    :cond_7
    :goto_3
    return v5
.end method

.method private static final monotonicQuadraticWinding([FIFF[F)I
    .locals 13

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    aget v0, p0, v0

    .line 4
    .line 5
    add-int/lit8 v1, p1, 0x5

    .line 6
    .line 7
    aget v1, p0, v1

    .line 8
    .line 9
    cmpl-float v2, v0, v1

    .line 10
    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    move v4, v0

    .line 15
    move v3, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x1

    .line 18
    move v3, v0

    .line 19
    move v4, v1

    .line 20
    :goto_0
    cmpg-float v3, p3, v3

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    if-ltz v3, :cond_5

    .line 24
    .line 25
    cmpl-float v3, p3, v4

    .line 26
    .line 27
    if-ltz v3, :cond_1

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_1
    add-int/lit8 p1, p1, 0x3

    .line 31
    .line 32
    aget p1, p0, p1

    .line 33
    .line 34
    const/high16 v3, 0x40000000    # 2.0f

    .line 35
    .line 36
    mul-float v4, p1, v3

    .line 37
    .line 38
    sub-float v4, v0, v4

    .line 39
    .line 40
    add-float v6, v4, v1

    .line 41
    .line 42
    sub-float/2addr p1, v0

    .line 43
    mul-float v7, p1, v3

    .line 44
    .line 45
    sub-float v8, v0, p3

    .line 46
    .line 47
    const/16 v11, 0x10

    .line 48
    .line 49
    const/4 v12, 0x0

    .line 50
    const/4 v10, 0x0

    .line 51
    move-object/from16 v9, p4

    .line 52
    .line 53
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/graphics/BezierKt;->findQuadraticRoots$default(FFF[FIILjava/lang/Object;)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    const/4 v0, 0x4

    .line 58
    const/4 v3, 0x2

    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    rsub-int/lit8 p1, v2, 0x1

    .line 62
    .line 63
    mul-int/2addr p1, v3

    .line 64
    aget p1, p0, p1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    aget p1, p0, v5

    .line 68
    .line 69
    aget v3, p0, v3

    .line 70
    .line 71
    aget v4, p0, v0

    .line 72
    .line 73
    aget v6, p4, v5

    .line 74
    .line 75
    invoke-static {p1, v3, v4, v6}, Landroidx/compose/ui/graphics/BezierKt;->evaluateQuadratic(FFFF)F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    :goto_1
    sub-float v3, p1, p2

    .line 80
    .line 81
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    const v4, 0x358cedba    # 1.05E-6f

    .line 86
    .line 87
    .line 88
    cmpg-float v3, v3, v4

    .line 89
    .line 90
    if-gez v3, :cond_4

    .line 91
    .line 92
    aget p0, p0, v0

    .line 93
    .line 94
    cmpg-float p0, p2, p0

    .line 95
    .line 96
    if-nez p0, :cond_3

    .line 97
    .line 98
    cmpg-float p0, p3, v1

    .line 99
    .line 100
    if-nez p0, :cond_3

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    return v5

    .line 104
    :cond_4
    :goto_2
    cmpg-float p0, p1, p2

    .line 105
    .line 106
    if-gez p0, :cond_5

    .line 107
    .line 108
    return v2

    .line 109
    :cond_5
    :goto_3
    return v5
.end method

.method private static final quadraticToMonotonicQuadratics([F[F)I
    .locals 10

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x6

    .line 4
    if-ge v0, v2, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    array-length v0, p1

    .line 8
    if-ge v0, v2, :cond_1

    .line 9
    .line 10
    :goto_0
    return v1

    .line 11
    :cond_1
    const/4 v0, 0x1

    .line 12
    aget v3, p0, v0

    .line 13
    .line 14
    const/4 v4, 0x3

    .line 15
    aget v5, p0, v4

    .line 16
    .line 17
    const/4 v6, 0x5

    .line 18
    aget v6, p0, v6

    .line 19
    .line 20
    invoke-static {v3, v5, v6}, Landroidx/compose/ui/graphics/BezierKt;->isQuadraticMonotonic(FFF)Z

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    if-nez v7, :cond_4

    .line 25
    .line 26
    sub-float v7, v3, v5

    .line 27
    .line 28
    sub-float v8, v7, v5

    .line 29
    .line 30
    add-float/2addr v8, v6

    .line 31
    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/BezierKt;->unitDivide(FF)F

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    .line 36
    .line 37
    .line 38
    move-result v9

    .line 39
    if-nez v9, :cond_2

    .line 40
    .line 41
    invoke-static {p0, p1, v8}, Landroidx/compose/ui/graphics/BezierKt;->splitQuadraticAt([F[FF)V

    .line 42
    .line 43
    .line 44
    return v0

    .line 45
    :cond_2
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    sub-float/2addr v5, v6

    .line 50
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    cmpg-float v0, v0, v5

    .line 55
    .line 56
    if-gez v0, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    move v3, v6

    .line 60
    :goto_1
    move v5, v3

    .line 61
    :cond_4
    invoke-static {p0, v1, p1, v1, v2}, Le9/t;->i([FI[FII)V

    .line 62
    .line 63
    .line 64
    aput v5, p1, v4

    .line 65
    .line 66
    return v1
.end method

.method public static final quadraticWinding([FFF[F[F)I
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    aget v0, p0, v0

    .line 3
    .line 4
    const/4 v1, 0x3

    .line 5
    aget v1, p0, v1

    .line 6
    .line 7
    const/4 v2, 0x5

    .line 8
    aget v2, p0, v2

    .line 9
    .line 10
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/graphics/BezierKt;->isQuadraticMonotonic(FFF)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {p0, v1, p1, p2, p4}, Landroidx/compose/ui/graphics/BezierKt;->monotonicQuadraticWinding([FIFF[F)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    invoke-static {p0, p3}, Landroidx/compose/ui/graphics/BezierKt;->quadraticToMonotonicQuadratics([F[F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-static {p3, v1, p1, p2, p4}, Landroidx/compose/ui/graphics/BezierKt;->monotonicQuadraticWinding([FIFF[F)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-lez p0, :cond_1

    .line 31
    .line 32
    const/4 p0, 0x4

    .line 33
    invoke-static {p3, p0, p1, p2, p4}, Landroidx/compose/ui/graphics/BezierKt;->monotonicQuadraticWinding([FIFF[F)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    add-int/2addr v0, p0

    .line 38
    :cond_1
    return v0
.end method

.method private static final splitCubicAt([FI[FIF)V
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    add-int/lit8 v1, p1, 0x8

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    array-length v0, p2

    .line 8
    add-int/lit8 v1, p3, 0xe

    .line 9
    .line 10
    if-ge v0, v1, :cond_1

    .line 11
    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 14
    .line 15
    cmpl-float v0, p4, v0

    .line 16
    .line 17
    if-ltz v0, :cond_2

    .line 18
    .line 19
    const/16 p4, 0x8

    .line 20
    .line 21
    invoke-static {p0, p3, p2, p1, p4}, Le9/t;->i([FI[FII)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 p4, p1, 0x6

    .line 25
    .line 26
    aget p4, p0, p4

    .line 27
    .line 28
    add-int/lit8 p1, p1, 0x7

    .line 29
    .line 30
    aget p0, p0, p1

    .line 31
    .line 32
    add-int/lit8 p1, p3, 0x8

    .line 33
    .line 34
    aput p4, p2, p1

    .line 35
    .line 36
    add-int/lit8 p1, p3, 0x9

    .line 37
    .line 38
    aput p0, p2, p1

    .line 39
    .line 40
    add-int/lit8 p1, p3, 0xa

    .line 41
    .line 42
    aput p4, p2, p1

    .line 43
    .line 44
    add-int/lit8 p1, p3, 0xb

    .line 45
    .line 46
    aput p0, p2, p1

    .line 47
    .line 48
    add-int/lit8 p1, p3, 0xc

    .line 49
    .line 50
    aput p4, p2, p1

    .line 51
    .line 52
    add-int/lit8 p3, p3, 0xd

    .line 53
    .line 54
    aput p0, p2, p3

    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    aget v0, p0, p1

    .line 58
    .line 59
    add-int/lit8 v1, p1, 0x1

    .line 60
    .line 61
    aget v1, p0, v1

    .line 62
    .line 63
    aput v0, p2, p3

    .line 64
    .line 65
    add-int/lit8 v2, p3, 0x1

    .line 66
    .line 67
    aput v1, p2, v2

    .line 68
    .line 69
    add-int/lit8 v2, p1, 0x2

    .line 70
    .line 71
    aget v2, p0, v2

    .line 72
    .line 73
    add-int/lit8 v3, p1, 0x3

    .line 74
    .line 75
    aget v3, p0, v3

    .line 76
    .line 77
    invoke-static {v0, v2, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-static {v1, v3, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    add-int/lit8 v4, p3, 0x2

    .line 86
    .line 87
    aput v0, p2, v4

    .line 88
    .line 89
    add-int/lit8 v4, p3, 0x3

    .line 90
    .line 91
    aput v1, p2, v4

    .line 92
    .line 93
    add-int/lit8 v4, p1, 0x4

    .line 94
    .line 95
    aget v4, p0, v4

    .line 96
    .line 97
    add-int/lit8 v5, p1, 0x5

    .line 98
    .line 99
    aget v5, p0, v5

    .line 100
    .line 101
    invoke-static {v2, v4, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    invoke-static {v3, v5, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-static {v0, v2, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-static {v1, v3, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    add-int/lit8 v6, p3, 0x4

    .line 118
    .line 119
    aput v0, p2, v6

    .line 120
    .line 121
    add-int/lit8 v6, p3, 0x5

    .line 122
    .line 123
    aput v1, p2, v6

    .line 124
    .line 125
    add-int/lit8 v6, p1, 0x6

    .line 126
    .line 127
    aget v6, p0, v6

    .line 128
    .line 129
    add-int/lit8 p1, p1, 0x7

    .line 130
    .line 131
    aget p0, p0, p1

    .line 132
    .line 133
    invoke-static {v4, v6, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    invoke-static {v5, p0, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    invoke-static {v2, p1, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    invoke-static {v3, v4, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    invoke-static {v0, v2, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    invoke-static {v1, v3, p4}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 154
    .line 155
    .line 156
    move-result p4

    .line 157
    add-int/lit8 v1, p3, 0x6

    .line 158
    .line 159
    aput v0, p2, v1

    .line 160
    .line 161
    add-int/lit8 v0, p3, 0x7

    .line 162
    .line 163
    aput p4, p2, v0

    .line 164
    .line 165
    add-int/lit8 p4, p3, 0x8

    .line 166
    .line 167
    aput v2, p2, p4

    .line 168
    .line 169
    add-int/lit8 p4, p3, 0x9

    .line 170
    .line 171
    aput v3, p2, p4

    .line 172
    .line 173
    add-int/lit8 p4, p3, 0xa

    .line 174
    .line 175
    aput p1, p2, p4

    .line 176
    .line 177
    add-int/lit8 p1, p3, 0xb

    .line 178
    .line 179
    aput v4, p2, p1

    .line 180
    .line 181
    add-int/lit8 p1, p3, 0xc

    .line 182
    .line 183
    aput v6, p2, p1

    .line 184
    .line 185
    add-int/lit8 p3, p3, 0xd

    .line 186
    .line 187
    aput p0, p2, p3

    .line 188
    .line 189
    return-void
.end method

.method private static final splitQuadraticAt([F[FF)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    array-length v3, v0

    .line 8
    const/4 v4, 0x6

    .line 9
    if-ge v3, v4, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    array-length v3, v1

    .line 13
    const/16 v5, 0xa

    .line 14
    .line 15
    if-ge v3, v5, :cond_1

    .line 16
    .line 17
    :goto_0
    return-void

    .line 18
    :cond_1
    const/4 v3, 0x0

    .line 19
    aget v5, v0, v3

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    aget v7, v0, v6

    .line 23
    .line 24
    const/4 v8, 0x2

    .line 25
    aget v9, v0, v8

    .line 26
    .line 27
    const/4 v10, 0x3

    .line 28
    aget v11, v0, v10

    .line 29
    .line 30
    const/4 v12, 0x4

    .line 31
    aget v13, v0, v12

    .line 32
    .line 33
    const/4 v14, 0x5

    .line 34
    aget v0, v0, v14

    .line 35
    .line 36
    invoke-static {v5, v9, v2}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 37
    .line 38
    .line 39
    move-result v15

    .line 40
    move/from16 v16, v3

    .line 41
    .line 42
    invoke-static {v7, v11, v2}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    aput v5, v1, v16

    .line 47
    .line 48
    aput v7, v1, v6

    .line 49
    .line 50
    aput v15, v1, v8

    .line 51
    .line 52
    aput v3, v1, v10

    .line 53
    .line 54
    invoke-static {v9, v13, v2}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-static {v11, v0, v2}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    invoke-static {v15, v5, v2}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-static {v3, v6, v2}, Landroidx/compose/ui/util/MathHelpersKt;->lerp(FFF)F

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    aput v7, v1, v12

    .line 71
    .line 72
    aput v2, v1, v14

    .line 73
    .line 74
    aput v5, v1, v4

    .line 75
    .line 76
    const/4 v2, 0x7

    .line 77
    aput v6, v1, v2

    .line 78
    .line 79
    const/16 v2, 0x8

    .line 80
    .line 81
    aput v13, v1, v2

    .line 82
    .line 83
    const/16 v2, 0x9

    .line 84
    .line 85
    aput v0, v1, v2

    .line 86
    .line 87
    return-void
.end method

.method private static final unitDivide(FF)F
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 3
    .line 4
    if-gez v1, :cond_0

    .line 5
    .line 6
    neg-float p0, p0

    .line 7
    neg-float p1, p1

    .line 8
    :cond_0
    cmpg-float v1, p1, v0

    .line 9
    .line 10
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    cmpg-float v1, p0, v0

    .line 16
    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_2
    cmpl-float v1, p0, p1

    .line 21
    .line 22
    if-ltz v1, :cond_3

    .line 23
    .line 24
    :goto_0
    return v2

    .line 25
    :cond_3
    div-float/2addr p0, p1

    .line 26
    cmpg-float p1, p0, v0

    .line 27
    .line 28
    if-nez p1, :cond_4

    .line 29
    .line 30
    return v2

    .line 31
    :cond_4
    return p0
.end method

.method private static final writeValidRootInUnitRange(F[FI)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p0, v0

    .line 3
    .line 4
    if-gez v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v0, p0

    .line 8
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpl-float v2, v0, v1

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    move v0, v1

    .line 15
    :cond_1
    sub-float p0, v0, p0

    .line 16
    .line 17
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    const v1, 0x358cedba    # 1.05E-6f

    .line 22
    .line 23
    .line 24
    cmpl-float p0, p0, v1

    .line 25
    .line 26
    if-lez p0, :cond_2

    .line 27
    .line 28
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 29
    .line 30
    :cond_2
    aput v0, p1, p2

    .line 31
    .line 32
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    xor-int/lit8 p0, p0, 0x1

    .line 37
    .line 38
    return p0
.end method
