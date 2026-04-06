.class public Ls0/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/m;


# instance fields
.field public final a:Lm0/d;

.field public final b:Lj0/m;


# direct methods
.method public constructor <init>(Lm0/d;Lj0/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm0/d;",
            "Lj0/m;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls0/b;->a:Lm0/d;

    .line 5
    .line 6
    iput-object p2, p0, Ls0/b;->b:Lj0/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/io/File;Lj0/j;)Z
    .locals 2

    .line 1
    check-cast p1, Ll0/i0;

    .line 2
    .line 3
    new-instance v0, Ls0/f;

    .line 4
    .line 5
    invoke-interface {p1}, Ll0/i0;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v1, p0, Ls0/b;->a:Lm0/d;

    .line 16
    .line 17
    invoke-direct {v0, p1, v1}, Ls0/f;-><init>(Landroid/graphics/Bitmap;Lm0/d;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Ls0/b;->b:Lj0/m;

    .line 21
    .line 22
    invoke-interface {p1, v0, p2, p3}, Lj0/c;->a(Ljava/lang/Object;Ljava/io/File;Lj0/j;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public final b(Lj0/j;)I
    .locals 1

    .line 1
    iget-object v0, p0, Ls0/b;->b:Lj0/m;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lj0/m;->b(Lj0/j;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
