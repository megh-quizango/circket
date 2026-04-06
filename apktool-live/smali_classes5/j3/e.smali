.class public final Lj3/e;
.super Landroid/animation/AnimatorListenerAdapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/view/View;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lj3/e;->a:I

    .line 1
    iput-boolean p2, p0, Lj3/e;->b:Z

    iput-object p1, p0, Lj3/e;->c:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method

.method public constructor <init>(Lz2/k;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lj3/e;->a:I

    .line 2
    iput-object p1, p0, Lj3/e;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Lj3/e;->b:Z

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    iget p1, p0, Lj3/e;->a:I

    .line 2
    .line 3
    iget-boolean v0, p0, Lj3/e;->b:Z

    .line 4
    .line 5
    iget-object v1, p0, Lj3/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lz2/k;

    .line 11
    .line 12
    iget-object p1, v1, Lz2/k;->j:Landroid/widget/EditText;

    .line 13
    .line 14
    const/high16 v2, 0x3f800000    # 1.0f

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    move v3, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v3, 0x0

    .line 21
    :goto_0
    invoke-static {v1, v3}, Lz2/k;->a(Lz2/k;F)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 25
    .line 26
    .line 27
    iget-object v3, v1, Lz2/k;->p:Lcom/google/android/material/search/SearchBar;

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/google/android/material/search/SearchBar;->getTextView()Landroid/widget/TextView;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3, v2}, Landroid/view/View;->setAlpha(F)V

    .line 36
    .line 37
    .line 38
    :cond_1
    const/4 v2, 0x0

    .line 39
    invoke-virtual {p1, v2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, v1, Lz2/k;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 43
    .line 44
    iput-object v2, p1, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->j:Landroid/graphics/Path;

    .line 45
    .line 46
    const/16 v3, 0x8

    .line 47
    .line 48
    new-array v3, v3, [F

    .line 49
    .line 50
    fill-array-data v3, :array_0

    .line 51
    .line 52
    .line 53
    iput-object v3, p1, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->k:[F

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    iget-object p1, v1, Lz2/k;->n:Lu2/i;

    .line 61
    .line 62
    iput-object v2, p1, Lu2/i;->l:[F

    .line 63
    .line 64
    :cond_2
    return-void

    .line 65
    :pswitch_0
    if-nez v0, :cond_3

    .line 66
    .line 67
    check-cast v1, Landroid/view/View;

    .line 68
    .line 69
    const/4 p1, 0x4

    .line 70
    invoke-virtual {v1, p1}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget p1, p0, Lj3/e;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lj3/e;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lz2/k;

    .line 9
    .line 10
    iget-boolean v0, p0, Lj3/e;->b:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 17
    .line 18
    :goto_0
    invoke-static {p1, v0}, Lz2/k;->a(Lz2/k;F)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-boolean p1, p0, Lj3/e;->b:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lj3/e;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Landroid/view/View;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
