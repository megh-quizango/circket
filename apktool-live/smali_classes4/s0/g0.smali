.class public Ls0/g0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/l;


# instance fields
.field public final a:Lu0/d;

.field public final b:Lm0/d;


# direct methods
.method public constructor <init>(Lu0/d;Lm0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls0/g0;->a:Lu0/d;

    .line 5
    .line 6
    iput-object p2, p0, Ls0/g0;->b:Lm0/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lj0/j;)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    const-string p2, "android.resource"

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Ll0/i0;
    .locals 1

    .line 1
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    iget-object v0, p0, Ls0/g0;->a:Lu0/d;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p4}, Lu0/d;->c(Landroid/net/Uri;Lj0/j;)Ll0/i0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    check-cast p1, Lu0/b;

    .line 14
    .line 15
    invoke-virtual {p1}, Lu0/b;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget-object p4, p0, Ls0/g0;->b:Lm0/d;

    .line 22
    .line 23
    invoke-static {p4, p1, p2, p3}, Ls0/u;->a(Lm0/d;Landroid/graphics/drawable/Drawable;II)Ls0/f;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
