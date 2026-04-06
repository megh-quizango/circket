.class public interface abstract Lp0/t;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lp0/w;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp0/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lp0/u;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lp0/w;

    .line 7
    .line 8
    iget-object v0, v0, Lp0/u;->a:Ljava/util/Map;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lp0/w;-><init>(Ljava/util/Map;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lp0/t;->a:Lp0/w;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract a()Ljava/util/Map;
.end method
