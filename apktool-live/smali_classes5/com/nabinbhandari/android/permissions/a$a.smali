.class public Lcom/nabinbhandari/android/permissions/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/nabinbhandari/android/permissions/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Permissions Required"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/nabinbhandari/android/permissions/a$a;->j:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/nabinbhandari/android/permissions/a$a;->k:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method
