.class final Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;
.super Landroidx/compose/ui/Modifier$Node;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;


# annotations
.annotation build Landroidx/compose/ui/ExperimentalIndirectTouchTypeApi;
.end annotation


# instance fields
.field private onEvent:Ls9/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/c;"
        }
    .end annotation
.end field

.field private onPreEvent:Ls9/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/c;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ls9/c;Ls9/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/c;",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/Modifier$Node;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onEvent:Ls9/c;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onPreEvent:Ls9/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getOnEvent()Ls9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onEvent:Ls9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOnPreEvent()Ls9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onPreEvent:Ls9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public onIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onEvent:Ls9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    return v1
.end method

.method public onPreIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onPreEvent:Ls9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    return v1
.end method

.method public final setOnEvent(Ls9/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onEvent:Ls9/c;

    .line 2
    .line 3
    return-void
.end method

.method public final setOnPreEvent(Ls9/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->onPreEvent:Ls9/c;

    .line 2
    .line 3
    return-void
.end method
