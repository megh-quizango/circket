.class public abstract Lcom/google/android/material/transformation/FabTransformationBehavior;
.super Lcom/google/android/material/transformation/ExpandableTransformationBehavior;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final l:Landroid/graphics/Rect;

.field public final m:Landroid/graphics/RectF;

.field public final n:Landroid/graphics/RectF;

.field public final o:[I

.field public p:F

.field public q:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/transformation/ExpandableTransformationBehavior;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->l:Landroid/graphics/Rect;

    .line 3
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->m:Landroid/graphics/RectF;

    .line 4
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->n:Landroid/graphics/RectF;

    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->o:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/transformation/ExpandableTransformationBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->l:Landroid/graphics/Rect;

    .line 8
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->m:Landroid/graphics/RectF;

    .line 9
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->n:Landroid/graphics/RectF;

    const/4 p1, 0x2

    .line 10
    new-array p1, p1, [I

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->o:[I

    return-void
.end method

.method public static g(FFZLd0/c;)Landroid/util/Pair;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float p0, p0, v0

    .line 3
    .line 4
    if-eqz p0, :cond_4

    .line 5
    .line 6
    cmpl-float p0, p1, v0

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    cmpg-float p1, p1, v0

    .line 14
    .line 15
    if-ltz p1, :cond_2

    .line 16
    .line 17
    :cond_1
    if-nez p2, :cond_3

    .line 18
    .line 19
    if-lez p0, :cond_3

    .line 20
    .line 21
    :cond_2
    iget-object p0, p3, Ld0/c;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Ly1/h;

    .line 24
    .line 25
    const-string p1, "translationXCurveUpwards"

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget-object p1, p3, Ld0/c;->k:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, Ly1/h;

    .line 34
    .line 35
    const-string p2, "translationYCurveUpwards"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    iget-object p0, p3, Ld0/c;->k:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Ly1/h;

    .line 45
    .line 46
    const-string p1, "translationXCurveDownwards"

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget-object p1, p3, Ld0/c;->k:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Ly1/h;

    .line 55
    .line 56
    const-string p2, "translationYCurveDownwards"

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    goto :goto_1

    .line 63
    :cond_4
    :goto_0
    iget-object p0, p3, Ld0/c;->k:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Ly1/h;

    .line 66
    .line 67
    const-string p1, "translationXLinear"

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    iget-object p1, p3, Ld0/c;->k:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p1, Ly1/h;

    .line 76
    .line 77
    const-string p2, "translationYLinear"

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :goto_1
    new-instance p2, Landroid/util/Pair;

    .line 84
    .line 85
    invoke-direct {p2, p0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-object p2
.end method

.method public static j(Ld0/c;Ly1/i;F)F
    .locals 8

    .line 1
    iget-wide v0, p1, Ly1/i;->a:J

    .line 2
    .line 3
    iget-wide v2, p1, Ly1/i;->b:J

    .line 4
    .line 5
    iget-object p0, p0, Ld0/c;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ly1/h;

    .line 8
    .line 9
    const-string v4, "expansion"

    .line 10
    .line 11
    invoke-virtual {p0, v4}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-wide v4, p0, Ly1/i;->a:J

    .line 16
    .line 17
    iget-wide v6, p0, Ly1/i;->b:J

    .line 18
    .line 19
    add-long/2addr v4, v6

    .line 20
    const-wide/16 v6, 0x11

    .line 21
    .line 22
    add-long/2addr v4, v6

    .line 23
    sub-long/2addr v4, v0

    .line 24
    long-to-float p0, v4

    .line 25
    long-to-float v0, v2

    .line 26
    div-float/2addr p0, v0

    .line 27
    invoke-virtual {p1}, Ly1/i;->b()Landroid/animation/TimeInterpolator;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1, p0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-static {p2, p1, p0}, Ly1/a;->a(FFF)F

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method


# virtual methods
.method public final f(Landroid/view/View;Landroid/view/View;ZZ)Landroid/animation/AnimatorSet;
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    .line 1
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v0, v4, v3}, Lcom/google/android/material/transformation/FabTransformationBehavior;->l(Landroid/content/Context;Z)Ld0/c;

    move-result-object v4

    if-eqz v3, :cond_0

    .line 2
    invoke-virtual {v1}, Landroid/view/View;->getTranslationX()F

    move-result v5

    iput v5, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->p:F

    .line 3
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    move-result v5

    iput v5, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->q:F

    .line 4
    :cond_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 5
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {v2}, Landroid/view/View;->getElevation()F

    move-result v7

    invoke-virtual {v1}, Landroid/view/View;->getElevation()F

    move-result v8

    sub-float/2addr v7, v8

    const/4 v8, 0x1

    const/4 v9, 0x0

    const/4 v10, 0x0

    if-eqz v3, :cond_2

    if-nez p4, :cond_1

    neg-float v7, v7

    .line 7
    invoke-virtual {v2, v7}, Landroid/view/View;->setTranslationZ(F)V

    .line 8
    :cond_1
    sget-object v7, Landroid/view/View;->TRANSLATION_Z:Landroid/util/Property;

    new-array v11, v8, [F

    aput v9, v11, v10

    invoke-static {v2, v7, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v7

    goto :goto_0

    .line 9
    :cond_2
    sget-object v11, Landroid/view/View;->TRANSLATION_Z:Landroid/util/Property;

    neg-float v7, v7

    new-array v12, v8, [F

    aput v7, v12, v10

    invoke-static {v2, v11, v12}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v7

    .line 10
    :goto_0
    iget-object v11, v4, Ld0/c;->k:Ljava/lang/Object;

    check-cast v11, Ly1/h;

    const-string v12, "elevation"

    invoke-virtual {v11, v12}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    move-result-object v11

    .line 11
    invoke-virtual {v11, v7}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 12
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    iget-object v7, v4, Ld0/c;->l:Ljava/lang/Object;

    check-cast v7, Ly1/j;

    invoke-virtual {v0, v1, v2, v7}, Lcom/google/android/material/transformation/FabTransformationBehavior;->h(Landroid/view/View;Landroid/view/View;Ly1/j;)F

    move-result v7

    .line 14
    iget-object v11, v4, Ld0/c;->l:Ljava/lang/Object;

    check-cast v11, Ly1/j;

    invoke-virtual {v0, v1, v2, v11}, Lcom/google/android/material/transformation/FabTransformationBehavior;->i(Landroid/view/View;Landroid/view/View;Ly1/j;)F

    move-result v11

    .line 15
    invoke-static {v7, v11, v3, v4}, Lcom/google/android/material/transformation/FabTransformationBehavior;->g(FFZLd0/c;)Landroid/util/Pair;

    move-result-object v12

    .line 16
    iget-object v13, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v13, Ly1/i;

    .line 17
    iget-object v12, v12, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v12, Ly1/i;

    .line 18
    iget-object v14, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->n:Landroid/graphics/RectF;

    iget-object v15, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->l:Landroid/graphics/Rect;

    move/from16 v16, v9

    iget-object v9, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->m:Landroid/graphics/RectF;

    if-eqz v3, :cond_4

    move/from16 v17, v10

    if-nez p4, :cond_3

    neg-float v10, v7

    .line 19
    invoke-virtual {v2, v10}, Landroid/view/View;->setTranslationX(F)V

    neg-float v10, v11

    .line 20
    invoke-virtual {v2, v10}, Landroid/view/View;->setTranslationY(F)V

    .line 21
    :cond_3
    sget-object v10, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    move-object/from16 v18, v6

    new-array v6, v8, [F

    aput v16, v6, v17

    invoke-static {v2, v10, v6}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v6

    .line 22
    sget-object v10, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    move-object/from16 v19, v6

    new-array v6, v8, [F

    aput v16, v6, v17

    invoke-static {v2, v10, v6}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v6

    neg-float v7, v7

    neg-float v10, v11

    .line 23
    invoke-static {v4, v13, v7}, Lcom/google/android/material/transformation/FabTransformationBehavior;->j(Ld0/c;Ly1/i;F)F

    move-result v7

    .line 24
    invoke-static {v4, v12, v10}, Lcom/google/android/material/transformation/FabTransformationBehavior;->j(Ld0/c;Ly1/i;F)F

    move-result v10

    .line 25
    invoke-virtual {v2, v15}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 26
    invoke-virtual {v9, v15}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 27
    invoke-virtual {v0, v2, v14}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 28
    invoke-virtual {v14, v7, v10}, Landroid/graphics/RectF;->offset(FF)V

    .line 29
    invoke-virtual {v14, v9}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 30
    invoke-virtual {v9, v14}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    move-object v7, v6

    move-object/from16 v6, v19

    goto :goto_1

    :cond_4
    move-object/from16 v18, v6

    move/from16 v17, v10

    .line 31
    sget-object v6, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    neg-float v7, v7

    new-array v10, v8, [F

    aput v7, v10, v17

    invoke-static {v2, v6, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v6

    .line 32
    sget-object v7, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    neg-float v10, v11

    new-array v11, v8, [F

    aput v10, v11, v17

    invoke-static {v2, v7, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v7

    .line 33
    :goto_1
    invoke-virtual {v13, v6}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 34
    invoke-virtual {v12, v7}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 35
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    invoke-virtual {v9}, Landroid/graphics/RectF;->width()F

    move-result v6

    .line 38
    invoke-virtual {v9}, Landroid/graphics/RectF;->height()F

    move-result v7

    .line 39
    iget-object v10, v4, Ld0/c;->l:Ljava/lang/Object;

    check-cast v10, Ly1/j;

    invoke-virtual {v0, v1, v2, v10}, Lcom/google/android/material/transformation/FabTransformationBehavior;->h(Landroid/view/View;Landroid/view/View;Ly1/j;)F

    move-result v10

    .line 40
    iget-object v11, v4, Ld0/c;->l:Ljava/lang/Object;

    check-cast v11, Ly1/j;

    invoke-virtual {v0, v1, v2, v11}, Lcom/google/android/material/transformation/FabTransformationBehavior;->i(Landroid/view/View;Landroid/view/View;Ly1/j;)F

    move-result v11

    .line 41
    invoke-static {v10, v11, v3, v4}, Lcom/google/android/material/transformation/FabTransformationBehavior;->g(FFZLd0/c;)Landroid/util/Pair;

    move-result-object v12

    .line 42
    iget-object v13, v12, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v13, Ly1/i;

    .line 43
    iget-object v12, v12, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v12, Ly1/i;

    .line 44
    sget-object v8, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    if-eqz v3, :cond_5

    :goto_2
    move/from16 v19, v10

    move/from16 v20, v11

    const/4 v10, 0x1

    goto :goto_3

    .line 45
    :cond_5
    iget v10, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->p:F

    goto :goto_2

    :goto_3
    new-array v11, v10, [F

    aput v19, v11, v17

    .line 46
    invoke-static {v1, v8, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v8

    .line 47
    sget-object v11, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    if-eqz v3, :cond_6

    goto :goto_4

    .line 48
    :cond_6
    iget v3, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->q:F

    move/from16 v20, v3

    :goto_4
    new-array v3, v10, [F

    aput v20, v3, v17

    .line 49
    invoke-static {v1, v11, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v3

    .line 50
    invoke-virtual {v13, v8}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 51
    invoke-virtual {v12, v3}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 52
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    instance-of v3, v2, Lk2/h;

    if-eqz v3, :cond_7

    instance-of v8, v1, Landroid/widget/ImageView;

    if-nez v8, :cond_8

    :cond_7
    :goto_5
    move-object/from16 v8, v18

    goto :goto_7

    .line 55
    :cond_8
    move-object v8, v2

    check-cast v8, Lk2/h;

    .line 56
    move-object v10, v1

    check-cast v10, Landroid/widget/ImageView;

    .line 57
    invoke-virtual {v10}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v10

    if-nez v10, :cond_9

    goto :goto_5

    .line 58
    :cond_9
    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    const/16 v11, 0xff

    if-eqz p3, :cond_b

    if-nez p4, :cond_a

    .line 59
    invoke-virtual {v10, v11}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 60
    :cond_a
    sget-object v11, Ly1/e;->a:Ly1/e;

    filled-new-array/range {v17 .. v17}, [I

    move-result-object v12

    invoke-static {v10, v11, v12}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    move-result-object v11

    goto :goto_6

    .line 61
    :cond_b
    sget-object v12, Ly1/e;->a:Ly1/e;

    filled-new-array {v11}, [I

    move-result-object v11

    invoke-static {v10, v12, v11}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    move-result-object v11

    .line 62
    :goto_6
    new-instance v12, Lcom/facebook/shimmer/e;

    const/4 v13, 0x4

    invoke-direct {v12, v2, v13}, Lcom/facebook/shimmer/e;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v11, v12}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 63
    iget-object v12, v4, Ld0/c;->k:Ljava/lang/Object;

    check-cast v12, Ly1/h;

    const-string v13, "iconFade"

    invoke-virtual {v12, v13}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    move-result-object v12

    .line 64
    invoke-virtual {v12, v11}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 65
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    new-instance v11, Lj3/c;

    move/from16 v12, v17

    invoke-direct {v11, v12, v8, v10}, Lj3/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v8, v18

    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_7
    if-nez v3, :cond_c

    move/from16 v18, v3

    goto/16 :goto_b

    .line 67
    :cond_c
    move-object v10, v2

    check-cast v10, Lk2/h;

    .line 68
    iget-object v11, v4, Ld0/c;->l:Ljava/lang/Object;

    check-cast v11, Ly1/j;

    .line 69
    invoke-virtual {v0, v1, v9}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 70
    iget v12, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->p:F

    iget v13, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->q:F

    invoke-virtual {v9, v12, v13}, Landroid/graphics/RectF;->offset(FF)V

    .line 71
    invoke-virtual {v0, v2, v14}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 72
    invoke-virtual {v0, v1, v2, v11}, Lcom/google/android/material/transformation/FabTransformationBehavior;->h(Landroid/view/View;Landroid/view/View;Ly1/j;)F

    move-result v11

    neg-float v11, v11

    move/from16 v12, v16

    .line 73
    invoke-virtual {v14, v11, v12}, Landroid/graphics/RectF;->offset(FF)V

    .line 74
    invoke-virtual {v9}, Landroid/graphics/RectF;->centerX()F

    move-result v11

    iget v12, v14, Landroid/graphics/RectF;->left:F

    sub-float/2addr v11, v12

    .line 75
    iget-object v12, v4, Ld0/c;->l:Ljava/lang/Object;

    check-cast v12, Ly1/j;

    .line 76
    invoke-virtual {v0, v1, v9}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 77
    iget v13, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->p:F

    move/from16 v18, v3

    iget v3, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->q:F

    invoke-virtual {v9, v13, v3}, Landroid/graphics/RectF;->offset(FF)V

    .line 78
    invoke-virtual {v0, v2, v14}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 79
    invoke-virtual {v0, v1, v2, v12}, Lcom/google/android/material/transformation/FabTransformationBehavior;->i(Landroid/view/View;Landroid/view/View;Ly1/j;)F

    move-result v3

    neg-float v3, v3

    const/4 v12, 0x0

    .line 80
    invoke-virtual {v14, v12, v3}, Landroid/graphics/RectF;->offset(FF)V

    .line 81
    invoke-virtual {v9}, Landroid/graphics/RectF;->centerY()F

    move-result v3

    iget v9, v14, Landroid/graphics/RectF;->top:F

    sub-float/2addr v3, v9

    .line 82
    move-object v9, v1

    check-cast v9, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {v9, v15}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->f(Landroid/graphics/Rect;)V

    .line 83
    invoke-virtual {v15}, Landroid/graphics/Rect;->width()I

    move-result v9

    int-to-float v9, v9

    const/high16 v12, 0x40000000    # 2.0f

    div-float/2addr v9, v12

    .line 84
    iget-object v12, v4, Ld0/c;->k:Ljava/lang/Object;

    check-cast v12, Ly1/h;

    const-string v13, "expansion"

    invoke-virtual {v12, v13}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    move-result-object v12

    if-eqz p3, :cond_10

    if-nez p4, :cond_d

    .line 85
    new-instance v15, Lk2/g;

    invoke-direct {v15, v11, v3, v9}, Lk2/g;-><init>(FFF)V

    invoke-interface {v10, v15}, Lk2/h;->setRevealInfo(Lk2/g;)V

    :cond_d
    if-eqz p4, :cond_e

    .line 86
    invoke-interface {v10}, Lk2/h;->getRevealInfo()Lk2/g;

    move-result-object v9

    iget v9, v9, Lk2/g;->c:F

    .line 87
    :cond_e
    invoke-static {v11, v3, v6, v7}, Lpa/e;->t(FFFF)F

    move-result v6

    .line 88
    invoke-static {v10, v11, v3, v6}, Lea/f0;->n(Lk2/h;FFF)Landroid/animation/AnimatorSet;

    move-result-object v6

    .line 89
    new-instance v7, Lj3/d;

    const/4 v15, 0x0

    invoke-direct {v7, v10, v15}, Lj3/d;-><init>(Lk2/h;I)V

    invoke-virtual {v6, v7}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    const-wide/16 v20, 0x0

    .line 90
    iget-wide v13, v12, Ly1/i;->a:J

    float-to-int v7, v11

    float-to-int v3, v3

    cmp-long v11, v13, v20

    if-lez v11, :cond_f

    .line 91
    invoke-static {v2, v7, v3, v9, v9}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    move-result-object v3

    move-object v9, v6

    move-wide/from16 v6, v20

    .line 92
    invoke-virtual {v3, v6, v7}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 93
    invoke-virtual {v3, v13, v14}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 94
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_f
    move-object v9, v6

    :goto_8
    move-object v6, v9

    goto :goto_a

    .line 95
    :cond_10
    invoke-interface {v10}, Lk2/h;->getRevealInfo()Lk2/g;

    move-result-object v6

    iget v6, v6, Lk2/g;->c:F

    .line 96
    invoke-static {v10, v11, v3, v9}, Lea/f0;->n(Lk2/h;FFF)Landroid/animation/AnimatorSet;

    move-result-object v7

    .line 97
    iget-wide v13, v12, Ly1/i;->a:J

    float-to-int v11, v11

    float-to-int v3, v3

    const-wide/16 v0, 0x0

    cmp-long v15, v13, v0

    if-lez v15, :cond_11

    .line 98
    invoke-static {v2, v11, v3, v6, v6}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    move-result-object v6

    .line 99
    invoke-virtual {v6, v0, v1}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 100
    invoke-virtual {v6, v13, v14}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 101
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    :cond_11
    iget-wide v13, v12, Ly1/i;->a:J

    .line 103
    iget-wide v0, v12, Ly1/i;->b:J

    .line 104
    iget-object v6, v4, Ld0/c;->k:Ljava/lang/Object;

    check-cast v6, Ly1/h;

    .line 105
    iget-object v6, v6, Ly1/h;->a:Landroidx/collection/SimpleArrayMap;

    .line 106
    invoke-virtual {v6}, Landroidx/collection/SimpleArrayMap;->size()I

    move-result v15

    move-wide/from16 v22, v0

    move-object/from16 v20, v7

    const-wide/16 v0, 0x0

    const/4 v7, 0x0

    :goto_9
    if-ge v7, v15, :cond_12

    .line 107
    invoke-virtual {v6, v7}, Landroidx/collection/SimpleArrayMap;->valueAt(I)Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v24, v6

    move-object/from16 v6, v21

    check-cast v6, Ly1/i;

    move-wide/from16 v25, v13

    .line 108
    iget-wide v13, v6, Ly1/i;->a:J

    move/from16 v21, v7

    .line 109
    iget-wide v6, v6, Ly1/i;->b:J

    add-long/2addr v13, v6

    .line 110
    invoke-static {v0, v1, v13, v14}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    add-int/lit8 v7, v21, 0x1

    move-object/from16 v6, v24

    move-wide/from16 v13, v25

    goto :goto_9

    :cond_12
    move-wide/from16 v25, v13

    add-long v13, v25, v22

    cmp-long v6, v13, v0

    if-gez v6, :cond_13

    .line 111
    invoke-static {v2, v11, v3, v9, v9}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    move-result-object v3

    .line 112
    invoke-virtual {v3, v13, v14}, Landroid/animation/Animator;->setStartDelay(J)V

    sub-long/2addr v0, v13

    .line 113
    invoke-virtual {v3, v0, v1}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 114
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_13
    move-object/from16 v6, v20

    .line 115
    :goto_a
    invoke-virtual {v12, v6}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 116
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    new-instance v0, Lj3/d;

    const/4 v1, 0x1

    invoke-direct {v0, v10, v1}, Lj3/d;-><init>(Lk2/h;I)V

    .line 118
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_b
    if-nez v18, :cond_14

    goto :goto_e

    .line 119
    :cond_14
    move-object v0, v2

    check-cast v0, Lk2/h;

    .line 120
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getBackgroundTintList()Landroid/content/res/ColorStateList;

    move-result-object v1

    if-eqz v1, :cond_15

    .line 121
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getDrawableState()[I

    move-result-object v3

    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v6

    invoke-virtual {v1, v3, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v1

    goto :goto_c

    :cond_15
    const/4 v1, 0x0

    :goto_c
    const v3, 0xffffff

    and-int/2addr v3, v1

    if-eqz p3, :cond_17

    if-nez p4, :cond_16

    .line 122
    invoke-interface {v0, v1}, Lk2/h;->setCircularRevealScrimColor(I)V

    .line 123
    :cond_16
    sget-object v1, Lk2/f;->a:Lk2/f;

    filled-new-array {v3}, [I

    move-result-object v3

    .line 124
    invoke-static {v0, v1, v3}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    move-result-object v0

    goto :goto_d

    .line 125
    :cond_17
    sget-object v3, Lk2/f;->a:Lk2/f;

    filled-new-array {v1}, [I

    move-result-object v1

    .line 126
    invoke-static {v0, v3, v1}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    move-result-object v0

    .line 127
    :goto_d
    sget-object v1, Ly1/c;->a:Ly1/c;

    .line 128
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setEvaluator(Landroid/animation/TypeEvaluator;)V

    .line 129
    iget-object v1, v4, Ld0/c;->k:Ljava/lang/Object;

    check-cast v1, Ly1/h;

    const-string v3, "color"

    invoke-virtual {v1, v3}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    move-result-object v1

    .line 130
    invoke-virtual {v1, v0}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 131
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    :goto_e
    instance-of v0, v2, Landroid/view/ViewGroup;

    if-nez v0, :cond_18

    goto :goto_11

    .line 133
    :cond_18
    sget v1, Lcom/google/android/material/R$id;->mtrl_child_content_container:I

    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/4 v3, 0x0

    if-eqz v1, :cond_19

    .line 134
    instance-of v0, v1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1c

    .line 135
    move-object v3, v1

    check-cast v3, Landroid/view/ViewGroup;

    goto :goto_10

    .line 136
    :cond_19
    instance-of v1, v2, Lj3/g;

    if-nez v1, :cond_1b

    instance-of v1, v2, Lj3/f;

    if-eqz v1, :cond_1a

    goto :goto_f

    :cond_1a
    if-eqz v0, :cond_1c

    .line 137
    move-object v3, v2

    check-cast v3, Landroid/view/ViewGroup;

    goto :goto_10

    .line 138
    :cond_1b
    :goto_f
    move-object v0, v2

    check-cast v0, Landroid/view/ViewGroup;

    const/4 v12, 0x0

    invoke-virtual {v0, v12}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 139
    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1c

    .line 140
    move-object v3, v0

    check-cast v3, Landroid/view/ViewGroup;

    :cond_1c
    :goto_10
    if-nez v3, :cond_1d

    :goto_11
    const/16 v17, 0x0

    goto :goto_13

    :cond_1d
    if-eqz p3, :cond_1f

    if-nez p4, :cond_1e

    .line 141
    sget-object v0, Ly1/d;->a:Ly1/d;

    const/16 v16, 0x0

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v3, v1}, Ly1/d;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    :cond_1e
    sget-object v0, Ly1/d;->a:Ly1/d;

    const/4 v1, 0x1

    new-array v1, v1, [F

    const/high16 v6, 0x3f800000    # 1.0f

    const/16 v17, 0x0

    aput v6, v1, v17

    .line 143
    invoke-static {v3, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    goto :goto_12

    :cond_1f
    const/4 v1, 0x1

    const/16 v17, 0x0

    .line 144
    sget-object v0, Ly1/d;->a:Ly1/d;

    new-array v1, v1, [F

    const/16 v16, 0x0

    aput v16, v1, v17

    .line 145
    invoke-static {v3, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object v0

    .line 146
    :goto_12
    iget-object v1, v4, Ld0/c;->k:Ljava/lang/Object;

    check-cast v1, Ly1/h;

    const-string v3, "contentFade"

    invoke-virtual {v1, v3}, Ly1/h;->f(Ljava/lang/String;)Ly1/i;

    move-result-object v1

    .line 147
    invoke-virtual {v1, v0}, Ly1/i;->a(Landroid/animation/Animator;)V

    .line 148
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    :goto_13
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 150
    invoke-static {v0, v5}, Ly1/b;->a(Landroid/animation/AnimatorSet;Ljava/util/ArrayList;)V

    .line 151
    new-instance v1, Lj3/b;

    move-object/from16 v3, p1

    move/from16 v4, p3

    invoke-direct {v1, v4, v2, v3}, Lj3/b;-><init>(ZLandroid/view/View;Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 152
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v1

    move/from16 v10, v17

    :goto_14
    if-ge v10, v1, :cond_20

    .line 153
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/animation/Animator$AnimatorListener;

    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_14

    :cond_20
    return-object v0
.end method

.method public final h(Landroid/view/View;Landroid/view/View;Ly1/j;)F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->m:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->p:F

    .line 7
    .line 8
    iget v1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->q:F

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Landroid/graphics/RectF;->offset(FF)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->n:Landroid/graphics/RectF;

    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 16
    .line 17
    .line 18
    iget p2, p3, Ly1/j;->a:I

    .line 19
    .line 20
    and-int/lit8 p2, p2, 0x7

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    if-eq p2, v1, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq p2, v1, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    if-eq p2, v1, :cond_0

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget p1, p1, Landroid/graphics/RectF;->right:F

    .line 34
    .line 35
    iget p2, v0, Landroid/graphics/RectF;->right:F

    .line 36
    .line 37
    :goto_0
    sub-float/2addr p1, p2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget p1, p1, Landroid/graphics/RectF;->left:F

    .line 40
    .line 41
    iget p2, v0, Landroid/graphics/RectF;->left:F

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerX()F

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {v0}, Landroid/graphics/RectF;->centerX()F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    goto :goto_0

    .line 53
    :goto_1
    iget p2, p3, Ly1/j;->b:F

    .line 54
    .line 55
    add-float/2addr p1, p2

    .line 56
    return p1
.end method

.method public final i(Landroid/view/View;Landroid/view/View;Ly1/j;)F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->m:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->p:F

    .line 7
    .line 8
    iget v1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->q:F

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Landroid/graphics/RectF;->offset(FF)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->n:Landroid/graphics/RectF;

    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, Lcom/google/android/material/transformation/FabTransformationBehavior;->k(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 16
    .line 17
    .line 18
    iget p2, p3, Ly1/j;->a:I

    .line 19
    .line 20
    and-int/lit8 p2, p2, 0x70

    .line 21
    .line 22
    const/16 v1, 0x10

    .line 23
    .line 24
    if-eq p2, v1, :cond_2

    .line 25
    .line 26
    const/16 v1, 0x30

    .line 27
    .line 28
    if-eq p2, v1, :cond_1

    .line 29
    .line 30
    const/16 v1, 0x50

    .line 31
    .line 32
    if-eq p2, v1, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 37
    .line 38
    iget p2, v0, Landroid/graphics/RectF;->bottom:F

    .line 39
    .line 40
    :goto_0
    sub-float/2addr p1, p2

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget p1, p1, Landroid/graphics/RectF;->top:F

    .line 43
    .line 44
    iget p2, v0, Landroid/graphics/RectF;->top:F

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerY()F

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {v0}, Landroid/graphics/RectF;->centerY()F

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    goto :goto_0

    .line 56
    :goto_1
    iget p2, p3, Ly1/j;->c:F

    .line 57
    .line 58
    add-float/2addr p1, p2

    .line 59
    return p1
.end method

.method public final k(Landroid/view/View;Landroid/graphics/RectF;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p2, v2, v2, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->o:[I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aget v1, v0, v1

    .line 22
    .line 23
    int-to-float v1, v1

    .line 24
    const/4 v2, 0x1

    .line 25
    aget v0, v0, v2

    .line 26
    .line 27
    int-to-float v0, v0

    .line 28
    invoke-virtual {p2, v1, v0}, Landroid/graphics/RectF;->offsetTo(FF)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    neg-float v0, v0

    .line 36
    float-to-int v0, v0

    .line 37
    int-to-float v0, v0

    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    neg-float p1, p1

    .line 43
    float-to-int p1, p1

    .line 44
    int-to-float p1, p1

    .line 45
    invoke-virtual {p2, v0, p1}, Landroid/graphics/RectF;->offset(FF)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public abstract l(Landroid/content/Context;Z)Ld0/c;
.end method

.method public final layoutDependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    if-eq p1, v0, :cond_3

    .line 8
    .line 9
    instance-of p1, p3, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    check-cast p3, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 15
    .line 16
    invoke-virtual {p3}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->getExpandedComponentIdHint()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-ne p1, p2, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return v0

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_2
    return v0

    .line 33
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string p2, "This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead."

    .line 36
    .line 37
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p1
.end method

.method public final onAttachedToLayoutParams(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V
    .locals 1

    .line 1
    iget v0, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;->dodgeInsetEdges:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x50

    .line 6
    .line 7
    iput v0, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;->dodgeInsetEdges:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method
