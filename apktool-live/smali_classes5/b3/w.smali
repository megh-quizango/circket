.class public final Lb3/w;
.super Landroid/view/ViewOutlineProvider;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb3/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb3/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .locals 8

    .line 1
    iget v0, p0, Lb3/w;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lb3/w;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/google/android/material/chip/Chip;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/google/android/material/chip/Chip;->j:Lj2/e;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lj2/e;->getOutline(Landroid/graphics/Outline;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p2, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :pswitch_0
    iget-object v0, p0, Lb3/w;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lde/hdodenhof/circleimageview/CircleImageView;

    .line 26
    .line 27
    iget-boolean v1, v0, Lde/hdodenhof/circleimageview/CircleImageView;->C:Z

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    sget-object v0, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, Landroid/view/ViewOutlineProvider;->getOutline(Landroid/view/View;Landroid/graphics/Outline;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    new-instance p1, Landroid/graphics/Rect;

    .line 38
    .line 39
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v0, v0, Lde/hdodenhof/circleimageview/CircleImageView;->k:Landroid/graphics/RectF;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Landroid/graphics/RectF;->roundOut(Landroid/graphics/Rect;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    int-to-float v0, v0

    .line 52
    const/high16 v1, 0x40000000    # 2.0f

    .line 53
    .line 54
    div-float/2addr v0, v1

    .line 55
    invoke-virtual {p2, p1, v0}, Landroid/graphics/Outline;->setRoundRect(Landroid/graphics/Rect;F)V

    .line 56
    .line 57
    .line 58
    :goto_1
    return-void

    .line 59
    :pswitch_1
    iget-object p1, p0, Lb3/w;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Lb3/y;

    .line 62
    .line 63
    iget-object p1, p1, Lb3/v;->e:Landroid/graphics/Path;

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/graphics/Path;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    invoke-static {p2, p1}, Landroidx/compose/foundation/layout/a;->n(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void

    .line 75
    :pswitch_2
    iget-object p1, p0, Lb3/w;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Lb3/x;

    .line 78
    .line 79
    iget-object v0, p1, Lb3/v;->c:Lb3/n;

    .line 80
    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    iget-object v0, p1, Lb3/v;->d:Landroid/graphics/RectF;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_3

    .line 90
    .line 91
    iget-object v0, p1, Lb3/v;->d:Landroid/graphics/RectF;

    .line 92
    .line 93
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 94
    .line 95
    float-to-int v3, v1

    .line 96
    iget v1, v0, Landroid/graphics/RectF;->top:F

    .line 97
    .line 98
    float-to-int v4, v1

    .line 99
    iget v1, v0, Landroid/graphics/RectF;->right:F

    .line 100
    .line 101
    float-to-int v5, v1

    .line 102
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 103
    .line 104
    float-to-int v6, v0

    .line 105
    iget v7, p1, Lb3/x;->g:F

    .line 106
    .line 107
    move-object v2, p2

    .line 108
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 109
    .line 110
    .line 111
    :cond_3
    return-void

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
