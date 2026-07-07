.class public Lh1/l;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/l$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lx1/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx1/e<",
            "Lh1/l$b<",
            "TA;>;TB;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(J)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lh1/l$a;

    invoke-direct {v0, p0, p1, p2}, Lh1/l$a;-><init>(Lh1/l;J)V

    iput-object v0, p0, Lh1/l;->a:Lx1/e;

    return-void
.end method
