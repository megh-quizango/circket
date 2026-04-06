.class public abstract Lc1/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lc1/h;


# instance fields
.field public final j:I

.field public final k:I

.field public l:Lb1/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/high16 v0, -0x80000000

    .line 1
    invoke-direct {p0, v0, v0}, Lc1/c;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1, p2}, Lf1/q;->i(II)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iput p1, p0, Lc1/c;->j:I

    .line 5
    iput p2, p0, Lc1/c;->k:I

    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: "

    const-string v2, " and height: "

    .line 7
    invoke-static {v1, p1, v2, p2}, Landroidx/compose/foundation/b;->r(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final b(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c()Lb1/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lc1/c;->l:Lb1/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(Lb1/h;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Lb1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/c;->l:Lb1/d;

    .line 2
    .line 3
    return-void
.end method

.method public final g(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final h(Lb1/h;)V
    .locals 2

    .line 1
    iget v0, p0, Lc1/c;->j:I

    .line 2
    .line 3
    iget v1, p0, Lc1/c;->k:I

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Lb1/h;->k(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onDestroy()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onStop()V
    .locals 0

    .line 1
    return-void
.end method
