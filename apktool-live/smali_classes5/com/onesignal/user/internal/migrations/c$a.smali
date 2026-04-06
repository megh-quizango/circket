.class public final Lcom/onesignal/user/internal/migrations/c$a;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/user/internal/migrations/c;-><init>(Lcom/onesignal/core/internal/config/b;La8/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/onesignal/user/internal/migrations/c;


# direct methods
.method public constructor <init>(Lcom/onesignal/user/internal/migrations/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/onesignal/user/internal/migrations/c$a;->this$0:Lcom/onesignal/user/internal/migrations/c;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()La8/d;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/onesignal/user/internal/migrations/c$a;->this$0:Lcom/onesignal/user/internal/migrations/c;

    invoke-static {v0}, Lcom/onesignal/user/internal/migrations/c;->access$get_subscriptionModelStore$p(Lcom/onesignal/user/internal/migrations/c;)La8/e;

    move-result-object v0

    invoke-virtual {v0}, Lcom/onesignal/common/modeling/k;->list()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, La8/d;

    .line 3
    invoke-virtual {v2}, La8/d;->getType()La8/g;

    move-result-object v2

    sget-object v3, La8/g;->PUSH:La8/g;

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 4
    :goto_0
    check-cast v1, La8/d;

    return-object v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 5
    invoke-virtual {p0}, Lcom/onesignal/user/internal/migrations/c$a;->invoke()La8/d;

    move-result-object v0

    return-object v0
.end method
