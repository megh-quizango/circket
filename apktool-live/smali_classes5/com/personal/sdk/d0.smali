.class public final Lcom/personal/sdk/d0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lorg/json/JSONObject;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Lcom/personal/sdk/getDataListner;

.field public final synthetic n:Lcom/personal/sdk/BaseSplashActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/d0;->n:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/d0;->j:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/d0;->k:Lorg/json/JSONObject;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/d0;->l:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/personal/sdk/d0;->m:Lcom/personal/sdk/getDataListner;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->isSuccessful()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/personal/sdk/d0;->m:Lcom/personal/sdk/getDataListner;

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    iget-object v2, p0, Lcom/personal/sdk/d0;->k:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/personal/sdk/d0;->j:Landroid/app/Activity;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/personal/sdk/d0;->n:Lcom/personal/sdk/BaseSplashActivity;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    new-instance p1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->getInstance()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v5, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v6, "app_id_"

    .line 29
    .line 30
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v6, p0, Lcom/personal/sdk/d0;->l:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v1, v5}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v4, v3, v2, p1, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$400(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    invoke-static {v4, v3, v2, v1, v0}, Lcom/personal/sdk/BaseSplashActivity;->access$400(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method
