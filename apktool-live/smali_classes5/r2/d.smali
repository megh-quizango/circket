.class public final Lr2/d;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lr2/e;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lr2/d;->a:I

    .line 1
    iput-object p1, p0, Lr2/d;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    return-void
.end method

.method public constructor <init>(Lw0/i;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lr2/d;->a:I

    .line 2
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 3
    iput-object p1, p0, Lr2/d;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getChangingConfigurations()I
    .locals 1

    .line 1
    iget v0, p0, Lr2/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return v0

    .line 8
    :pswitch_0
    const/4 v0, 0x0

    .line 9
    return v0

    .line 10
    nop

    .line 11
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    iget v0, p0, Lr2/d;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    new-instance v0, Lw0/c;

    invoke-direct {v0, p0}, Lw0/c;-><init>(Lr2/d;)V

    return-object v0

    .line 2
    :pswitch_0
    iget-object v0, p0, Lr2/d;->b:Ljava/lang/Object;

    check-cast v0, Lr2/e;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 1

    iget v0, p0, Lr2/d;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1

    .line 3
    :pswitch_0
    new-instance p1, Lw0/c;

    invoke-direct {p1, p0}, Lw0/c;-><init>(Lr2/d;)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
