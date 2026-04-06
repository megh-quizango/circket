.class public Lb3/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb3/n$a;
    }
.end annotation


# static fields
.field public static final m:Lb3/l;


# instance fields
.field public a:Lb3/e;

.field public b:Lb3/e;

.field public c:Lb3/e;

.field public d:Lb3/e;

.field public e:Lb3/d;

.field public f:Lb3/d;

.field public g:Lb3/d;

.field public h:Lb3/d;

.field public i:Lb3/g;

.field public j:Lb3/g;

.field public k:Lb3/g;

.field public l:Lb3/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb3/l;

    .line 2
    .line 3
    const/high16 v1, 0x3f000000    # 0.5f

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lb3/l;-><init>(F)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lb3/n;->m:Lb3/l;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lb3/m;

    .line 5
    .line 6
    invoke-direct {v0}, Lb3/m;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lb3/n;->a:Lb3/e;

    .line 10
    .line 11
    new-instance v0, Lb3/m;

    .line 12
    .line 13
    invoke-direct {v0}, Lb3/m;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lb3/n;->b:Lb3/e;

    .line 17
    .line 18
    new-instance v0, Lb3/m;

    .line 19
    .line 20
    invoke-direct {v0}, Lb3/m;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lb3/n;->c:Lb3/e;

    .line 24
    .line 25
    new-instance v0, Lb3/m;

    .line 26
    .line 27
    invoke-direct {v0}, Lb3/m;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lb3/n;->d:Lb3/e;

    .line 31
    .line 32
    new-instance v0, Lb3/a;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, v1}, Lb3/a;-><init>(F)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lb3/n;->e:Lb3/d;

    .line 39
    .line 40
    new-instance v0, Lb3/a;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lb3/a;-><init>(F)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lb3/n;->f:Lb3/d;

    .line 46
    .line 47
    new-instance v0, Lb3/a;

    .line 48
    .line 49
    invoke-direct {v0, v1}, Lb3/a;-><init>(F)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lb3/n;->g:Lb3/d;

    .line 53
    .line 54
    new-instance v0, Lb3/a;

    .line 55
    .line 56
    invoke-direct {v0, v1}, Lb3/a;-><init>(F)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lb3/n;->h:Lb3/d;

    .line 60
    .line 61
    new-instance v0, Lb3/g;

    .line 62
    .line 63
    invoke-direct {v0}, Lb3/g;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lb3/n;->i:Lb3/g;

    .line 67
    .line 68
    new-instance v0, Lb3/g;

    .line 69
    .line 70
    invoke-direct {v0}, Lb3/g;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object v0, p0, Lb3/n;->j:Lb3/g;

    .line 74
    .line 75
    new-instance v0, Lb3/g;

    .line 76
    .line 77
    invoke-direct {v0}, Lb3/g;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lb3/n;->k:Lb3/g;

    .line 81
    .line 82
    new-instance v0, Lb3/g;

    .line 83
    .line 84
    invoke-direct {v0}, Lb3/g;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lb3/n;->l:Lb3/g;

    .line 88
    .line 89
    return-void
.end method

.method public static a(Landroid/content/Context;II)Lb3/n$a;
    .locals 2

    .line 1
    new-instance v0, Lb3/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-float v1, v1

    .line 5
    invoke-direct {v0, v1}, Lb3/a;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1, p2, v0}, Lb3/n;->b(Landroid/content/Context;IILb3/d;)Lb3/n$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static b(Landroid/content/Context;IILb3/d;)Lb3/n$a;
    .locals 8

    .line 1
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p2, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object p0, Lcom/google/android/material/R$styleable;->ShapeAppearance:[I

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :try_start_0
    sget p1, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerFamily:I

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p0, p1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sget p2, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerFamilyTopLeft:I

    .line 30
    .line 31
    invoke-virtual {p0, p2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    sget v0, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerFamilyTopRight:I

    .line 36
    .line 37
    invoke-virtual {p0, v0, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    sget v1, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerFamilyBottomRight:I

    .line 42
    .line 43
    invoke-virtual {p0, v1, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    sget v2, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerFamilyBottomLeft:I

    .line 48
    .line 49
    invoke-virtual {p0, v2, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    sget v2, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerSize:I

    .line 54
    .line 55
    invoke-static {p0, v2, p3}, Lb3/n;->e(Landroid/content/res/TypedArray;ILb3/d;)Lb3/d;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    sget v2, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerSizeTopLeft:I

    .line 60
    .line 61
    invoke-static {p0, v2, p3}, Lb3/n;->e(Landroid/content/res/TypedArray;ILb3/d;)Lb3/d;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget v3, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerSizeTopRight:I

    .line 66
    .line 67
    invoke-static {p0, v3, p3}, Lb3/n;->e(Landroid/content/res/TypedArray;ILb3/d;)Lb3/d;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget v4, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerSizeBottomRight:I

    .line 72
    .line 73
    invoke-static {p0, v4, p3}, Lb3/n;->e(Landroid/content/res/TypedArray;ILb3/d;)Lb3/d;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    sget v5, Lcom/google/android/material/R$styleable;->ShapeAppearance_cornerSizeBottomLeft:I

    .line 78
    .line 79
    invoke-static {p0, v5, p3}, Lb3/n;->e(Landroid/content/res/TypedArray;ILb3/d;)Lb3/d;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    new-instance v5, Lb3/n$a;

    .line 84
    .line 85
    invoke-direct {v5}, Lb3/n$a;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-static {p2}, Lcom/bumptech/glide/d;->C(I)Lb3/e;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    iput-object p2, v5, Lb3/n$a;->a:Lb3/e;

    .line 93
    .line 94
    invoke-static {p2}, Lb3/n$a;->b(Lb3/e;)F

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    const/high16 v6, -0x40800000    # -1.0f

    .line 99
    .line 100
    cmpl-float v7, p2, v6

    .line 101
    .line 102
    if-eqz v7, :cond_1

    .line 103
    .line 104
    invoke-virtual {v5, p2}, Lb3/n$a;->f(F)V

    .line 105
    .line 106
    .line 107
    :cond_1
    iput-object v2, v5, Lb3/n$a;->e:Lb3/d;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/bumptech/glide/d;->C(I)Lb3/e;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    iput-object p2, v5, Lb3/n$a;->b:Lb3/e;

    .line 114
    .line 115
    invoke-static {p2}, Lb3/n$a;->b(Lb3/e;)F

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    cmpl-float v0, p2, v6

    .line 120
    .line 121
    if-eqz v0, :cond_2

    .line 122
    .line 123
    invoke-virtual {v5, p2}, Lb3/n$a;->g(F)V

    .line 124
    .line 125
    .line 126
    :cond_2
    iput-object v3, v5, Lb3/n$a;->f:Lb3/d;

    .line 127
    .line 128
    invoke-static {v1}, Lcom/bumptech/glide/d;->C(I)Lb3/e;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    iput-object p2, v5, Lb3/n$a;->c:Lb3/e;

    .line 133
    .line 134
    invoke-static {p2}, Lb3/n$a;->b(Lb3/e;)F

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    cmpl-float v0, p2, v6

    .line 139
    .line 140
    if-eqz v0, :cond_3

    .line 141
    .line 142
    invoke-virtual {v5, p2}, Lb3/n$a;->e(F)V

    .line 143
    .line 144
    .line 145
    :cond_3
    iput-object v4, v5, Lb3/n$a;->g:Lb3/d;

    .line 146
    .line 147
    invoke-static {p1}, Lcom/bumptech/glide/d;->C(I)Lb3/e;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    iput-object p1, v5, Lb3/n$a;->d:Lb3/e;

    .line 152
    .line 153
    invoke-static {p1}, Lb3/n$a;->b(Lb3/e;)F

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    cmpl-float p2, p1, v6

    .line 158
    .line 159
    if-eqz p2, :cond_4

    .line 160
    .line 161
    invoke-virtual {v5, p1}, Lb3/n$a;->d(F)V

    .line 162
    .line 163
    .line 164
    :cond_4
    iput-object p3, v5, Lb3/n$a;->h:Lb3/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 167
    .line 168
    .line 169
    return-object v5

    .line 170
    :catchall_0
    move-exception p1

    .line 171
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 172
    .line 173
    .line 174
    throw p1
.end method

.method public static c(Landroid/content/Context;Landroid/util/AttributeSet;II)Lb3/n$a;
    .locals 2

    .line 1
    new-instance v0, Lb3/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-float v1, v1

    .line 5
    invoke-direct {v0, v1}, Lb3/a;-><init>(F)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1, p2, p3, v0}, Lb3/n;->d(Landroid/content/Context;Landroid/util/AttributeSet;IILb3/d;)Lb3/n$a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static d(Landroid/content/Context;Landroid/util/AttributeSet;IILb3/d;)Lb3/n$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/material/R$styleable;->MaterialShape:[I

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget p2, Lcom/google/android/material/R$styleable;->MaterialShape_shapeAppearance:I

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    sget v0, Lcom/google/android/material/R$styleable;->MaterialShape_shapeAppearanceOverlay:I

    .line 15
    .line 16
    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, p2, p3, p4}, Lb3/n;->b(Landroid/content/Context;IILb3/d;)Lb3/n$a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static e(Landroid/content/res/TypedArray;ILb3/d;)Lb3/d;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p1, Landroid/util/TypedValue;->type:I

    .line 9
    .line 10
    const/4 v1, 0x5

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    new-instance p2, Lb3/a;

    .line 14
    .line 15
    iget p1, p1, Landroid/util/TypedValue;->data:I

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p1, p0}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    int-to-float p0, p0

    .line 30
    invoke-direct {p2, p0}, Lb3/a;-><init>(F)V

    .line 31
    .line 32
    .line 33
    return-object p2

    .line 34
    :cond_1
    const/4 p0, 0x6

    .line 35
    if-ne v0, p0, :cond_2

    .line 36
    .line 37
    new-instance p0, Lb3/l;

    .line 38
    .line 39
    const/high16 p2, 0x3f800000    # 1.0f

    .line 40
    .line 41
    invoke-virtual {p1, p2, p2}, Landroid/util/TypedValue;->getFraction(FF)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-direct {p0, p1}, Lb3/l;-><init>(F)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_2
    :goto_0
    return-object p2
.end method


# virtual methods
.method public final f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/n;->b:Lb3/e;

    .line 2
    .line 3
    instance-of v0, v0, Lb3/m;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lb3/n;->a:Lb3/e;

    .line 8
    .line 9
    instance-of v0, v0, Lb3/m;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lb3/n;->c:Lb3/e;

    .line 14
    .line 15
    instance-of v0, v0, Lb3/m;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lb3/n;->d:Lb3/e;

    .line 20
    .line 21
    instance-of v0, v0, Lb3/m;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public final g(Landroid/graphics/RectF;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lb3/n;->l:Lb3/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lb3/g;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lb3/n;->j:Lb3/g;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lb3/n;->i:Lb3/g;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lb3/n;->k:Lb3/g;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    move v0, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move v0, v2

    .line 56
    :goto_0
    iget-object v1, p0, Lb3/n;->e:Lb3/d;

    .line 57
    .line 58
    invoke-interface {v1, p1}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    iget-object v4, p0, Lb3/n;->f:Lb3/d;

    .line 63
    .line 64
    invoke-interface {v4, p1}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    cmpl-float v4, v4, v1

    .line 69
    .line 70
    if-nez v4, :cond_1

    .line 71
    .line 72
    iget-object v4, p0, Lb3/n;->h:Lb3/d;

    .line 73
    .line 74
    invoke-interface {v4, p1}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    cmpl-float v4, v4, v1

    .line 79
    .line 80
    if-nez v4, :cond_1

    .line 81
    .line 82
    iget-object v4, p0, Lb3/n;->g:Lb3/d;

    .line 83
    .line 84
    invoke-interface {v4, p1}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    cmpl-float p1, p1, v1

    .line 89
    .line 90
    if-nez p1, :cond_1

    .line 91
    .line 92
    move p1, v3

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    move p1, v2

    .line 95
    :goto_1
    if-eqz v0, :cond_2

    .line 96
    .line 97
    if-eqz p1, :cond_2

    .line 98
    .line 99
    invoke-virtual {p0}, Lb3/n;->f()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    return v3

    .line 106
    :cond_2
    return v2
.end method

.method public final h(F)Lb3/n;
    .locals 1

    .line 1
    new-instance v0, Lb3/n$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb3/n$a;-><init>(Lb3/n;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lb3/n$a;->c(F)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lb3/n$a;->a()Lb3/n;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lb3/n;->e:Lb3/d;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lb3/n;->f:Lb3/d;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lb3/n;->g:Lb3/d;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lb3/n;->h:Lb3/d;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v1, "]"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method
