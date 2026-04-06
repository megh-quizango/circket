.class public final Lv7/b$a;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/b;-><init>(Lo5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final INSTANCE:Lv7/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lv7/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lv7/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lv7/b$a;->INSTANCE:Lv7/b$a;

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
    invoke-virtual {p0}, Lv7/b$a;->invoke()Lv7/a;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lv7/a;
    .locals 1

    .line 2
    new-instance v0, Lv7/a;

    invoke-direct {v0}, Lv7/a;-><init>()V

    return-object v0
.end method
