.class public final Lq4/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final synthetic j:I

.field public final k:Landroid/widget/RelativeLayout;

.field public final l:Landroid/widget/ImageView;

.field public final m:Lcom/google/android/material/tabs/TabLayout;

.field public final n:Landroidx/viewpager/widget/ViewPager;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager/widget/ViewPager;I)V
    .locals 0

    .line 1
    iput p5, p0, Lq4/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lq4/a;->k:Landroid/widget/RelativeLayout;

    .line 4
    .line 5
    iput-object p2, p0, Lq4/a;->l:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p3, p0, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 8
    .line 9
    iput-object p4, p0, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final getRoot()Landroid/view/View;
    .locals 1

    .line 1
    iget v0, p0, Lq4/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq4/a;->k:Landroid/widget/RelativeLayout;

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    iget-object v0, p0, Lq4/a;->k:Landroid/widget/RelativeLayout;

    .line 10
    .line 11
    return-object v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
