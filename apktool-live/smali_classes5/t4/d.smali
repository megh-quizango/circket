.class public abstract Lt4/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Ld9/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lt4/c;->j:Lt4/c;

    .line 2
    .line 3
    invoke-static {v0}, Ld9/m;->b(Ls9/a;)Ld9/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lt4/d;->a:Ld9/w;

    .line 8
    .line 9
    return-void
.end method

.method public static a()Lz4/b;
    .locals 2

    .line 1
    sget-object v0, Lt4/d;->a:Ld9/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld9/w;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lt4/a;

    .line 8
    .line 9
    const-string v1, "null cannot be cast to non-null type com.onesignal.common.services.IServiceProvider"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lz4/b;

    .line 15
    .line 16
    return-object v0
.end method

.method public static final b(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lt4/d;->a:Ld9/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld9/w;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lt4/a;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, p0, v1}, Lt4/a;->initWithContext(Landroid/content/Context;Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method
