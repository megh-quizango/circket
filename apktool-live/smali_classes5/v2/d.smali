.class public final Lv2/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lv2/f;


# direct methods
.method public constructor <init>(Lv2/f;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv2/d;->b:Lv2/f;

    .line 5
    .line 6
    iput p2, p0, Lv2/d;->a:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    sget-object v0, Lv2/f;->s0:[I

    .line 12
    .line 13
    iget-object v0, p0, Lv2/d;->b:Lv2/f;

    .line 14
    .line 15
    iget v1, p0, Lv2/d;->a:F

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1}, Lv2/f;->c(FF)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
