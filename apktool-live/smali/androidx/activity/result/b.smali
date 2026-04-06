.class public final synthetic Landroidx/activity/result/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/lifecycle/LifecycleEventObserver;


# instance fields
.field public final synthetic j:Landroidx/activity/result/ActivityResultRegistry;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Landroidx/activity/result/ActivityResultCallback;

.field public final synthetic m:Landroidx/activity/result/contract/ActivityResultContract;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Landroidx/activity/result/ActivityResultCallback;Landroidx/activity/result/contract/ActivityResultContract;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/activity/result/b;->j:Landroidx/activity/result/ActivityResultRegistry;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/activity/result/b;->k:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/activity/result/b;->l:Landroidx/activity/result/ActivityResultCallback;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/activity/result/b;->m:Landroidx/activity/result/contract/ActivityResultContract;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V
    .locals 6

    .line 1
    iget-object v2, p0, Landroidx/activity/result/b;->l:Landroidx/activity/result/ActivityResultCallback;

    .line 2
    .line 3
    iget-object v3, p0, Landroidx/activity/result/b;->m:Landroidx/activity/result/contract/ActivityResultContract;

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/activity/result/b;->j:Landroidx/activity/result/ActivityResultRegistry;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/activity/result/b;->k:Ljava/lang/String;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Landroidx/activity/result/ActivityResultRegistry;->b(Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Landroidx/activity/result/ActivityResultCallback;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
