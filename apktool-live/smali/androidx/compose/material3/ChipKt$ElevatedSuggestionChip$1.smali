.class final Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ChipKt;->ElevatedSuggestionChip(Ls9/a;Ls9/e;Landroidx/compose/ui/Modifier;ZLs9/e;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/t;",
        "Ls9/e;"
    }
.end annotation


# instance fields
.field final synthetic $$changed:I

.field final synthetic $$default:I

.field final synthetic $border:Landroidx/compose/foundation/BorderStroke;

.field final synthetic $colors:Landroidx/compose/material3/ChipColors;

.field final synthetic $elevation:Landroidx/compose/material3/ChipElevation;

.field final synthetic $enabled:Z

.field final synthetic $icon:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

.field final synthetic $label:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Landroidx/compose/ui/Modifier;

.field final synthetic $onClick:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field final synthetic $shape:Landroidx/compose/ui/graphics/Shape;


# direct methods
.method public constructor <init>(Ls9/a;Ls9/e;Landroidx/compose/ui/Modifier;ZLs9/e;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Ls9/e;",
            "Landroidx/compose/ui/graphics/Shape;",
            "Landroidx/compose/material3/ChipColors;",
            "Landroidx/compose/material3/ChipElevation;",
            "Landroidx/compose/foundation/BorderStroke;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$onClick:Ls9/a;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$label:Ls9/e;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$modifier:Landroidx/compose/ui/Modifier;

    .line 6
    .line 7
    iput-boolean p4, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$enabled:Z

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$icon:Ls9/e;

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$shape:Landroidx/compose/ui/graphics/Shape;

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$colors:Landroidx/compose/material3/ChipColors;

    .line 14
    .line 15
    iput-object p8, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$elevation:Landroidx/compose/material3/ChipElevation;

    .line 16
    .line 17
    iput-object p9, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$border:Landroidx/compose/foundation/BorderStroke;

    .line 18
    .line 19
    iput-object p10, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 20
    .line 21
    iput p11, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$$changed:I

    .line 22
    .line 23
    iput p12, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$$default:I

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->invoke(Landroidx/compose/runtime/Composer;I)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Landroidx/compose/runtime/Composer;I)V
    .locals 13

    .line 2
    iget-object v0, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$onClick:Ls9/a;

    iget-object v1, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$label:Ls9/e;

    iget-object v2, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$modifier:Landroidx/compose/ui/Modifier;

    iget-boolean v3, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$enabled:Z

    iget-object v4, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$icon:Ls9/e;

    iget-object v5, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$shape:Landroidx/compose/ui/graphics/Shape;

    iget-object v6, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$colors:Landroidx/compose/material3/ChipColors;

    iget-object v7, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$elevation:Landroidx/compose/material3/ChipElevation;

    iget-object v8, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$border:Landroidx/compose/foundation/BorderStroke;

    iget-object v9, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    iget p2, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v11

    iget v12, p0, Landroidx/compose/material3/ChipKt$ElevatedSuggestionChip$1;->$$default:I

    move-object v10, p1

    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/ChipKt;->ElevatedSuggestionChip(Ls9/a;Ls9/e;Landroidx/compose/ui/Modifier;ZLs9/e;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V

    return-void
.end method
