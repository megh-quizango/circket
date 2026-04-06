.class public final Ll0/c;
.super Ljava/lang/ref/WeakReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lj0/g;

.field public final b:Z

.field public c:Ll0/i0;


# direct methods
.method public constructor <init>(Lj0/g;Ll0/c0;Ljava/lang/ref/ReferenceQueue;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 2
    .line 3
    .line 4
    const-string p3, "Argument must not be null"

    .line 5
    .line 6
    invoke-static {p1, p3}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ll0/c;->a:Lj0/g;

    .line 10
    .line 11
    iget-boolean p1, p2, Ll0/c0;->j:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    iget-object p1, p2, Ll0/c0;->l:Ll0/i0;

    .line 18
    .line 19
    invoke-static {p1, p3}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    iput-object p1, p0, Ll0/c;->c:Ll0/i0;

    .line 25
    .line 26
    iget-boolean p1, p2, Ll0/c0;->j:Z

    .line 27
    .line 28
    iput-boolean p1, p0, Ll0/c;->b:Z

    .line 29
    .line 30
    return-void
.end method
