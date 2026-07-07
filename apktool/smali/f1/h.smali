.class public Lf1/h;
.super Lx1/e;
.source ""

# interfaces
.implements Lf1/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lx1/e<",
        "La1/h;",
        "Ld1/t<",
        "*>;>;",
        "Lf1/i;"
    }
.end annotation


# instance fields
.field public d:Lf1/i$a;


# direct methods
.method public constructor <init>(J)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lx1/e;-><init>(J)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Ld1/t;

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    .line 1
    :cond_0
    invoke-interface {p1}, Ld1/t;->d()I

    move-result p1

    :goto_0
    return p1
.end method

.method public c(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, La1/h;

    check-cast p2, Ld1/t;

    .line 1
    iget-object p1, p0, Lf1/h;->d:Lf1/i$a;

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    check-cast p1, Ld1/k;

    .line 2
    invoke-static {}, Lx1/h;->a()V

    iget-object p1, p1, Ld1/k;->e:Ld1/w;

    invoke-virtual {p1, p2}, Ld1/w;->a(Ld1/t;)V

    :cond_0
    return-void
.end method
