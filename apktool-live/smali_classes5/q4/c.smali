.class public final Lq4/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final synthetic j:I

.field public final k:Landroid/widget/LinearLayout;

.field public final l:Landroid/view/View;

.field public final m:Landroid/view/View;

.field public final n:Landroid/view/View;

.field public final o:Landroid/widget/TextView;

.field public final p:Landroid/view/View;

.field public final q:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/widget/LinearLayout;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lq4/c;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq4/c;->k:Landroid/widget/LinearLayout;

    .line 3
    iput-object p2, p0, Lq4/c;->l:Landroid/view/View;

    .line 4
    iput-object p3, p0, Lq4/c;->m:Landroid/view/View;

    .line 5
    iput-object p4, p0, Lq4/c;->n:Landroid/view/View;

    .line 6
    iput-object p5, p0, Lq4/c;->o:Landroid/widget/TextView;

    .line 7
    iput-object p6, p0, Lq4/c;->p:Landroid/view/View;

    .line 8
    iput-object p7, p0, Lq4/c;->q:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroid/widget/RelativeLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager/widget/ViewPager;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lq4/c;->j:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lq4/c;->l:Landroid/view/View;

    .line 11
    iput-object p2, p0, Lq4/c;->k:Landroid/widget/LinearLayout;

    .line 12
    iput-object p3, p0, Lq4/c;->m:Landroid/view/View;

    .line 13
    iput-object p4, p0, Lq4/c;->n:Landroid/view/View;

    .line 14
    iput-object p5, p0, Lq4/c;->o:Landroid/widget/TextView;

    .line 15
    iput-object p6, p0, Lq4/c;->p:Landroid/view/View;

    .line 16
    iput-object p7, p0, Lq4/c;->q:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final getRoot()Landroid/view/View;
    .locals 1

    .line 1
    iget v0, p0, Lq4/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq4/c;->k:Landroid/widget/LinearLayout;

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    iget-object v0, p0, Lq4/c;->l:Landroid/view/View;

    .line 10
    .line 11
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    return-object v0

    .line 14
    nop

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
