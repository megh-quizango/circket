.class public final Le2/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls2/m0;


# instance fields
.field public final synthetic j:Z

.field public final synthetic k:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le2/b;->k:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 5
    .line 6
    iput-boolean p2, p0, Le2/b;->j:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Ls2/n0;)Landroidx/core/view/WindowInsetsCompat;
    .locals 11

    .line 1
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->systemBars()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2, v0}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->mandatorySystemGestures()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p2, v1}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Le2/b;->k:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 18
    .line 19
    iget-boolean v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x:Z

    .line 20
    .line 21
    iget v4, v0, Landroidx/core/graphics/Insets;->top:I

    .line 22
    .line 23
    iput v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->F:I

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x1

    .line 31
    if-ne v4, v6, :cond_0

    .line 32
    .line 33
    move v4, v6

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v4, v5

    .line 36
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    invoke-virtual {p2}, Landroidx/core/view/WindowInsetsCompat;->getSystemWindowInsetBottom()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    iput v7, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 55
    .line 56
    iget v10, p3, Ls2/n0;->d:I

    .line 57
    .line 58
    add-int/2addr v7, v10

    .line 59
    :cond_1
    iget-boolean v10, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:Z

    .line 60
    .line 61
    if-eqz v10, :cond_3

    .line 62
    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    iget v8, p3, Ls2/n0;->c:I

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    iget v8, p3, Ls2/n0;->a:I

    .line 69
    .line 70
    :goto_1
    iget v10, v0, Landroidx/core/graphics/Insets;->left:I

    .line 71
    .line 72
    add-int/2addr v8, v10

    .line 73
    :cond_3
    iget-boolean v10, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->z:Z

    .line 74
    .line 75
    if-eqz v10, :cond_5

    .line 76
    .line 77
    if-eqz v4, :cond_4

    .line 78
    .line 79
    iget p3, p3, Ls2/n0;->a:I

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    iget p3, p3, Ls2/n0;->c:I

    .line 83
    .line 84
    :goto_2
    iget v4, v0, Landroidx/core/graphics/Insets;->right:I

    .line 85
    .line 86
    add-int v9, p3, v4

    .line 87
    .line 88
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 93
    .line 94
    iget-boolean v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B:Z

    .line 95
    .line 96
    if-eqz v4, :cond_6

    .line 97
    .line 98
    iget v4, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 99
    .line 100
    iget v10, v0, Landroidx/core/graphics/Insets;->left:I

    .line 101
    .line 102
    if-eq v4, v10, :cond_6

    .line 103
    .line 104
    iput v10, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 105
    .line 106
    move v5, v6

    .line 107
    :cond_6
    iget-boolean v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C:Z

    .line 108
    .line 109
    if-eqz v4, :cond_7

    .line 110
    .line 111
    iget v4, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 112
    .line 113
    iget v10, v0, Landroidx/core/graphics/Insets;->right:I

    .line 114
    .line 115
    if-eq v4, v10, :cond_7

    .line 116
    .line 117
    iput v10, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 118
    .line 119
    move v5, v6

    .line 120
    :cond_7
    iget-boolean v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D:Z

    .line 121
    .line 122
    if-eqz v4, :cond_8

    .line 123
    .line 124
    iget v4, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 125
    .line 126
    iget v0, v0, Landroidx/core/graphics/Insets;->top:I

    .line 127
    .line 128
    if-eq v4, v0, :cond_8

    .line 129
    .line 130
    iput v0, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_8
    move v6, v5

    .line 134
    :goto_3
    if-eqz v6, :cond_9

    .line 135
    .line 136
    invoke-virtual {p1, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    .line 138
    .line 139
    :cond_9
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 140
    .line 141
    .line 142
    move-result p3

    .line 143
    invoke-virtual {p1, v8, p3, v9, v7}, Landroid/view/View;->setPadding(IIII)V

    .line 144
    .line 145
    .line 146
    iget-boolean p1, p0, Le2/b;->j:Z

    .line 147
    .line 148
    if-eqz p1, :cond_a

    .line 149
    .line 150
    iget p3, v1, Landroidx/core/graphics/Insets;->bottom:I

    .line 151
    .line 152
    iput p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->v:I

    .line 153
    .line 154
    :cond_a
    if-nez v3, :cond_c

    .line 155
    .line 156
    if-eqz p1, :cond_b

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_b
    return-object p2

    .line 160
    :cond_c
    :goto_4
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x()V

    .line 161
    .line 162
    .line 163
    return-object p2
.end method
