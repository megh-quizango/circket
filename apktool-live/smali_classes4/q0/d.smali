.class public abstract Lq0/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# instance fields
.field public final j:Landroid/content/Context;

.field public final k:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/d;->j:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/d;->k:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 4

    .line 1
    new-instance v0, Lq0/h;

    .line 2
    .line 3
    const-class v1, Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, p0, Lq0/d;->k:Ljava/lang/Class;

    .line 6
    .line 7
    invoke-virtual {p1, v1, v2}, Lp0/k0;->b(Ljava/lang/Class;Ljava/lang/Class;)Lp0/d0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v3, Landroid/net/Uri;

    .line 12
    .line 13
    invoke-virtual {p1, v3, v2}, Lp0/k0;->b(Ljava/lang/Class;Ljava/lang/Class;)Lp0/d0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v3, p0, Lq0/d;->j:Landroid/content/Context;

    .line 18
    .line 19
    invoke-direct {v0, v3, v1, p1, v2}, Lq0/h;-><init>(Landroid/content/Context;Lp0/d0;Lp0/d0;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
