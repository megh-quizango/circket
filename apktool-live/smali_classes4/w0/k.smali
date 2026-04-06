.class public abstract Lw0/k;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lj0/i;

.field public static final b:Lj0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com.bumptech.glide.load.resource.gif.GifOptions.DecodeFormat"

    .line 2
    .line 3
    sget-object v1, Lj0/b;->l:Lj0/b;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lj0/i;->a(Ljava/lang/Object;Ljava/lang/String;)Lj0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lw0/k;->a:Lj0/i;

    .line 10
    .line 11
    const-string v0, "com.bumptech.glide.load.resource.gif.GifOptions.DisableAnimation"

    .line 12
    .line 13
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lj0/i;->a(Ljava/lang/Object;Ljava/lang/String;)Lj0/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lw0/k;->b:Lj0/i;

    .line 20
    .line 21
    return-void
.end method
