.class public abstract Lu1/d;
.super Lu1/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Lu1/a<",
        "TZ;>;"
    }
.end annotation


# instance fields
.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lu1/a;-><init>()V

    const/high16 v0, -0x80000000

    iput v0, p0, Lu1/d;->b:I

    iput v0, p0, Lu1/d;->c:I

    return-void
.end method


# virtual methods
.method public b(Lu1/e;)V
    .locals 0

    return-void
.end method

.method public final h(Lu1/e;)V
    .locals 2

    iget v0, p0, Lu1/d;->b:I

    iget v1, p0, Lu1/d;->c:I

    invoke-static {v0, v1}, Lx1/h;->i(II)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lu1/d;->b:I

    iget v1, p0, Lu1/d;->c:I

    check-cast p1, Lt1/f;

    invoke-virtual {p1, v0, v1}, Lt1/f;->h(II)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Lu1/d;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " and height: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lu1/d;->c:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", either provide dimensions in the constructor or call override()"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
