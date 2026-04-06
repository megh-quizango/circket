.class public final Ls0/d0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll0/i0;
.implements Ll0/f0;


# instance fields
.field public final j:Landroid/content/res/Resources;

.field public final k:Ll0/i0;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Ll0/i0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Argument must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ls0/d0;->j:Landroid/content/res/Resources;

    .line 10
    .line 11
    invoke-static {p2, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Ls0/d0;->k:Ll0/i0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final get()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 2
    .line 3
    iget-object v1, p0, Ls0/d0;->k:Ll0/i0;

    .line 4
    .line 5
    invoke-interface {v1}, Ll0/i0;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/graphics/Bitmap;

    .line 10
    .line 11
    iget-object v2, p0, Ls0/d0;->j:Landroid/content/res/Resources;

    .line 12
    .line 13
    invoke-direct {v0, v2, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final getSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Ls0/d0;->k:Ll0/i0;

    .line 2
    .line 3
    invoke-interface {v0}, Ll0/i0;->getSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final initialize()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls0/d0;->k:Ll0/i0;

    .line 2
    .line 3
    instance-of v1, v0, Ll0/f0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ll0/f0;

    .line 8
    .line 9
    invoke-interface {v0}, Ll0/f0;->initialize()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final recycle()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls0/d0;->k:Ll0/i0;

    .line 2
    .line 3
    invoke-interface {v0}, Ll0/i0;->recycle()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
