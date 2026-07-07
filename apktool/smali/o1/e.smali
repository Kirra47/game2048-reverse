.class public Lo1/e;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/e$a;,
        Lo1/e$c;,
        Lo1/e$b;
    }
.end annotation


# instance fields
.field public final a:Lz0/a;

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lo1/e$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lx0/i;

.field public final e:Le1/d;

.field public f:Z

.field public g:Z

.field public h:Lx0/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/h<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lo1/e$a;

.field public j:Z

.field public k:Lo1/e$a;

.field public l:Landroid/graphics/Bitmap;

.field public m:La1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public n:Lo1/e$a;


# direct methods
.method public constructor <init>(Lx0/c;Lz0/a;IILa1/m;Landroid/graphics/Bitmap;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/c;",
            "Lz0/a;",
            "II",
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lx0/c;->f:Le1/d;

    .line 2
    iget-object v1, p1, Lx0/c;->h:Lx0/e;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    .line 3
    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-static {v1}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v3

    .line 5
    iget-object v3, v3, Lx0/c;->k:Lq1/j;

    .line 6
    invoke-virtual {v3, v1}, Lq1/j;->a(Landroid/content/Context;)Lx0/i;

    move-result-object v1

    .line 7
    iget-object p1, p1, Lx0/c;->h:Lx0/e;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    .line 8
    invoke-static {p1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    invoke-static {p1}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v2

    .line 10
    iget-object v2, v2, Lx0/c;->k:Lq1/j;

    .line 11
    invoke-virtual {v2, p1}, Lq1/j;->a(Landroid/content/Context;)Lx0/i;

    move-result-object p1

    .line 12
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    const-class v2, Landroid/graphics/Bitmap;

    .line 14
    new-instance v3, Lx0/h;

    iget-object v4, p1, Lx0/i;->a:Lx0/c;

    iget-object v5, p1, Lx0/i;->b:Landroid/content/Context;

    invoke-direct {v3, v4, p1, v2, v5}, Lx0/h;-><init>(Lx0/c;Lx0/i;Ljava/lang/Class;Landroid/content/Context;)V

    .line 15
    sget-object p1, Lx0/i;->k:Lt1/d;

    invoke-virtual {v3, p1}, Lx0/h;->a(Lt1/d;)Lx0/h;

    .line 16
    sget-object p1, Ld1/j;->a:Ld1/j;

    .line 17
    new-instance v2, Lt1/d;

    invoke-direct {v2}, Lt1/d;-><init>()V

    invoke-virtual {v2, p1}, Lt1/d;->e(Ld1/j;)Lt1/d;

    move-result-object p1

    const/4 v2, 0x1

    .line 18
    invoke-virtual {p1, v2}, Lt1/d;->p(Z)Lt1/d;

    move-result-object p1

    invoke-virtual {p1, v2}, Lt1/d;->m(Z)Lt1/d;

    move-result-object p1

    invoke-virtual {p1, p3, p4}, Lt1/d;->h(II)Lt1/d;

    move-result-object p1

    invoke-virtual {v3, p1}, Lx0/h;->a(Lt1/d;)Lx0/h;

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lo1/e;->c:Ljava/util/List;

    iput-object v1, p0, Lo1/e;->d:Lx0/i;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    new-instance p4, Lo1/e$c;

    invoke-direct {p4, p0}, Lo1/e$c;-><init>(Lo1/e;)V

    invoke-direct {p1, p3, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object v0, p0, Lo1/e;->e:Le1/d;

    iput-object p1, p0, Lo1/e;->b:Landroid/os/Handler;

    iput-object v3, p0, Lo1/e;->h:Lx0/h;

    iput-object p2, p0, Lo1/e;->a:Lz0/a;

    invoke-virtual {p0, p5, p6}, Lo1/e;->d(La1/m;Landroid/graphics/Bitmap;)V

    return-void
.end method


# virtual methods
.method public a()Landroid/graphics/Bitmap;
    .locals 1

    iget-object v0, p0, Lo1/e;->i:Lo1/e$a;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lo1/e$a;->g:Landroid/graphics/Bitmap;

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lo1/e;->l:Landroid/graphics/Bitmap;

    :goto_0
    return-object v0
.end method

.method public final b()V
    .locals 7

    iget-boolean v0, p0, Lo1/e;->f:Z

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lo1/e;->g:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iget-object v1, p0, Lo1/e;->n:Lo1/e$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iput-object v2, p0, Lo1/e;->n:Lo1/e$a;

    invoke-virtual {p0, v1}, Lo1/e;->c(Lo1/e$a;)V

    return-void

    :cond_1
    iput-boolean v0, p0, Lo1/e;->g:Z

    iget-object v1, p0, Lo1/e;->a:Lz0/a;

    invoke-interface {v1}, Lz0/a;->f()I

    move-result v1

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    int-to-long v5, v1

    add-long/2addr v3, v5

    iget-object v1, p0, Lo1/e;->a:Lz0/a;

    invoke-interface {v1}, Lz0/a;->d()V

    new-instance v1, Lo1/e$a;

    iget-object v5, p0, Lo1/e;->b:Landroid/os/Handler;

    iget-object v6, p0, Lo1/e;->a:Lz0/a;

    invoke-interface {v6}, Lz0/a;->a()I

    move-result v6

    invoke-direct {v1, v5, v6, v3, v4}, Lo1/e$a;-><init>(Landroid/os/Handler;IJ)V

    iput-object v1, p0, Lo1/e;->k:Lo1/e$a;

    iget-object v1, p0, Lo1/e;->h:Lx0/h;

    .line 1
    new-instance v3, Lw1/b;

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-direct {v3, v4}, Lw1/b;-><init>(Ljava/lang/Object;)V

    .line 2
    new-instance v4, Lt1/d;

    invoke-direct {v4}, Lt1/d;-><init>()V

    invoke-virtual {v4, v3}, Lt1/d;->l(La1/h;)Lt1/d;

    move-result-object v3

    .line 3
    invoke-virtual {v1, v3}, Lx0/h;->a(Lt1/d;)Lx0/h;

    iget-object v3, p0, Lo1/e;->a:Lz0/a;

    .line 4
    iput-object v3, v1, Lx0/h;->m:Ljava/lang/Object;

    iput-boolean v0, v1, Lx0/h;->n:Z

    .line 5
    iget-object v0, p0, Lo1/e;->k:Lo1/e$a;

    .line 6
    iget-object v3, v1, Lx0/h;->i:Lt1/d;

    iget-object v4, v1, Lx0/h;->k:Lt1/d;

    if-ne v3, v4, :cond_2

    invoke-virtual {v4}, Lt1/d;->c()Lt1/d;

    move-result-object v4

    .line 7
    :cond_2
    invoke-virtual {v1, v0, v2, v4}, Lx0/h;->c(Lu1/f;Lt1/c;Lt1/d;)Lu1/f;

    :cond_3
    :goto_0
    return-void
.end method

.method public c(Lo1/e$a;)V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lo1/e;->g:Z

    iget-boolean v0, p0, Lo1/e;->j:Z

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    iget-object v0, p0, Lo1/e;->b:Landroid/os/Handler;

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void

    :cond_0
    iget-boolean v0, p0, Lo1/e;->f:Z

    if-nez v0, :cond_1

    iput-object p1, p0, Lo1/e;->n:Lo1/e$a;

    return-void

    .line 1
    :cond_1
    iget-object v0, p1, Lo1/e$a;->g:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_4

    .line 2
    iget-object v0, p0, Lo1/e;->l:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_2

    iget-object v2, p0, Lo1/e;->e:Le1/d;

    invoke-interface {v2, v0}, Le1/d;->e(Landroid/graphics/Bitmap;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lo1/e;->l:Landroid/graphics/Bitmap;

    .line 3
    :cond_2
    iget-object v0, p0, Lo1/e;->i:Lo1/e$a;

    iput-object p1, p0, Lo1/e;->i:Lo1/e$a;

    iget-object p1, p0, Lo1/e;->c:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    :goto_0
    add-int/lit8 p1, p1, -0x1

    if-ltz p1, :cond_3

    iget-object v2, p0, Lo1/e;->c:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo1/e$b;

    invoke-interface {v2}, Lo1/e$b;->a()V

    goto :goto_0

    :cond_3
    if-eqz v0, :cond_4

    iget-object p1, p0, Lo1/e;->b:Landroid/os/Handler;

    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_4
    invoke-virtual {p0}, Lo1/e;->b()V

    return-void
.end method

.method public d(La1/m;Landroid/graphics/Bitmap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lo1/e;->m:La1/m;

    .line 3
    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lo1/e;->l:Landroid/graphics/Bitmap;

    iget-object p2, p0, Lo1/e;->h:Lx0/h;

    new-instance v0, Lt1/d;

    invoke-direct {v0}, Lt1/d;-><init>()V

    const/4 v1, 0x1

    .line 5
    invoke-virtual {v0, p1, v1}, Lt1/d;->n(La1/m;Z)Lt1/d;

    move-result-object p1

    .line 6
    invoke-virtual {p2, p1}, Lx0/h;->a(Lt1/d;)Lx0/h;

    iput-object p2, p0, Lo1/e;->h:Lx0/h;

    return-void
.end method
