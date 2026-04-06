.class public final Ly0/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lm0/b;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Ly0/l;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Ly0/l;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ly0/n;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ly0/l;->a:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Ly0/l;->b:Ljava/lang/Object;

    return-void
.end method

.method public static a(Landroid/graphics/ImageDecoder$Source;IILj0/j;)Ls0/k0;
    .locals 1

    .line 1
    new-instance v0, Lr0/b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3}, Lr0/b;-><init>(IILj0/j;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Ls0/d;->g(Landroid/graphics/ImageDecoder$Source;Lr0/b;)Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Ls0/d;->j(Landroid/graphics/drawable/Drawable;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance p1, Ls0/k0;

    .line 17
    .line 18
    invoke-static {p0}, Ls0/d;->f(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/AnimatedImageDrawable;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 p2, 0x1

    .line 23
    invoke-direct {p1, p0, p2}, Ls0/k0;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 28
    .line 29
    new-instance p2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string p3, "Received unexpected drawable type for animated image, failing: "

    .line 32
    .line 33
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method


# virtual methods
.method public b(Landroid/content/Context;Lcom/bumptech/glide/c;Landroidx/lifecycle/Lifecycle;Landroidx/fragment/app/FragmentManager;Z)Lcom/bumptech/glide/p;
    .locals 4

    .line 1
    invoke-static {}, Lf1/q;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lf1/q;->a()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly0/l;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/bumptech/glide/p;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    new-instance v1, Ly0/i;

    .line 20
    .line 21
    invoke-direct {v1, p3}, Ly0/i;-><init>(Landroidx/lifecycle/Lifecycle;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Ly0/l;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Ly0/n;

    .line 27
    .line 28
    new-instance v3, Ls0/m0;

    .line 29
    .line 30
    invoke-direct {v3, p0, p4}, Ls0/m0;-><init>(Ly0/l;Landroidx/fragment/app/FragmentManager;)V

    .line 31
    .line 32
    .line 33
    check-cast v2, Ls0/m0;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    new-instance p4, Lcom/bumptech/glide/p;

    .line 39
    .line 40
    invoke-direct {p4, p2, v1, v3, p1}, Lcom/bumptech/glide/p;-><init>(Lcom/bumptech/glide/c;Ly0/h;Ly0/p;Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    new-instance p1, Ly0/k;

    .line 47
    .line 48
    invoke-direct {p1, p0, p3}, Ly0/k;-><init>(Ly0/l;Landroidx/lifecycle/Lifecycle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ly0/i;->f(Ly0/j;)V

    .line 52
    .line 53
    .line 54
    if-eqz p5, :cond_0

    .line 55
    .line 56
    invoke-virtual {p4}, Lcom/bumptech/glide/p;->onStart()V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-object p4

    .line 60
    :cond_1
    return-object v1
.end method
