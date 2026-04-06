.class public final Lp0/o0$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 3

    .line 1
    new-instance v0, Lp0/o0;

    .line 2
    .line 3
    const-class v1, Landroid/net/Uri;

    .line 4
    .line 5
    const-class v2, Landroid/content/res/AssetFileDescriptor;

    .line 6
    .line 7
    invoke-virtual {p1, v1, v2}, Lp0/k0;->b(Ljava/lang/Class;Ljava/lang/Class;)Lp0/d0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Lp0/o0;-><init>(Lp0/d0;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
