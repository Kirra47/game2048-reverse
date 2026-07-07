.class public Ld1/h$c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:La1/h;

.field public b:La1/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/l<",
            "TZ;>;"
        }
    .end annotation
.end field

.field public c:Ld1/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/s<",
            "TZ;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ld1/h$d;La1/j;)V
    .locals 4

    sget v0, Lc0/b;->a:I

    const-string v0, "DecodeJob.encode"

    .line 1
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 2
    :try_start_0
    check-cast p1, Ld1/k$c;

    invoke-virtual {p1}, Ld1/k$c;->a()Lf1/a;

    move-result-object p1

    iget-object v0, p0, Ld1/h$c;->a:La1/h;

    new-instance v1, Ld1/e;

    iget-object v2, p0, Ld1/h$c;->b:La1/l;

    iget-object v3, p0, Ld1/h$c;->c:Ld1/s;

    invoke-direct {v1, v2, v3, p2}, Ld1/e;-><init>(La1/d;Ljava/lang/Object;La1/j;)V

    invoke-interface {p1, v0, v1}, Lf1/a;->b(La1/h;Lf1/a$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Ld1/h$c;->c:Ld1/s;

    invoke-virtual {p1}, Ld1/s;->f()V

    .line 3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception p1

    .line 4
    iget-object p2, p0, Ld1/h$c;->c:Ld1/s;

    invoke-virtual {p2}, Ld1/s;->f()V

    .line 5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 6
    throw p1
.end method
