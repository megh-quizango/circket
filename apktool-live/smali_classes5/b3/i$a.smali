.class public Lb3/i$a;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lb3/n;

.field public b:Lb3/b0;

.field public c:Lp2/a;

.field public d:Landroid/content/res/ColorStateList;

.field public e:Landroid/content/res/ColorStateList;

.field public f:Landroid/content/res/ColorStateList;

.field public g:Landroid/graphics/PorterDuff$Mode;

.field public h:Landroid/graphics/Rect;

.field public final i:F

.field public j:F

.field public k:F

.field public l:I

.field public m:F

.field public n:F

.field public o:I

.field public p:I

.field public q:I

.field public r:Landroid/graphics/Paint$Style;


# direct methods
.method public constructor <init>(Lb3/i$a;)V
    .locals 2
    .param p1    # Lb3/i$a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 18
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 20
    iput-object v0, p0, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 21
    iput-object v0, p0, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    .line 22
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    .line 23
    iput-object v0, p0, Lb3/i$a;->h:Landroid/graphics/Rect;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    iput v0, p0, Lb3/i$a;->i:F

    .line 25
    iput v0, p0, Lb3/i$a;->j:F

    const/16 v0, 0xff

    .line 26
    iput v0, p0, Lb3/i$a;->l:I

    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lb3/i$a;->m:F

    .line 28
    iput v0, p0, Lb3/i$a;->n:F

    const/4 v0, 0x0

    .line 29
    iput v0, p0, Lb3/i$a;->o:I

    .line 30
    iput v0, p0, Lb3/i$a;->p:I

    .line 31
    iput v0, p0, Lb3/i$a;->q:I

    .line 32
    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    .line 33
    iget-object v0, p1, Lb3/i$a;->a:Lb3/n;

    iput-object v0, p0, Lb3/i$a;->a:Lb3/n;

    .line 34
    iget-object v0, p1, Lb3/i$a;->b:Lb3/b0;

    iput-object v0, p0, Lb3/i$a;->b:Lb3/b0;

    .line 35
    iget-object v0, p1, Lb3/i$a;->c:Lp2/a;

    iput-object v0, p0, Lb3/i$a;->c:Lp2/a;

    .line 36
    iget v0, p1, Lb3/i$a;->k:F

    iput v0, p0, Lb3/i$a;->k:F

    .line 37
    iget-object v0, p1, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 38
    iget-object v0, p1, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 39
    iget-object v0, p1, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    .line 40
    iget-object v0, p1, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    .line 41
    iget v0, p1, Lb3/i$a;->l:I

    iput v0, p0, Lb3/i$a;->l:I

    .line 42
    iget v0, p1, Lb3/i$a;->i:F

    iput v0, p0, Lb3/i$a;->i:F

    .line 43
    iget v0, p1, Lb3/i$a;->q:I

    iput v0, p0, Lb3/i$a;->q:I

    .line 44
    iget v0, p1, Lb3/i$a;->o:I

    iput v0, p0, Lb3/i$a;->o:I

    .line 45
    iget v0, p1, Lb3/i$a;->j:F

    iput v0, p0, Lb3/i$a;->j:F

    .line 46
    iget v0, p1, Lb3/i$a;->m:F

    iput v0, p0, Lb3/i$a;->m:F

    .line 47
    iget v0, p1, Lb3/i$a;->n:F

    iput v0, p0, Lb3/i$a;->n:F

    .line 48
    iget v0, p1, Lb3/i$a;->p:I

    iput v0, p0, Lb3/i$a;->p:I

    .line 49
    iget-object v0, p1, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    .line 50
    iget-object v0, p1, Lb3/i$a;->h:Landroid/graphics/Rect;

    if-eqz v0, :cond_0

    .line 51
    new-instance v0, Landroid/graphics/Rect;

    iget-object p1, p1, Lb3/i$a;->h:Landroid/graphics/Rect;

    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iput-object v0, p0, Lb3/i$a;->h:Landroid/graphics/Rect;

    :cond_0
    return-void
.end method

.method public constructor <init>(Lb3/n;Lp2/a;)V
    .locals 2
    .param p1    # Lb3/n;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lp2/a;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lb3/i$a;->d:Landroid/content/res/ColorStateList;

    .line 3
    iput-object v0, p0, Lb3/i$a;->e:Landroid/content/res/ColorStateList;

    .line 4
    iput-object v0, p0, Lb3/i$a;->f:Landroid/content/res/ColorStateList;

    .line 5
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, Lb3/i$a;->g:Landroid/graphics/PorterDuff$Mode;

    .line 6
    iput-object v0, p0, Lb3/i$a;->h:Landroid/graphics/Rect;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    iput v0, p0, Lb3/i$a;->i:F

    .line 8
    iput v0, p0, Lb3/i$a;->j:F

    const/16 v0, 0xff

    .line 9
    iput v0, p0, Lb3/i$a;->l:I

    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lb3/i$a;->m:F

    .line 11
    iput v0, p0, Lb3/i$a;->n:F

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lb3/i$a;->o:I

    .line 13
    iput v0, p0, Lb3/i$a;->p:I

    .line 14
    iput v0, p0, Lb3/i$a;->q:I

    .line 15
    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lb3/i$a;->r:Landroid/graphics/Paint$Style;

    .line 16
    iput-object p1, p0, Lb3/i$a;->a:Lb3/n;

    .line 17
    iput-object p2, p0, Lb3/i$a;->c:Lp2/a;

    return-void
.end method


# virtual methods
.method public final getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    new-instance v0, Lb3/i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb3/i;-><init>(Lb3/i$a;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lb3/i;->o:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Lb3/i;->p:Z

    .line 10
    .line 11
    return-object v0
.end method
