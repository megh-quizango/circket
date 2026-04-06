.class public final Landroidx/compose/material3/SegmentedButtonColors;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/runtime/Immutable;
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final activeBorderColor:J

.field private final activeContainerColor:J

.field private final activeContentColor:J

.field private final disabledActiveBorderColor:J

.field private final disabledActiveContainerColor:J

.field private final disabledActiveContentColor:J

.field private final disabledInactiveBorderColor:J

.field private final disabledInactiveContainerColor:J

.field private final disabledInactiveContentColor:J

.field private final inactiveBorderColor:J

.field private final inactiveContainerColor:J

.field private final inactiveContentColor:J


# direct methods
.method private constructor <init>(JJJJJJJJJJJJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 6
    iput-wide p7, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 7
    iput-wide p9, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 8
    iput-wide p11, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 9
    iput-wide p13, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    move-wide p1, p15

    .line 10
    iput-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    move-wide/from16 p1, p17

    .line 11
    iput-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    move-wide/from16 p1, p19

    .line 12
    iput-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    move-wide/from16 p1, p21

    .line 13
    iput-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    move-wide/from16 p1, p23

    .line 14
    iput-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    return-void
.end method

.method public synthetic constructor <init>(JJJJJJJJJJJJLkotlin/jvm/internal/k;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p24}, Landroidx/compose/material3/SegmentedButtonColors;-><init>(JJJJJJJJJJJJ)V

    return-void
.end method

.method public static synthetic copy-2qZNXz8$default(Landroidx/compose/material3/SegmentedButtonColors;JJJJJJJJJJJJILjava/lang/Object;)Landroidx/compose/material3/SegmentedButtonColors;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p25

    .line 4
    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-wide v2, v0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 13
    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 15
    .line 16
    if-eqz v4, :cond_1

    .line 17
    .line 18
    iget-wide v4, v0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 22
    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 24
    .line 25
    if-eqz v6, :cond_2

    .line 26
    .line 27
    iget-wide v6, v0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 31
    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 33
    .line 34
    if-eqz v8, :cond_3

    .line 35
    .line 36
    iget-wide v8, v0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-wide/from16 v8, p7

    .line 40
    .line 41
    :goto_3
    and-int/lit8 v10, v1, 0x10

    .line 42
    .line 43
    if-eqz v10, :cond_4

    .line 44
    .line 45
    iget-wide v10, v0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-wide/from16 v10, p9

    .line 49
    .line 50
    :goto_4
    and-int/lit8 v12, v1, 0x20

    .line 51
    .line 52
    if-eqz v12, :cond_5

    .line 53
    .line 54
    iget-wide v12, v0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 55
    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v12, p11

    .line 58
    .line 59
    :goto_5
    and-int/lit8 v14, v1, 0x40

    .line 60
    .line 61
    if-eqz v14, :cond_6

    .line 62
    .line 63
    iget-wide v14, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 64
    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v14, p13

    .line 67
    .line 68
    :goto_6
    move-wide/from16 v16, v2

    .line 69
    .line 70
    and-int/lit16 v2, v1, 0x80

    .line 71
    .line 72
    if-eqz v2, :cond_7

    .line 73
    .line 74
    iget-wide v2, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 75
    .line 76
    goto :goto_7

    .line 77
    :cond_7
    move-wide/from16 v2, p15

    .line 78
    .line 79
    :goto_7
    move-wide/from16 p1, v2

    .line 80
    .line 81
    and-int/lit16 v2, v1, 0x100

    .line 82
    .line 83
    if-eqz v2, :cond_8

    .line 84
    .line 85
    iget-wide v2, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 86
    .line 87
    goto :goto_8

    .line 88
    :cond_8
    move-wide/from16 v2, p17

    .line 89
    .line 90
    :goto_8
    move-wide/from16 p3, v2

    .line 91
    .line 92
    and-int/lit16 v2, v1, 0x200

    .line 93
    .line 94
    if-eqz v2, :cond_9

    .line 95
    .line 96
    iget-wide v2, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 97
    .line 98
    goto :goto_9

    .line 99
    :cond_9
    move-wide/from16 v2, p19

    .line 100
    .line 101
    :goto_9
    move-wide/from16 p5, v2

    .line 102
    .line 103
    and-int/lit16 v2, v1, 0x400

    .line 104
    .line 105
    if-eqz v2, :cond_a

    .line 106
    .line 107
    iget-wide v2, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 108
    .line 109
    goto :goto_a

    .line 110
    :cond_a
    move-wide/from16 v2, p21

    .line 111
    .line 112
    :goto_a
    and-int/lit16 v1, v1, 0x800

    .line 113
    .line 114
    if-eqz v1, :cond_b

    .line 115
    .line 116
    move-wide/from16 p7, v2

    .line 117
    .line 118
    iget-wide v1, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 119
    .line 120
    move-wide/from16 p22, p7

    .line 121
    .line 122
    move-wide/from16 p24, v1

    .line 123
    .line 124
    :goto_b
    move-wide/from16 p16, p1

    .line 125
    .line 126
    move-wide/from16 p18, p3

    .line 127
    .line 128
    move-wide/from16 p20, p5

    .line 129
    .line 130
    move-object/from16 p1, v0

    .line 131
    .line 132
    move-wide/from16 p4, v4

    .line 133
    .line 134
    move-wide/from16 p6, v6

    .line 135
    .line 136
    move-wide/from16 p8, v8

    .line 137
    .line 138
    move-wide/from16 p10, v10

    .line 139
    .line 140
    move-wide/from16 p12, v12

    .line 141
    .line 142
    move-wide/from16 p14, v14

    .line 143
    .line 144
    move-wide/from16 p2, v16

    .line 145
    .line 146
    goto :goto_c

    .line 147
    :cond_b
    move-wide/from16 p24, p23

    .line 148
    .line 149
    move-wide/from16 p22, v2

    .line 150
    .line 151
    goto :goto_b

    .line 152
    :goto_c
    invoke-virtual/range {p1 .. p25}, Landroidx/compose/material3/SegmentedButtonColors;->copy-2qZNXz8(JJJJJJJJJJJJ)Landroidx/compose/material3/SegmentedButtonColors;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    return-object v0
.end method


# virtual methods
.method public final borderColor-WaAFU9c$material3_release(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/Stable;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 6
    .line 7
    return-wide p1

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 13
    .line 14
    return-wide p1

    .line 15
    :cond_1
    if-nez p1, :cond_2

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 20
    .line 21
    return-wide p1

    .line 22
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 23
    .line 24
    return-wide p1
.end method

.method public final containerColor-WaAFU9c$material3_release(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/Stable;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 6
    .line 7
    return-wide p1

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 13
    .line 14
    return-wide p1

    .line 15
    :cond_1
    if-nez p1, :cond_2

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 20
    .line 21
    return-wide p1

    .line 22
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 23
    .line 24
    return-wide p1
.end method

.method public final contentColor-WaAFU9c$material3_release(ZZ)J
    .locals 0
    .annotation build Landroidx/compose/runtime/Stable;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 6
    .line 7
    return-wide p1

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 13
    .line 14
    return-wide p1

    .line 15
    :cond_1
    if-nez p1, :cond_2

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 20
    .line 21
    return-wide p1

    .line 22
    :cond_2
    iget-wide p1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 23
    .line 24
    return-wide p1
.end method

.method public final copy-2qZNXz8(JJJJJJJJJJJJ)Landroidx/compose/material3/SegmentedButtonColors;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-wide/16 v1, 0x10

    .line 4
    .line 5
    cmp-long v3, p1, v1

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    move-wide/from16 v6, p1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 13
    .line 14
    move-wide v6, v3

    .line 15
    :goto_0
    cmp-long v3, p3, v1

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    move-wide/from16 v8, p3

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 23
    .line 24
    move-wide v8, v3

    .line 25
    :goto_1
    cmp-long v3, p5, v1

    .line 26
    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    move-wide/from16 v10, p5

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 33
    .line 34
    move-wide v10, v3

    .line 35
    :goto_2
    cmp-long v3, p7, v1

    .line 36
    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    move-wide/from16 v12, p7

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 43
    .line 44
    move-wide v12, v3

    .line 45
    :goto_3
    cmp-long v3, p9, v1

    .line 46
    .line 47
    if-eqz v3, :cond_4

    .line 48
    .line 49
    move-wide/from16 v14, p9

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_4
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 53
    .line 54
    move-wide v14, v3

    .line 55
    :goto_4
    cmp-long v3, p11, v1

    .line 56
    .line 57
    if-eqz v3, :cond_5

    .line 58
    .line 59
    move-wide/from16 v16, p11

    .line 60
    .line 61
    goto :goto_5

    .line 62
    :cond_5
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 63
    .line 64
    move-wide/from16 v16, v3

    .line 65
    .line 66
    :goto_5
    cmp-long v3, p13, v1

    .line 67
    .line 68
    if-eqz v3, :cond_6

    .line 69
    .line 70
    move-wide/from16 v18, p13

    .line 71
    .line 72
    goto :goto_6

    .line 73
    :cond_6
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 74
    .line 75
    move-wide/from16 v18, v3

    .line 76
    .line 77
    :goto_6
    cmp-long v3, p15, v1

    .line 78
    .line 79
    if-eqz v3, :cond_7

    .line 80
    .line 81
    move-wide/from16 v20, p15

    .line 82
    .line 83
    goto :goto_7

    .line 84
    :cond_7
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 85
    .line 86
    move-wide/from16 v20, v3

    .line 87
    .line 88
    :goto_7
    cmp-long v3, p17, v1

    .line 89
    .line 90
    if-eqz v3, :cond_8

    .line 91
    .line 92
    move-wide/from16 v22, p17

    .line 93
    .line 94
    goto :goto_8

    .line 95
    :cond_8
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 96
    .line 97
    move-wide/from16 v22, v3

    .line 98
    .line 99
    :goto_8
    cmp-long v3, p19, v1

    .line 100
    .line 101
    if-eqz v3, :cond_9

    .line 102
    .line 103
    move-wide/from16 v24, p19

    .line 104
    .line 105
    goto :goto_9

    .line 106
    :cond_9
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 107
    .line 108
    move-wide/from16 v24, v3

    .line 109
    .line 110
    :goto_9
    cmp-long v3, p21, v1

    .line 111
    .line 112
    if-eqz v3, :cond_a

    .line 113
    .line 114
    move-wide/from16 v26, p21

    .line 115
    .line 116
    goto :goto_a

    .line 117
    :cond_a
    iget-wide v3, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 118
    .line 119
    move-wide/from16 v26, v3

    .line 120
    .line 121
    :goto_a
    cmp-long v1, p23, v1

    .line 122
    .line 123
    if-eqz v1, :cond_b

    .line 124
    .line 125
    move-wide/from16 v28, p23

    .line 126
    .line 127
    goto :goto_b

    .line 128
    :cond_b
    iget-wide v1, v0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 129
    .line 130
    move-wide/from16 v28, v1

    .line 131
    .line 132
    :goto_b
    new-instance v5, Landroidx/compose/material3/SegmentedButtonColors;

    .line 133
    .line 134
    const/16 v30, 0x0

    .line 135
    .line 136
    invoke-direct/range {v5 .. v30}, Landroidx/compose/material3/SegmentedButtonColors;-><init>(JJJJJJJJJJJJLkotlin/jvm/internal/k;)V

    .line 137
    .line 138
    .line 139
    return-object v5
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    const-class v2, Landroidx/compose/material3/SegmentedButtonColors;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    if-eq v2, v3, :cond_2

    .line 16
    .line 17
    return v1

    .line 18
    :cond_2
    check-cast p1, Landroidx/compose/material3/SegmentedButtonColors;

    .line 19
    .line 20
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 21
    .line 22
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 23
    .line 24
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    return v1

    .line 31
    :cond_3
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 32
    .line 33
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 34
    .line 35
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_4

    .line 40
    .line 41
    return v1

    .line 42
    :cond_4
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 43
    .line 44
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 45
    .line 46
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_5

    .line 51
    .line 52
    return v1

    .line 53
    :cond_5
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 54
    .line 55
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 56
    .line 57
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_6

    .line 62
    .line 63
    return v1

    .line 64
    :cond_6
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 65
    .line 66
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 67
    .line 68
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_7

    .line 73
    .line 74
    return v1

    .line 75
    :cond_7
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 76
    .line 77
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 78
    .line 79
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_8

    .line 84
    .line 85
    return v1

    .line 86
    :cond_8
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 87
    .line 88
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 89
    .line 90
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_9

    .line 95
    .line 96
    return v1

    .line 97
    :cond_9
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 98
    .line 99
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 100
    .line 101
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_a

    .line 106
    .line 107
    return v1

    .line 108
    :cond_a
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 109
    .line 110
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 111
    .line 112
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-nez v2, :cond_b

    .line 117
    .line 118
    return v1

    .line 119
    :cond_b
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 120
    .line 121
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 122
    .line 123
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-nez v2, :cond_c

    .line 128
    .line 129
    return v1

    .line 130
    :cond_c
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 131
    .line 132
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 133
    .line 134
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-nez v2, :cond_d

    .line 139
    .line 140
    return v1

    .line 141
    :cond_d
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 142
    .line 143
    iget-wide v4, p1, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 144
    .line 145
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/Color;->equals-impl0(JJ)Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_e

    .line 150
    .line 151
    return v1

    .line 152
    :cond_e
    return v0
.end method

.method public final getActiveBorderColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getActiveContainerColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getActiveContentColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDisabledActiveBorderColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDisabledActiveContainerColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDisabledActiveContentColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDisabledInactiveBorderColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDisabledInactiveContainerColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDisabledInactiveContentColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getInactiveBorderColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getInactiveContainerColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getInactiveContentColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeBorderColor:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/Color;->hashCode-impl(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContentColor:J

    .line 11
    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->activeContainerColor:J

    .line 17
    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveBorderColor:J

    .line 23
    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContentColor:J

    .line 29
    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->inactiveContainerColor:J

    .line 35
    .line 36
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveBorderColor:J

    .line 41
    .line 42
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContentColor:J

    .line 47
    .line 48
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledActiveContainerColor:J

    .line 53
    .line 54
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveBorderColor:J

    .line 59
    .line 60
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-wide v2, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContentColor:J

    .line 65
    .line 66
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/b;->e(JII)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget-wide v1, p0, Landroidx/compose/material3/SegmentedButtonColors;->disabledInactiveContainerColor:J

    .line 71
    .line 72
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/Color;->hashCode-impl(J)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    add-int/2addr v1, v0

    .line 77
    return v1
.end method
