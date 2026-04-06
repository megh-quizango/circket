.class public final Landroidx/compose/animation/core/SpringSimulation;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private dampedFreq:D

.field private dampingRatio:F

.field private finalPosition:F

.field private gammaMinus:D

.field private gammaPlus:D

.field private initialized:Z

.field private naturalFreq:D


# direct methods
.method public constructor <init>(F)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 5
    .line 6
    const-wide/high16 v0, 0x4049000000000000L    # 50.0

    .line 7
    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 13
    .line 14
    const/high16 p1, 0x3f800000    # 1.0f

    .line 15
    .line 16
    iput p1, p0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 17
    .line 18
    return-void
.end method

.method private final init()V
    .locals 10

    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/core/SpringSimulation;->initialized:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 7
    .line 8
    invoke-static {}, Landroidx/compose/animation/core/SpringSimulationKt;->getUNSET()F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    cmpg-float v0, v0, v1

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    iget v0, p0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 17
    .line 18
    float-to-double v1, v0

    .line 19
    float-to-double v3, v0

    .line 20
    mul-double/2addr v1, v3

    .line 21
    const/high16 v3, 0x3f800000    # 1.0f

    .line 22
    .line 23
    cmpl-float v4, v0, v3

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    if-lez v4, :cond_1

    .line 27
    .line 28
    neg-float v0, v0

    .line 29
    float-to-double v3, v0

    .line 30
    iget-wide v6, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 31
    .line 32
    mul-double/2addr v3, v6

    .line 33
    int-to-double v8, v5

    .line 34
    sub-double/2addr v1, v8

    .line 35
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 36
    .line 37
    .line 38
    move-result-wide v8

    .line 39
    mul-double/2addr v8, v6

    .line 40
    add-double/2addr v8, v3

    .line 41
    iput-wide v8, p0, Landroidx/compose/animation/core/SpringSimulation;->gammaPlus:D

    .line 42
    .line 43
    iget v0, p0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 44
    .line 45
    neg-float v0, v0

    .line 46
    float-to-double v3, v0

    .line 47
    iget-wide v6, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 48
    .line 49
    mul-double/2addr v3, v6

    .line 50
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    mul-double/2addr v0, v6

    .line 55
    sub-double/2addr v3, v0

    .line 56
    iput-wide v3, p0, Landroidx/compose/animation/core/SpringSimulation;->gammaMinus:D

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v4, 0x0

    .line 60
    cmpl-float v4, v0, v4

    .line 61
    .line 62
    if-ltz v4, :cond_2

    .line 63
    .line 64
    cmpg-float v0, v0, v3

    .line 65
    .line 66
    if-gez v0, :cond_2

    .line 67
    .line 68
    iget-wide v3, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 69
    .line 70
    int-to-double v6, v5

    .line 71
    sub-double/2addr v6, v1

    .line 72
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 73
    .line 74
    .line 75
    move-result-wide v0

    .line 76
    mul-double/2addr v0, v3

    .line 77
    iput-wide v0, p0, Landroidx/compose/animation/core/SpringSimulation;->dampedFreq:D

    .line 78
    .line 79
    :cond_2
    :goto_0
    iput-boolean v5, p0, Landroidx/compose/animation/core/SpringSimulation;->initialized:Z

    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v1, "Error: Final position of the spring must be set before the animation starts"

    .line 85
    .line 86
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v0
.end method


# virtual methods
.method public final getAcceleration(FF)F
    .locals 6

    .line 1
    iget v0, p0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 2
    .line 3
    sub-float/2addr p1, v0

    .line 4
    iget-wide v0, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 5
    .line 6
    mul-double v2, v0, v0

    .line 7
    .line 8
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 9
    .line 10
    mul-double/2addr v0, v4

    .line 11
    iget v4, p0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 12
    .line 13
    float-to-double v4, v4

    .line 14
    mul-double/2addr v0, v4

    .line 15
    neg-double v2, v2

    .line 16
    float-to-double v4, p1

    .line 17
    mul-double/2addr v2, v4

    .line 18
    float-to-double p1, p2

    .line 19
    mul-double/2addr v0, p1

    .line 20
    sub-double/2addr v2, v0

    .line 21
    double-to-float p1, v2

    .line 22
    return p1
.end method

.method public final getDampingRatio()F
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 2
    .line 3
    return v0
.end method

.method public final getFinalPosition()F
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 2
    .line 3
    return v0
.end method

.method public final getStiffness()F
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 2
    .line 3
    mul-double/2addr v0, v0

    .line 4
    double-to-float v0, v0

    .line 5
    return v0
.end method

.method public final setDampingRatio(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    iput p1, p0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Landroidx/compose/animation/core/SpringSimulation;->initialized:Z

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string v0, "Damping ratio must be non-negative"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public final setFinalPosition(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 2
    .line 3
    return-void
.end method

.method public final setStiffness(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/SpringSimulation;->getStiffness()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v0, v0, v1

    .line 7
    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    float-to-double v0, p1

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Landroidx/compose/animation/core/SpringSimulation;->initialized:Z

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "Spring stiffness constant must be positive."

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public final updateValues-IJZedt4$animation_core_release(FFJ)J
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    invoke-direct {v0}, Landroidx/compose/animation/core/SpringSimulation;->init()V

    .line 6
    .line 7
    .line 8
    iget v2, v0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 9
    .line 10
    sub-float v2, p1, v2

    .line 11
    .line 12
    move-wide/from16 v3, p3

    .line 13
    .line 14
    long-to-double v3, v3

    .line 15
    const-wide v5, 0x408f400000000000L    # 1000.0

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    div-double/2addr v3, v5

    .line 21
    iget v5, v0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 22
    .line 23
    const/high16 v6, 0x3f800000    # 1.0f

    .line 24
    .line 25
    cmpl-float v7, v5, v6

    .line 26
    .line 27
    if-lez v7, :cond_0

    .line 28
    .line 29
    float-to-double v5, v2

    .line 30
    iget-wide v7, v0, Landroidx/compose/animation/core/SpringSimulation;->gammaMinus:D

    .line 31
    .line 32
    mul-double v9, v7, v5

    .line 33
    .line 34
    float-to-double v1, v1

    .line 35
    sub-double/2addr v9, v1

    .line 36
    iget-wide v11, v0, Landroidx/compose/animation/core/SpringSimulation;->gammaPlus:D

    .line 37
    .line 38
    sub-double v13, v7, v11

    .line 39
    .line 40
    div-double/2addr v9, v13

    .line 41
    sub-double v9, v5, v9

    .line 42
    .line 43
    mul-double/2addr v5, v7

    .line 44
    sub-double/2addr v5, v1

    .line 45
    sub-double v1, v7, v11

    .line 46
    .line 47
    div-double/2addr v5, v1

    .line 48
    mul-double/2addr v7, v3

    .line 49
    invoke-static {v7, v8}, Ljava/lang/Math;->exp(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    mul-double/2addr v1, v9

    .line 54
    iget-wide v7, v0, Landroidx/compose/animation/core/SpringSimulation;->gammaPlus:D

    .line 55
    .line 56
    mul-double/2addr v7, v3

    .line 57
    invoke-static {v7, v8}, Ljava/lang/Math;->exp(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v7

    .line 61
    mul-double/2addr v7, v5

    .line 62
    add-double/2addr v7, v1

    .line 63
    iget-wide v1, v0, Landroidx/compose/animation/core/SpringSimulation;->gammaMinus:D

    .line 64
    .line 65
    mul-double/2addr v9, v1

    .line 66
    mul-double/2addr v1, v3

    .line 67
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    mul-double/2addr v1, v9

    .line 72
    iget-wide v9, v0, Landroidx/compose/animation/core/SpringSimulation;->gammaPlus:D

    .line 73
    .line 74
    mul-double/2addr v5, v9

    .line 75
    mul-double/2addr v9, v3

    .line 76
    invoke-static {v9, v10}, Ljava/lang/Math;->exp(D)D

    .line 77
    .line 78
    .line 79
    move-result-wide v3

    .line 80
    mul-double/2addr v3, v5

    .line 81
    :goto_0
    add-double/2addr v3, v1

    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_0
    cmpg-float v6, v5, v6

    .line 85
    .line 86
    if-nez v6, :cond_1

    .line 87
    .line 88
    float-to-double v5, v1

    .line 89
    iget-wide v7, v0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 90
    .line 91
    float-to-double v1, v2

    .line 92
    mul-double v9, v7, v1

    .line 93
    .line 94
    add-double/2addr v9, v5

    .line 95
    mul-double v5, v9, v3

    .line 96
    .line 97
    add-double/2addr v5, v1

    .line 98
    neg-double v1, v7

    .line 99
    mul-double/2addr v1, v3

    .line 100
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 101
    .line 102
    .line 103
    move-result-wide v1

    .line 104
    mul-double v7, v1, v5

    .line 105
    .line 106
    iget-wide v1, v0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 107
    .line 108
    neg-double v1, v1

    .line 109
    mul-double/2addr v1, v3

    .line 110
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 111
    .line 112
    .line 113
    move-result-wide v1

    .line 114
    mul-double/2addr v1, v5

    .line 115
    iget-wide v5, v0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 116
    .line 117
    neg-double v11, v5

    .line 118
    mul-double/2addr v1, v11

    .line 119
    neg-double v5, v5

    .line 120
    mul-double/2addr v5, v3

    .line 121
    invoke-static {v5, v6}, Ljava/lang/Math;->exp(D)D

    .line 122
    .line 123
    .line 124
    move-result-wide v3

    .line 125
    mul-double/2addr v3, v9

    .line 126
    goto :goto_0

    .line 127
    :cond_1
    const/4 v6, 0x1

    .line 128
    int-to-double v6, v6

    .line 129
    iget-wide v8, v0, Landroidx/compose/animation/core/SpringSimulation;->dampedFreq:D

    .line 130
    .line 131
    div-double/2addr v6, v8

    .line 132
    float-to-double v8, v5

    .line 133
    iget-wide v10, v0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 134
    .line 135
    mul-double/2addr v8, v10

    .line 136
    float-to-double v12, v2

    .line 137
    mul-double/2addr v8, v12

    .line 138
    float-to-double v1, v1

    .line 139
    add-double/2addr v8, v1

    .line 140
    mul-double/2addr v8, v6

    .line 141
    neg-float v1, v5

    .line 142
    float-to-double v1, v1

    .line 143
    mul-double/2addr v1, v10

    .line 144
    mul-double/2addr v1, v3

    .line 145
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 146
    .line 147
    .line 148
    move-result-wide v1

    .line 149
    iget-wide v5, v0, Landroidx/compose/animation/core/SpringSimulation;->dampedFreq:D

    .line 150
    .line 151
    mul-double/2addr v5, v3

    .line 152
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 153
    .line 154
    .line 155
    move-result-wide v5

    .line 156
    mul-double/2addr v5, v12

    .line 157
    iget-wide v10, v0, Landroidx/compose/animation/core/SpringSimulation;->dampedFreq:D

    .line 158
    .line 159
    mul-double/2addr v10, v3

    .line 160
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 161
    .line 162
    .line 163
    move-result-wide v10

    .line 164
    mul-double/2addr v10, v8

    .line 165
    add-double/2addr v10, v5

    .line 166
    mul-double/2addr v1, v10

    .line 167
    iget-wide v5, v0, Landroidx/compose/animation/core/SpringSimulation;->naturalFreq:D

    .line 168
    .line 169
    neg-double v10, v5

    .line 170
    mul-double/2addr v10, v1

    .line 171
    iget v7, v0, Landroidx/compose/animation/core/SpringSimulation;->dampingRatio:F

    .line 172
    .line 173
    float-to-double v14, v7

    .line 174
    mul-double/2addr v10, v14

    .line 175
    neg-float v7, v7

    .line 176
    float-to-double v14, v7

    .line 177
    mul-double/2addr v14, v5

    .line 178
    mul-double/2addr v14, v3

    .line 179
    invoke-static {v14, v15}, Ljava/lang/Math;->exp(D)D

    .line 180
    .line 181
    .line 182
    move-result-wide v5

    .line 183
    iget-wide v14, v0, Landroidx/compose/animation/core/SpringSimulation;->dampedFreq:D

    .line 184
    .line 185
    move-wide/from16 p1, v1

    .line 186
    .line 187
    neg-double v1, v14

    .line 188
    mul-double/2addr v1, v12

    .line 189
    mul-double/2addr v14, v3

    .line 190
    invoke-static {v14, v15}, Ljava/lang/Math;->sin(D)D

    .line 191
    .line 192
    .line 193
    move-result-wide v12

    .line 194
    mul-double/2addr v12, v1

    .line 195
    iget-wide v1, v0, Landroidx/compose/animation/core/SpringSimulation;->dampedFreq:D

    .line 196
    .line 197
    mul-double/2addr v8, v1

    .line 198
    mul-double/2addr v1, v3

    .line 199
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 200
    .line 201
    .line 202
    move-result-wide v1

    .line 203
    mul-double/2addr v1, v8

    .line 204
    add-double/2addr v1, v12

    .line 205
    mul-double/2addr v1, v5

    .line 206
    add-double v3, v1, v10

    .line 207
    .line 208
    move-wide/from16 v7, p1

    .line 209
    .line 210
    :goto_1
    iget v1, v0, Landroidx/compose/animation/core/SpringSimulation;->finalPosition:F

    .line 211
    .line 212
    float-to-double v1, v1

    .line 213
    add-double/2addr v7, v1

    .line 214
    double-to-float v1, v7

    .line 215
    double-to-float v2, v3

    .line 216
    invoke-static {v1, v2}, Landroidx/compose/animation/core/SpringSimulationKt;->Motion(FF)J

    .line 217
    .line 218
    .line 219
    move-result-wide v1

    .line 220
    return-wide v1
.end method
