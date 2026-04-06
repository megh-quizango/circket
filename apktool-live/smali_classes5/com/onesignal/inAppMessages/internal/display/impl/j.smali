.class public final synthetic Lcom/onesignal/inAppMessages/internal/display/impl/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Float;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lz2/k;

    .line 27
    .line 28
    iget-object v1, v0, Lz2/k;->j:Landroid/widget/EditText;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/Float;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 41
    .line 42
    .line 43
    iget-object v0, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->getTextView()Landroid/widget/TextView;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Ljava/lang/Float;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const/high16 v1, 0x3f800000    # 1.0f

    .line 60
    .line 61
    sub-float/2addr v1, p1

    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_1
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ls2/f;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Ljava/lang/Float;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-virtual {v0, p1}, Ls2/f;->a(F)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_2
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ljava/lang/Float;

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-virtual {v0, p1}, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;->setProgress(F)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_3
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 105
    .line 106
    sget v1, Lv2/b;->a:I

    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    invoke-static {v1, v2, p1}, Ly1/a;->c(IIF)I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    const/high16 v1, -0x67000000

    .line 118
    .line 119
    invoke-static {v1, p1}, Landroidx/core/graphics/ColorUtils;->setAlphaComponent(II)I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    invoke-virtual {v0, p1}, Landroidx/drawerlayout/widget/DrawerLayout;->setScrimColor(I)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :pswitch_4
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 128
    .line 129
    move-object v1, v0

    .line 130
    check-cast v1, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 131
    .line 132
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    move-object v2, p1

    .line 137
    check-cast v2, [F

    .line 138
    .line 139
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    int-to-float v3, p1

    .line 144
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    int-to-float v4, p1

    .line 149
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    int-to-float v5, p1

    .line 154
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    int-to-float v6, p1

    .line 159
    invoke-virtual/range {v1 .. v6}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->a([FFFFF)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :pswitch_5
    iget-object p1, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast p1, Lr/w;

    .line 166
    .line 167
    sget-boolean v0, Lr/w;->d0:Z

    .line 168
    .line 169
    iget-object v0, p1, Lr/w;->W:Lr/a;

    .line 170
    .line 171
    if-eqz v0, :cond_0

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_0
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 175
    .line 176
    sget-object v0, Lr/a;->j:Lr/a;

    .line 177
    .line 178
    :goto_0
    sget-object v1, Lr/a;->k:Lr/a;

    .line 179
    .line 180
    if-ne v0, v1, :cond_1

    .line 181
    .line 182
    invoke-virtual {p1}, Lr/w;->invalidateSelf()V

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_1
    iget-object v0, p1, Lr/w;->z:La0/b;

    .line 187
    .line 188
    if-eqz v0, :cond_2

    .line 189
    .line 190
    iget-object p1, p1, Lr/w;->k:Le0/g;

    .line 191
    .line 192
    invoke-virtual {p1}, Le0/g;->c()F

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    invoke-virtual {v0, p1}, La0/b;->q(F)V

    .line 197
    .line 198
    .line 199
    :cond_2
    :goto_1
    return-void

    .line 200
    :pswitch_6
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v0, Lg3/l;

    .line 203
    .line 204
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    check-cast p1, Ljava/lang/Float;

    .line 212
    .line 213
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    iget-object v0, v0, Lg3/q;->d:Lcom/google/android/material/internal/CheckableImageButton;

    .line 218
    .line 219
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :pswitch_7
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 224
    .line 225
    check-cast v0, Lg2/d;

    .line 226
    .line 227
    sget-object v1, Lg2/d;->z:Landroid/graphics/drawable/ColorDrawable;

    .line 228
    .line 229
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    check-cast p1, Ljava/lang/Float;

    .line 237
    .line 238
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    const/high16 v1, 0x437f0000    # 255.0f

    .line 243
    .line 244
    mul-float/2addr v1, p1

    .line 245
    float-to-int v1, v1

    .line 246
    iget-object v2, v0, Lg2/d;->j:Landroid/graphics/drawable/Drawable;

    .line 247
    .line 248
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 249
    .line 250
    .line 251
    iput p1, v0, Lg2/d;->x:F

    .line 252
    .line 253
    return-void

    .line 254
    :pswitch_8
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/display/impl/j;->b:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast v0, Landroid/view/View;

    .line 257
    .line 258
    invoke-static {v0, p1}, Lcom/onesignal/inAppMessages/internal/display/impl/k;->a(Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    nop

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
