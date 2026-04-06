.class public final Lw0/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/l;


# instance fields
.field public final a:Lm0/d;


# direct methods
.method public constructor <init>(Lm0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/j;->a:Lm0/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Lj0/j;)Z
    .locals 0

    .line 1
    check-cast p1, Li0/b;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Ll0/i0;
    .locals 0

    .line 1
    check-cast p1, Li0/b;

    .line 2
    .line 3
    check-cast p1, Li0/f;

    .line 4
    .line 5
    invoke-virtual {p1}, Li0/f;->b()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p2, p0, Lw0/j;->a:Lm0/d;

    .line 10
    .line 11
    invoke-static {p1, p2}, Ls0/f;->b(Landroid/graphics/Bitmap;Lm0/d;)Ls0/f;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
