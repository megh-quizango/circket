.class public Lp0/m0$c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final j:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/m0$c;->j:Landroid/content/res/Resources;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 2

    .line 1
    new-instance p1, Lp0/m0;

    .line 2
    .line 3
    iget-object v0, p0, Lp0/m0$c;->j:Landroid/content/res/Resources;

    .line 4
    .line 5
    sget-object v1, Lp0/p0;->a:Lp0/p0;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1}, Lp0/m0;-><init>(Landroid/content/res/Resources;Lp0/d0;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method
