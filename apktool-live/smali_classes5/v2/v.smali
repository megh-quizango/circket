.class public final Lv2/v;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic j:Lv2/y;


# direct methods
.method public constructor <init>(Lv2/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv2/v;->j:Lv2/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 9

    .line 1
    iget-object v0, p0, Lv2/v;->j:Lv2/y;

    .line 2
    .line 3
    iget-object v1, v0, Lv2/y;->u:[I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    aget v3, v1, v2

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    move v3, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v3, v4

    .line 17
    :goto_0
    iget-object v5, v0, Lv2/y;->r:Ls2/o;

    .line 18
    .line 19
    iget-boolean v6, v5, Ls2/o;->H:Z

    .line 20
    .line 21
    if-eq v6, v3, :cond_3

    .line 22
    .line 23
    iput-boolean v3, v5, Ls2/o;->H:Z

    .line 24
    .line 25
    iget-object v6, v5, Ls2/o;->k:Landroid/widget/LinearLayout;

    .line 26
    .line 27
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-lez v6, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-boolean v6, v5, Ls2/o;->H:Z

    .line 35
    .line 36
    if-eqz v6, :cond_2

    .line 37
    .line 38
    iget v6, v5, Ls2/o;->J:I

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    move v6, v4

    .line 42
    :goto_2
    iget-object v5, v5, Ls2/o;->j:Lcom/google/android/material/internal/NavigationMenuView;

    .line 43
    .line 44
    invoke-virtual {v5}, Landroid/view/View;->getPaddingBottom()I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    invoke-virtual {v5, v4, v6, v4, v7}, Landroid/view/View;->setPadding(IIII)V

    .line 49
    .line 50
    .line 51
    :cond_3
    if-eqz v3, :cond_4

    .line 52
    .line 53
    iget-boolean v3, v0, Lv2/y;->x:Z

    .line 54
    .line 55
    if-eqz v3, :cond_4

    .line 56
    .line 57
    move v3, v2

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    move v3, v4

    .line 60
    :goto_3
    invoke-virtual {v0, v3}, Ls2/a0;->setDrawTopInsetForeground(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-ne v3, v2, :cond_5

    .line 68
    .line 69
    move v3, v2

    .line 70
    goto :goto_4

    .line 71
    :cond_5
    move v3, v4

    .line 72
    :goto_4
    aget v5, v1, v4

    .line 73
    .line 74
    if-eqz v5, :cond_6

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    add-int/2addr v6, v5

    .line 81
    if-nez v6, :cond_8

    .line 82
    .line 83
    :cond_6
    if-eqz v3, :cond_7

    .line 84
    .line 85
    iget-boolean v5, v0, Lv2/y;->A:Z

    .line 86
    .line 87
    if-eqz v5, :cond_8

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    iget-boolean v5, v0, Lv2/y;->z:Z

    .line 91
    .line 92
    if-eqz v5, :cond_8

    .line 93
    .line 94
    :goto_5
    move v5, v2

    .line 95
    goto :goto_6

    .line 96
    :cond_8
    move v5, v4

    .line 97
    :goto_6
    invoke-virtual {v0, v5}, Ls2/a0;->setDrawLeftInsetForeground(Z)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    :goto_7
    instance-of v6, v5, Landroid/content/ContextWrapper;

    .line 105
    .line 106
    if-eqz v6, :cond_a

    .line 107
    .line 108
    instance-of v6, v5, Landroid/app/Activity;

    .line 109
    .line 110
    if-eqz v6, :cond_9

    .line 111
    .line 112
    check-cast v5, Landroid/app/Activity;

    .line 113
    .line 114
    goto :goto_8

    .line 115
    :cond_9
    check-cast v5, Landroid/content/ContextWrapper;

    .line 116
    .line 117
    invoke-virtual {v5}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    goto :goto_7

    .line 122
    :cond_a
    const/4 v5, 0x0

    .line 123
    :goto_8
    if-eqz v5, :cond_12

    .line 124
    .line 125
    const-string v6, "window"

    .line 126
    .line 127
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    check-cast v6, Landroid/view/WindowManager;

    .line 132
    .line 133
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 134
    .line 135
    const/16 v8, 0x1e

    .line 136
    .line 137
    if-lt v7, v8, :cond_b

    .line 138
    .line 139
    invoke-static {v6}, Landroidx/media3/exoplayer/source/mediaparser/a;->r(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-static {v6}, Landroidx/media3/exoplayer/source/mediaparser/a;->k(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    goto :goto_9

    .line 148
    :cond_b
    invoke-interface {v6}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    new-instance v7, Landroid/graphics/Point;

    .line 153
    .line 154
    invoke-direct {v7}, Landroid/graphics/Point;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6, v7}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    .line 158
    .line 159
    .line 160
    new-instance v6, Landroid/graphics/Rect;

    .line 161
    .line 162
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 163
    .line 164
    .line 165
    iget v8, v7, Landroid/graphics/Point;->x:I

    .line 166
    .line 167
    iput v8, v6, Landroid/graphics/Rect;->right:I

    .line 168
    .line 169
    iget v7, v7, Landroid/graphics/Point;->y:I

    .line 170
    .line 171
    iput v7, v6, Landroid/graphics/Rect;->bottom:I

    .line 172
    .line 173
    :goto_9
    invoke-virtual {v6}, Landroid/graphics/Rect;->height()I

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    sub-int/2addr v7, v8

    .line 182
    aget v8, v1, v2

    .line 183
    .line 184
    if-ne v7, v8, :cond_c

    .line 185
    .line 186
    move v7, v2

    .line 187
    goto :goto_a

    .line 188
    :cond_c
    move v7, v4

    .line 189
    :goto_a
    invoke-virtual {v5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-virtual {v5}, Landroid/view/Window;->getNavigationBarColor()I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-eqz v5, :cond_d

    .line 202
    .line 203
    move v5, v2

    .line 204
    goto :goto_b

    .line 205
    :cond_d
    move v5, v4

    .line 206
    :goto_b
    if-eqz v7, :cond_e

    .line 207
    .line 208
    if-eqz v5, :cond_e

    .line 209
    .line 210
    iget-boolean v5, v0, Lv2/y;->y:Z

    .line 211
    .line 212
    if-eqz v5, :cond_e

    .line 213
    .line 214
    move v5, v2

    .line 215
    goto :goto_c

    .line 216
    :cond_e
    move v5, v4

    .line 217
    :goto_c
    invoke-virtual {v0, v5}, Ls2/a0;->setDrawBottomInsetForeground(Z)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    aget v7, v1, v4

    .line 225
    .line 226
    if-eq v5, v7, :cond_f

    .line 227
    .line 228
    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    sub-int/2addr v5, v6

    .line 237
    aget v1, v1, v4

    .line 238
    .line 239
    if-ne v5, v1, :cond_11

    .line 240
    .line 241
    :cond_f
    if-eqz v3, :cond_10

    .line 242
    .line 243
    iget-boolean v1, v0, Lv2/y;->z:Z

    .line 244
    .line 245
    if-eqz v1, :cond_11

    .line 246
    .line 247
    goto :goto_d

    .line 248
    :cond_10
    iget-boolean v1, v0, Lv2/y;->A:Z

    .line 249
    .line 250
    if-eqz v1, :cond_11

    .line 251
    .line 252
    goto :goto_d

    .line 253
    :cond_11
    move v2, v4

    .line 254
    :goto_d
    invoke-virtual {v0, v2}, Ls2/a0;->setDrawRightInsetForeground(Z)V

    .line 255
    .line 256
    .line 257
    :cond_12
    return-void
.end method
