.class public final Lx2/e;
.super Landroidx/core/content/res/ResourcesCompat$FontCallback;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lx2/h;

.field public final synthetic b:Lx2/g;


# direct methods
.method public constructor <init>(Lx2/g;Lx2/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/e;->b:Lx2/g;

    .line 2
    .line 3
    iput-object p2, p0, Lx2/e;->a:Lx2/h;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/core/content/res/ResourcesCompat$FontCallback;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFontRetrievalFailed(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx2/e;->b:Lx2/g;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lx2/g;->n:Z

    .line 5
    .line 6
    iget-object v0, p0, Lx2/e;->a:Lx2/h;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lx2/h;->a(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onFontRetrieved(Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx2/e;->b:Lx2/g;

    .line 2
    .line 3
    iget v1, v0, Lx2/g;->d:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, Lx2/g;->p:Landroid/graphics/Typeface;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, v0, Lx2/g;->n:Z

    .line 13
    .line 14
    iget-object p1, v0, Lx2/g;->p:Landroid/graphics/Typeface;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iget-object v1, p0, Lx2/e;->a:Lx2/h;

    .line 18
    .line 19
    invoke-virtual {v1, p1, v0}, Lx2/h;->b(Landroid/graphics/Typeface;Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
