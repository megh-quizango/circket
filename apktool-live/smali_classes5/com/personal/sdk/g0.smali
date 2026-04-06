.class public final Lcom/personal/sdk/g0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/android/gms/tasks/OnFailureListener;


# instance fields
.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lorg/json/JSONObject;

.field public final synthetic l:Lcom/personal/sdk/getDataListner;

.field public final synthetic m:Lcom/personal/sdk/BaseSplashActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Lcom/personal/sdk/getDataListner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/g0;->m:Lcom/personal/sdk/BaseSplashActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/g0;->j:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/personal/sdk/g0;->k:Lorg/json/JSONObject;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/personal/sdk/g0;->l:Lcom/personal/sdk/getDataListner;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onFailure(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/g0;->l:Lcom/personal/sdk/getDataListner;

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    iget-object v1, p0, Lcom/personal/sdk/g0;->m:Lcom/personal/sdk/BaseSplashActivity;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/personal/sdk/g0;->j:Landroid/app/Activity;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/personal/sdk/g0;->k:Lorg/json/JSONObject;

    .line 10
    .line 11
    invoke-static {v1, v2, v3, v0, p1}, Lcom/personal/sdk/BaseSplashActivity;->access$400(Lcom/personal/sdk/BaseSplashActivity;Landroid/app/Activity;Lorg/json/JSONObject;Ljava/lang/String;Lcom/personal/sdk/getDataListner;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
