.class public final Landroidx/compose/ui/spatial/RectList;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field public items:[J

.field public itemsSize:I

.field public stack:[J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xc0

    .line 5
    .line 6
    new-array v1, v0, [J

    .line 7
    .line 8
    iput-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 9
    .line 10
    new-array v0, v0, [J

    .line 11
    .line 12
    iput-object v0, p0, Landroidx/compose/ui/spatial/RectList;->stack:[J

    .line 13
    .line 14
    return-void
.end method

.method private final allocateItemsIndex()I
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x3

    .line 6
    .line 7
    iput v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    array-length v3, v0

    .line 10
    if-gt v3, v2, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, v3, v1, v0}, Landroidx/compose/ui/spatial/RectList;->resizeStorage(II[J)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return v1
.end method

.method public static synthetic insert$default(Landroidx/compose/ui/spatial/RectList;IIIIIIZZILjava/lang/Object;)V
    .locals 11

    .line 1
    move/from16 v0, p9

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    move v8, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move/from16 v8, p6

    .line 11
    .line 12
    :goto_0
    and-int/lit8 v1, v0, 0x40

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move v9, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v9, p7

    .line 20
    .line 21
    :goto_1
    and-int/lit16 v0, v0, 0x80

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    move v10, v2

    .line 26
    move v3, p1

    .line 27
    move v4, p2

    .line 28
    move v5, p3

    .line 29
    move v6, p4

    .line 30
    move/from16 v7, p5

    .line 31
    .line 32
    move-object v2, p0

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move/from16 v10, p8

    .line 35
    .line 36
    move-object v2, p0

    .line 37
    move v3, p1

    .line 38
    move v4, p2

    .line 39
    move v5, p3

    .line 40
    move v6, p4

    .line 41
    move/from16 v7, p5

    .line 42
    .line 43
    :goto_2
    invoke-virtual/range {v2 .. v10}, Landroidx/compose/ui/spatial/RectList;->insert(IIIIIIZZ)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method private final resizeStorage(II[J)V
    .locals 0

    .line 1
    mul-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    add-int/lit8 p2, p2, 0x3

    .line 4
    .line 5
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p3, p1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const-string p3, "copyOf(...)"

    .line 14
    .line 15
    invoke-static {p2, p3}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 19
    .line 20
    iget-object p2, p0, Landroidx/compose/ui/spatial/RectList;->stack:[J

    .line 21
    .line 22
    invoke-static {p2, p1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1, p3}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Landroidx/compose/ui/spatial/RectList;->stack:[J

    .line 30
    .line 31
    return-void
.end method

.method private final updateSubhierarchy(JII)V
    .locals 22

    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 4
    iget-object v2, v0, Landroidx/compose/ui/spatial/RectList;->stack:[J

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/RectList;->getSize()I

    move-result v3

    const/4 v4, 0x0

    .line 6
    aput-wide p1, v2, v4

    const/4 v4, 0x1

    :cond_0
    if-lez v4, :cond_4

    add-int/lit8 v4, v4, -0x1

    .line 7
    aget-wide v5, v2, v4

    long-to-int v7, v5

    const v8, 0x3ffffff

    and-int/2addr v7, v8

    const/16 v9, 0x1a

    shr-long v10, v5, v9

    long-to-int v10, v10

    and-int/2addr v10, v8

    const/16 v11, 0x34

    shr-long/2addr v5, v11

    long-to-int v5, v5

    const/16 v6, 0x1ff

    and-int/2addr v5, v6

    if-ne v5, v6, :cond_1

    move v5, v3

    goto :goto_0

    :cond_1
    add-int/2addr v5, v10

    :goto_0
    if-ltz v10, :cond_4

    .line 8
    :goto_1
    array-length v12, v1

    add-int/lit8 v12, v12, -0x2

    if-ge v10, v12, :cond_0

    if-ge v10, v5, :cond_0

    add-int/lit8 v12, v10, 0x2

    .line 9
    aget-wide v13, v1, v12

    move/from16 p1, v8

    move/from16 p2, v9

    shr-long v8, v13, p2

    long-to-int v8, v8

    and-int v8, v8, p1

    if-ne v8, v7, :cond_2

    .line 10
    aget-wide v8, v1, v10

    add-int/lit8 v15, v10, 0x1

    move/from16 v16, v11

    move/from16 v17, v12

    .line 11
    aget-wide v11, v1, v15

    const/16 v18, 0x20

    move/from16 v19, v7

    shr-long v6, v8, v18

    long-to-int v6, v6

    add-int v6, v6, p3

    long-to-int v7, v8

    add-int v7, v7, p4

    int-to-long v8, v6

    shl-long v8, v8, v18

    int-to-long v6, v7

    const-wide v20, 0xffffffffL

    and-long v6, v6, v20

    or-long/2addr v6, v8

    .line 12
    aput-wide v6, v1, v10

    shr-long v6, v11, v18

    long-to-int v6, v6

    add-int v6, v6, p3

    long-to-int v7, v11

    add-int v7, v7, p4

    int-to-long v8, v6

    shl-long v8, v8, v18

    int-to-long v6, v7

    and-long v6, v6, v20

    or-long/2addr v6, v8

    .line 13
    aput-wide v6, v1, v15

    const-wide/high16 v6, 0x2000000000000000L

    or-long/2addr v6, v13

    .line 14
    aput-wide v6, v1, v17

    shr-long v6, v13, v16

    long-to-int v6, v6

    const/16 v7, 0x1ff

    and-int/2addr v6, v7

    if-lez v6, :cond_3

    add-int/lit8 v6, v4, 0x1

    add-int/lit8 v8, v10, 0x3

    const-wide v11, -0xffffffc000001L

    and-long/2addr v11, v13

    and-int v8, v8, p1

    int-to-long v8, v8

    shl-long v8, v8, p2

    or-long/2addr v8, v11

    .line 15
    aput-wide v8, v2, v4

    move v4, v6

    goto :goto_2

    :cond_2
    move/from16 v19, v7

    move/from16 v16, v11

    move v7, v6

    :cond_3
    :goto_2
    add-int/lit8 v10, v10, 0x3

    move/from16 v8, p1

    move/from16 v9, p2

    move v6, v7

    move/from16 v11, v16

    move/from16 v7, v19

    goto :goto_1

    :cond_4
    return-void
.end method


# virtual methods
.method public final clearUpdated()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    array-length v3, v0

    .line 7
    add-int/lit8 v3, v3, -0x2

    .line 8
    .line 9
    if-ge v2, v3, :cond_0

    .line 10
    .line 11
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    add-int/lit8 v3, v2, 0x2

    .line 14
    .line 15
    aget-wide v4, v0, v3

    .line 16
    .line 17
    const-wide v6, -0x2000000000000001L    # -2.681561585988519E154

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v4, v6

    .line 23
    aput-wide v4, v0, v3

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final contains(I)Z
    .locals 7

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ge v4, v5, :cond_1

    .line 15
    .line 16
    if-ge v4, v2, :cond_1

    .line 17
    .line 18
    add-int/lit8 v5, v4, 0x2

    .line 19
    .line 20
    aget-wide v5, v1, v5

    .line 21
    .line 22
    long-to-int v5, v5

    .line 23
    and-int/2addr v5, v0

    .line 24
    if-ne v5, p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return v3
.end method

.method public final debugString()Ljava/lang/String;
    .locals 14

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 7
    .line 8
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    array-length v4, v1

    .line 12
    add-int/lit8 v4, v4, -0x2

    .line 13
    .line 14
    if-ge v3, v4, :cond_0

    .line 15
    .line 16
    if-ge v3, v2, :cond_0

    .line 17
    .line 18
    aget-wide v4, v1, v3

    .line 19
    .line 20
    add-int/lit8 v6, v3, 0x1

    .line 21
    .line 22
    aget-wide v6, v1, v6

    .line 23
    .line 24
    add-int/lit8 v8, v3, 0x2

    .line 25
    .line 26
    aget-wide v8, v1, v8

    .line 27
    .line 28
    long-to-int v10, v8

    .line 29
    const v11, 0x3ffffff

    .line 30
    .line 31
    .line 32
    and-int/2addr v10, v11

    .line 33
    const/16 v12, 0x1a

    .line 34
    .line 35
    shr-long/2addr v8, v12

    .line 36
    long-to-int v8, v8

    .line 37
    and-int/2addr v8, v11

    .line 38
    const/16 v9, 0x20

    .line 39
    .line 40
    shr-long v11, v4, v9

    .line 41
    .line 42
    long-to-int v11, v11

    .line 43
    long-to-int v4, v4

    .line 44
    shr-long v12, v6, v9

    .line 45
    .line 46
    long-to-int v5, v12

    .line 47
    long-to-int v6, v6

    .line 48
    new-instance v7, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    const-string v9, "id="

    .line 51
    .line 52
    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v9, ", rect=["

    .line 59
    .line 60
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const/16 v9, 0x2c

    .line 67
    .line 68
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v4, "], parent="

    .line 87
    .line 88
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const/16 v4, 0xa

    .line 102
    .line 103
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    add-int/lit8 v3, v3, 0x3

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v1, "toString(...)"

    .line 114
    .line 115
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    return-object v0
.end method

.method public final defragment()V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/compose/ui/spatial/RectList;->stack:[J

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move v4, v3

    .line 9
    :goto_0
    array-length v5, v0

    .line 10
    add-int/lit8 v5, v5, -0x2

    .line 11
    .line 12
    if-ge v3, v5, :cond_1

    .line 13
    .line 14
    array-length v5, v2

    .line 15
    add-int/lit8 v5, v5, -0x2

    .line 16
    .line 17
    if-ge v4, v5, :cond_1

    .line 18
    .line 19
    if-ge v3, v1, :cond_1

    .line 20
    .line 21
    add-int/lit8 v5, v3, 0x2

    .line 22
    .line 23
    aget-wide v6, v0, v5

    .line 24
    .line 25
    const-wide v8, 0x1fffffffffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    cmp-long v6, v6, v8

    .line 31
    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    aget-wide v6, v0, v3

    .line 35
    .line 36
    aput-wide v6, v2, v4

    .line 37
    .line 38
    add-int/lit8 v6, v4, 0x1

    .line 39
    .line 40
    add-int/lit8 v7, v3, 0x1

    .line 41
    .line 42
    aget-wide v7, v0, v7

    .line 43
    .line 44
    aput-wide v7, v2, v6

    .line 45
    .line 46
    add-int/lit8 v6, v4, 0x2

    .line 47
    .line 48
    aget-wide v7, v0, v5

    .line 49
    .line 50
    aput-wide v7, v2, v6

    .line 51
    .line 52
    add-int/lit8 v4, v4, 0x3

    .line 53
    .line 54
    :cond_0
    add-int/lit8 v3, v3, 0x3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iput v4, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 58
    .line 59
    iput-object v2, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 60
    .line 61
    iput-object v0, p0, Landroidx/compose/ui/spatial/RectList;->stack:[J

    .line 62
    .line 63
    return-void
.end method

.method public final findKNearestNeighbors(IIIIIILs9/i;)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIIIII",
            "Ls9/i;",
            ")V"
        }
    .end annotation

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    move/from16 v2, p1

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    move/from16 v5, p5

    .line 12
    .line 13
    move/from16 v6, p6

    .line 14
    .line 15
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/ui/spatial/RectList;->neighborsScoredByDistance$ui_release(IIIII)[I

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, v1, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    :goto_0
    if-gt v6, v0, :cond_4

    .line 25
    .line 26
    const v8, 0x7fffffff

    .line 27
    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    :goto_1
    array-length v10, v2

    .line 31
    if-ge v9, v10, :cond_3

    .line 32
    .line 33
    aget v10, v2, v9

    .line 34
    .line 35
    if-le v10, v5, :cond_0

    .line 36
    .line 37
    invoke-static {v8, v10}, Ljava/lang/Math;->min(II)I

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    :cond_0
    if-ne v10, v5, :cond_1

    .line 42
    .line 43
    mul-int/lit8 v11, v9, 0x3

    .line 44
    .line 45
    aget-wide v12, v3, v11

    .line 46
    .line 47
    add-int/lit8 v14, v11, 0x1

    .line 48
    .line 49
    aget-wide v14, v3, v14

    .line 50
    .line 51
    add-int/lit8 v11, v11, 0x2

    .line 52
    .line 53
    move/from16 p3, v5

    .line 54
    .line 55
    aget-wide v4, v3, v11

    .line 56
    .line 57
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v17

    .line 61
    long-to-int v4, v4

    .line 62
    const v5, 0x3ffffff

    .line 63
    .line 64
    .line 65
    and-int/2addr v4, v5

    .line 66
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v18

    .line 70
    const/16 v4, 0x20

    .line 71
    .line 72
    shr-long v10, v12, v4

    .line 73
    .line 74
    long-to-int v5, v10

    .line 75
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v19

    .line 79
    long-to-int v5, v12

    .line 80
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v20

    .line 84
    shr-long v4, v14, v4

    .line 85
    .line 86
    long-to-int v4, v4

    .line 87
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v21

    .line 91
    long-to-int v4, v14

    .line 92
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v22

    .line 96
    move-object/from16 v16, p7

    .line 97
    .line 98
    invoke-interface/range {v16 .. v22}, Ls9/i;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    add-int/lit8 v7, v7, 0x1

    .line 102
    .line 103
    if-ne v7, v0, :cond_2

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_1
    move/from16 p3, v5

    .line 107
    .line 108
    :cond_2
    add-int/lit8 v9, v9, 0x1

    .line 109
    .line 110
    move/from16 v5, p3

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 114
    .line 115
    move v5, v8

    .line 116
    goto :goto_0

    .line 117
    :cond_4
    :goto_2
    return-void
.end method

.method public final findNearestNeighbor(IIIII)I
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 4
    .line 5
    iget v2, v0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 6
    .line 7
    const v3, 0x7fffffff

    .line 8
    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, -0x1

    .line 12
    :goto_0
    array-length v8, v1

    .line 13
    add-int/lit8 v8, v8, -0x2

    .line 14
    .line 15
    if-ge v6, v8, :cond_4

    .line 16
    .line 17
    if-ge v6, v2, :cond_4

    .line 18
    .line 19
    aget-wide v8, v1, v6

    .line 20
    .line 21
    add-int/lit8 v10, v6, 0x1

    .line 22
    .line 23
    aget-wide v11, v1, v10

    .line 24
    .line 25
    const/16 v13, 0x20

    .line 26
    .line 27
    shr-long v14, v8, v13

    .line 28
    .line 29
    long-to-int v14, v14

    .line 30
    long-to-int v8, v8

    .line 31
    const/4 v9, -0x1

    .line 32
    shr-long v4, v11, v13

    .line 33
    .line 34
    long-to-int v4, v4

    .line 35
    long-to-int v5, v11

    .line 36
    move/from16 v16, p1

    .line 37
    .line 38
    move/from16 v17, p2

    .line 39
    .line 40
    move/from16 v18, p3

    .line 41
    .line 42
    move/from16 v19, p4

    .line 43
    .line 44
    move/from16 v20, p5

    .line 45
    .line 46
    move/from16 v23, v4

    .line 47
    .line 48
    move/from16 v24, v5

    .line 49
    .line 50
    move/from16 v22, v8

    .line 51
    .line 52
    move/from16 v21, v14

    .line 53
    .line 54
    invoke-static/range {v16 .. v24}, Landroidx/compose/ui/spatial/RectListKt;->distanceScore(IIIIIIIII)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    const/4 v5, 0x1

    .line 59
    if-lez v4, :cond_0

    .line 60
    .line 61
    move v8, v5

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    const/4 v8, 0x0

    .line 64
    :goto_1
    if-ge v4, v3, :cond_1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    const/4 v5, 0x0

    .line 68
    :goto_2
    and-int/2addr v5, v8

    .line 69
    if-eqz v5, :cond_2

    .line 70
    .line 71
    move v3, v4

    .line 72
    :cond_2
    if-eqz v5, :cond_3

    .line 73
    .line 74
    move v7, v10

    .line 75
    :cond_3
    add-int/lit8 v6, v6, 0x3

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_4
    const/4 v9, -0x1

    .line 79
    if-ltz v7, :cond_6

    .line 80
    .line 81
    array-length v2, v1

    .line 82
    if-lt v7, v2, :cond_5

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    aget-wide v2, v1, v7

    .line 86
    .line 87
    long-to-int v1, v2

    .line 88
    const v2, 0x3ffffff

    .line 89
    .line 90
    .line 91
    and-int/2addr v1, v2

    .line 92
    return v1

    .line 93
    :cond_6
    :goto_3
    return v9
.end method

.method public final forEachGesturableIntersection(IIIILs9/c;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    int-to-long v1, v1

    .line 6
    const/16 v3, 0x20

    .line 7
    .line 8
    shl-long/2addr v1, v3

    .line 9
    move/from16 v4, p2

    .line 10
    .line 11
    int-to-long v4, v4

    .line 12
    const-wide v6, 0xffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    and-long/2addr v4, v6

    .line 18
    or-long/2addr v1, v4

    .line 19
    move/from16 v4, p3

    .line 20
    .line 21
    int-to-long v4, v4

    .line 22
    shl-long v3, v4, v3

    .line 23
    .line 24
    move/from16 v5, p4

    .line 25
    .line 26
    int-to-long v8, v5

    .line 27
    and-long v5, v8, v6

    .line 28
    .line 29
    or-long/2addr v3, v5

    .line 30
    iget-object v5, v0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 31
    .line 32
    iget v6, v0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    :goto_0
    array-length v8, v5

    .line 36
    add-int/lit8 v8, v8, -0x2

    .line 37
    .line 38
    if-ge v7, v8, :cond_1

    .line 39
    .line 40
    if-ge v7, v6, :cond_1

    .line 41
    .line 42
    add-int/lit8 v8, v7, 0x2

    .line 43
    .line 44
    aget-wide v8, v5, v8

    .line 45
    .line 46
    const/16 v10, 0x3f

    .line 47
    .line 48
    shr-long v10, v8, v10

    .line 49
    .line 50
    long-to-int v10, v10

    .line 51
    and-int/lit8 v10, v10, 0x1

    .line 52
    .line 53
    if-eqz v10, :cond_0

    .line 54
    .line 55
    aget-wide v10, v5, v7

    .line 56
    .line 57
    add-int/lit8 v12, v7, 0x1

    .line 58
    .line 59
    aget-wide v12, v5, v12

    .line 60
    .line 61
    sub-long v10, v3, v10

    .line 62
    .line 63
    const-wide v14, 0x100000001L

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    sub-long/2addr v10, v14

    .line 69
    sub-long/2addr v12, v1

    .line 70
    sub-long/2addr v12, v14

    .line 71
    or-long/2addr v10, v12

    .line 72
    const-wide v12, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    and-long/2addr v10, v12

    .line 78
    const-wide/16 v12, 0x0

    .line 79
    .line 80
    cmp-long v10, v10, v12

    .line 81
    .line 82
    if-nez v10, :cond_0

    .line 83
    .line 84
    long-to-int v8, v8

    .line 85
    const v9, 0x3ffffff

    .line 86
    .line 87
    .line 88
    and-int/2addr v8, v9

    .line 89
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    move-object/from16 v9, p5

    .line 94
    .line 95
    invoke-interface {v9, v8}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_0
    move-object/from16 v9, p5

    .line 100
    .line 101
    :goto_1
    add-int/lit8 v7, v7, 0x3

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_1
    return-void
.end method

.method public final forEachIntersectingRectWithValueAt(ILs9/h;)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ls9/h;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v3, v0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    aget-wide v4, v2, v1

    .line 10
    .line 11
    add-int/lit8 v6, v1, 0x1

    .line 12
    .line 13
    aget-wide v6, v2, v6

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    :goto_0
    array-length v9, v2

    .line 17
    add-int/lit8 v9, v9, -0x2

    .line 18
    .line 19
    if-ge v8, v9, :cond_2

    .line 20
    .line 21
    if-ge v8, v3, :cond_2

    .line 22
    .line 23
    if-ne v8, v1, :cond_1

    .line 24
    .line 25
    :cond_0
    :goto_1
    add-int/lit8 v8, v8, 0x3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    aget-wide v9, v2, v8

    .line 29
    .line 30
    add-int/lit8 v11, v8, 0x1

    .line 31
    .line 32
    aget-wide v11, v2, v11

    .line 33
    .line 34
    sub-long v13, v6, v9

    .line 35
    .line 36
    const-wide v15, 0x100000001L

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    sub-long/2addr v13, v15

    .line 42
    sub-long v17, v11, v4

    .line 43
    .line 44
    sub-long v17, v17, v15

    .line 45
    .line 46
    or-long v13, v13, v17

    .line 47
    .line 48
    const-wide v15, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    and-long/2addr v13, v15

    .line 54
    const-wide/16 v15, 0x0

    .line 55
    .line 56
    cmp-long v13, v13, v15

    .line 57
    .line 58
    if-nez v13, :cond_0

    .line 59
    .line 60
    const/16 v13, 0x20

    .line 61
    .line 62
    shr-long v14, v9, v13

    .line 63
    .line 64
    long-to-int v14, v14

    .line 65
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v16

    .line 69
    long-to-int v9, v9

    .line 70
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v17

    .line 74
    shr-long v9, v11, v13

    .line 75
    .line 76
    long-to-int v9, v9

    .line 77
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v18

    .line 81
    long-to-int v9, v11

    .line 82
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v19

    .line 86
    add-int/lit8 v9, v8, 0x2

    .line 87
    .line 88
    aget-wide v9, v2, v9

    .line 89
    .line 90
    long-to-int v9, v9

    .line 91
    const v10, 0x3ffffff

    .line 92
    .line 93
    .line 94
    and-int/2addr v9, v10

    .line 95
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v20

    .line 99
    move-object/from16 v15, p2

    .line 100
    .line 101
    invoke-interface/range {v15 .. v20}, Ls9/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    return-void
.end method

.method public final forEachIntersection(IIIILs9/c;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    int-to-long v0, p1

    const/16 p1, 0x20

    shl-long/2addr v0, p1

    int-to-long v2, p2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    int-to-long p2, p3

    shl-long p1, p2, p1

    int-to-long p3, p4

    and-long/2addr p3, v4

    or-long/2addr p1, p3

    .line 1
    iget-object p3, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    iget p4, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    const/4 v2, 0x0

    .line 3
    :goto_0
    array-length v3, p3

    add-int/lit8 v3, v3, -0x2

    if-ge v2, v3, :cond_1

    if-ge v2, p4, :cond_1

    .line 4
    aget-wide v3, p3, v2

    add-int/lit8 v5, v2, 0x1

    .line 5
    aget-wide v5, p3, v5

    sub-long v3, p1, v3

    const-wide v7, 0x100000001L

    sub-long/2addr v3, v7

    sub-long/2addr v5, v0

    sub-long/2addr v5, v7

    or-long/2addr v3, v5

    const-wide v5, -0x7fffffff80000000L    # -1.0609978955E-314

    and-long/2addr v3, v5

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-nez v3, :cond_0

    add-int/lit8 v3, v2, 0x2

    .line 6
    aget-wide v3, p3, v3

    long-to-int v3, v3

    const v4, 0x3ffffff

    and-int/2addr v3, v4

    .line 7
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 8
    invoke-interface {p5, v3}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    add-int/lit8 v2, v2, 0x3

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final forEachIntersection(IILs9/c;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    int-to-long v0, p1

    const/16 p1, 0x20

    shl-long/2addr v0, p1

    int-to-long p1, p2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 10
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    const/4 v2, 0x0

    .line 11
    :goto_0
    array-length v3, v0

    add-int/lit8 v3, v3, -0x2

    if-ge v2, v3, :cond_1

    if-ge v2, v1, :cond_1

    .line 12
    aget-wide v3, v0, v2

    add-int/lit8 v5, v2, 0x1

    .line 13
    aget-wide v5, v0, v5

    sub-long v3, p1, v3

    const-wide v7, 0x100000001L

    sub-long/2addr v3, v7

    sub-long/2addr v5, p1

    sub-long/2addr v5, v7

    or-long/2addr v3, v5

    const-wide v5, -0x7fffffff80000000L    # -1.0609978955E-314

    and-long/2addr v3, v5

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-nez v3, :cond_0

    add-int/lit8 v3, v2, 0x2

    .line 14
    aget-wide v3, v0, v3

    long-to-int v3, v3

    const v4, 0x3ffffff

    and-int/2addr v3, v4

    .line 15
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 16
    invoke-interface {p3, v3}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    add-int/lit8 v2, v2, 0x3

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final forEachRect(Ls9/h;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/h;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    array-length v3, v0

    .line 7
    add-int/lit8 v3, v3, -0x2

    .line 8
    .line 9
    if-ge v2, v3, :cond_0

    .line 10
    .line 11
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    aget-wide v3, v0, v2

    .line 14
    .line 15
    add-int/lit8 v5, v2, 0x1

    .line 16
    .line 17
    aget-wide v5, v0, v5

    .line 18
    .line 19
    add-int/lit8 v7, v2, 0x2

    .line 20
    .line 21
    aget-wide v7, v0, v7

    .line 22
    .line 23
    long-to-int v7, v7

    .line 24
    const v8, 0x3ffffff

    .line 25
    .line 26
    .line 27
    and-int/2addr v7, v8

    .line 28
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v9

    .line 32
    const/16 v7, 0x20

    .line 33
    .line 34
    shr-long v10, v3, v7

    .line 35
    .line 36
    long-to-int v8, v10

    .line 37
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    long-to-int v3, v3

    .line 42
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    shr-long v3, v5, v7

    .line 47
    .line 48
    long-to-int v3, v3

    .line 49
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    long-to-int v3, v5

    .line 54
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v13

    .line 58
    move-object v8, p1

    .line 59
    invoke-interface/range {v8 .. v13}, Ls9/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-void
.end method

.method public final forEachUpdatedRect(Ls9/f;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/f;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    array-length v3, v0

    .line 7
    add-int/lit8 v3, v3, -0x2

    .line 8
    .line 9
    if-ge v2, v3, :cond_1

    .line 10
    .line 11
    if-ge v2, v1, :cond_1

    .line 12
    .line 13
    add-int/lit8 v3, v2, 0x2

    .line 14
    .line 15
    aget-wide v3, v0, v3

    .line 16
    .line 17
    const/16 v5, 0x3d

    .line 18
    .line 19
    shr-long v5, v3, v5

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    and-int/lit8 v5, v5, 0x1

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    aget-wide v5, v0, v2

    .line 27
    .line 28
    add-int/lit8 v7, v2, 0x1

    .line 29
    .line 30
    aget-wide v7, v0, v7

    .line 31
    .line 32
    long-to-int v3, v3

    .line 33
    const v4, 0x3ffffff

    .line 34
    .line 35
    .line 36
    and-int/2addr v3, v4

    .line 37
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-interface {p1, v3, v4, v5}, Ls9/f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_0
    add-int/lit8 v2, v2, 0x3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method public final getSize()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 2
    .line 3
    div-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    return v0
.end method

.method public final indexOf(I)I
    .locals 6

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    array-length v4, v1

    .line 11
    add-int/lit8 v4, v4, -0x2

    .line 12
    .line 13
    if-ge v3, v4, :cond_1

    .line 14
    .line 15
    if-ge v3, v2, :cond_1

    .line 16
    .line 17
    add-int/lit8 v4, v3, 0x2

    .line 18
    .line 19
    aget-wide v4, v1, v4

    .line 20
    .line 21
    long-to-int v4, v4

    .line 22
    and-int/2addr v4, v0

    .line 23
    if-ne v4, p1, :cond_0

    .line 24
    .line 25
    return v3

    .line 26
    :cond_0
    add-int/lit8 v3, v3, 0x3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, -0x1

    .line 30
    return p1
.end method

.method public final insert(IIIIIIZZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 2
    .line 3
    iget v1, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x3

    .line 6
    .line 7
    iput v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    array-length v3, v0

    .line 10
    if-gt v3, v2, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, v3, v1, v0}, Landroidx/compose/ui/spatial/RectList;->resizeStorage(II[J)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 16
    .line 17
    int-to-long v2, p2

    .line 18
    const/16 p2, 0x20

    .line 19
    .line 20
    shl-long/2addr v2, p2

    .line 21
    int-to-long v4, p3

    .line 22
    const-wide v6, 0xffffffffL

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    and-long/2addr v4, v6

    .line 28
    or-long/2addr v2, v4

    .line 29
    aput-wide v2, v0, v1

    .line 30
    .line 31
    add-int/lit8 p3, v1, 0x1

    .line 32
    .line 33
    int-to-long v2, p4

    .line 34
    shl-long/2addr v2, p2

    .line 35
    int-to-long v4, p5

    .line 36
    and-long/2addr v4, v6

    .line 37
    or-long/2addr v2, v4

    .line 38
    aput-wide v2, v0, p3

    .line 39
    .line 40
    add-int/lit8 p2, v1, 0x2

    .line 41
    .line 42
    move/from16 p3, p8

    .line 43
    .line 44
    int-to-long p3, p3

    .line 45
    const/16 v2, 0x3f

    .line 46
    .line 47
    shl-long/2addr p3, v2

    .line 48
    int-to-long v2, p7

    .line 49
    const/16 v4, 0x3e

    .line 50
    .line 51
    shl-long/2addr v2, v4

    .line 52
    or-long/2addr p3, v2

    .line 53
    const/4 v2, 0x1

    .line 54
    int-to-long v2, v2

    .line 55
    const/16 v4, 0x3d

    .line 56
    .line 57
    shl-long/2addr v2, v4

    .line 58
    or-long/2addr p3, v2

    .line 59
    const/4 v2, 0x0

    .line 60
    int-to-long v2, v2

    .line 61
    const/16 v4, 0x34

    .line 62
    .line 63
    shl-long/2addr v2, v4

    .line 64
    or-long/2addr p3, v2

    .line 65
    const v2, 0x3ffffff

    .line 66
    .line 67
    .line 68
    and-int v3, p6, v2

    .line 69
    .line 70
    int-to-long v5, v3

    .line 71
    const/16 v7, 0x1a

    .line 72
    .line 73
    shl-long/2addr v5, v7

    .line 74
    or-long/2addr p3, v5

    .line 75
    and-int/2addr p1, v2

    .line 76
    int-to-long v5, p1

    .line 77
    or-long/2addr p3, v5

    .line 78
    aput-wide p3, v0, p2

    .line 79
    .line 80
    if-gez p6, :cond_1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    add-int/lit8 p1, v1, -0x3

    .line 84
    .line 85
    :goto_0
    if-ltz p1, :cond_3

    .line 86
    .line 87
    add-int/lit8 p2, p1, 0x2

    .line 88
    .line 89
    aget-wide p3, v0, p2

    .line 90
    .line 91
    long-to-int v5, p3

    .line 92
    and-int/2addr v5, v2

    .line 93
    if-ne v5, v3, :cond_2

    .line 94
    .line 95
    sub-int/2addr v1, p1

    .line 96
    const-wide v2, -0x1ff0000000000001L    # -5.363123171977038E154

    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    and-long/2addr p3, v2

    .line 102
    and-int/lit16 p1, v1, 0x1ff

    .line 103
    .line 104
    int-to-long v1, p1

    .line 105
    shl-long/2addr v1, v4

    .line 106
    or-long/2addr p3, v1

    .line 107
    aput-wide p3, v0, p2

    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    add-int/lit8 p1, p1, -0x3

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    :goto_1
    return-void
.end method

.method public final markUpdated(I)V
    .locals 8

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    array-length v4, v1

    .line 11
    add-int/lit8 v4, v4, -0x2

    .line 12
    .line 13
    if-ge v3, v4, :cond_1

    .line 14
    .line 15
    if-ge v3, v2, :cond_1

    .line 16
    .line 17
    add-int/lit8 v4, v3, 0x2

    .line 18
    .line 19
    aget-wide v5, v1, v4

    .line 20
    .line 21
    long-to-int v7, v5

    .line 22
    and-int/2addr v7, v0

    .line 23
    if-ne v7, p1, :cond_0

    .line 24
    .line 25
    const-wide/high16 v2, 0x2000000000000000L

    .line 26
    .line 27
    or-long/2addr v2, v5

    .line 28
    aput-wide v2, v1, v4

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    add-int/lit8 v3, v3, 0x3

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method public final metaFor(I)J
    .locals 7

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    array-length v4, v1

    .line 11
    add-int/lit8 v4, v4, -0x2

    .line 12
    .line 13
    if-ge v3, v4, :cond_1

    .line 14
    .line 15
    if-ge v3, v2, :cond_1

    .line 16
    .line 17
    add-int/lit8 v4, v3, 0x2

    .line 18
    .line 19
    aget-wide v4, v1, v4

    .line 20
    .line 21
    long-to-int v6, v4

    .line 22
    and-int/2addr v6, v0

    .line 23
    if-ne v6, p1, :cond_0

    .line 24
    .line 25
    return-wide v4

    .line 26
    :cond_0
    add-int/lit8 v3, v3, 0x3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-wide v0, 0x1fffffffffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    return-wide v0
.end method

.method public final move(IIIII)Z
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, 0x3ffffff

    .line 8
    .line 9
    .line 10
    and-int v4, p1, v3

    .line 11
    .line 12
    iget-object v5, v0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 13
    .line 14
    iget v6, v0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    :goto_0
    array-length v9, v5

    .line 18
    add-int/lit8 v9, v9, -0x2

    .line 19
    .line 20
    if-ge v8, v9, :cond_4

    .line 21
    .line 22
    if-ge v8, v6, :cond_4

    .line 23
    .line 24
    add-int/lit8 v9, v8, 0x2

    .line 25
    .line 26
    aget-wide v10, v5, v9

    .line 27
    .line 28
    long-to-int v12, v10

    .line 29
    and-int/2addr v12, v3

    .line 30
    if-ne v12, v4, :cond_3

    .line 31
    .line 32
    aget-wide v12, v5, v8

    .line 33
    .line 34
    int-to-long v14, v1

    .line 35
    const/16 v4, 0x20

    .line 36
    .line 37
    shl-long/2addr v14, v4

    .line 38
    move/from16 v16, v3

    .line 39
    .line 40
    move/from16 p1, v4

    .line 41
    .line 42
    int-to-long v3, v2

    .line 43
    const-wide v17, 0xffffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long v3, v3, v17

    .line 49
    .line 50
    or-long/2addr v3, v14

    .line 51
    aput-wide v3, v5, v8

    .line 52
    .line 53
    add-int/lit8 v3, v8, 0x1

    .line 54
    .line 55
    move/from16 v14, p4

    .line 56
    .line 57
    int-to-long v14, v14

    .line 58
    shl-long v14, v14, p1

    .line 59
    .line 60
    move/from16 v4, p5

    .line 61
    .line 62
    move/from16 v20, v8

    .line 63
    .line 64
    const/16 v19, 0x0

    .line 65
    .line 66
    int-to-long v7, v4

    .line 67
    and-long v6, v7, v17

    .line 68
    .line 69
    or-long/2addr v6, v14

    .line 70
    aput-wide v6, v5, v3

    .line 71
    .line 72
    const-wide/high16 v3, 0x2000000000000000L

    .line 73
    .line 74
    or-long/2addr v3, v10

    .line 75
    aput-wide v3, v5, v9

    .line 76
    .line 77
    shr-long v3, v12, p1

    .line 78
    .line 79
    long-to-int v3, v3

    .line 80
    sub-int/2addr v1, v3

    .line 81
    long-to-int v3, v12

    .line 82
    sub-int/2addr v2, v3

    .line 83
    const/4 v3, 0x1

    .line 84
    if-eqz v1, :cond_0

    .line 85
    .line 86
    move v4, v3

    .line 87
    goto :goto_1

    .line 88
    :cond_0
    move/from16 v4, v19

    .line 89
    .line 90
    :goto_1
    if-eqz v2, :cond_1

    .line 91
    .line 92
    move v7, v3

    .line 93
    goto :goto_2

    .line 94
    :cond_1
    move/from16 v7, v19

    .line 95
    .line 96
    :goto_2
    or-int/2addr v4, v7

    .line 97
    if-eqz v4, :cond_2

    .line 98
    .line 99
    add-int/lit8 v8, v20, 0x3

    .line 100
    .line 101
    const-wide v4, -0xffffffc000001L

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    and-long/2addr v4, v10

    .line 107
    and-int v6, v8, v16

    .line 108
    .line 109
    int-to-long v6, v6

    .line 110
    const/16 v8, 0x1a

    .line 111
    .line 112
    shl-long/2addr v6, v8

    .line 113
    or-long/2addr v4, v6

    .line 114
    invoke-direct {v0, v4, v5, v1, v2}, Landroidx/compose/ui/spatial/RectList;->updateSubhierarchy(JII)V

    .line 115
    .line 116
    .line 117
    :cond_2
    return v3

    .line 118
    :cond_3
    move/from16 v14, p4

    .line 119
    .line 120
    move/from16 v16, v3

    .line 121
    .line 122
    move/from16 v20, v8

    .line 123
    .line 124
    const/16 v19, 0x0

    .line 125
    .line 126
    add-int/lit8 v8, v20, 0x3

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    const/16 v19, 0x0

    .line 130
    .line 131
    return v19
.end method

.method public final neighborsScoredByDistance$ui_release(IIIII)[I
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 4
    .line 5
    iget v2, v0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 6
    .line 7
    div-int/lit8 v2, v2, 0x3

    .line 8
    .line 9
    new-array v3, v2, [I

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v2, :cond_1

    .line 13
    .line 14
    mul-int/lit8 v5, v4, 0x3

    .line 15
    .line 16
    if-ltz v5, :cond_1

    .line 17
    .line 18
    array-length v6, v1

    .line 19
    add-int/lit8 v6, v6, -0x1

    .line 20
    .line 21
    if-lt v5, v6, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    aget-wide v6, v1, v5

    .line 25
    .line 26
    add-int/lit8 v5, v5, 0x1

    .line 27
    .line 28
    aget-wide v8, v1, v5

    .line 29
    .line 30
    const/16 v5, 0x20

    .line 31
    .line 32
    shr-long v10, v6, v5

    .line 33
    .line 34
    long-to-int v10, v10

    .line 35
    long-to-int v6, v6

    .line 36
    shr-long v11, v8, v5

    .line 37
    .line 38
    long-to-int v5, v11

    .line 39
    long-to-int v7, v8

    .line 40
    move/from16 v12, p1

    .line 41
    .line 42
    move/from16 v13, p2

    .line 43
    .line 44
    move/from16 v14, p3

    .line 45
    .line 46
    move/from16 v15, p4

    .line 47
    .line 48
    move/from16 v16, p5

    .line 49
    .line 50
    move/from16 v19, v5

    .line 51
    .line 52
    move/from16 v18, v6

    .line 53
    .line 54
    move/from16 v20, v7

    .line 55
    .line 56
    move/from16 v17, v10

    .line 57
    .line 58
    invoke-static/range {v12 .. v20}, Landroidx/compose/ui/spatial/RectListKt;->distanceScore(IIIIIIIII)I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    aput v5, v3, v4

    .line 63
    .line 64
    add-int/lit8 v4, v4, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    :goto_1
    return-object v3
.end method

.method public final remove(I)Z
    .locals 8

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ge v4, v5, :cond_1

    .line 15
    .line 16
    if-ge v4, v2, :cond_1

    .line 17
    .line 18
    add-int/lit8 v5, v4, 0x2

    .line 19
    .line 20
    aget-wide v6, v1, v5

    .line 21
    .line 22
    long-to-int v6, v6

    .line 23
    and-int/2addr v6, v0

    .line 24
    if-ne v6, p1, :cond_0

    .line 25
    .line 26
    const-wide/16 v2, -0x1

    .line 27
    .line 28
    aput-wide v2, v1, v4

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    add-int/2addr v4, p1

    .line 32
    aput-wide v2, v1, v4

    .line 33
    .line 34
    const-wide v2, 0x1fffffffffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    aput-wide v2, v1, v5

    .line 40
    .line 41
    return p1

    .line 42
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return v3
.end method

.method public final update(IIIII)Z
    .locals 10

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ge v4, v5, :cond_1

    .line 15
    .line 16
    if-ge v4, v2, :cond_1

    .line 17
    .line 18
    add-int/lit8 v5, v4, 0x2

    .line 19
    .line 20
    aget-wide v6, v1, v5

    .line 21
    .line 22
    long-to-int v8, v6

    .line 23
    and-int/2addr v8, v0

    .line 24
    if-ne v8, p1, :cond_0

    .line 25
    .line 26
    int-to-long p1, p2

    .line 27
    const/16 v0, 0x20

    .line 28
    .line 29
    shl-long/2addr p1, v0

    .line 30
    int-to-long v2, p3

    .line 31
    const-wide v8, 0xffffffffL

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    and-long/2addr v2, v8

    .line 37
    or-long/2addr p1, v2

    .line 38
    aput-wide p1, v1, v4

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    add-int/2addr v4, p1

    .line 42
    int-to-long p2, p4

    .line 43
    shl-long/2addr p2, v0

    .line 44
    int-to-long p4, p5

    .line 45
    and-long/2addr p4, v8

    .line 46
    or-long/2addr p2, p4

    .line 47
    aput-wide p2, v1, v4

    .line 48
    .line 49
    const-wide/high16 p2, 0x2000000000000000L

    .line 50
    .line 51
    or-long/2addr p2, v6

    .line 52
    aput-wide p2, v1, v5

    .line 53
    .line 54
    return p1

    .line 55
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return v3
.end method

.method public final updateFlagsFor(IZZ)Z
    .locals 9

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ge v4, v5, :cond_1

    .line 15
    .line 16
    if-ge v4, v2, :cond_1

    .line 17
    .line 18
    add-int/lit8 v5, v4, 0x2

    .line 19
    .line 20
    aget-wide v6, v1, v5

    .line 21
    .line 22
    long-to-int v8, v6

    .line 23
    and-int/2addr v8, v0

    .line 24
    if-ne v8, p1, :cond_0

    .line 25
    .line 26
    const-wide v2, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    and-long/2addr v2, v6

    .line 32
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 33
    .line 34
    int-to-long p1, p2

    .line 35
    mul-long/2addr p1, v6

    .line 36
    or-long/2addr p1, v2

    .line 37
    const-wide/high16 v2, -0x8000000000000000L

    .line 38
    .line 39
    int-to-long v6, p3

    .line 40
    mul-long/2addr v6, v2

    .line 41
    or-long/2addr p1, v6

    .line 42
    aput-wide p1, v1, v5

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return v3
.end method

.method public final updateSubhierarchy(III)V
    .locals 5

    .line 1
    iget v0, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    and-int/lit16 v0, v0, 0x1ff

    int-to-long v0, v0

    const/16 v2, 0x34

    shl-long/2addr v0, v2

    const/4 v2, 0x0

    int-to-long v2, v2

    const/16 v4, 0x1a

    shl-long/2addr v2, v4

    or-long/2addr v0, v2

    const v2, 0x3ffffff

    and-int/2addr p1, v2

    int-to-long v2, p1

    or-long/2addr v0, v2

    .line 2
    invoke-direct {p0, v0, v1, p2, p3}, Landroidx/compose/ui/spatial/RectList;->updateSubhierarchy(JII)V

    return-void
.end method

.method public final withRect(ILs9/g;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ls9/g;",
            ")Z"
        }
    .end annotation

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ge v4, v5, :cond_1

    .line 15
    .line 16
    if-ge v4, v2, :cond_1

    .line 17
    .line 18
    add-int/lit8 v5, v4, 0x2

    .line 19
    .line 20
    aget-wide v5, v1, v5

    .line 21
    .line 22
    long-to-int v5, v5

    .line 23
    and-int/2addr v5, v0

    .line 24
    if-ne v5, p1, :cond_0

    .line 25
    .line 26
    aget-wide v2, v1, v4

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    add-int/2addr v4, p1

    .line 30
    aget-wide v0, v1, v4

    .line 31
    .line 32
    const/16 v4, 0x20

    .line 33
    .line 34
    shr-long v5, v2, v4

    .line 35
    .line 36
    long-to-int v5, v5

    .line 37
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    long-to-int v2, v2

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    shr-long v3, v0, v4

    .line 47
    .line 48
    long-to-int v3, v3

    .line 49
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    long-to-int v0, v0

    .line 54
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-interface {p2, v5, v2, v3, v0}, Ls9/g;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    return p1

    .line 62
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    return v3
.end method

.method public final withTopLeftBottomRight(ILs9/e;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ls9/e;",
            ")Z"
        }
    .end annotation

    .line 1
    const v0, 0x3ffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/RectList;->items:[J

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/RectList;->itemsSize:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ge v4, v5, :cond_1

    .line 15
    .line 16
    if-ge v4, v2, :cond_1

    .line 17
    .line 18
    add-int/lit8 v5, v4, 0x2

    .line 19
    .line 20
    aget-wide v5, v1, v5

    .line 21
    .line 22
    long-to-int v5, v5

    .line 23
    and-int/2addr v5, v0

    .line 24
    if-ne v5, p1, :cond_0

    .line 25
    .line 26
    aget-wide v2, v1, v4

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    add-int/2addr v4, p1

    .line 30
    aget-wide v0, v1, v4

    .line 31
    .line 32
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p2, v2, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    return p1

    .line 44
    :cond_0
    add-int/lit8 v4, v4, 0x3

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return v3
.end method
