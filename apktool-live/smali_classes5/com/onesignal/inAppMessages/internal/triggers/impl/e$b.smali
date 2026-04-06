.class public final Lcom/onesignal/inAppMessages/internal/triggers/impl/e$b;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/inAppMessages/internal/triggers/impl/e;->onModelUpdated(Lcom/onesignal/common/modeling/j;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $model:Lf6/c;


# direct methods
.method public constructor <init>(Lf6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/onesignal/inAppMessages/internal/triggers/impl/e$b;->$model:Lf6/c;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf6/b;

    invoke-virtual {p0, p1}, Lcom/onesignal/inAppMessages/internal/triggers/impl/e$b;->invoke(Lf6/b;)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Lf6/b;)V
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/triggers/impl/e$b;->$model:Lf6/c;

    invoke-virtual {v0}, Lf6/c;->getKey()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lf6/b;->onTriggerChanged(Ljava/lang/String;)V

    return-void
.end method
