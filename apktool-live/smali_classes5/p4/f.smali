.class public final Lp4/f;
.super Ls4/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lp4/i;

.field public final synthetic b:Z

.field public final synthetic c:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lp4/i;Z)V
    .locals 0

    .line 1
    iput-object p2, p0, Lp4/f;->a:Lp4/i;

    .line 2
    .line 3
    iput-boolean p3, p0, Lp4/f;->b:Z

    .line 4
    .line 5
    iput-object p1, p0, Lp4/f;->c:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {p0}, Ls4/a;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lp4/f;->b:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-string p1, "Please allow permission..!!"

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    iget-object v0, p0, Lp4/f;->c:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {v0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p1, p0, Lp4/f;->a:Lp4/i;

    .line 19
    .line 20
    invoke-interface {p1}, Lp4/i;->d()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp4/f;->a:Lp4/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lp4/i;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
