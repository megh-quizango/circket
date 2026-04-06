.class public Lcom/facebook/shimmer/c;
.super Lcom/facebook/shimmer/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/shimmer/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/facebook/shimmer/b;->a:Lcom/facebook/shimmer/d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/facebook/shimmer/d;->p:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Landroid/content/res/TypedArray;)Lcom/facebook/shimmer/b;
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/shimmer/b;->b(Landroid/content/res/TypedArray;)Lcom/facebook/shimmer/b;

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_base_color:I

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Lcom/facebook/shimmer/b;->a:Lcom/facebook/shimmer/d;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_base_color:I

    .line 15
    .line 16
    iget v2, v1, Lcom/facebook/shimmer/d;->e:I

    .line 17
    .line 18
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v2, v1, Lcom/facebook/shimmer/d;->e:I

    .line 23
    .line 24
    const/high16 v3, -0x1000000

    .line 25
    .line 26
    and-int/2addr v2, v3

    .line 27
    const v3, 0xffffff

    .line 28
    .line 29
    .line 30
    and-int/2addr v0, v3

    .line 31
    or-int/2addr v0, v2

    .line 32
    iput v0, v1, Lcom/facebook/shimmer/d;->e:I

    .line 33
    .line 34
    :cond_0
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_highlight_color:I

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_highlight_color:I

    .line 43
    .line 44
    iget v2, v1, Lcom/facebook/shimmer/d;->d:I

    .line 45
    .line 46
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, v1, Lcom/facebook/shimmer/d;->d:I

    .line 51
    .line 52
    :cond_1
    return-object p0
.end method

.method public final c()Lcom/facebook/shimmer/b;
    .locals 0

    .line 1
    return-object p0
.end method
