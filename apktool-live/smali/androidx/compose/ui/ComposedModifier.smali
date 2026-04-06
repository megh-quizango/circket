.class Landroidx/compose/ui/ComposedModifier;
.super Landroidx/compose/ui/platform/InspectorValueInfo;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/ui/Modifier$Element;


# instance fields
.field private final factory:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ls9/c;Ls9/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/c;",
            "Ls9/f;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/InspectorValueInfo;-><init>(Ls9/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Landroidx/compose/ui/ComposedModifier;->factory:Ls9/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getFactory()Ls9/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/f;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/ComposedModifier;->factory:Ls9/f;

    .line 2
    .line 3
    return-object v0
.end method
