.class public final synthetic Ld8/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld8/e;->j:Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

    .line 5
    .line 6
    iput p2, p0, Ld8/e;->k:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    sget p1, Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;->x:I

    .line 2
    .line 3
    iget-object p1, p0, Ld8/e;->j:Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/tbuonomo/viewpagerdotsindicator/a;->getDotsClickable()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/tbuonomo/viewpagerdotsindicator/a;->getPager()Ld8/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ld8/b;->getCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget v1, p0, Ld8/e;->k:I

    .line 24
    .line 25
    if-ge v1, v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/tbuonomo/viewpagerdotsindicator/a;->getPager()Ld8/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v1}, Ld8/b;->b(I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method
