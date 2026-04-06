.class public final synthetic Lr/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic j:Ljava/lang/ref/WeakReference;

.field public final synthetic k:Landroid/content/Context;

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/ref/WeakReference;Landroid/content/Context;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr/l;->j:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    iput-object p2, p0, Lr/l;->k:Landroid/content/Context;

    .line 7
    .line 8
    iput p3, p0, Lr/l;->l:I

    .line 9
    .line 10
    iput-object p4, p0, Lr/l;->m:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lr/l;->j:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lr/l;->k:Landroid/content/Context;

    .line 13
    .line 14
    :goto_0
    iget v1, p0, Lr/l;->l:I

    .line 15
    .line 16
    iget-object v2, p0, Lr/l;->m:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Lr/m;->f(Landroid/content/Context;ILjava/lang/String;)Lr/b0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
