.class public final Lq7/d$a;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq7/d;-><init>(Lo5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final INSTANCE:Lq7/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq7/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lq7/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq7/d$a;->INSTANCE:Lq7/d$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq7/d$a;->invoke()Lq7/c;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lq7/c;
    .locals 1

    .line 2
    new-instance v0, Lq7/c;

    invoke-direct {v0}, Lq7/c;-><init>()V

    return-object v0
.end method
