.class public final Lt4/c;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# static fields
.field public static final j:Lt4/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lt4/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lt4/c;->j:Lt4/c;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/onesignal/internal/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/onesignal/internal/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
