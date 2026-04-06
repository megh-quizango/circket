.class public final synthetic Landroidx/activity/t;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnScrollChangedListener;


# instance fields
.field public final synthetic j:Lga/w;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lga/w;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/activity/t;->j:Lga/w;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/activity/t;->k:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onScrollChanged()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/activity/t;->j:Lga/w;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/activity/t;->k:Landroid/view/View;

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroidx/activity/PipHintTrackerKt$trackPipAnimationHintView$flow$1;->e(Lga/w;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
