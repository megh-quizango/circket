.class public final Lt4/b;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public j:I

.field public final synthetic k:Lkotlin/jvm/internal/l0;

.field public final synthetic l:Lcom/onesignal/NotificationOpenedActivityHMS;

.field public final synthetic m:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/l0;Lcom/onesignal/NotificationOpenedActivityHMS;Landroid/content/Intent;Li9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/b;->k:Lkotlin/jvm/internal/l0;

    .line 2
    .line 3
    iput-object p2, p0, Lt4/b;->l:Lcom/onesignal/NotificationOpenedActivityHMS;

    .line 4
    .line 5
    iput-object p3, p0, Lt4/b;->m:Landroid/content/Intent;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lk9/j;-><init>(ILi9/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Li9/e;)Li9/e;
    .locals 4

    .line 1
    new-instance v0, Lt4/b;

    .line 2
    .line 3
    iget-object v1, p0, Lt4/b;->l:Lcom/onesignal/NotificationOpenedActivityHMS;

    .line 4
    .line 5
    iget-object v2, p0, Lt4/b;->m:Landroid/content/Intent;

    .line 6
    .line 7
    iget-object v3, p0, Lt4/b;->k:Lkotlin/jvm/internal/l0;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2, p1}, Lt4/b;-><init>(Lkotlin/jvm/internal/l0;Lcom/onesignal/NotificationOpenedActivityHMS;Landroid/content/Intent;Li9/e;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Li9/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lt4/b;->create(Li9/e;)Li9/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lt4/b;

    .line 8
    .line 9
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lt4/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 2
    .line 3
    iget v1, p0, Lt4/b;->j:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lt4/b;->k:Lkotlin/jvm/internal/l0;

    .line 26
    .line 27
    iget-object p1, p1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lf7/b;

    .line 30
    .line 31
    iput v2, p0, Lt4/b;->j:I

    .line 32
    .line 33
    iget-object v1, p0, Lt4/b;->l:Lcom/onesignal/NotificationOpenedActivityHMS;

    .line 34
    .line 35
    iget-object v2, p0, Lt4/b;->m:Landroid/content/Intent;

    .line 36
    .line 37
    invoke-interface {p1, v1, v2, p0}, Lf7/b;->handleHMSNotificationOpenIntent(Landroid/app/Activity;Landroid/content/Intent;Li9/e;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-ne p1, v0, :cond_2

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 45
    .line 46
    return-object p1
.end method
