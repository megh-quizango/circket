.class final Landroidx/compose/ui/platform/AndroidComposeView$requestFocus$focusSearchResult$1;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/AndroidComposeView;->requestFocus(ILandroid/graphics/Rect;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/t;",
        "Ls9/c;"
    }
.end annotation


# instance fields
.field final synthetic $focusDirection:I

.field final synthetic $foundFocusable:Lkotlin/jvm/internal/h0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/h0;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$requestFocus$focusSearchResult$1;->$foundFocusable:Lkotlin/jvm/internal/h0;

    .line 2
    .line 3
    iput p2, p0, Landroidx/compose/ui/platform/AndroidComposeView$requestFocus$focusSearchResult$1;->$focusDirection:I

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$requestFocus$focusSearchResult$1;->$foundFocusable:Lkotlin/jvm/internal/h0;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lkotlin/jvm/internal/h0;->j:Z

    .line 3
    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$requestFocus$focusSearchResult$1;->$focusDirection:I

    invoke-virtual {p1, v0}, Landroidx/compose/ui/focus/FocusTargetNode;->requestFocus-3ESFkO8(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/focus/FocusTargetNode;

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView$requestFocus$focusSearchResult$1;->invoke(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
