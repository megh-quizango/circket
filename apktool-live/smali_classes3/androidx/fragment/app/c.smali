.class public final synthetic Landroidx/fragment/app/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;ZLandroidx/collection/ArrayMap;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/fragment/app/c;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/c;->l:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/fragment/app/c;->m:Ljava/lang/Object;

    iput-boolean p3, p0, Landroidx/fragment/app/c;->k:Z

    iput-object p4, p0, Landroidx/fragment/app/c;->n:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/firebase/crashlytics/internal/common/SessionReportingCoordinator;Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$Session$Event;Lcom/google/firebase/crashlytics/internal/metadata/EventMetadata;Z)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Landroidx/fragment/app/c;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/c;->l:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/fragment/app/c;->m:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/fragment/app/c;->n:Ljava/lang/Object;

    iput-boolean p4, p0, Landroidx/fragment/app/c;->k:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/fragment/app/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/fragment/app/c;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/firebase/crashlytics/internal/common/SessionReportingCoordinator;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/fragment/app/c;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$Session$Event;

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/fragment/app/c;->n:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lcom/google/firebase/crashlytics/internal/metadata/EventMetadata;

    .line 17
    .line 18
    iget-boolean v3, p0, Landroidx/fragment/app/c;->k:Z

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/common/SessionReportingCoordinator;->a(Lcom/google/firebase/crashlytics/internal/common/SessionReportingCoordinator;Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$Session$Event;Lcom/google/firebase/crashlytics/internal/metadata/EventMetadata;Z)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Landroidx/fragment/app/c;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Landroidx/fragment/app/SpecialEffectsController$Operation;

    .line 27
    .line 28
    iget-object v1, p0, Landroidx/fragment/app/c;->m:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Landroidx/fragment/app/SpecialEffectsController$Operation;

    .line 31
    .line 32
    iget-object v2, p0, Landroidx/fragment/app/c;->n:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Landroidx/collection/ArrayMap;

    .line 35
    .line 36
    iget-boolean v3, p0, Landroidx/fragment/app/c;->k:Z

    .line 37
    .line 38
    invoke-static {v0, v1, v3, v2}, Landroidx/fragment/app/DefaultSpecialEffectsController;->d(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;ZLandroidx/collection/ArrayMap;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
