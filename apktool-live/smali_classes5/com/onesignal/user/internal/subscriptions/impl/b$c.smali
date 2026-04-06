.class public final Lcom/onesignal/user/internal/subscriptions/impl/b$c;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/user/internal/subscriptions/impl/b;->onModelUpdated(Lcom/onesignal/common/modeling/j;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $args:Lcom/onesignal/common/modeling/j;

.field final synthetic $subscription:Lc8/e;


# direct methods
.method public constructor <init>(Lc8/e;Lcom/onesignal/common/modeling/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/onesignal/user/internal/subscriptions/impl/b$c;->$subscription:Lc8/e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/onesignal/user/internal/subscriptions/impl/b$c;->$args:Lcom/onesignal/common/modeling/j;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, La8/a;

    invoke-virtual {p0, p1}, Lcom/onesignal/user/internal/subscriptions/impl/b$c;->invoke(La8/a;)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(La8/a;)V
    .locals 2

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/onesignal/user/internal/subscriptions/impl/b$c;->$subscription:Lc8/e;

    iget-object v1, p0, Lcom/onesignal/user/internal/subscriptions/impl/b$c;->$args:Lcom/onesignal/common/modeling/j;

    invoke-interface {p1, v0, v1}, La8/a;->onSubscriptionChanged(Lc8/e;Lcom/onesignal/common/modeling/j;)V

    return-void
.end method
