.class public final Lz2/k;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lcom/google/android/material/search/SearchView;

.field public final b:Landroid/view/View;

.field public final c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

.field public final d:Landroid/widget/FrameLayout;

.field public final e:Landroid/widget/FrameLayout;

.field public final f:Lcom/google/android/material/appbar/MaterialToolbar;

.field public final g:Landroidx/appcompat/widget/Toolbar;

.field public final h:Landroid/widget/LinearLayout;

.field public final i:Landroid/widget/TextView;

.field public final j:Landroid/widget/EditText;

.field public final k:Landroid/widget/ImageButton;

.field public final l:Landroid/view/View;

.field public final m:Lcom/google/android/material/internal/TouchObserverFrameLayout;

.field public final n:Lu2/i;

.field public o:Landroid/animation/AnimatorSet;

.field public p:Lcom/google/android/material/search/SearchBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/SearchView;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/google/android/material/search/SearchView;->j:Landroid/view/View;

    .line 7
    .line 8
    iput-object v0, p0, Lz2/k;->b:Landroid/view/View;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/android/material/search/SearchView;->k:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 11
    .line 12
    iput-object v0, p0, Lz2/k;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->n:Landroid/widget/FrameLayout;

    .line 15
    .line 16
    iput-object v1, p0, Lz2/k;->d:Landroid/widget/FrameLayout;

    .line 17
    .line 18
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->o:Landroid/widget/FrameLayout;

    .line 19
    .line 20
    iput-object v1, p0, Lz2/k;->e:Landroid/widget/FrameLayout;

    .line 21
    .line 22
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->p:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 23
    .line 24
    iput-object v1, p0, Lz2/k;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 25
    .line 26
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->q:Landroidx/appcompat/widget/Toolbar;

    .line 27
    .line 28
    iput-object v1, p0, Lz2/k;->g:Landroidx/appcompat/widget/Toolbar;

    .line 29
    .line 30
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->r:Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v1, p0, Lz2/k;->i:Landroid/widget/TextView;

    .line 33
    .line 34
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->t:Landroid/widget/EditText;

    .line 35
    .line 36
    iput-object v1, p0, Lz2/k;->j:Landroid/widget/EditText;

    .line 37
    .line 38
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->u:Landroid/widget/ImageButton;

    .line 39
    .line 40
    iput-object v1, p0, Lz2/k;->k:Landroid/widget/ImageButton;

    .line 41
    .line 42
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->v:Landroid/view/View;

    .line 43
    .line 44
    iput-object v1, p0, Lz2/k;->l:Landroid/view/View;

    .line 45
    .line 46
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->w:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 47
    .line 48
    iput-object v1, p0, Lz2/k;->m:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 49
    .line 50
    iget-object p1, p1, Lcom/google/android/material/search/SearchView;->s:Landroid/widget/LinearLayout;

    .line 51
    .line 52
    iput-object p1, p0, Lz2/k;->h:Landroid/widget/LinearLayout;

    .line 53
    .line 54
    new-instance p1, Lu2/i;

    .line 55
    .line 56
    invoke-direct {p1, v0}, Lu2/i;-><init>(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lz2/k;->n:Lu2/i;

    .line 60
    .line 61
    return-void
.end method

.method public static a(Lz2/k;F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/k;->k:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lz2/k;->l:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lz2/k;->m:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 17
    .line 18
    iget-boolean v0, v0, Lcom/google/android/material/search/SearchView;->G:Z

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lz2/k;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 23
    .line 24
    invoke-static {p0}, Ls2/j0;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public static h(Landroid/view/View;IIZ)Landroid/animation/AnimatorSet;
    .locals 8

    .line 1
    int-to-float p1, p1

    .line 2
    const/4 v0, 0x2

    .line 3
    new-array v1, v0, [F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aput p1, v1, v2

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    aput v3, v1, p1

    .line 11
    .line 12
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    filled-new-array {p0}, [Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    new-instance v5, Ls2/m;

    .line 21
    .line 22
    new-instance v6, Lg3/z;

    .line 23
    .line 24
    const/4 v7, 0x4

    .line 25
    invoke-direct {v6, v7}, Lg3/z;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v5, v6, v4}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 32
    .line 33
    .line 34
    int-to-float p2, p2

    .line 35
    new-array v4, v0, [F

    .line 36
    .line 37
    aput p2, v4, v2

    .line 38
    .line 39
    aput v3, v4, p1

    .line 40
    .line 41
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    filled-new-array {p0}, [Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Ls2/m;->a([Landroid/view/View;)Ls2/m;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p2, p0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Landroid/animation/AnimatorSet;

    .line 57
    .line 58
    invoke-direct {p0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 59
    .line 60
    .line 61
    new-array v0, v0, [Landroid/animation/Animator;

    .line 62
    .line 63
    aput-object v1, v0, v2

    .line 64
    .line 65
    aput-object p2, v0, p1

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 68
    .line 69
    .line 70
    if-eqz p3, :cond_0

    .line 71
    .line 72
    const-wide/16 p1, 0x12c

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const-wide/16 p1, 0xfa

    .line 76
    .line 77
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 78
    .line 79
    .line 80
    sget-object p1, Ly1/a;->b:Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;

    .line 81
    .line 82
    invoke-static {p3, p1}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 87
    .line 88
    .line 89
    return-object p0
.end method


# virtual methods
.method public final b(Landroid/animation/AnimatorSet;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lz2/k;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 2
    .line 3
    invoke-static {v0}, Ls2/j0;->b(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Landroidx/core/graphics/drawable/DrawableCompat;->unwrap(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 20
    .line 21
    iget-boolean v2, v2, Lcom/google/android/material/search/SearchView;->F:Z

    .line 22
    .line 23
    if-eqz v2, :cond_4

    .line 24
    .line 25
    instance-of v2, v1, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x1

    .line 29
    const/4 v5, 0x2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    move-object v2, v1

    .line 33
    check-cast v2, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;

    .line 34
    .line 35
    new-array v6, v5, [F

    .line 36
    .line 37
    fill-array-data v6, :array_0

    .line 38
    .line 39
    .line 40
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    new-instance v7, Lcom/onesignal/inAppMessages/internal/display/impl/j;

    .line 45
    .line 46
    const/4 v8, 0x6

    .line 47
    invoke-direct {v7, v2, v8}, Lcom/onesignal/inAppMessages/internal/display/impl/j;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v7}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 51
    .line 52
    .line 53
    new-array v2, v4, [Landroid/animation/Animator;

    .line 54
    .line 55
    aput-object v6, v2, v3

    .line 56
    .line 57
    invoke-virtual {p1, v2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    instance-of v2, v1, Ls2/f;

    .line 61
    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    check-cast v1, Ls2/f;

    .line 65
    .line 66
    new-array v2, v5, [F

    .line 67
    .line 68
    fill-array-data v2, :array_1

    .line 69
    .line 70
    .line 71
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    new-instance v6, Lcom/onesignal/inAppMessages/internal/display/impl/j;

    .line 76
    .line 77
    const/4 v7, 0x7

    .line 78
    invoke-direct {v6, v1, v7}, Lcom/onesignal/inAppMessages/internal/display/impl/j;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 82
    .line 83
    .line 84
    new-array v1, v4, [Landroid/animation/Animator;

    .line 85
    .line 86
    aput-object v2, v1, v3

    .line 87
    .line 88
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_3

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    new-array v1, v5, [F

    .line 103
    .line 104
    fill-array-data v1, :array_2

    .line 105
    .line 106
    .line 107
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    new-instance v2, Lcom/onesignal/inAppMessages/internal/display/impl/j;

    .line 112
    .line 113
    const/16 v5, 0x9

    .line 114
    .line 115
    invoke-direct {v2, v0, v5}, Lcom/onesignal/inAppMessages/internal/display/impl/j;-><init>(Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 119
    .line 120
    .line 121
    new-array v0, v4, [Landroid/animation/Animator;

    .line 122
    .line 123
    aput-object v1, v0, v3

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_4
    instance-of p1, v1, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;

    .line 130
    .line 131
    const/high16 v0, 0x3f800000    # 1.0f

    .line 132
    .line 133
    if-eqz p1, :cond_5

    .line 134
    .line 135
    move-object p1, v1

    .line 136
    check-cast p1, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;->setProgress(F)V

    .line 139
    .line 140
    .line 141
    :cond_5
    instance-of p1, v1, Ls2/f;

    .line 142
    .line 143
    if-eqz p1, :cond_6

    .line 144
    .line 145
    check-cast v1, Ls2/f;

    .line 146
    .line 147
    invoke-virtual {v1, v0}, Ls2/f;->a(F)V

    .line 148
    .line 149
    .line 150
    :cond_6
    :goto_0
    return-void

    .line 151
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final c(Z)Landroid/animation/AnimatorSet;
    .locals 12

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lz2/k;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 7
    .line 8
    invoke-static {v1}, Ls2/j0;->b(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x4

    .line 13
    const/4 v4, 0x2

    .line 14
    const/4 v5, 0x1

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v7, 0x0

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v8, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 21
    .line 22
    invoke-static {v8}, Ls2/j0;->b(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    invoke-virtual {p0, v8, v2}, Lz2/k;->j(Landroid/view/View;Landroid/view/View;)I

    .line 27
    .line 28
    .line 29
    move-result v8

    .line 30
    int-to-float v8, v8

    .line 31
    new-array v9, v4, [F

    .line 32
    .line 33
    aput v8, v9, v6

    .line 34
    .line 35
    aput v7, v9, v5

    .line 36
    .line 37
    invoke-static {v9}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    new-array v9, v5, [Landroid/view/View;

    .line 42
    .line 43
    aput-object v2, v9, v6

    .line 44
    .line 45
    new-instance v10, Ls2/m;

    .line 46
    .line 47
    new-instance v11, Lg3/z;

    .line 48
    .line 49
    invoke-direct {v11, v3}, Lg3/z;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-direct {v10, v11, v9}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8, v10}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lz2/k;->f()I

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    int-to-float v9, v9

    .line 63
    new-array v10, v4, [F

    .line 64
    .line 65
    aput v9, v10, v6

    .line 66
    .line 67
    aput v7, v10, v5

    .line 68
    .line 69
    invoke-static {v10}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    new-array v10, v5, [Landroid/view/View;

    .line 74
    .line 75
    aput-object v2, v10, v6

    .line 76
    .line 77
    invoke-static {v10}, Ls2/m;->a([Landroid/view/View;)Ls2/m;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v9, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 82
    .line 83
    .line 84
    new-array v2, v4, [Landroid/animation/Animator;

    .line 85
    .line 86
    aput-object v8, v2, v6

    .line 87
    .line 88
    aput-object v9, v2, v5

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    invoke-static {v1}, Ls2/j0;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-nez v1, :cond_1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_1
    iget-object v2, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 101
    .line 102
    invoke-static {v2}, Ls2/j0;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {p0, v2, v1}, Lz2/k;->j(Landroid/view/View;Landroid/view/View;)I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    int-to-float v2, v2

    .line 111
    new-array v8, v4, [F

    .line 112
    .line 113
    aput v2, v8, v6

    .line 114
    .line 115
    aput v7, v8, v5

    .line 116
    .line 117
    invoke-static {v8}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-array v8, v5, [Landroid/view/View;

    .line 122
    .line 123
    aput-object v1, v8, v6

    .line 124
    .line 125
    new-instance v9, Ls2/m;

    .line 126
    .line 127
    new-instance v10, Lg3/z;

    .line 128
    .line 129
    invoke-direct {v10, v3}, Lg3/z;-><init>(I)V

    .line 130
    .line 131
    .line 132
    invoke-direct {v9, v10, v8}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v9}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Lz2/k;->f()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    int-to-float v3, v3

    .line 143
    new-array v8, v4, [F

    .line 144
    .line 145
    aput v3, v8, v6

    .line 146
    .line 147
    aput v7, v8, v5

    .line 148
    .line 149
    invoke-static {v8}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    new-array v7, v5, [Landroid/view/View;

    .line 154
    .line 155
    aput-object v1, v7, v6

    .line 156
    .line 157
    invoke-static {v7}, Ls2/m;->a([Landroid/view/View;)Ls2/m;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v3, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 162
    .line 163
    .line 164
    new-array v1, v4, [Landroid/animation/Animator;

    .line 165
    .line 166
    aput-object v2, v1, v6

    .line 167
    .line 168
    aput-object v3, v1, v5

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 171
    .line 172
    .line 173
    :goto_1
    if-eqz p1, :cond_2

    .line 174
    .line 175
    const-wide/16 v1, 0x12c

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_2
    const-wide/16 v1, 0xfa

    .line 179
    .line 180
    :goto_2
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 181
    .line 182
    .line 183
    sget-object v1, Ly1/a;->b:Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;

    .line 184
    .line 185
    invoke-static {p1, v1}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 190
    .line 191
    .line 192
    return-object v0
.end method

.method public final d(Z)Landroid/animation/AnimatorSet;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 6
    .line 7
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lz2/k;->o:Landroid/animation/AnimatorSet;

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x2

    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 19
    .line 20
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v3}, Lz2/k;->b(Landroid/animation/AnimatorSet;)V

    .line 24
    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const-wide/16 v11, 0x12c

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-wide/16 v11, 0xfa

    .line 32
    .line 33
    :goto_0
    invoke-virtual {v3, v11, v12}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 34
    .line 35
    .line 36
    sget-object v11, Ly1/a;->b:Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;

    .line 37
    .line 38
    invoke-static {v1, v11}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 39
    .line 40
    .line 41
    move-result-object v11

    .line 42
    invoke-virtual {v3, v11}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual/range {p0 .. p1}, Lz2/k;->c(Z)Landroid/animation/AnimatorSet;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    new-array v12, v5, [Landroid/animation/Animator;

    .line 50
    .line 51
    aput-object v3, v12, v6

    .line 52
    .line 53
    aput-object v11, v12, v4

    .line 54
    .line 55
    invoke-virtual {v2, v12}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 56
    .line 57
    .line 58
    :goto_1
    if-eqz v1, :cond_2

    .line 59
    .line 60
    sget-object v3, Ly1/a;->a:Landroid/view/animation/LinearInterpolator;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    sget-object v3, Ly1/a;->b:Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;

    .line 64
    .line 65
    :goto_2
    new-array v11, v5, [F

    .line 66
    .line 67
    fill-array-data v11, :array_0

    .line 68
    .line 69
    .line 70
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const-wide/16 v12, 0x12c

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    const-wide/16 v12, 0xfa

    .line 80
    .line 81
    :goto_3
    invoke-virtual {v11, v12, v13}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 82
    .line 83
    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    const-wide/16 v14, 0x64

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    const-wide/16 v14, 0x0

    .line 90
    .line 91
    :goto_4
    invoke-virtual {v11, v14, v15}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 92
    .line 93
    .line 94
    invoke-static {v1, v3}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v11, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 99
    .line 100
    .line 101
    iget-object v3, v0, Lz2/k;->b:Landroid/view/View;

    .line 102
    .line 103
    filled-new-array {v3}, [Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    new-instance v14, Ls2/m;

    .line 108
    .line 109
    new-instance v15, Lg3/z;

    .line 110
    .line 111
    const/4 v7, 0x7

    .line 112
    invoke-direct {v15, v7}, Lg3/z;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-direct {v14, v15, v3}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v11, v14}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 119
    .line 120
    .line 121
    iget-object v3, v0, Lz2/k;->n:Lu2/i;

    .line 122
    .line 123
    iget-object v8, v3, Lu2/i;->j:Landroid/graphics/Rect;

    .line 124
    .line 125
    iget-object v14, v3, Lu2/i;->k:Landroid/graphics/Rect;

    .line 126
    .line 127
    iget-object v15, v0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 128
    .line 129
    if-eqz v8, :cond_5

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_5
    new-instance v8, Landroid/graphics/Rect;

    .line 133
    .line 134
    invoke-virtual {v15}, Landroid/view/View;->getLeft()I

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    invoke-virtual {v15}, Landroid/view/View;->getTop()I

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    invoke-virtual {v15}, Landroid/view/View;->getRight()I

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    invoke-virtual {v15}, Landroid/view/View;->getBottom()I

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    invoke-direct {v8, v9, v10, v12, v13}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 151
    .line 152
    .line 153
    :goto_5
    iget-object v9, v0, Lz2/k;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 154
    .line 155
    if-eqz v14, :cond_6

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_6
    iget-object v10, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 159
    .line 160
    invoke-static {v9, v10}, Ls2/o0;->a(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 161
    .line 162
    .line 163
    move-result-object v14

    .line 164
    :goto_6
    new-instance v10, Landroid/graphics/Rect;

    .line 165
    .line 166
    invoke-direct {v10, v14}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 167
    .line 168
    .line 169
    iget-object v12, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 170
    .line 171
    invoke-virtual {v12}, Lcom/google/android/material/search/SearchBar;->getCornerSize()F

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    invoke-virtual {v9}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->getCornerRadii()[F

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-virtual {v3}, Lu2/i;->c()[F

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    aget v13, v9, v6

    .line 184
    .line 185
    move/from16 v18, v6

    .line 186
    .line 187
    aget v6, v3, v18

    .line 188
    .line 189
    invoke-static {v13, v6}, Ljava/lang/Math;->max(FF)F

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    aget v13, v9, v4

    .line 194
    .line 195
    move/from16 v19, v7

    .line 196
    .line 197
    aget v7, v3, v4

    .line 198
    .line 199
    invoke-static {v13, v7}, Ljava/lang/Math;->max(FF)F

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    aget v13, v9, v5

    .line 204
    .line 205
    move/from16 v20, v4

    .line 206
    .line 207
    aget v4, v3, v5

    .line 208
    .line 209
    invoke-static {v13, v4}, Ljava/lang/Math;->max(FF)F

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    const/16 v21, 0x3

    .line 214
    .line 215
    aget v13, v9, v21

    .line 216
    .line 217
    move/from16 v22, v5

    .line 218
    .line 219
    aget v5, v3, v21

    .line 220
    .line 221
    invoke-static {v13, v5}, Ljava/lang/Math;->max(FF)F

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    const/16 v23, 0x4

    .line 226
    .line 227
    aget v13, v9, v23

    .line 228
    .line 229
    move-object/from16 v24, v3

    .line 230
    .line 231
    aget v3, v24, v23

    .line 232
    .line 233
    invoke-static {v13, v3}, Ljava/lang/Math;->max(FF)F

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    const/16 v25, 0x5

    .line 238
    .line 239
    aget v13, v9, v25

    .line 240
    .line 241
    move/from16 v26, v3

    .line 242
    .line 243
    aget v3, v24, v25

    .line 244
    .line 245
    invoke-static {v13, v3}, Ljava/lang/Math;->max(FF)F

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    const/16 v27, 0x6

    .line 250
    .line 251
    aget v13, v9, v27

    .line 252
    .line 253
    move/from16 v28, v3

    .line 254
    .line 255
    aget v3, v24, v27

    .line 256
    .line 257
    invoke-static {v13, v3}, Ljava/lang/Math;->max(FF)F

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    aget v9, v9, v19

    .line 262
    .line 263
    aget v13, v24, v19

    .line 264
    .line 265
    invoke-static {v9, v13}, Ljava/lang/Math;->max(FF)F

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    const/16 v13, 0x8

    .line 270
    .line 271
    move/from16 v24, v3

    .line 272
    .line 273
    new-array v3, v13, [F

    .line 274
    .line 275
    aput v6, v3, v18

    .line 276
    .line 277
    aput v7, v3, v20

    .line 278
    .line 279
    aput v4, v3, v22

    .line 280
    .line 281
    aput v5, v3, v21

    .line 282
    .line 283
    aput v26, v3, v23

    .line 284
    .line 285
    aput v28, v3, v25

    .line 286
    .line 287
    aput v24, v3, v27

    .line 288
    .line 289
    aput v9, v3, v19

    .line 290
    .line 291
    new-instance v4, Ls2/x;

    .line 292
    .line 293
    invoke-direct {v4, v10}, Ls2/x;-><init>(Landroid/graphics/Rect;)V

    .line 294
    .line 295
    .line 296
    filled-new-array {v14, v8}, [Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    invoke-static {v4, v5}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    new-instance v5, Lz2/i;

    .line 305
    .line 306
    invoke-direct {v5, v0, v12, v3, v10}, Lz2/i;-><init>(Lz2/k;F[FLandroid/graphics/Rect;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 310
    .line 311
    .line 312
    if-eqz v1, :cond_7

    .line 313
    .line 314
    const-wide/16 v5, 0x12c

    .line 315
    .line 316
    goto :goto_7

    .line 317
    :cond_7
    const-wide/16 v5, 0xfa

    .line 318
    .line 319
    :goto_7
    invoke-virtual {v4, v5, v6}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 320
    .line 321
    .line 322
    sget-object v3, Ly1/a;->b:Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;

    .line 323
    .line 324
    invoke-static {v1, v3}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 325
    .line 326
    .line 327
    move-result-object v5

    .line 328
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 329
    .line 330
    .line 331
    move/from16 v5, v22

    .line 332
    .line 333
    new-array v6, v5, [F

    .line 334
    .line 335
    fill-array-data v6, :array_1

    .line 336
    .line 337
    .line 338
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    if-eqz v1, :cond_8

    .line 343
    .line 344
    const-wide/16 v6, 0x32

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_8
    const-wide/16 v6, 0x2a

    .line 348
    .line 349
    :goto_8
    invoke-virtual {v5, v6, v7}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 350
    .line 351
    .line 352
    if-eqz v1, :cond_9

    .line 353
    .line 354
    const-wide/16 v6, 0xfa

    .line 355
    .line 356
    goto :goto_9

    .line 357
    :cond_9
    const-wide/16 v6, 0x0

    .line 358
    .line 359
    :goto_9
    invoke-virtual {v5, v6, v7}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 360
    .line 361
    .line 362
    sget-object v6, Ly1/a;->a:Landroid/view/animation/LinearInterpolator;

    .line 363
    .line 364
    invoke-static {v1, v6}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 365
    .line 366
    .line 367
    move-result-object v7

    .line 368
    invoke-virtual {v5, v7}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 369
    .line 370
    .line 371
    move/from16 v7, v20

    .line 372
    .line 373
    new-array v8, v7, [Landroid/view/View;

    .line 374
    .line 375
    iget-object v7, v0, Lz2/k;->k:Landroid/widget/ImageButton;

    .line 376
    .line 377
    aput-object v7, v8, v18

    .line 378
    .line 379
    new-instance v7, Ls2/m;

    .line 380
    .line 381
    new-instance v9, Lg3/z;

    .line 382
    .line 383
    move/from16 v10, v19

    .line 384
    .line 385
    invoke-direct {v9, v10}, Lg3/z;-><init>(I)V

    .line 386
    .line 387
    .line 388
    invoke-direct {v7, v9, v8}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v5, v7}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 392
    .line 393
    .line 394
    new-instance v7, Landroid/animation/AnimatorSet;

    .line 395
    .line 396
    invoke-direct {v7}, Landroid/animation/AnimatorSet;-><init>()V

    .line 397
    .line 398
    .line 399
    const/4 v8, 0x2

    .line 400
    new-array v9, v8, [F

    .line 401
    .line 402
    fill-array-data v9, :array_2

    .line 403
    .line 404
    .line 405
    invoke-static {v9}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 406
    .line 407
    .line 408
    move-result-object v8

    .line 409
    if-eqz v1, :cond_a

    .line 410
    .line 411
    const-wide/16 v9, 0x96

    .line 412
    .line 413
    goto :goto_a

    .line 414
    :cond_a
    const-wide/16 v9, 0x53

    .line 415
    .line 416
    :goto_a
    invoke-virtual {v8, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 417
    .line 418
    .line 419
    if-eqz v1, :cond_b

    .line 420
    .line 421
    const-wide/16 v9, 0x4b

    .line 422
    .line 423
    goto :goto_b

    .line 424
    :cond_b
    const-wide/16 v9, 0x0

    .line 425
    .line 426
    :goto_b
    invoke-virtual {v8, v9, v10}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 427
    .line 428
    .line 429
    invoke-static {v1, v6}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    invoke-virtual {v8, v9}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 434
    .line 435
    .line 436
    const/4 v9, 0x2

    .line 437
    new-array v10, v9, [Landroid/view/View;

    .line 438
    .line 439
    iget-object v9, v0, Lz2/k;->l:Landroid/view/View;

    .line 440
    .line 441
    aput-object v9, v10, v18

    .line 442
    .line 443
    iget-object v12, v0, Lz2/k;->m:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 444
    .line 445
    const/16 v20, 0x1

    .line 446
    .line 447
    aput-object v12, v10, v20

    .line 448
    .line 449
    new-instance v14, Ls2/m;

    .line 450
    .line 451
    new-instance v13, Lg3/z;

    .line 452
    .line 453
    move-object/from16 v17, v4

    .line 454
    .line 455
    const/4 v4, 0x7

    .line 456
    invoke-direct {v13, v4}, Lg3/z;-><init>(I)V

    .line 457
    .line 458
    .line 459
    invoke-direct {v14, v13, v10}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v8, v14}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 466
    .line 467
    .line 468
    move-result v4

    .line 469
    int-to-float v4, v4

    .line 470
    const v10, 0x3d4cccd0    # 0.050000012f

    .line 471
    .line 472
    .line 473
    mul-float/2addr v4, v10

    .line 474
    const/high16 v10, 0x40000000    # 2.0f

    .line 475
    .line 476
    div-float/2addr v4, v10

    .line 477
    const/4 v10, 0x2

    .line 478
    new-array v13, v10, [F

    .line 479
    .line 480
    aput v4, v13, v18

    .line 481
    .line 482
    const/4 v4, 0x0

    .line 483
    const/16 v20, 0x1

    .line 484
    .line 485
    aput v4, v13, v20

    .line 486
    .line 487
    invoke-static {v13}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    if-eqz v1, :cond_c

    .line 492
    .line 493
    const-wide/16 v13, 0x12c

    .line 494
    .line 495
    goto :goto_c

    .line 496
    :cond_c
    const-wide/16 v13, 0xfa

    .line 497
    .line 498
    :goto_c
    invoke-virtual {v4, v13, v14}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 499
    .line 500
    .line 501
    invoke-static {v1, v3}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 502
    .line 503
    .line 504
    move-result-object v10

    .line 505
    invoke-virtual {v4, v10}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 506
    .line 507
    .line 508
    filled-new-array {v9}, [Landroid/view/View;

    .line 509
    .line 510
    .line 511
    move-result-object v9

    .line 512
    invoke-static {v9}, Ls2/m;->a([Landroid/view/View;)Ls2/m;

    .line 513
    .line 514
    .line 515
    move-result-object v9

    .line 516
    invoke-virtual {v4, v9}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 517
    .line 518
    .line 519
    const/4 v9, 0x2

    .line 520
    new-array v10, v9, [F

    .line 521
    .line 522
    fill-array-data v10, :array_3

    .line 523
    .line 524
    .line 525
    invoke-static {v10}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 526
    .line 527
    .line 528
    move-result-object v9

    .line 529
    if-eqz v1, :cond_d

    .line 530
    .line 531
    const-wide/16 v13, 0x12c

    .line 532
    .line 533
    goto :goto_d

    .line 534
    :cond_d
    const-wide/16 v13, 0xfa

    .line 535
    .line 536
    :goto_d
    invoke-virtual {v9, v13, v14}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 537
    .line 538
    .line 539
    invoke-static {v1, v3}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 540
    .line 541
    .line 542
    move-result-object v10

    .line 543
    invoke-virtual {v9, v10}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 544
    .line 545
    .line 546
    const/4 v10, 0x1

    .line 547
    new-array v13, v10, [Landroid/view/View;

    .line 548
    .line 549
    aput-object v12, v13, v18

    .line 550
    .line 551
    new-instance v12, Ls2/m;

    .line 552
    .line 553
    new-instance v14, Lg3/z;

    .line 554
    .line 555
    move/from16 v20, v10

    .line 556
    .line 557
    move/from16 v10, v27

    .line 558
    .line 559
    invoke-direct {v14, v10}, Lg3/z;-><init>(I)V

    .line 560
    .line 561
    .line 562
    invoke-direct {v12, v14, v13}, Ls2/m;-><init>(Ls2/l;[Landroid/view/View;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v9, v12}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 566
    .line 567
    .line 568
    move/from16 v10, v21

    .line 569
    .line 570
    new-array v12, v10, [Landroid/animation/Animator;

    .line 571
    .line 572
    aput-object v8, v12, v18

    .line 573
    .line 574
    aput-object v4, v12, v20

    .line 575
    .line 576
    const/4 v8, 0x2

    .line 577
    aput-object v9, v12, v8

    .line 578
    .line 579
    invoke-virtual {v7, v12}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 580
    .line 581
    .line 582
    iget-object v4, v0, Lz2/k;->d:Landroid/widget/FrameLayout;

    .line 583
    .line 584
    invoke-virtual {v0, v4}, Lz2/k;->e(Landroid/view/View;)I

    .line 585
    .line 586
    .line 587
    move-result v9

    .line 588
    invoke-virtual {v0}, Lz2/k;->f()I

    .line 589
    .line 590
    .line 591
    move-result v10

    .line 592
    invoke-static {v4, v9, v10, v1}, Lz2/k;->h(Landroid/view/View;IIZ)Landroid/animation/AnimatorSet;

    .line 593
    .line 594
    .line 595
    move-result-object v4

    .line 596
    iget-object v9, v0, Lz2/k;->g:Landroidx/appcompat/widget/Toolbar;

    .line 597
    .line 598
    invoke-virtual {v0, v9}, Lz2/k;->e(Landroid/view/View;)I

    .line 599
    .line 600
    .line 601
    move-result v10

    .line 602
    invoke-virtual {v0}, Lz2/k;->f()I

    .line 603
    .line 604
    .line 605
    move-result v12

    .line 606
    invoke-static {v9, v10, v12, v1}, Lz2/k;->h(Landroid/view/View;IIZ)Landroid/animation/AnimatorSet;

    .line 607
    .line 608
    .line 609
    move-result-object v10

    .line 610
    new-array v12, v8, [F

    .line 611
    .line 612
    fill-array-data v12, :array_4

    .line 613
    .line 614
    .line 615
    invoke-static {v12}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 616
    .line 617
    .line 618
    move-result-object v8

    .line 619
    if-eqz v1, :cond_e

    .line 620
    .line 621
    const-wide/16 v12, 0x12c

    .line 622
    .line 623
    goto :goto_e

    .line 624
    :cond_e
    const-wide/16 v12, 0xfa

    .line 625
    .line 626
    :goto_e
    invoke-virtual {v8, v12, v13}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 627
    .line 628
    .line 629
    invoke-static {v1, v3}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 630
    .line 631
    .line 632
    move-result-object v3

    .line 633
    invoke-virtual {v8, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 634
    .line 635
    .line 636
    iget-boolean v3, v15, Lcom/google/android/material/search/SearchView;->G:Z

    .line 637
    .line 638
    if-eqz v3, :cond_f

    .line 639
    .line 640
    invoke-static {v9}, Ls2/j0;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 641
    .line 642
    .line 643
    move-result-object v3

    .line 644
    iget-object v9, v0, Lz2/k;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 645
    .line 646
    invoke-static {v9}, Ls2/j0;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 647
    .line 648
    .line 649
    move-result-object v9

    .line 650
    new-instance v12, Ls2/g;

    .line 651
    .line 652
    invoke-direct {v12, v3, v9}, Ls2/g;-><init>(Landroid/view/View;Landroid/view/View;)V

    .line 653
    .line 654
    .line 655
    invoke-virtual {v8, v12}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 656
    .line 657
    .line 658
    :cond_f
    iget-object v3, v0, Lz2/k;->j:Landroid/widget/EditText;

    .line 659
    .line 660
    invoke-virtual {v0, v3, v1}, Lz2/k;->i(Landroid/view/View;Z)Landroid/animation/AnimatorSet;

    .line 661
    .line 662
    .line 663
    move-result-object v9

    .line 664
    iget-object v12, v0, Lz2/k;->i:Landroid/widget/TextView;

    .line 665
    .line 666
    invoke-virtual {v0, v12, v1}, Lz2/k;->i(Landroid/view/View;Z)Landroid/animation/AnimatorSet;

    .line 667
    .line 668
    .line 669
    move-result-object v12

    .line 670
    new-instance v13, Landroid/animation/AnimatorSet;

    .line 671
    .line 672
    invoke-direct {v13}, Landroid/animation/AnimatorSet;-><init>()V

    .line 673
    .line 674
    .line 675
    iget-object v14, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 676
    .line 677
    if-eqz v14, :cond_10

    .line 678
    .line 679
    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 680
    .line 681
    .line 682
    move-result-object v14

    .line 683
    iget-object v15, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 684
    .line 685
    invoke-virtual {v15}, Lcom/google/android/material/search/SearchBar;->getText()Ljava/lang/CharSequence;

    .line 686
    .line 687
    .line 688
    move-result-object v15

    .line 689
    invoke-static {v14, v15}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 690
    .line 691
    .line 692
    move-result v14

    .line 693
    if-eqz v14, :cond_11

    .line 694
    .line 695
    :cond_10
    move-object/from16 v24, v3

    .line 696
    .line 697
    goto :goto_f

    .line 698
    :cond_11
    const/4 v14, 0x2

    .line 699
    new-array v15, v14, [F

    .line 700
    .line 701
    fill-array-data v15, :array_5

    .line 702
    .line 703
    .line 704
    invoke-static {v15}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 705
    .line 706
    .line 707
    move-result-object v14

    .line 708
    new-instance v15, Lcom/onesignal/inAppMessages/internal/display/impl/j;

    .line 709
    .line 710
    move-object/from16 v24, v3

    .line 711
    .line 712
    const/16 v3, 0x8

    .line 713
    .line 714
    invoke-direct {v15, v0, v3}, Lcom/onesignal/inAppMessages/internal/display/impl/j;-><init>(Ljava/lang/Object;I)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v14, v15}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 718
    .line 719
    .line 720
    const/4 v3, 0x1

    .line 721
    new-array v15, v3, [Landroid/animation/Animator;

    .line 722
    .line 723
    aput-object v14, v15, v18

    .line 724
    .line 725
    invoke-virtual {v13, v15}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 726
    .line 727
    .line 728
    :goto_f
    iget-object v3, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 729
    .line 730
    if-eqz v3, :cond_12

    .line 731
    .line 732
    invoke-virtual/range {v24 .. v24}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 733
    .line 734
    .line 735
    move-result-object v3

    .line 736
    iget-object v14, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 737
    .line 738
    invoke-virtual {v14}, Lcom/google/android/material/search/SearchBar;->getText()Ljava/lang/CharSequence;

    .line 739
    .line 740
    .line 741
    move-result-object v14

    .line 742
    invoke-static {v3, v14}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 743
    .line 744
    .line 745
    move-result v3

    .line 746
    if-nez v3, :cond_13

    .line 747
    .line 748
    :cond_12
    move-object/from16 v26, v4

    .line 749
    .line 750
    goto :goto_10

    .line 751
    :cond_13
    new-instance v3, Landroid/graphics/Rect;

    .line 752
    .line 753
    invoke-virtual/range {v24 .. v24}, Landroid/view/View;->getWidth()I

    .line 754
    .line 755
    .line 756
    move-result v14

    .line 757
    invoke-virtual/range {v24 .. v24}, Landroid/view/View;->getHeight()I

    .line 758
    .line 759
    .line 760
    move-result v15

    .line 761
    move-object/from16 v26, v4

    .line 762
    .line 763
    move/from16 v4, v18

    .line 764
    .line 765
    invoke-direct {v3, v4, v4, v14, v15}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 766
    .line 767
    .line 768
    iget-object v14, v0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 769
    .line 770
    invoke-virtual {v14}, Lcom/google/android/material/search/SearchBar;->getTextView()Landroid/widget/TextView;

    .line 771
    .line 772
    .line 773
    move-result-object v14

    .line 774
    invoke-virtual {v14}, Landroid/view/View;->getWidth()I

    .line 775
    .line 776
    .line 777
    move-result v14

    .line 778
    invoke-virtual/range {v24 .. v24}, Landroid/view/View;->getWidth()I

    .line 779
    .line 780
    .line 781
    move-result v15

    .line 782
    filled-new-array {v14, v15}, [I

    .line 783
    .line 784
    .line 785
    move-result-object v14

    .line 786
    invoke-static {v14}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 787
    .line 788
    .line 789
    move-result-object v14

    .line 790
    new-instance v15, Lz1/b;

    .line 791
    .line 792
    const/4 v4, 0x1

    .line 793
    invoke-direct {v15, v4, v0, v3}, Lz1/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v14, v15}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 797
    .line 798
    .line 799
    new-array v3, v4, [Landroid/animation/Animator;

    .line 800
    .line 801
    aput-object v14, v3, v18

    .line 802
    .line 803
    invoke-virtual {v13, v3}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 804
    .line 805
    .line 806
    :goto_10
    if-eqz v1, :cond_14

    .line 807
    .line 808
    const-wide/16 v3, 0x12c

    .line 809
    .line 810
    goto :goto_11

    .line 811
    :cond_14
    const-wide/16 v3, 0xfa

    .line 812
    .line 813
    :goto_11
    invoke-virtual {v13, v3, v4}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 814
    .line 815
    .line 816
    invoke-static {v1, v6}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 817
    .line 818
    .line 819
    move-result-object v3

    .line 820
    invoke-virtual {v13, v3}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 821
    .line 822
    .line 823
    const/16 v3, 0xa

    .line 824
    .line 825
    new-array v3, v3, [Landroid/animation/Animator;

    .line 826
    .line 827
    const/16 v18, 0x0

    .line 828
    .line 829
    aput-object v11, v3, v18

    .line 830
    .line 831
    const/16 v20, 0x1

    .line 832
    .line 833
    aput-object v17, v3, v20

    .line 834
    .line 835
    const/16 v22, 0x2

    .line 836
    .line 837
    aput-object v5, v3, v22

    .line 838
    .line 839
    const/16 v21, 0x3

    .line 840
    .line 841
    aput-object v7, v3, v21

    .line 842
    .line 843
    aput-object v26, v3, v23

    .line 844
    .line 845
    aput-object v10, v3, v25

    .line 846
    .line 847
    const/16 v27, 0x6

    .line 848
    .line 849
    aput-object v8, v3, v27

    .line 850
    .line 851
    const/16 v19, 0x7

    .line 852
    .line 853
    aput-object v9, v3, v19

    .line 854
    .line 855
    const/16 v16, 0x8

    .line 856
    .line 857
    aput-object v12, v3, v16

    .line 858
    .line 859
    const/16 v4, 0x9

    .line 860
    .line 861
    aput-object v13, v3, v4

    .line 862
    .line 863
    invoke-virtual {v2, v3}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 864
    .line 865
    .line 866
    new-instance v3, Lj3/e;

    .line 867
    .line 868
    invoke-direct {v3, v0, v1}, Lj3/e;-><init>(Lz2/k;Z)V

    .line 869
    .line 870
    .line 871
    invoke-virtual {v2, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 872
    .line 873
    .line 874
    return-object v2

    .line 875
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    :array_3
    .array-data 4
        0x3f733333    # 0.95f
        0x3f800000    # 1.0f
    .end array-data

    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    :array_4
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    :array_5
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final e(Landroid/view/View;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lz2/k;->k(Landroid/view/View;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x1

    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    sub-int/2addr v0, p1

    .line 27
    return v0

    .line 28
    :cond_0
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v1, v0

    .line 35
    add-int/2addr v1, p1

    .line 36
    iget-object p1, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    sub-int/2addr v1, p1

    .line 43
    return v1
.end method

.method public final f()I
    .locals 4

    .line 1
    iget-object v0, p0, Lz2/k;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    div-int/lit8 v0, v0, 0x2

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_0
    instance-of v3, v1, Landroid/view/View;

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    iget-object v3, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eq v1, v3, :cond_0

    .line 35
    .line 36
    move-object v3, v1

    .line 37
    check-cast v3, Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/2addr v2, v3

    .line 44
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    div-int/lit8 v1, v1, 0x2

    .line 56
    .line 57
    add-int/2addr v1, v2

    .line 58
    sub-int/2addr v1, v0

    .line 59
    return v1
.end method

.method public final g(Z)Landroid/animation/AnimatorSet;
    .locals 6

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lz2/k;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    int-to-float v2, v2

    .line 13
    const/4 v3, 0x2

    .line 14
    new-array v3, v3, [F

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    aput v2, v3, v4

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    const/4 v5, 0x0

    .line 21
    aput v5, v3, v2

    .line 22
    .line 23
    invoke-static {v3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    new-array v5, v2, [Landroid/view/View;

    .line 28
    .line 29
    aput-object v1, v5, v4

    .line 30
    .line 31
    invoke-static {v5}, Ls2/m;->a([Landroid/view/View;)Ls2/m;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v3, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 36
    .line 37
    .line 38
    new-array v1, v2, [Landroid/animation/Animator;

    .line 39
    .line 40
    aput-object v3, v1, v4

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lz2/k;->b(Landroid/animation/AnimatorSet;)V

    .line 46
    .line 47
    .line 48
    sget-object v1, Ly1/a;->b:Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;

    .line 49
    .line 50
    invoke-static {p1, v1}, Ls2/y;->a(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 55
    .line 56
    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    const-wide/16 v1, 0x15e

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-wide/16 v1, 0x12c

    .line 63
    .line 64
    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 65
    .line 66
    .line 67
    return-object v0
.end method

.method public final i(Landroid/view/View;Z)Landroid/animation/AnimatorSet;
    .locals 3

    .line 1
    iget-object v0, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->getPlaceholderTextView()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->getTextView()Landroid/widget/TextView;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_1
    invoke-virtual {p0, v0}, Lz2/k;->k(Landroid/view/View;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object v2, p0, Lz2/k;->h:Landroid/widget/LinearLayout;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    add-int/2addr v2, v1

    .line 40
    sub-int/2addr v0, v2

    .line 41
    invoke-virtual {p0}, Lz2/k;->f()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {p1, v0, v1, p2}, Lz2/k;->h(Landroid/view/View;IIZ)Landroid/animation/AnimatorSet;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final j(Landroid/view/View;Landroid/view/View;)I
    .locals 3

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iget-object p2, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getPaddingStart()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iget-object v0, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lz2/k;->k(Landroid/view/View;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x1

    .line 32
    if-ne v1, v2, :cond_0

    .line 33
    .line 34
    iget-object v1, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/2addr v1, v0

    .line 41
    add-int/2addr v1, p1

    .line 42
    sub-int/2addr v1, p2

    .line 43
    iget-object p1, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    sub-int/2addr v1, p1

    .line 50
    return v1

    .line 51
    :cond_0
    sub-int/2addr v0, p1

    .line 52
    add-int/2addr v0, p2

    .line 53
    return v0

    .line 54
    :cond_1
    invoke-virtual {p0, p1}, Lz2/k;->k(Landroid/view/View;)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p0, p2}, Lz2/k;->k(Landroid/view/View;)I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    sub-int/2addr p1, p2

    .line 63
    return p1
.end method

.method public final k(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    instance-of v1, p1, Landroid/view/View;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq p1, v1, :cond_0

    .line 20
    .line 21
    move-object v1, p1

    .line 22
    check-cast v1, Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    add-int/2addr v0, v1

    .line 29
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return v0
.end method

.method public final l()Landroid/animation/AnimatorSet;
    .locals 3

    .line 1
    iget-object v0, p0, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lz2/k;->a:Lcom/google/android/material/search/SearchView;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchView;->h()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchView;->f()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, v1}, Lz2/k;->d(Z)Landroid/animation/AnimatorSet;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lz2/j;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, p0, v2}, Lz2/j;-><init>(Lz2/k;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 31
    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchView;->h()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/google/android/material/search/SearchView;->f()V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p0, v1}, Lz2/k;->g(Z)Landroid/animation/AnimatorSet;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lz2/j;

    .line 48
    .line 49
    const/4 v2, 0x3

    .line 50
    invoke-direct {v1, p0, v2}, Lz2/j;-><init>(Lz2/k;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method
