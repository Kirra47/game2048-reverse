.class public final Lv3/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Iterable;
.implements Lt3/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Ljava/lang/Object;",
        ">;",
        "Lt3/a;"
    }
.end annotation


# instance fields
.field public final synthetic f:Lv3/c;


# direct methods
.method public constructor <init>(Lv3/c;)V
    .locals 0

    iput-object p1, p0, Lv3/d;->f:Lv3/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lv3/d;->f:Lv3/c;

    invoke-interface {v0}, Lv3/c;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0
.end method
