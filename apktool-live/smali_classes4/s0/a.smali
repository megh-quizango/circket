.class public Ls0/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj0/l;


# instance fields
.field public final a:Lj0/l;

.field public final b:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lj0/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lj0/l;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Ls0/a;-><init>(Landroid/content/res/Resources;Lj0/l;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;Lj0/l;)V
    .locals 1
    .param p1    # Landroid/content/res/Resources;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lj0/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lj0/l;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "Argument must not be null"

    invoke-static {p1, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iput-object p1, p0, Ls0/a;->b:Landroid/content/res/Resources;

    .line 6
    invoke-static {p2, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iput-object p2, p0, Ls0/a;->a:Lj0/l;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;Lm0/d;Lj0/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lm0/d;",
            "Lj0/l;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-direct {p0, p1, p3}, Ls0/a;-><init>(Landroid/content/res/Resources;Lj0/l;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lj0/j;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls0/a;->a:Lj0/l;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lj0/l;->a(Ljava/lang/Object;Lj0/j;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final b(Ljava/lang/Object;IILj0/j;)Ll0/i0;
    .locals 1

    .line 1
    iget-object v0, p0, Ls0/a;->a:Lj0/l;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lj0/l;->b(Ljava/lang/Object;IILj0/j;)Ll0/i0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    new-instance p2, Ls0/d0;

    .line 12
    .line 13
    iget-object p3, p0, Ls0/a;->b:Landroid/content/res/Resources;

    .line 14
    .line 15
    invoke-direct {p2, p3, p1}, Ls0/d0;-><init>(Landroid/content/res/Resources;Ll0/i0;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method
