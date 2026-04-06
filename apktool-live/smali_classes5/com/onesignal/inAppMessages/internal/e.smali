.class public Lcom/onesignal/inAppMessages/internal/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lu5/i;
.implements Lu5/h;
.implements Lu5/f;
.implements Lu5/e;


# instance fields
.field private final message:Lu5/a;


# direct methods
.method public constructor <init>(Lu5/a;)V
    .locals 1

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/onesignal/inAppMessages/internal/e;->message:Lu5/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getMessage()Lu5/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/onesignal/inAppMessages/internal/e;->message:Lu5/a;

    .line 2
    .line 3
    return-object v0
.end method
