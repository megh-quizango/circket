.class public final Landroidx/graphics/path/ConicConverter;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private currentQuadratic:I

.field private quadraticCount:I

.field private quadraticData:[F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x82

    .line 5
    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    iput-object v0, p0, Landroidx/graphics/path/ConicConverter;->quadraticData:[F

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic convert$default(Landroidx/graphics/path/ConicConverter;[FFFIILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/graphics/path/ConicConverter;->convert([FFFI)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final native internalConicToQuadratics([FI[FFF)I
.end method

.method public static synthetic nextQuadratic$default(Landroidx/graphics/path/ConicConverter;[FIILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/graphics/path/ConicConverter;->nextQuadratic([FI)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public final convert([FFFI)V
    .locals 7

    .line 1
    const-string v0, "points"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v4, p0, Landroidx/graphics/path/ConicConverter;->quadraticData:[F

    .line 7
    .line 8
    move-object v1, p0

    .line 9
    move-object v2, p1

    .line 10
    move v5, p2

    .line 11
    move v6, p3

    .line 12
    move v3, p4

    .line 13
    invoke-direct/range {v1 .. v6}, Landroidx/graphics/path/ConicConverter;->internalConicToQuadratics([FI[FFF)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    move-object v0, v1

    .line 18
    move-object v1, v2

    .line 19
    move v2, v3

    .line 20
    move v4, v5

    .line 21
    move v5, v6

    .line 22
    iput p1, v0, Landroidx/graphics/path/ConicConverter;->quadraticCount:I

    .line 23
    .line 24
    mul-int/lit8 p1, p1, 0x4

    .line 25
    .line 26
    add-int/lit8 p1, p1, 0x2

    .line 27
    .line 28
    iget-object p2, v0, Landroidx/graphics/path/ConicConverter;->quadraticData:[F

    .line 29
    .line 30
    array-length p2, p2

    .line 31
    if-le p1, p2, :cond_0

    .line 32
    .line 33
    new-array v3, p1, [F

    .line 34
    .line 35
    iput-object v3, v0, Landroidx/graphics/path/ConicConverter;->quadraticData:[F

    .line 36
    .line 37
    invoke-direct/range {v0 .. v5}, Landroidx/graphics/path/ConicConverter;->internalConicToQuadratics([FI[FFF)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput p1, v0, Landroidx/graphics/path/ConicConverter;->quadraticCount:I

    .line 42
    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    iput p1, v0, Landroidx/graphics/path/ConicConverter;->currentQuadratic:I

    .line 45
    .line 46
    return-void
.end method

.method public final getCurrentQuadratic()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/graphics/path/ConicConverter;->currentQuadratic:I

    .line 2
    .line 3
    return v0
.end method

.method public final getQuadraticCount()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/graphics/path/ConicConverter;->quadraticCount:I

    .line 2
    .line 3
    return v0
.end method

.method public final nextQuadratic([FI)Z
    .locals 5

    .line 1
    const-string v0, "points"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Landroidx/graphics/path/ConicConverter;->currentQuadratic:I

    .line 7
    .line 8
    iget v1, p0, Landroidx/graphics/path/ConicConverter;->quadraticCount:I

    .line 9
    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    mul-int/lit8 v1, v0, 0x4

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/graphics/path/ConicConverter;->quadraticData:[F

    .line 15
    .line 16
    aget v3, v2, v1

    .line 17
    .line 18
    aput v3, p1, p2

    .line 19
    .line 20
    add-int/lit8 v3, p2, 0x1

    .line 21
    .line 22
    add-int/lit8 v4, v1, 0x1

    .line 23
    .line 24
    aget v4, v2, v4

    .line 25
    .line 26
    aput v4, p1, v3

    .line 27
    .line 28
    add-int/lit8 v3, p2, 0x2

    .line 29
    .line 30
    add-int/lit8 v4, v1, 0x2

    .line 31
    .line 32
    aget v4, v2, v4

    .line 33
    .line 34
    aput v4, p1, v3

    .line 35
    .line 36
    add-int/lit8 v3, p2, 0x3

    .line 37
    .line 38
    add-int/lit8 v4, v1, 0x3

    .line 39
    .line 40
    aget v4, v2, v4

    .line 41
    .line 42
    aput v4, p1, v3

    .line 43
    .line 44
    add-int/lit8 v3, p2, 0x4

    .line 45
    .line 46
    add-int/lit8 v4, v1, 0x4

    .line 47
    .line 48
    aget v4, v2, v4

    .line 49
    .line 50
    aput v4, p1, v3

    .line 51
    .line 52
    add-int/lit8 p2, p2, 0x5

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x5

    .line 55
    .line 56
    aget v1, v2, v1

    .line 57
    .line 58
    aput v1, p1, p2

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    add-int/2addr v0, p1

    .line 62
    iput v0, p0, Landroidx/graphics/path/ConicConverter;->currentQuadratic:I

    .line 63
    .line 64
    return p1

    .line 65
    :cond_0
    const/4 p1, 0x0

    .line 66
    return p1
.end method

.method public final setCurrentQuadratic(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/graphics/path/ConicConverter;->currentQuadratic:I

    .line 2
    .line 3
    return-void
.end method
