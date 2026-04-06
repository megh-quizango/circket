.class public final synthetic Landroidx/activity/compose/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:Landroidx/activity/compose/ActivityResultLauncherHolder;

.field public final synthetic k:Landroidx/activity/result/ActivityResultRegistry;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Landroidx/activity/result/contract/ActivityResultContract;

.field public final synthetic n:Landroidx/compose/runtime/State;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/ActivityResultLauncherHolder;Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/compose/runtime/State;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/activity/compose/a;->j:Landroidx/activity/compose/ActivityResultLauncherHolder;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/activity/compose/a;->k:Landroidx/activity/result/ActivityResultRegistry;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/activity/compose/a;->l:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/activity/compose/a;->m:Landroidx/activity/result/contract/ActivityResultContract;

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/activity/compose/a;->n:Landroidx/compose/runtime/State;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v4, p0, Landroidx/activity/compose/a;->n:Landroidx/compose/runtime/State;

    .line 2
    .line 3
    move-object v5, p1

    .line 4
    check-cast v5, Landroidx/compose/runtime/DisposableEffectScope;

    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/a;->j:Landroidx/activity/compose/ActivityResultLauncherHolder;

    .line 7
    .line 8
    iget-object v1, p0, Landroidx/activity/compose/a;->k:Landroidx/activity/result/ActivityResultRegistry;

    .line 9
    .line 10
    iget-object v2, p0, Landroidx/activity/compose/a;->l:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, p0, Landroidx/activity/compose/a;->m:Landroidx/activity/result/contract/ActivityResultContract;

    .line 13
    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/activity/compose/ActivityResultRegistryKt;->b(Landroidx/activity/compose/ActivityResultLauncherHolder;Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/compose/runtime/State;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
