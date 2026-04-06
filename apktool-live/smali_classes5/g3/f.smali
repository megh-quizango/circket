.class public final Lg3/f;
.super Lb3/i$a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final s:Landroid/graphics/RectF;


# direct methods
.method public constructor <init>(Lb3/n;Landroid/graphics/RectF;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lb3/i$a;-><init>(Lb3/n;Lp2/a;)V

    .line 2
    iput-object p2, p0, Lg3/f;->s:Landroid/graphics/RectF;

    return-void
.end method

.method public constructor <init>(Lg3/f;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lb3/i$a;-><init>(Lb3/i$a;)V

    .line 4
    iget-object p1, p1, Lg3/f;->s:Landroid/graphics/RectF;

    iput-object p1, p0, Lg3/f;->s:Landroid/graphics/RectF;

    return-void
.end method


# virtual methods
.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    new-instance v0, Lg3/g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb3/i;-><init>(Lb3/i$a;)V

    .line 4
    .line 5
    .line 6
    iput-object p0, v0, Lg3/h;->Q:Lg3/f;

    .line 7
    .line 8
    invoke-virtual {v0}, Lb3/i;->invalidateSelf()V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
