.class final Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;
.super Landroidx/compose/ui/node/ModifierNodeElement;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/ui/ExperimentalIndirectTouchTypeApi;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/ModifierNodeElement<",
        "Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;",
        ">;"
    }
.end annotation


# instance fields
.field private final onIndirectTouchEvent:Ls9/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/c;"
        }
    .end annotation
.end field

.field private final onPreIndirectTouchEvent:Ls9/c;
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
    invoke-direct {p0}, Landroidx/compose/ui/node/ModifierNodeElement;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic create()Landroidx/compose/ui/Modifier$Node;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->create()Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;

    move-result-object v0

    return-object v0
.end method

.method public create()Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;
    .locals 3

    .line 2
    new-instance v0, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;

    iget-object v1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    iget-object v2, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;-><init>(Ls9/c;Ls9/c;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    .line 12
    .line 13
    check-cast p1, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;

    .line 14
    .line 15
    iget-object v3, p1, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    .line 21
    .line 22
    iget-object p1, p1, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    .line 23
    .line 24
    if-eq v1, p1, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    return v0
.end method

.method public final getOnIndirectTouchEvent()Ls9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getOnPreIndirectTouchEvent()Ls9/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    :cond_1
    add-int/2addr v0, v1

    .line 23
    return v0
.end method

.method public inspectableProperties(Landroidx/compose/ui/platform/InspectorInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "onIndirectTouchEvent"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/InspectorInfo;->setName(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/platform/InspectorInfo;->getProperties()Landroidx/compose/ui/platform/ValueElementSequence;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, v1, v0}, Landroidx/compose/ui/platform/ValueElementSequence;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const-string v1, "onPreIndirectTouchEvent"

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/InspectorInfo;->setName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/platform/InspectorInfo;->getProperties()Landroidx/compose/ui/platform/ValueElementSequence;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/ValueElementSequence;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public bridge synthetic update(Landroidx/compose/ui/Modifier$Node;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;

    invoke-virtual {p0, p1}, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->update(Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;)V

    return-void
.end method

.method public update(Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;)V
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onIndirectTouchEvent:Ls9/c;

    invoke-virtual {p1, v0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->setOnEvent(Ls9/c;)V

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/IndirectTouchInputElement;->onPreIndirectTouchEvent:Ls9/c;

    invoke-virtual {p1, v0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputNode;->setOnPreEvent(Ls9/c;)V

    return-void
.end method
