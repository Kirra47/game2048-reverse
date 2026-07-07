.class public Lr/o$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Lr/o;Lq/d;Lp/d;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iget-object p1, p2, Lq/d;->D:Lq/c;

    invoke-virtual {p3, p1}, Lp/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lq/d;->E:Lq/c;

    invoke-virtual {p3, p1}, Lp/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lq/d;->F:Lq/c;

    invoke-virtual {p3, p1}, Lp/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lq/d;->G:Lq/c;

    invoke-virtual {p3, p1}, Lp/d;->o(Ljava/lang/Object;)I

    iget-object p1, p2, Lq/d;->H:Lq/c;

    invoke-virtual {p3, p1}, Lp/d;->o(Ljava/lang/Object;)I

    return-void
.end method
