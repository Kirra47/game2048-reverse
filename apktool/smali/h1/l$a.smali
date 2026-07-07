.class public Lh1/l$a;
.super Lx1/e;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh1/l;-><init>(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lx1/e<",
        "Lh1/l$b<",
        "TA;>;TB;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lh1/l;J)V
    .locals 0

    invoke-direct {p0, p2, p3}, Lx1/e;-><init>(J)V

    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lh1/l$b;

    .line 1
    invoke-virtual {p1}, Lh1/l$b;->b()V

    return-void
.end method
