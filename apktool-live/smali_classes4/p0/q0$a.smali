.class public final Lp0/q0$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;
.implements Lp0/r0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final j:Landroid/content/ContentResolver;

.field public final k:Z


# direct methods
.method public constructor <init>(Landroid/content/ContentResolver;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lp0/q0$a;-><init>(Landroid/content/ContentResolver;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/ContentResolver;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lp0/q0$a;->j:Landroid/content/ContentResolver;

    .line 4
    iput-boolean p2, p0, Lp0/q0$a;->k:Z

    return-void
.end method


# virtual methods
.method public final a(Landroid/net/Uri;)Lcom/bumptech/glide/load/data/e;
    .locals 3

    .line 1
    new-instance v0, Lcom/bumptech/glide/load/data/a;

    .line 2
    .line 3
    iget-object v1, p0, Lp0/q0$a;->j:Landroid/content/ContentResolver;

    .line 4
    .line 5
    iget-boolean v2, p0, Lp0/q0$a;->k:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p1, v2}, Lcom/bumptech/glide/load/data/a;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;Z)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final b(Lp0/k0;)Lp0/d0;
    .locals 0

    .line 1
    new-instance p1, Lp0/q0;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lp0/q0;-><init>(Lp0/r0;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method
