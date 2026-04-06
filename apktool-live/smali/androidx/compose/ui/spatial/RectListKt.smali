.class public final Landroidx/compose/ui/spatial/RectListKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final AxisEast:I = 0x3

.field public static final AxisNorth:I = 0x0

.field public static final AxisSouth:I = 0x1

.field public static final AxisWest:I = 0x2

.field public static final EverythingButLastChildOffset:J = -0x1ff0000000000001L

.field public static final EverythingButParentId:J = -0xffffffc000001L

.field public static final InitialSize:I = 0x40

.field public static final LongsPerItem:I = 0x3

.field public static final Lower26Bits:I = 0x3ffffff

.field public static final Lower9Bits:I = 0x1ff

.field private static final PackedIntsHighestBit:J = -0x7fffffff80000000L

.field private static final PackedIntsLowestBit:J = 0x100000001L

.field public static final TombStone:J = 0x1fffffffffffffffL


# direct methods
.method public static final distanceScore(IIIIIIIII)I
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    if-eq p0, p1, :cond_0

    .line 11
    .line 12
    const p0, 0x7fffffff

    .line 13
    .line 14
    .line 15
    return p0

    .line 16
    :cond_0
    move p1, p4

    .line 17
    move p4, p2

    .line 18
    move p2, p3

    .line 19
    move p3, p1

    .line 20
    move p1, p5

    .line 21
    move p5, p8

    .line 22
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/RectListKt;->distanceScoreAlongAxis(IIIIII)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_1
    move p3, p4

    .line 28
    move p5, p8

    .line 29
    move p4, p2

    .line 30
    move p2, p7

    .line 31
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/RectListKt;->distanceScoreAlongAxis(IIIIII)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_2
    move p2, p4

    .line 37
    move p4, p1

    .line 38
    move p1, p6

    .line 39
    move p6, p5

    .line 40
    move p5, p7

    .line 41
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/RectListKt;->distanceScoreAlongAxis(IIIIII)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0

    .line 46
    :cond_3
    move p4, p1

    .line 47
    move p1, p2

    .line 48
    move p6, p5

    .line 49
    move p5, p7

    .line 50
    move p2, p8

    .line 51
    invoke-static/range {p1 .. p6}, Landroidx/compose/ui/spatial/RectListKt;->distanceScoreAlongAxis(IIIIII)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    return p0
.end method

.method public static final distanceScoreAlongAxis(IIIIII)I
    .locals 0

    .line 1
    sub-int/2addr p0, p1

    .line 2
    sub-int p1, p2, p3

    .line 3
    .line 4
    invoke-static {p3, p5}, Ljava/lang/Math;->max(II)I

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    add-int/2addr p3, p1

    .line 9
    invoke-static {p2, p4}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sub-int/2addr p3, p1

    .line 14
    add-int/lit8 p0, p0, 0x1

    .line 15
    .line 16
    add-int/lit8 p3, p3, 0x1

    .line 17
    .line 18
    mul-int/2addr p3, p0

    .line 19
    return p3
.end method

.method public static final metaMarkFlags(JZZ)J
    .locals 4

    .line 1
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr p0, v0

    .line 7
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 8
    .line 9
    int-to-long v2, p2

    .line 10
    mul-long/2addr v2, v0

    .line 11
    or-long/2addr p0, v2

    .line 12
    const-wide/high16 v0, -0x8000000000000000L

    .line 13
    .line 14
    int-to-long p2, p3

    .line 15
    mul-long/2addr p2, v0

    .line 16
    or-long/2addr p0, p2

    .line 17
    return-wide p0
.end method

.method public static final metaMarkUpdated(J)J
    .locals 2

    .line 1
    const-wide/high16 v0, 0x2000000000000000L

    .line 2
    .line 3
    or-long/2addr p0, v0

    .line 4
    return-wide p0
.end method

.method public static final metaUnMarkUpdated(J)J
    .locals 2

    .line 1
    const-wide v0, -0x2000000000000001L    # -2.681561585988519E154

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr p0, v0

    .line 7
    return-wide p0
.end method

.method public static final metaWithLastChildOffset(JI)J
    .locals 2

    .line 1
    const-wide v0, -0x1ff0000000000001L    # -5.363123171977038E154

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr p0, v0

    .line 7
    and-int/lit16 p2, p2, 0x1ff

    .line 8
    .line 9
    int-to-long v0, p2

    .line 10
    const/16 p2, 0x34

    .line 11
    .line 12
    shl-long/2addr v0, p2

    .line 13
    or-long/2addr p0, v0

    .line 14
    return-wide p0
.end method

.method public static final metaWithParentId(JI)J
    .locals 2

    .line 1
    const-wide v0, -0xffffffc000001L

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr p0, v0

    .line 7
    const v0, 0x3ffffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p2, v0

    .line 11
    int-to-long v0, p2

    .line 12
    const/16 p2, 0x1a

    .line 13
    .line 14
    shl-long/2addr v0, p2

    .line 15
    or-long/2addr p0, v0

    .line 16
    return-wide p0
.end method

.method public static final metaWithUpdated(JZ)J
    .locals 2

    .line 1
    const-wide v0, -0x2000000000000001L    # -2.681561585988519E154

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long/2addr p0, v0

    .line 7
    int-to-long v0, p2

    .line 8
    const/16 p2, 0x3d

    .line 9
    .line 10
    shl-long/2addr v0, p2

    .line 11
    or-long/2addr p0, v0

    .line 12
    return-wide p0
.end method

.method public static final packMeta(IIIZZZ)J
    .locals 3

    .line 1
    int-to-long v0, p5

    .line 2
    const/16 p5, 0x3f

    .line 3
    .line 4
    shl-long/2addr v0, p5

    .line 5
    int-to-long p4, p4

    .line 6
    const/16 v2, 0x3e

    .line 7
    .line 8
    shl-long/2addr p4, v2

    .line 9
    or-long/2addr p4, v0

    .line 10
    int-to-long v0, p3

    .line 11
    const/16 p3, 0x3d

    .line 12
    .line 13
    shl-long/2addr v0, p3

    .line 14
    or-long p3, p4, v0

    .line 15
    .line 16
    and-int/lit16 p2, p2, 0x1ff

    .line 17
    .line 18
    int-to-long v0, p2

    .line 19
    const/16 p2, 0x34

    .line 20
    .line 21
    shl-long/2addr v0, p2

    .line 22
    or-long p2, p3, v0

    .line 23
    .line 24
    const p4, 0x3ffffff

    .line 25
    .line 26
    .line 27
    and-int/2addr p1, p4

    .line 28
    int-to-long v0, p1

    .line 29
    const/16 p1, 0x1a

    .line 30
    .line 31
    shl-long/2addr v0, p1

    .line 32
    or-long p1, p2, v0

    .line 33
    .line 34
    and-int/2addr p0, p4

    .line 35
    int-to-long p3, p0

    .line 36
    or-long p0, p1, p3

    .line 37
    .line 38
    return-wide p0
.end method

.method public static final packXY(II)J
    .locals 4

    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x20

    .line 3
    .line 4
    shl-long/2addr v0, p0

    .line 5
    int-to-long p0, p1

    .line 6
    const-wide v2, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr p0, v2

    .line 12
    or-long/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method public static final rectIntersectsRect(JJJJ)Z
    .locals 0

    .line 1
    sub-long/2addr p6, p0

    .line 2
    const-wide p0, 0x100000001L

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    sub-long/2addr p6, p0

    .line 8
    sub-long/2addr p2, p4

    .line 9
    sub-long/2addr p2, p0

    .line 10
    or-long p0, p6, p2

    .line 11
    .line 12
    const-wide p2, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    and-long/2addr p0, p2

    .line 18
    const-wide/16 p2, 0x0

    .line 19
    .line 20
    cmp-long p0, p0, p2

    .line 21
    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public static final toLong(Z)J
    .locals 2

    .line 1
    int-to-long v0, p0

    .line 2
    return-wide v0
.end method

.method public static final unpackMetaFocusable(J)I
    .locals 1

    .line 1
    const/16 v0, 0x3e

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public static final unpackMetaGesturable(J)I
    .locals 1

    .line 1
    const/16 v0, 0x3f

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public static final unpackMetaLastChildOffset(J)I
    .locals 1

    .line 1
    const/16 v0, 0x34

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit16 p0, p0, 0x1ff

    .line 6
    .line 7
    return p0
.end method

.method public static final unpackMetaParentId(J)I
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    const p1, 0x3ffffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p0, p1

    .line 9
    return p0
.end method

.method public static final unpackMetaUpdated(J)I
    .locals 1

    .line 1
    const/16 v0, 0x3d

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    and-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public static final unpackMetaValue(J)I
    .locals 0

    .line 1
    long-to-int p0, p0

    .line 2
    const p1, 0x3ffffff

    .line 3
    .line 4
    .line 5
    and-int/2addr p0, p1

    .line 6
    return p0
.end method

.method public static final unpackX(J)I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    return p0
.end method

.method public static final unpackY(J)I
    .locals 0

    .line 1
    long-to-int p0, p0

    .line 2
    return p0
.end method
