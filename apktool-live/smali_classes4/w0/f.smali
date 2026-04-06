.class public Lw0/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/n;


# instance fields
.field public final b:Lj0/n;


# direct methods
.method public constructor <init>(Lj0/n;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj0/n;",
            ")V"
        }
    .end annotation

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
    iput-object p1, p0, Lw0/f;->b:Lj0/n;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ll0/i0;II)Ll0/i0;
    .locals 4

    .line 1
    invoke-interface {p2}, Ll0/i0;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lw0/c;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v1, v1, Lcom/bumptech/glide/c;->j:Lm0/d;

    .line 12
    .line 13
    iget-object v2, v0, Lw0/c;->j:Lr2/d;

    .line 14
    .line 15
    iget-object v2, v2, Lr2/d;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lw0/i;

    .line 18
    .line 19
    iget-object v2, v2, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    new-instance v3, Ls0/f;

    .line 22
    .line 23
    invoke-direct {v3, v2, v1}, Ls0/f;-><init>(Landroid/graphics/Bitmap;Lm0/d;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lw0/f;->b:Lj0/n;

    .line 27
    .line 28
    invoke-interface {v1, p1, v3, p3, p4}, Lj0/n;->a(Landroid/content/Context;Ll0/i0;II)Ll0/i0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    if-nez p3, :cond_0

    .line 37
    .line 38
    invoke-virtual {v3}, Ls0/f;->recycle()V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-interface {p1}, Ll0/i0;->get()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Landroid/graphics/Bitmap;

    .line 46
    .line 47
    iget-object p3, v0, Lw0/c;->j:Lr2/d;

    .line 48
    .line 49
    iget-object p3, p3, Lr2/d;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p3, Lw0/i;

    .line 52
    .line 53
    invoke-virtual {p3, v1, p1}, Lw0/i;->c(Lj0/n;Landroid/graphics/Bitmap;)V

    .line 54
    .line 55
    .line 56
    return-object p2
.end method

.method public final b(Ljava/security/MessageDigest;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw0/f;->b:Lj0/n;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lj0/g;->b(Ljava/security/MessageDigest;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lw0/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lw0/f;

    .line 6
    .line 7
    iget-object v0, p0, Lw0/f;->b:Lj0/n;

    .line 8
    .line 9
    iget-object p1, p1, Lw0/f;->b:Lj0/n;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lw0/f;->b:Lj0/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
