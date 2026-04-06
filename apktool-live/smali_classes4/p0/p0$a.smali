.class public Lp0/p0$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final j:Lp0/p0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp0/p0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lp0/p0$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp0/p0$a;->j:Lp0/p0$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 0

    .line 1
    sget-object p1, Lp0/p0;->a:Lp0/p0;

    .line 2
    .line 3
    return-object p1
.end method
