.class public final synthetic Landroidx/compose/runtime/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:Landroidx/compose/runtime/RecomposeScopeImpl;

.field public final synthetic k:I

.field public final synthetic l:Landroidx/collection/MutableObjectIntMap;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/RecomposeScopeImpl;ILandroidx/collection/MutableObjectIntMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/j;->j:Landroidx/compose/runtime/RecomposeScopeImpl;

    .line 5
    .line 6
    iput p2, p0, Landroidx/compose/runtime/j;->k:I

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/j;->l:Landroidx/collection/MutableObjectIntMap;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/j;->l:Landroidx/collection/MutableObjectIntMap;

    .line 2
    .line 3
    check-cast p1, Landroidx/compose/runtime/Composition;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/j;->j:Landroidx/compose/runtime/RecomposeScopeImpl;

    .line 6
    .line 7
    iget v2, p0, Landroidx/compose/runtime/j;->k:I

    .line 8
    .line 9
    invoke-static {v1, v2, v0, p1}, Landroidx/compose/runtime/RecomposeScopeImpl;->a(Landroidx/compose/runtime/RecomposeScopeImpl;ILandroidx/collection/MutableObjectIntMap;Landroidx/compose/runtime/Composition;)Ld9/r0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
