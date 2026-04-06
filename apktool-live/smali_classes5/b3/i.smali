.class public Lb3/i;
.super Landroid/graphics/drawable/Drawable;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/core/graphics/drawable/TintAwareDrawable;
.implements Lb3/u;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb3/i$a;
    }
.end annotation


# static fields
.field public static final O:Landroid/graphics/Paint;

.field public static final P:[Lb3/k;


# instance fields
.field public final A:Lb3/h;

.field public final B:Lb3/p;

.field public C:Landroid/graphics/PorterDuffColorFilter;

.field public D:Landroid/graphics/PorterDuffColorFilter;

.field public E:I

.field public final F:Landroid/graphics/RectF;

.field public G:Z

.field public H:Z

.field public I:Lb3/n;

.field public J:Landroidx/dynamicanimation/animation/SpringForce;

.field public final K:[Landroidx/dynamicanimation/animation/SpringAnimation;

.field public L:[F

.field public M:[F

.field public N:Lb3/j;

.field public final j:La4/g;

.field public k:Lb3/i$a;

.field public final l:[Lb3/s;

.field public final m:[Lb3/s;

.field public final n:Ljava/util/BitSet;

.field public o:Z

.field public p:Z

.field public final q:Landroid/graphics/Matrix;

.field public final r:Landroid/graphics/Path;

.field public final s:Landroid/graphics/Path;

.field public final t:Landroid/graphics/RectF;

.field public final u:Landroid/graphics/RectF;

.field public final v:Landroid/graphics/Region;

.field public final w:Landroid/graphics/Region;

.field public final x:Landroid/graphics/Paint;

.field public final y:Landroid/graphics/Paint;

.field public final z:La3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, Lb3/n;->m:Lb3/l;

    .line 2
    .line 3
    new-instance v0, Lb3/n$a;

    .line 4
    .line 5
    invoke-direct {v0}, Lb3/n$a;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v1}, Lcom/bumptech/glide/d;->C(I)Lb3/e;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iput-object v2, v0, Lb3/n$a;->a:Lb3/e;

    .line 14
    .line 15
    invoke-static {v2}, Lb3/n$a;->b(Lb3/e;)F

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/high16 v4, -0x40800000    # -1.0f

    .line 20
    .line 21
    cmpl-float v5, v3, v4

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Lb3/n$a;->f(F)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iput-object v2, v0, Lb3/n$a;->b:Lb3/e;

    .line 29
    .line 30
    invoke-static {v2}, Lb3/n$a;->b(Lb3/e;)F

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    cmpl-float v5, v3, v4

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Lb3/n$a;->g(F)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iput-object v2, v0, Lb3/n$a;->c:Lb3/e;

    .line 42
    .line 43
    invoke-static {v2}, Lb3/n$a;->b(Lb3/e;)F

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    cmpl-float v5, v3, v4

    .line 48
    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Lb3/n$a;->e(F)V

    .line 52
    .line 53
    .line 54
    :cond_2
    iput-object v2, v0, Lb3/n$a;->d:Lb3/e;

    .line 55
    .line 56
    invoke-static {v2}, Lb3/n$a;->b(Lb3/e;)F

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    cmpl-float v3, v2, v4

    .line 61
    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Lb3/n$a;->d(F)V

    .line 65
    .line 66
    .line 67
    :cond_3
    const/4 v2, 0x0

    .line 68
    invoke-virtual {v0, v2}, Lb3/n$a;->c(F)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Lb3/n$a;->a()Lb3/n;

    .line 72
    .line 73
    .line 74
    new-instance v0, Landroid/graphics/Paint;

    .line 75
    .line 76
    const/4 v2, 0x1

    .line 77
    invoke-direct {v0, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 78
    .line 79
    .line 80
    sput-object v0, Lb3/i;->O:Landroid/graphics/Paint;

    .line 81
    .line 82
    const/4 v2, -0x1

    .line 83
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 84
    .line 85
    .line 86
    new-instance v2, Landroid/graphics/PorterDuffXfermode;

    .line 87
    .line 88
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 89
    .line 90
    invoke-direct {v2, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 94
    .line 95
    .line 96
    const/4 v0, 0x4

    .line 97
    new-array v0, v0, [Lb3/k;

    .line 98
    .line 99
    sput-object v0, Lb3/i;->P:[Lb3/k;

    .line 100
    .line 101
    :goto_0
    sget-object v0, Lb3/i;->P:[Lb3/k;

    .line 102
    .line 103
    array-length v2, v0

    .line 104
    if-ge v1, v2, :cond_4

    .line 105
    .line 106
    new-instance v2, Lb3/k;

    .line 107
    .line 108
    invoke-direct {v2, v1}, Lb3/k;-><init>(I)V

    .line 109
    .line 110
    .line 111
    aput-object v2, v0, v1

    .line 112
    .line 113
    add-int/lit8 v1, v1, 0x1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lb3/n;

    invoke-direct {v0}, Lb3/n;-><init>()V

    invoke-direct {p0, v0}, Lb3/i;-><init>(Lb3/n;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    .line 2
    invoke-static {p1, p2, p3, p4}, Lb3/n;->c(Landroid/content/Context;Landroid/util/AttributeSet;II)Lb3/n$a;

    move-result-object p1

    invoke-virtual {p1}, Lb3/n$a;->a()Lb3/n;

    move-result-object p1

    invoke-direct {p0, p1}, Lb3/i;-><init>(Lb3/n;)V

    return-void
.end method

.method public constructor <init>(Lb3/i$a;)V
    .locals 6

    .line 5
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 6
    new-instance v0, La4/g;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lb3/i;->j:La4/g;

    const/4 v0, 0x4

    .line 7
    new-array v1, v0, [Lb3/s;

    iput-object v1, p0, Lb3/i;->l:[Lb3/s;

    .line 8
    new-array v1, v0, [Lb3/s;

    iput-object v1, p0, Lb3/i;->m:[Lb3/s;

    .line 9
    new-instance v1, Ljava/util/BitSet;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Ljava/util/BitSet;-><init>(I)V

    iput-object v1, p0, Lb3/i;->n:Ljava/util/BitSet;

    .line 10
    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lb3/i;->q:Landroid/graphics/Matrix;

    .line 11
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lb3/i;->r:Landroid/graphics/Path;

    .line 12
    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lb3/i;->s:Landroid/graphics/Path;

    .line 13
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lb3/i;->t:Landroid/graphics/RectF;

    .line 14
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lb3/i;->u:Landroid/graphics/RectF;

    .line 15
    new-instance v1, Landroid/graphics/Region;

    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    iput-object v1, p0, Lb3/i;->v:Landroid/graphics/Region;

    .line 16
    new-instance v1, Landroid/graphics/Region;

    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    iput-object v1, p0, Lb3/i;->w:Landroid/graphics/Region;

    .line 17
    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lb3/i;->x:Landroid/graphics/Paint;

    .line 18
    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v3, p0, Lb3/i;->y:Landroid/graphics/Paint;

    .line 19
    new-instance v4, La3/a;

    invoke-direct {v4}, La3/a;-><init>()V

    iput-object v4, p0, Lb3/i;->z:La3/a;

    .line 20
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v4

    invoke-virtual {v4}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v4

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v5

    if-ne v4, v5, :cond_0

    .line 21
    sget-object v4, Lb3/o;->a:Lb3/p;

    goto :goto_0

    .line 22
    :cond_0
    new-instance v4, Lb3/p;

    invoke-direct {v4}, Lb3/p;-><init>()V

    :goto_0
    iput-object v4, p0, Lb3/i;->B:Lb3/p;

    .line 23
    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lb3/i;->F:Landroid/graphics/RectF;

    .line 24
    iput-boolean v2, p0, Lb3/i;->G:Z

    .line 25
    iput-boolean v2, p0, Lb3/i;->H:Z

    .line 26
    new-array v0, v0, [Landroidx/dynamicanimation/animation/SpringAnimation;

    iput-object v0, p0, Lb3/i;->K:[Landroidx/dynamicanimation/animation/SpringAnimation;

    .line 27
    iput-object p1, p0, Lb3/i;->k:Lb3/i$a;

    .line 28
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 29
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    invoke-virtual {p0}, Lb3/i;->A()Z

    .line 31
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object p1

    invoke-virtual {p0, p1}, Lb3/i;->y([I)Z

    .line 32
    new-instance p1, Lb3/h;

    invoke-direct {p1, p0}, Lb3/h;-><init>(Lb3/i;)V

    iput-object p1, p0, Lb3/i;->A:Lb3/h;

    return-void
.end method

.method public constructor <init>(Lb3/n;)V
    .locals 2
    .param p1    # Lb3/n;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 4
    new-instance v0, Lb3/i$a;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lb3/i$a;-><init>(Lb3/n;Lp2/a;)V

    invoke-direct {p0, v0}, Lb3/i;-><init>(Lb3/i$a;)V

    return-void
.end method

.method public constructor <init>(Lb3/t;)V
    .locals 0
    .param p1    # Lb3/t;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lb3/i;-><init>(Lb3/n;)V

    return-void
.end method

.method public static c(Landroid/graphics/RectF;Lb3/n;[F)F
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lb3/n;->g(Landroid/graphics/RectF;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_4

    .line 8
    .line 9
    iget-object p1, p1, Lb3/n;->e:Lb3/d;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    array-length p0, p2

    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-gt p0, v1, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    aget p0, p2, v0

    .line 23
    .line 24
    :goto_0
    array-length v2, p2

    .line 25
    if-ge v1, v2, :cond_3

    .line 26
    .line 27
    aget v2, p2, v1

    .line 28
    .line 29
    cmpl-float v2, v2, p0

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lb3/n;->f()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_4

    .line 42
    .line 43
    aget p0, p2, v0

    .line 44
    .line 45
    return p0

    .line 46
    :cond_4
    :goto_2
    const/high16 p0, -0x40800000    # -1.0f

    .line 47
    .line 48
    return p0
.end method


# virtual methods
.method public final A()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lb3/i;->C:Landroid/graphics/PorterDuffColorFilter;

    .line 2
    .line 3
    iget-object v1, p0, Lb3/i;->D:Landroid/graphics/PorterDuffColorFilter;

    .line 4
    .line 5
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 6
    .line 7
    iget-object v3, v2, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iget-object v2, v2, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v3, :cond_1

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-virtual {v3, v5, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {p0, v3}, Lb3/i;->d(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    iput v3, p0, Lb3/i;->E:I

    .line 31
    .line 32
    new-instance v5, Landroid/graphics/PorterDuffColorFilter;

    .line 33
    .line 34
    invoke-direct {v5, v3, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    iget-object v2, p0, Lb3/i;->x:Landroid/graphics/Paint;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p0, v2}, Lb3/i;->d(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iput v3, p0, Lb3/i;->E:I

    .line 49
    .line 50
    if-eq v3, v2, :cond_2

    .line 51
    .line 52
    new-instance v5, Landroid/graphics/PorterDuffColorFilter;

    .line 53
    .line 54
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 55
    .line 56
    invoke-direct {v5, v3, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/4 v5, 0x0

    .line 61
    :goto_1
    iput-object v5, p0, Lb3/i;->C:Landroid/graphics/PorterDuffColorFilter;

    .line 62
    .line 63
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    iput-object v2, p0, Lb3/i;->D:Landroid/graphics/PorterDuffColorFilter;

    .line 70
    .line 71
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lb3/i;->C:Landroid/graphics/PorterDuffColorFilter;

    .line 77
    .line 78
    invoke-static {v0, v2}, Landroidx/core/util/ObjectsCompat;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    iget-object v0, p0, Lb3/i;->D:Landroid/graphics/PorterDuffColorFilter;

    .line 85
    .line 86
    invoke-static {v1, v0}, Landroidx/core/util/ObjectsCompat;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    const/4 v0, 0x0

    .line 94
    return v0

    .line 95
    :cond_4
    :goto_2
    return v4
.end method

.method public final B()V
    .locals 4

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v1, v0, Lb3/i$a;->n:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    add-float/2addr v1, v2

    .line 7
    const/high16 v2, 0x3f400000    # 0.75f

    .line 8
    .line 9
    mul-float/2addr v2, v1

    .line 10
    float-to-double v2, v2

    .line 11
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    double-to-int v2, v2

    .line 16
    iput v2, v0, Lb3/i$a;->p:I

    .line 17
    .line 18
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 19
    .line 20
    const/high16 v2, 0x3e800000    # 0.25f

    .line 21
    .line 22
    mul-float/2addr v1, v2

    .line 23
    float-to-double v1, v1

    .line 24
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    double-to-int v1, v1

    .line 29
    iput v1, v0, Lb3/i$a;->q:I

    .line 30
    .line 31
    invoke-virtual {p0}, Lb3/i;->A()Z

    .line 32
    .line 33
    .line 34
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final b(Landroid/graphics/RectF;Landroid/graphics/Path;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v2, v0, Lb3/i$a;->a:Lb3/n;

    .line 4
    .line 5
    iget-object v3, p0, Lb3/i;->L:[F

    .line 6
    .line 7
    iget v4, v0, Lb3/i$a;->j:F

    .line 8
    .line 9
    iget-object v6, p0, Lb3/i;->A:Lb3/h;

    .line 10
    .line 11
    iget-object v1, p0, Lb3/i;->B:Lb3/p;

    .line 12
    .line 13
    move-object v5, p1

    .line 14
    move-object v7, p2

    .line 15
    invoke-virtual/range {v1 .. v7}, Lb3/p;->a(Lb3/n;[FFLandroid/graphics/RectF;Lb3/h;Landroid/graphics/Path;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lb3/i;->k:Lb3/i$a;

    .line 19
    .line 20
    iget p1, p1, Lb3/i$a;->i:F

    .line 21
    .line 22
    const/high16 p2, 0x3f800000    # 1.0f

    .line 23
    .line 24
    cmpl-float p1, p1, p2

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lb3/i;->q:Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, Lb3/i;->k:Lb3/i$a;

    .line 34
    .line 35
    iget p2, p2, Lb3/i$a;->i:F

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/graphics/RectF;->width()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/high16 v1, 0x40000000    # 2.0f

    .line 42
    .line 43
    div-float/2addr v0, v1

    .line 44
    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    div-float/2addr v2, v1

    .line 49
    invoke-virtual {p1, p2, p2, v0, v2}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v7, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object p1, p0, Lb3/i;->F:Landroid/graphics/RectF;

    .line 56
    .line 57
    const/4 p2, 0x1

    .line 58
    invoke-virtual {v7, p1, p2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final d(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v1, v0, Lb3/i$a;->n:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    add-float/2addr v1, v2

    .line 7
    iget v2, v0, Lb3/i$a;->m:F

    .line 8
    .line 9
    add-float/2addr v1, v2

    .line 10
    iget-object v0, v0, Lb3/i$a;->c:Lp2/a;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lp2/a;->a(FI)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    :cond_0
    return p1
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lb3/i;->C:Landroid/graphics/PorterDuffColorFilter;

    .line 6
    .line 7
    iget-object v3, v0, Lb3/i;->x:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v3}, Landroid/graphics/Paint;->getAlpha()I

    .line 13
    .line 14
    .line 15
    move-result v7

    .line 16
    iget-object v2, v0, Lb3/i;->k:Lb3/i$a;

    .line 17
    .line 18
    iget v2, v2, Lb3/i$a;->l:I

    .line 19
    .line 20
    ushr-int/lit8 v4, v2, 0x7

    .line 21
    .line 22
    add-int/2addr v2, v4

    .line 23
    mul-int/2addr v2, v7

    .line 24
    ushr-int/lit8 v2, v2, 0x8

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 27
    .line 28
    .line 29
    iget-object v2, v0, Lb3/i;->D:Landroid/graphics/PorterDuffColorFilter;

    .line 30
    .line 31
    iget-object v8, v0, Lb3/i;->y:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 34
    .line 35
    .line 36
    iget-object v2, v0, Lb3/i;->k:Lb3/i$a;

    .line 37
    .line 38
    iget v2, v2, Lb3/i$a;->k:F

    .line 39
    .line 40
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v8}, Landroid/graphics/Paint;->getAlpha()I

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    iget-object v2, v0, Lb3/i;->k:Lb3/i$a;

    .line 48
    .line 49
    iget v2, v2, Lb3/i$a;->l:I

    .line 50
    .line 51
    ushr-int/lit8 v4, v2, 0x7

    .line 52
    .line 53
    add-int/2addr v2, v4

    .line 54
    mul-int/2addr v2, v9

    .line 55
    ushr-int/lit8 v2, v2, 0x8

    .line 56
    .line 57
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    iget-object v2, v0, Lb3/i;->k:Lb3/i$a;

    .line 61
    .line 62
    iget-object v2, v2, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    .line 63
    .line 64
    sget-object v4, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 65
    .line 66
    const/4 v10, 0x0

    .line 67
    const/4 v11, 0x0

    .line 68
    if-eq v2, v4, :cond_1

    .line 69
    .line 70
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 71
    .line 72
    if-ne v2, v4, :cond_0

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move-object v2, v3

    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_1
    :goto_0
    iget-boolean v2, v0, Lb3/i;->o:Z

    .line 79
    .line 80
    move v4, v2

    .line 81
    move-object v2, v3

    .line 82
    iget-object v3, v0, Lb3/i;->r:Landroid/graphics/Path;

    .line 83
    .line 84
    if-eqz v4, :cond_2

    .line 85
    .line 86
    invoke-virtual {v0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v0, v4, v3}, Lb3/i;->b(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 91
    .line 92
    .line 93
    iput-boolean v11, v0, Lb3/i;->o:Z

    .line 94
    .line 95
    :cond_2
    iget-object v4, v0, Lb3/i;->k:Lb3/i$a;

    .line 96
    .line 97
    iget v5, v4, Lb3/i$a;->o:I

    .line 98
    .line 99
    const/4 v6, 0x1

    .line 100
    if-eq v5, v6, :cond_6

    .line 101
    .line 102
    iget v4, v4, Lb3/i$a;->p:I

    .line 103
    .line 104
    if-lez v4, :cond_6

    .line 105
    .line 106
    const/4 v4, 0x2

    .line 107
    if-eq v5, v4, :cond_3

    .line 108
    .line 109
    invoke-virtual {v0}, Lb3/i;->o()Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-nez v5, :cond_6

    .line 114
    .line 115
    invoke-virtual {v3}, Landroid/graphics/Path;->isConvex()Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-nez v5, :cond_6

    .line 120
    .line 121
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 122
    .line 123
    const/16 v6, 0x1d

    .line 124
    .line 125
    if-ge v5, v6, :cond_6

    .line 126
    .line 127
    :cond_3
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 128
    .line 129
    .line 130
    iget-object v5, v0, Lb3/i;->k:Lb3/i$a;

    .line 131
    .line 132
    iget v5, v5, Lb3/i$a;->q:I

    .line 133
    .line 134
    int-to-double v5, v5

    .line 135
    int-to-double v12, v11

    .line 136
    invoke-static {v12, v13}, Ljava/lang/Math;->toRadians(D)D

    .line 137
    .line 138
    .line 139
    move-result-wide v12

    .line 140
    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    .line 141
    .line 142
    .line 143
    move-result-wide v12

    .line 144
    mul-double/2addr v12, v5

    .line 145
    double-to-int v5, v12

    .line 146
    invoke-virtual {v0}, Lb3/i;->j()I

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    int-to-float v5, v5

    .line 151
    int-to-float v6, v6

    .line 152
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 153
    .line 154
    .line 155
    iget-boolean v5, v0, Lb3/i;->G:Z

    .line 156
    .line 157
    if-nez v5, :cond_4

    .line 158
    .line 159
    invoke-virtual/range {p0 .. p1}, Lb3/i;->e(Landroid/graphics/Canvas;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :cond_4
    iget-object v5, v0, Lb3/i;->F:Landroid/graphics/RectF;

    .line 168
    .line 169
    invoke-virtual {v5}, Landroid/graphics/RectF;->width()F

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 174
    .line 175
    .line 176
    move-result-object v12

    .line 177
    invoke-virtual {v12}, Landroid/graphics/Rect;->width()I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    int-to-float v12, v12

    .line 182
    sub-float/2addr v6, v12

    .line 183
    float-to-int v6, v6

    .line 184
    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 189
    .line 190
    .line 191
    move-result-object v13

    .line 192
    invoke-virtual {v13}, Landroid/graphics/Rect;->height()I

    .line 193
    .line 194
    .line 195
    move-result v13

    .line 196
    int-to-float v13, v13

    .line 197
    sub-float/2addr v12, v13

    .line 198
    float-to-int v12, v12

    .line 199
    if-ltz v6, :cond_5

    .line 200
    .line 201
    if-ltz v12, :cond_5

    .line 202
    .line 203
    invoke-virtual {v5}, Landroid/graphics/RectF;->width()F

    .line 204
    .line 205
    .line 206
    move-result v13

    .line 207
    float-to-int v13, v13

    .line 208
    iget-object v14, v0, Lb3/i;->k:Lb3/i$a;

    .line 209
    .line 210
    iget v14, v14, Lb3/i$a;->p:I

    .line 211
    .line 212
    mul-int/2addr v14, v4

    .line 213
    add-int/2addr v14, v13

    .line 214
    add-int/2addr v14, v6

    .line 215
    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    float-to-int v5, v5

    .line 220
    iget-object v13, v0, Lb3/i;->k:Lb3/i$a;

    .line 221
    .line 222
    iget v13, v13, Lb3/i$a;->p:I

    .line 223
    .line 224
    mul-int/2addr v13, v4

    .line 225
    add-int/2addr v13, v5

    .line 226
    add-int/2addr v13, v12

    .line 227
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 228
    .line 229
    invoke-static {v14, v13, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    new-instance v5, Landroid/graphics/Canvas;

    .line 234
    .line 235
    invoke-direct {v5, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 239
    .line 240
    .line 241
    move-result-object v13

    .line 242
    iget v13, v13, Landroid/graphics/Rect;->left:I

    .line 243
    .line 244
    iget-object v14, v0, Lb3/i;->k:Lb3/i$a;

    .line 245
    .line 246
    iget v14, v14, Lb3/i$a;->p:I

    .line 247
    .line 248
    sub-int/2addr v13, v14

    .line 249
    sub-int/2addr v13, v6

    .line 250
    int-to-float v6, v13

    .line 251
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 252
    .line 253
    .line 254
    move-result-object v13

    .line 255
    iget v13, v13, Landroid/graphics/Rect;->top:I

    .line 256
    .line 257
    iget-object v14, v0, Lb3/i;->k:Lb3/i$a;

    .line 258
    .line 259
    iget v14, v14, Lb3/i$a;->p:I

    .line 260
    .line 261
    sub-int/2addr v13, v14

    .line 262
    sub-int/2addr v13, v12

    .line 263
    int-to-float v12, v13

    .line 264
    neg-float v13, v6

    .line 265
    neg-float v14, v12

    .line 266
    invoke-virtual {v5, v13, v14}, Landroid/graphics/Canvas;->translate(FF)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0, v5}, Lb3/i;->e(Landroid/graphics/Canvas;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1, v4, v6, v12, v10}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 279
    .line 280
    .line 281
    goto :goto_1

    .line 282
    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 283
    .line 284
    const-string v2, "Invalid shadow bounds. Check that the treatments result in a valid path."

    .line 285
    .line 286
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    throw v1

    .line 290
    :cond_6
    :goto_1
    iget-object v4, v0, Lb3/i;->k:Lb3/i$a;

    .line 291
    .line 292
    iget-object v4, v4, Lb3/i$a;->a:Lb3/n;

    .line 293
    .line 294
    iget-object v5, v0, Lb3/i;->L:[F

    .line 295
    .line 296
    invoke-virtual {v0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    invoke-virtual/range {v0 .. v6}, Lb3/i;->f(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lb3/n;[FLandroid/graphics/RectF;)V

    .line 301
    .line 302
    .line 303
    :goto_2
    invoke-virtual {v0}, Lb3/i;->m()Z

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    if-eqz v1, :cond_b

    .line 308
    .line 309
    iget-boolean v1, v0, Lb3/i;->p:Z

    .line 310
    .line 311
    if-eqz v1, :cond_a

    .line 312
    .line 313
    iget-object v1, v0, Lb3/i;->k:Lb3/i$a;

    .line 314
    .line 315
    iget-object v1, v1, Lb3/i$a;->a:Lb3/n;

    .line 316
    .line 317
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 318
    .line 319
    .line 320
    new-instance v3, Lb3/n$a;

    .line 321
    .line 322
    invoke-direct {v3, v1}, Lb3/n$a;-><init>(Lb3/n;)V

    .line 323
    .line 324
    .line 325
    iget-object v4, v1, Lb3/n;->e:Lb3/d;

    .line 326
    .line 327
    iget-object v5, v0, Lb3/i;->j:La4/g;

    .line 328
    .line 329
    invoke-virtual {v5, v4}, La4/g;->b(Lb3/d;)Lb3/d;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    iput-object v4, v3, Lb3/n$a;->e:Lb3/d;

    .line 334
    .line 335
    iget-object v4, v1, Lb3/n;->f:Lb3/d;

    .line 336
    .line 337
    invoke-virtual {v5, v4}, La4/g;->b(Lb3/d;)Lb3/d;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    iput-object v4, v3, Lb3/n$a;->f:Lb3/d;

    .line 342
    .line 343
    iget-object v4, v1, Lb3/n;->h:Lb3/d;

    .line 344
    .line 345
    invoke-virtual {v5, v4}, La4/g;->b(Lb3/d;)Lb3/d;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    iput-object v4, v3, Lb3/n$a;->h:Lb3/d;

    .line 350
    .line 351
    iget-object v1, v1, Lb3/n;->g:Lb3/d;

    .line 352
    .line 353
    invoke-virtual {v5, v1}, La4/g;->b(Lb3/d;)Lb3/d;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    iput-object v1, v3, Lb3/n$a;->g:Lb3/d;

    .line 358
    .line 359
    invoke-virtual {v3}, Lb3/n$a;->a()Lb3/n;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    iput-object v1, v0, Lb3/i;->I:Lb3/n;

    .line 364
    .line 365
    iget-object v1, v0, Lb3/i;->L:[F

    .line 366
    .line 367
    if-nez v1, :cond_7

    .line 368
    .line 369
    iput-object v10, v0, Lb3/i;->M:[F

    .line 370
    .line 371
    goto :goto_4

    .line 372
    :cond_7
    iget-object v3, v0, Lb3/i;->M:[F

    .line 373
    .line 374
    if-nez v3, :cond_8

    .line 375
    .line 376
    array-length v1, v1

    .line 377
    new-array v1, v1, [F

    .line 378
    .line 379
    iput-object v1, v0, Lb3/i;->M:[F

    .line 380
    .line 381
    :cond_8
    invoke-virtual {v0}, Lb3/i;->k()F

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    move v3, v11

    .line 386
    :goto_3
    iget-object v4, v0, Lb3/i;->L:[F

    .line 387
    .line 388
    array-length v5, v4

    .line 389
    if-ge v3, v5, :cond_9

    .line 390
    .line 391
    iget-object v5, v0, Lb3/i;->M:[F

    .line 392
    .line 393
    aget v4, v4, v3

    .line 394
    .line 395
    sub-float/2addr v4, v1

    .line 396
    const/4 v6, 0x0

    .line 397
    invoke-static {v6, v4}, Ljava/lang/Math;->max(FF)F

    .line 398
    .line 399
    .line 400
    move-result v4

    .line 401
    aput v4, v5, v3

    .line 402
    .line 403
    add-int/lit8 v3, v3, 0x1

    .line 404
    .line 405
    goto :goto_3

    .line 406
    :cond_9
    :goto_4
    iget-object v13, v0, Lb3/i;->I:Lb3/n;

    .line 407
    .line 408
    iget-object v14, v0, Lb3/i;->M:[F

    .line 409
    .line 410
    iget-object v1, v0, Lb3/i;->k:Lb3/i$a;

    .line 411
    .line 412
    iget v15, v1, Lb3/i$a;->j:F

    .line 413
    .line 414
    invoke-virtual {v0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    iget-object v3, v0, Lb3/i;->u:Landroid/graphics/RectF;

    .line 419
    .line 420
    invoke-virtual {v3, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0}, Lb3/i;->k()F

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-virtual {v3, v1, v1}, Landroid/graphics/RectF;->inset(FF)V

    .line 428
    .line 429
    .line 430
    const/16 v17, 0x0

    .line 431
    .line 432
    iget-object v1, v0, Lb3/i;->s:Landroid/graphics/Path;

    .line 433
    .line 434
    iget-object v12, v0, Lb3/i;->B:Lb3/p;

    .line 435
    .line 436
    move-object/from16 v18, v1

    .line 437
    .line 438
    move-object/from16 v16, v3

    .line 439
    .line 440
    invoke-virtual/range {v12 .. v18}, Lb3/p;->a(Lb3/n;[FFLandroid/graphics/RectF;Lb3/h;Landroid/graphics/Path;)V

    .line 441
    .line 442
    .line 443
    iput-boolean v11, v0, Lb3/i;->p:Z

    .line 444
    .line 445
    :cond_a
    invoke-virtual/range {p0 .. p1}, Lb3/i;->g(Landroid/graphics/Canvas;)V

    .line 446
    .line 447
    .line 448
    :cond_b
    invoke-virtual {v2, v7}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 452
    .line 453
    .line 454
    return-void
.end method

.method public final e(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lb3/i;->n:Ljava/util/BitSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/BitSet;->cardinality()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "i"

    .line 10
    .line 11
    const-string v1, "Compatibility shadow requested but can\'t be drawn for all operations in this shape."

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 17
    .line 18
    iget v0, v0, Lb3/i$a;->q:I

    .line 19
    .line 20
    iget-object v1, p0, Lb3/i;->r:Landroid/graphics/Path;

    .line 21
    .line 22
    iget-object v2, p0, Lb3/i;->z:La3/a;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v2, La3/a;->a:Landroid/graphics/Paint;

    .line 27
    .line 28
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    move v3, v0

    .line 33
    :goto_0
    const/4 v4, 0x4

    .line 34
    if-ge v3, v4, :cond_2

    .line 35
    .line 36
    iget-object v4, p0, Lb3/i;->l:[Lb3/s;

    .line 37
    .line 38
    aget-object v4, v4, v3

    .line 39
    .line 40
    iget-object v5, p0, Lb3/i;->k:Lb3/i$a;

    .line 41
    .line 42
    iget v5, v5, Lb3/i$a;->p:I

    .line 43
    .line 44
    sget-object v6, Lb3/s;->b:Landroid/graphics/Matrix;

    .line 45
    .line 46
    invoke-virtual {v4, v6, v2, v5, p1}, Lb3/s;->a(Landroid/graphics/Matrix;La3/a;ILandroid/graphics/Canvas;)V

    .line 47
    .line 48
    .line 49
    iget-object v4, p0, Lb3/i;->m:[Lb3/s;

    .line 50
    .line 51
    aget-object v4, v4, v3

    .line 52
    .line 53
    iget-object v5, p0, Lb3/i;->k:Lb3/i$a;

    .line 54
    .line 55
    iget v5, v5, Lb3/i$a;->p:I

    .line 56
    .line 57
    invoke-virtual {v4, v6, v2, v5, p1}, Lb3/s;->a(Landroid/graphics/Matrix;La3/a;ILandroid/graphics/Canvas;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    iget-boolean v2, p0, Lb3/i;->G:Z

    .line 64
    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 68
    .line 69
    iget v2, v2, Lb3/i$a;->q:I

    .line 70
    .line 71
    int-to-double v2, v2

    .line 72
    int-to-double v4, v0

    .line 73
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    mul-double/2addr v4, v2

    .line 82
    double-to-int v0, v4

    .line 83
    invoke-virtual {p0}, Lb3/i;->j()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    neg-int v3, v0

    .line 88
    int-to-float v3, v3

    .line 89
    neg-int v4, v2

    .line 90
    int-to-float v4, v4

    .line 91
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 92
    .line 93
    .line 94
    sget-object v3, Lb3/i;->O:Landroid/graphics/Paint;

    .line 95
    .line 96
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 97
    .line 98
    .line 99
    int-to-float v0, v0

    .line 100
    int-to-float v1, v2

    .line 101
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-void
.end method

.method public final f(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lb3/n;[FLandroid/graphics/RectF;)V
    .locals 0

    .line 1
    invoke-static {p6, p4, p5}, Lb3/i;->c(Landroid/graphics/RectF;Lb3/n;[F)F

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    const/4 p5, 0x0

    .line 6
    cmpl-float p5, p4, p5

    .line 7
    .line 8
    if-ltz p5, :cond_0

    .line 9
    .line 10
    iget-object p3, p0, Lb3/i;->k:Lb3/i$a;

    .line 11
    .line 12
    iget p3, p3, Lb3/i$a;->j:F

    .line 13
    .line 14
    mul-float/2addr p4, p3

    .line 15
    invoke-virtual {p1, p6, p4, p4, p2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p1, p3, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public g(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v4, p0, Lb3/i;->I:Lb3/n;

    .line 2
    .line 3
    iget-object v5, p0, Lb3/i;->M:[F

    .line 4
    .line 5
    invoke-virtual {p0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v6, p0, Lb3/i;->u:Landroid/graphics/RectF;

    .line 10
    .line 11
    invoke-virtual {v6, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lb3/i;->k()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {v6, v0, v0}, Landroid/graphics/RectF;->inset(FF)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lb3/i;->y:Landroid/graphics/Paint;

    .line 22
    .line 23
    iget-object v3, p0, Lb3/i;->s:Landroid/graphics/Path;

    .line 24
    .line 25
    move-object v0, p0

    .line 26
    move-object v1, p1

    .line 27
    invoke-virtual/range {v0 .. v6}, Lb3/i;->f(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Path;Lb3/n;[FLandroid/graphics/RectF;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v0, v0, Lb3/i$a;->l:I

    .line 4
    .line 5
    return v0
.end method

.method public final getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v0, v0, Lb3/i$a;->o:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    iget-object v1, p0, Lb3/i;->k:Lb3/i$a;

    .line 21
    .line 22
    iget-object v1, v1, Lb3/i$a;->a:Lb3/n;

    .line 23
    .line 24
    iget-object v2, p0, Lb3/i;->L:[F

    .line 25
    .line 26
    invoke-static {v0, v1, v2}, Lb3/i;->c(Landroid/graphics/RectF;Lb3/n;[F)F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    cmpl-float v2, v1, v2

    .line 32
    .line 33
    if-ltz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 40
    .line 41
    iget v2, v2, Lb3/i$a;->j:F

    .line 42
    .line 43
    mul-float/2addr v1, v2

    .line 44
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Outline;->setRoundRect(Landroid/graphics/Rect;F)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    iget-boolean v1, p0, Lb3/i;->o:Z

    .line 49
    .line 50
    iget-object v2, p0, Lb3/i;->r:Landroid/graphics/Path;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0, v0, v2}, Lb3/i;->b(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    iput-boolean v0, p0, Lb3/i;->o:Z

    .line 59
    .line 60
    :cond_3
    invoke-static {p1, v2}, Lo2/c;->b(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final getPadding(Landroid/graphics/Rect;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v0, v0, Lb3/i$a;->h:Landroid/graphics/Rect;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final getTransparentRegion()Landroid/graphics/Region;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lb3/i;->v:Landroid/graphics/Region;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/graphics/Region;->set(Landroid/graphics/Rect;)Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, Lb3/i;->r:Landroid/graphics/Path;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v2}, Lb3/i;->b(Landroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lb3/i;->w:Landroid/graphics/Region;

    .line 20
    .line 21
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 22
    .line 23
    .line 24
    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2}, Landroid/graphics/Region;->op(Landroid/graphics/Region;Landroid/graphics/Region$Op;)Z

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method public final h()Landroid/graphics/RectF;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lb3/i;->t:Landroid/graphics/RectF;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    return-object v1
.end method

.method public final i()F
    .locals 5

    .line 1
    iget-object v0, p0, Lb3/i;->L:[F

    .line 2
    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    aget v2, v0, v2

    .line 9
    .line 10
    const/4 v3, 0x2

    .line 11
    aget v3, v0, v3

    .line 12
    .line 13
    add-float/2addr v2, v3

    .line 14
    const/4 v3, 0x1

    .line 15
    aget v3, v0, v3

    .line 16
    .line 17
    sub-float/2addr v2, v3

    .line 18
    const/4 v3, 0x0

    .line 19
    aget v0, v0, v3

    .line 20
    .line 21
    sub-float/2addr v2, v0

    .line 22
    div-float/2addr v2, v1

    .line 23
    return v2

    .line 24
    :cond_0
    invoke-virtual {p0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 29
    .line 30
    iget-object v2, v2, Lb3/i$a;->a:Lb3/n;

    .line 31
    .line 32
    iget-object v3, p0, Lb3/i;->B:Lb3/p;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v2, v2, Lb3/n;->e:Lb3/d;

    .line 38
    .line 39
    invoke-interface {v2, v0}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iget-object v4, p0, Lb3/i;->k:Lb3/i$a;

    .line 44
    .line 45
    iget-object v4, v4, Lb3/i$a;->a:Lb3/n;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    iget-object v4, v4, Lb3/n;->h:Lb3/d;

    .line 51
    .line 52
    invoke-interface {v4, v0}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    add-float/2addr v4, v2

    .line 57
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 58
    .line 59
    iget-object v2, v2, Lb3/i$a;->a:Lb3/n;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v2, v2, Lb3/n;->g:Lb3/d;

    .line 65
    .line 66
    invoke-interface {v2, v0}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    sub-float/2addr v4, v2

    .line 71
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 72
    .line 73
    iget-object v2, v2, Lb3/i$a;->a:Lb3/n;

    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    iget-object v2, v2, Lb3/n;->f:Lb3/d;

    .line 79
    .line 80
    invoke-interface {v2, v0}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    sub-float/2addr v4, v0

    .line 85
    div-float/2addr v4, v1

    .line 86
    return v4
.end method

.method public final invalidateSelf()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lb3/i;->o:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lb3/i;->p:Z

    .line 5
    .line 6
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public isStateful()Z
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 8
    .line 9
    iget-object v0, v0, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_4

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 25
    .line 26
    iget-object v0, v0, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_4

    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 37
    .line 38
    iget-object v0, v0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_4

    .line 47
    .line 48
    :cond_2
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 49
    .line 50
    iget-object v0, v0, Lb3/i$a;->b:Lb3/b0;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {v0}, Lb3/b0;->d()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    const/4 v0, 0x0

    .line 62
    return v0

    .line 63
    :cond_4
    :goto_0
    const/4 v0, 0x1

    .line 64
    return v0
.end method

.method public final j()I
    .locals 4

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v0, v0, Lb3/i$a;->q:I

    .line 4
    .line 5
    int-to-double v0, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    int-to-double v2, v2

    .line 8
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    mul-double/2addr v2, v0

    .line 17
    double-to-int v0, v2

    .line 18
    return v0
.end method

.method public final k()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lb3/i;->m()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lb3/i;->y:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/high16 v1, 0x40000000    # 2.0f

    .line 14
    .line 15
    div-float/2addr v0, v1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final l()F
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->L:[F

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    aget v0, v0, v1

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 10
    .line 11
    iget-object v0, v0, Lb3/i$a;->a:Lb3/n;

    .line 12
    .line 13
    iget-object v0, v0, Lb3/n;->e:Lb3/d;

    .line 14
    .line 15
    invoke-virtual {p0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v0, v1}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public final m()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v0, v0, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    .line 4
    .line 5
    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lb3/i;->y:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    cmpl-float v0, v0, v1

    .line 21
    .line 22
    if-lez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    return v0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    new-instance v0, Lb3/i$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb3/i;->k:Lb3/i$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lb3/i$a;-><init>(Lb3/i$a;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 9
    .line 10
    return-object p0
.end method

.method public final n(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    new-instance v1, Lp2/a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lp2/a;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v1, v0, Lb3/i$a;->c:Lp2/a;

    .line 9
    .line 10
    invoke-virtual {p0}, Lb3/i;->B()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final o()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v0, v0, Lb3/i$a;->a:Lb3/n;

    .line 4
    .line 5
    invoke-virtual {p0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lb3/n;->g(Landroid/graphics/RectF;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-nez v0, :cond_4

    .line 15
    .line 16
    iget-object v0, p0, Lb3/i;->L:[F

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    array-length v3, v0

    .line 22
    if-gt v3, v1, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    aget v3, v0, v2

    .line 26
    .line 27
    move v4, v1

    .line 28
    :goto_0
    array-length v5, v0

    .line 29
    if-ge v4, v5, :cond_2

    .line 30
    .line 31
    aget v5, v0, v4

    .line 32
    .line 33
    cmpl-float v5, v5, v3

    .line 34
    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    :goto_1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 42
    .line 43
    iget-object v0, v0, Lb3/i$a;->a:Lb3/n;

    .line 44
    .line 45
    invoke-virtual {v0}, Lb3/n;->f()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    :goto_2
    return v2

    .line 53
    :cond_4
    :goto_3
    return v1
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lb3/i;->o:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lb3/i;->p:Z

    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 10
    .line 11
    iget-object v0, v0, Lb3/i$a;->b:Lb3/b0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-boolean v1, p0, Lb3/i;->H:Z

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, Lb3/i;->z([IZ)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput-boolean p1, p0, Lb3/i;->H:Z

    .line 35
    .line 36
    return-void
.end method

.method public onStateChange([I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v0, v0, Lb3/i$a;->b:Lb3/b0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1, v1}, Lb3/i;->z([IZ)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lb3/i;->y([I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0}, Lb3/i;->A()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    :cond_1
    const/4 v1, 0x1

    .line 24
    :cond_2
    if-eqz v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, Lb3/i;->invalidateSelf()V

    .line 27
    .line 28
    .line 29
    :cond_3
    return v1
.end method

.method public final p(Landroidx/dynamicanimation/animation/SpringForce;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lb3/i;->J:Landroidx/dynamicanimation/animation/SpringForce;

    .line 2
    .line 3
    if-eq v0, p1, :cond_2

    .line 4
    .line 5
    iput-object p1, p0, Lb3/i;->J:Landroidx/dynamicanimation/animation/SpringForce;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lb3/i;->K:[Landroidx/dynamicanimation/animation/SpringAnimation;

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    aget-object v2, v1, v0

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Landroidx/dynamicanimation/animation/SpringAnimation;

    .line 18
    .line 19
    sget-object v3, Lb3/i;->P:[Lb3/k;

    .line 20
    .line 21
    aget-object v3, v3, v0

    .line 22
    .line 23
    invoke-direct {v2, p0, v3}, Landroidx/dynamicanimation/animation/SpringAnimation;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/FloatPropertyCompat;)V

    .line 24
    .line 25
    .line 26
    aput-object v2, v1, v0

    .line 27
    .line 28
    :cond_0
    aget-object v1, v1, v0

    .line 29
    .line 30
    new-instance v2, Landroidx/dynamicanimation/animation/SpringForce;

    .line 31
    .line 32
    invoke-direct {v2}, Landroidx/dynamicanimation/animation/SpringForce;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Landroidx/dynamicanimation/animation/SpringForce;->getDampingRatio()F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/SpringForce;->setDampingRatio(F)Landroidx/dynamicanimation/animation/SpringForce;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {p1}, Landroidx/dynamicanimation/animation/SpringForce;->getStiffness()F

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/SpringForce;->setStiffness(F)Landroidx/dynamicanimation/animation/SpringForce;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Landroidx/dynamicanimation/animation/SpringAnimation;->setSpring(Landroidx/dynamicanimation/animation/SpringForce;)Landroidx/dynamicanimation/animation/SpringAnimation;

    .line 52
    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/4 v0, 0x1

    .line 62
    invoke-virtual {p0, p1, v0}, Lb3/i;->z([IZ)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lb3/i;->invalidateSelf()V

    .line 66
    .line 67
    .line 68
    :cond_2
    return-void
.end method

.method public final q(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v1, v0, Lb3/i$a;->n:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput p1, v0, Lb3/i$a;->n:F

    .line 10
    .line 11
    invoke-virtual {p0}, Lb3/i;->B()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final r(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v1, v0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lb3/i;->onStateChange([I)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final s(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v1, v0, Lb3/i$a;->j:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput p1, v0, Lb3/i$a;->j:F

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lb3/i;->o:Z

    .line 13
    .line 14
    iput-boolean p1, p0, Lb3/i;->p:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Lb3/i;->invalidateSelf()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public setAlpha(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v1, v0, Lb3/i$a;->l:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput p1, v0, Lb3/i$a;->l:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setShapeAppearanceModel(Lb3/n;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iput-object p1, v0, Lb3/i$a;->a:Lb3/n;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, v0, Lb3/i$a;->b:Lb3/b0;

    .line 7
    .line 8
    iput-object p1, p0, Lb3/i;->L:[F

    .line 9
    .line 10
    iput-object p1, p0, Lb3/i;->M:[F

    .line 11
    .line 12
    invoke-virtual {p0}, Lb3/i;->invalidateSelf()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setTint(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lb3/i;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iput-object p1, v0, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    invoke-virtual {p0}, Lb3/i;->A()Z

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v1, v0, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    .line 8
    .line 9
    invoke-virtual {p0}, Lb3/i;->A()Z

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 2
    .line 3
    iget-object v1, p0, Lb3/i;->k:Lb3/i$a;

    .line 4
    .line 5
    iput-object v0, v1, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    .line 6
    .line 7
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final u()V
    .locals 2

    .line 1
    const v0, -0xbbbbbc

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lb3/i;->z:La3/a;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, La3/a;->a(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final v(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget v1, v0, Lb3/i$a;->o:I

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput p1, v0, Lb3/i$a;->o:I

    .line 8
    .line 9
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final w(Lb3/b0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v1, v0, Lb3/i$a;->b:Lb3/b0;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lb3/i$a;->b:Lb3/b0;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, p1, v0}, Lb3/i;->z([IZ)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lb3/i;->invalidateSelf()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final x(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v1, v0, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    if-eq v1, p1, :cond_0

    .line 6
    .line 7
    iput-object p1, v0, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lb3/i;->onStateChange([I)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final y([I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lb3/i;->k:Lb3/i$a;

    .line 2
    .line 3
    iget-object v0, v0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lb3/i;->x:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, Lb3/i;->k:Lb3/i$a;

    .line 15
    .line 16
    iget-object v3, v3, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    invoke-virtual {v3, p1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eq v2, v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 25
    .line 26
    .line 27
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget-object v2, p0, Lb3/i;->k:Lb3/i$a;

    .line 31
    .line 32
    iget-object v2, v2, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, Lb3/i;->y:Landroid/graphics/Paint;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/graphics/Paint;->getColor()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-object v4, p0, Lb3/i;->k:Lb3/i$a;

    .line 43
    .line 44
    iget-object v4, v4, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 45
    .line 46
    invoke-virtual {v4, p1, v3}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eq v3, p1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_1
    return v0
.end method

.method public final z([IZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v0}, Lb3/i;->h()Landroid/graphics/RectF;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v0, Lb3/i;->k:Lb3/i$a;

    .line 10
    .line 11
    iget-object v3, v3, Lb3/i$a;->b:Lb3/b0;

    .line 12
    .line 13
    if-eqz v3, :cond_13

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    goto/16 :goto_8

    .line 22
    .line 23
    :cond_0
    iget-object v3, v0, Lb3/i;->J:Landroidx/dynamicanimation/animation/SpringForce;

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    move v3, v5

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    :goto_0
    or-int v3, p2, v3

    .line 32
    .line 33
    iget-object v6, v0, Lb3/i;->L:[F

    .line 34
    .line 35
    const/4 v7, 0x4

    .line 36
    if-nez v6, :cond_2

    .line 37
    .line 38
    new-array v6, v7, [F

    .line 39
    .line 40
    iput-object v6, v0, Lb3/i;->L:[F

    .line 41
    .line 42
    :cond_2
    iget-object v6, v0, Lb3/i;->k:Lb3/i$a;

    .line 43
    .line 44
    iget-object v6, v6, Lb3/i$a;->b:Lb3/b0;

    .line 45
    .line 46
    iget-object v8, v6, Lb3/b0;->d:[Lb3/n;

    .line 47
    .line 48
    iget v9, v6, Lb3/b0;->a:I

    .line 49
    .line 50
    iget-object v10, v6, Lb3/b0;->c:[[I

    .line 51
    .line 52
    iget-object v11, v6, Lb3/b0;->h:Lb3/z;

    .line 53
    .line 54
    iget-object v12, v6, Lb3/b0;->g:Lb3/z;

    .line 55
    .line 56
    iget-object v13, v6, Lb3/b0;->f:Lb3/z;

    .line 57
    .line 58
    iget-object v6, v6, Lb3/b0;->e:Lb3/z;

    .line 59
    .line 60
    const/4 v14, 0x0

    .line 61
    :goto_1
    if-ge v14, v9, :cond_4

    .line 62
    .line 63
    aget-object v4, v10, v14

    .line 64
    .line 65
    invoke-static {v4, v1}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    add-int/lit8 v14, v14, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    const/4 v14, -0x1

    .line 76
    :goto_2
    if-gez v14, :cond_7

    .line 77
    .line 78
    sget-object v4, Landroid/util/StateSet;->WILD_CARD:[I

    .line 79
    .line 80
    const/4 v14, 0x0

    .line 81
    :goto_3
    if-ge v14, v9, :cond_6

    .line 82
    .line 83
    aget-object v15, v10, v14

    .line 84
    .line 85
    invoke-static {v15, v4}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    .line 86
    .line 87
    .line 88
    move-result v15

    .line 89
    if-eqz v15, :cond_5

    .line 90
    .line 91
    move v15, v14

    .line 92
    goto :goto_4

    .line 93
    :cond_5
    add-int/lit8 v14, v14, 0x1

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_6
    const/4 v15, -0x1

    .line 97
    :goto_4
    move v14, v15

    .line 98
    :cond_7
    if-nez v6, :cond_8

    .line 99
    .line 100
    if-nez v13, :cond_8

    .line 101
    .line 102
    if-nez v12, :cond_8

    .line 103
    .line 104
    if-nez v11, :cond_8

    .line 105
    .line 106
    aget-object v1, v8, v14

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_8
    aget-object v4, v8, v14

    .line 110
    .line 111
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    new-instance v8, Lb3/n$a;

    .line 115
    .line 116
    invoke-direct {v8, v4}, Lb3/n$a;-><init>(Lb3/n;)V

    .line 117
    .line 118
    .line 119
    if-eqz v6, :cond_9

    .line 120
    .line 121
    invoke-virtual {v6, v1}, Lb3/z;->c([I)Lb3/d;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    iput-object v4, v8, Lb3/n$a;->e:Lb3/d;

    .line 126
    .line 127
    :cond_9
    if-eqz v13, :cond_a

    .line 128
    .line 129
    invoke-virtual {v13, v1}, Lb3/z;->c([I)Lb3/d;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    iput-object v4, v8, Lb3/n$a;->f:Lb3/d;

    .line 134
    .line 135
    :cond_a
    if-eqz v12, :cond_b

    .line 136
    .line 137
    invoke-virtual {v12, v1}, Lb3/z;->c([I)Lb3/d;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    iput-object v4, v8, Lb3/n$a;->h:Lb3/d;

    .line 142
    .line 143
    :cond_b
    if-eqz v11, :cond_c

    .line 144
    .line 145
    invoke-virtual {v11, v1}, Lb3/z;->c([I)Lb3/d;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iput-object v1, v8, Lb3/n$a;->g:Lb3/d;

    .line 150
    .line 151
    :cond_c
    invoke-virtual {v8}, Lb3/n$a;->a()Lb3/n;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    :goto_5
    const/4 v4, 0x0

    .line 156
    :goto_6
    if-ge v4, v7, :cond_12

    .line 157
    .line 158
    iget-object v6, v0, Lb3/i;->B:Lb3/p;

    .line 159
    .line 160
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    if-eq v4, v5, :cond_f

    .line 164
    .line 165
    const/4 v6, 0x2

    .line 166
    if-eq v4, v6, :cond_e

    .line 167
    .line 168
    const/4 v6, 0x3

    .line 169
    if-eq v4, v6, :cond_d

    .line 170
    .line 171
    iget-object v6, v1, Lb3/n;->f:Lb3/d;

    .line 172
    .line 173
    goto :goto_7

    .line 174
    :cond_d
    iget-object v6, v1, Lb3/n;->e:Lb3/d;

    .line 175
    .line 176
    goto :goto_7

    .line 177
    :cond_e
    iget-object v6, v1, Lb3/n;->h:Lb3/d;

    .line 178
    .line 179
    goto :goto_7

    .line 180
    :cond_f
    iget-object v6, v1, Lb3/n;->g:Lb3/d;

    .line 181
    .line 182
    :goto_7
    invoke-interface {v6, v2}, Lb3/d;->a(Landroid/graphics/RectF;)F

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget-object v8, v0, Lb3/i;->L:[F

    .line 189
    .line 190
    aput v6, v8, v4

    .line 191
    .line 192
    :cond_10
    iget-object v8, v0, Lb3/i;->K:[Landroidx/dynamicanimation/animation/SpringAnimation;

    .line 193
    .line 194
    aget-object v9, v8, v4

    .line 195
    .line 196
    if-eqz v9, :cond_11

    .line 197
    .line 198
    invoke-virtual {v9, v6}, Landroidx/dynamicanimation/animation/SpringAnimation;->animateToFinalPosition(F)V

    .line 199
    .line 200
    .line 201
    if-eqz v3, :cond_11

    .line 202
    .line 203
    aget-object v6, v8, v4

    .line 204
    .line 205
    invoke-virtual {v6}, Landroidx/dynamicanimation/animation/SpringAnimation;->skipToEnd()V

    .line 206
    .line 207
    .line 208
    :cond_11
    add-int/lit8 v4, v4, 0x1

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_12
    if-eqz v3, :cond_13

    .line 212
    .line 213
    invoke-virtual {v0}, Lb3/i;->invalidateSelf()V

    .line 214
    .line 215
    .line 216
    :cond_13
    :goto_8
    return-void
.end method
