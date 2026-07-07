.class public final Lt1/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lt1/a;
.implements Lu1/e;
.implements Lt1/e;
.implements Ly1/a$d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lt1/a;",
        "Lu1/e;",
        "Lt1/e;",
        "Ly1/a$d;"
    }
.end annotation


# static fields
.field public static final F:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Lt1/f<",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final G:Z


# instance fields
.field public A:Landroid/graphics/drawable/Drawable;

.field public B:Landroid/graphics/drawable/Drawable;

.field public C:Landroid/graphics/drawable/Drawable;

.field public D:I

.field public E:I

.field public f:Z

.field public final g:Ljava/lang/String;

.field public final h:Ly1/d;

.field public i:Lt1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt1/c<",
            "TR;>;"
        }
    .end annotation
.end field

.field public j:Lt1/b;

.field public k:Landroid/content/Context;

.field public l:Lx0/e;

.field public m:Ljava/lang/Object;

.field public n:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TR;>;"
        }
    .end annotation
.end field

.field public o:Lt1/d;

.field public p:I

.field public q:I

.field public r:Lx0/f;

.field public s:Lu1/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu1/f<",
            "TR;>;"
        }
    .end annotation
.end field

.field public t:Lt1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt1/c<",
            "TR;>;"
        }
    .end annotation
.end field

.field public u:Ld1/k;

.field public v:Lv1/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lv1/c<",
            "-TR;>;"
        }
    .end annotation
.end field

.field public w:Ld1/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/t<",
            "TR;>;"
        }
    .end annotation
.end field

.field public x:Ld1/k$d;

.field public y:J

.field public z:I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lt1/f$a;

    invoke-direct {v0}, Lt1/f$a;-><init>()V

    const/16 v1, 0x96

    invoke-static {v1, v0}, Ly1/a;->a(ILy1/a$b;)Lf0/c;

    move-result-object v0

    sput-object v0, Lt1/f;->F:Lf0/c;

    const-string v0, "Request"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    sput-boolean v0, Lt1/f;->G:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, Lt1/f;->G:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lt1/f;->g:Ljava/lang/String;

    .line 1
    new-instance v0, Ly1/d$b;

    invoke-direct {v0}, Ly1/d$b;-><init>()V

    .line 2
    iput-object v0, p0, Lt1/f;->h:Ly1/d;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    invoke-virtual {p0}, Lt1/f;->j()V

    const/4 v0, 0x0

    iput-object v0, p0, Lt1/f;->k:Landroid/content/Context;

    iput-object v0, p0, Lt1/f;->l:Lx0/e;

    iput-object v0, p0, Lt1/f;->m:Ljava/lang/Object;

    iput-object v0, p0, Lt1/f;->n:Ljava/lang/Class;

    iput-object v0, p0, Lt1/f;->o:Lt1/d;

    const/4 v1, -0x1

    iput v1, p0, Lt1/f;->p:I

    iput v1, p0, Lt1/f;->q:I

    iput-object v0, p0, Lt1/f;->s:Lu1/f;

    iput-object v0, p0, Lt1/f;->t:Lt1/c;

    iput-object v0, p0, Lt1/f;->i:Lt1/c;

    iput-object v0, p0, Lt1/f;->j:Lt1/b;

    iput-object v0, p0, Lt1/f;->v:Lv1/c;

    iput-object v0, p0, Lt1/f;->x:Ld1/k$d;

    iput-object v0, p0, Lt1/f;->A:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lt1/f;->B:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lt1/f;->C:Landroid/graphics/drawable/Drawable;

    iput v1, p0, Lt1/f;->D:I

    iput v1, p0, Lt1/f;->E:I

    sget-object v0, Lt1/f;->F:Lf0/c;

    check-cast v0, Ly1/a$c;

    invoke-virtual {v0, p0}, Ly1/a$c;->a(Ljava/lang/Object;)Z

    return-void
.end method

.method public b()Z
    .locals 2

    iget v0, p0, Lt1/f;->z:I

    const/4 v1, 0x6

    if-eq v0, v1, :cond_1

    const/4 v1, 0x7

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public c()V
    .locals 1

    invoke-virtual {p0}, Lt1/f;->clear()V

    const/16 v0, 0x8

    iput v0, p0, Lt1/f;->z:I

    return-void
.end method

.method public clear()V
    .locals 6

    invoke-static {}, Lx1/h;->a()V

    invoke-virtual {p0}, Lt1/f;->j()V

    iget-object v0, p0, Lt1/f;->h:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    iget v0, p0, Lt1/f;->z:I

    const/4 v1, 0x7

    if-ne v0, v1, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p0}, Lt1/f;->j()V

    iget-object v0, p0, Lt1/f;->h:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    iget-object v0, p0, Lt1/f;->s:Lu1/f;

    invoke-interface {v0, p0}, Lu1/f;->b(Lu1/e;)V

    const/4 v0, 0x6

    iput v0, p0, Lt1/f;->z:I

    iget-object v0, p0, Lt1/f;->x:Ld1/k$d;

    const/4 v2, 0x1

    if-eqz v0, :cond_7

    .line 2
    iget-object v3, v0, Ld1/k$d;->a:Ld1/l;

    iget-object v0, v0, Ld1/k$d;->b:Lt1/e;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {}, Lx1/h;->a()V

    iget-object v4, v3, Ld1/l;->g:Ly1/d;

    invoke-virtual {v4}, Ly1/d;->a()V

    iget-boolean v4, v3, Ld1/l;->v:Z

    if-nez v4, :cond_4

    iget-boolean v4, v3, Ld1/l;->x:Z

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    iget-object v4, v3, Ld1/l;->f:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    iget-object v0, v3, Ld1/l;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 4
    iget-boolean v0, v3, Ld1/l;->x:Z

    if-nez v0, :cond_6

    iget-boolean v0, v3, Ld1/l;->v:Z

    if-nez v0, :cond_6

    iget-boolean v0, v3, Ld1/l;->B:Z

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iput-boolean v2, v3, Ld1/l;->B:Z

    iget-object v0, v3, Ld1/l;->A:Ld1/h;

    .line 5
    iput-boolean v2, v0, Ld1/h;->I:Z

    iget-object v0, v0, Ld1/h;->G:Ld1/f;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ld1/f;->cancel()V

    .line 6
    :cond_3
    iget-object v0, v3, Ld1/l;->j:Ld1/m;

    iget-object v4, v3, Ld1/l;->o:La1/h;

    check-cast v0, Ld1/k;

    invoke-virtual {v0, v3, v4}, Ld1/k;->b(Ld1/l;La1/h;)V

    goto :goto_1

    .line 7
    :cond_4
    :goto_0
    iget-object v4, v3, Ld1/l;->y:Ljava/util/List;

    if-nez v4, :cond_5

    new-instance v4, Ljava/util/ArrayList;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v4, v3, Ld1/l;->y:Ljava/util/List;

    :cond_5
    iget-object v4, v3, Ld1/l;->y:Ljava/util/List;

    invoke-interface {v4, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    iget-object v3, v3, Ld1/l;->y:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    :goto_1
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lt1/f;->x:Ld1/k$d;

    .line 9
    :cond_7
    iget-object v0, p0, Lt1/f;->w:Ld1/t;

    if-eqz v0, :cond_8

    invoke-virtual {p0, v0}, Lt1/f;->r(Ld1/t;)V

    .line 10
    :cond_8
    iget-object v0, p0, Lt1/f;->j:Lt1/b;

    if-eqz v0, :cond_a

    invoke-interface {v0, p0}, Lt1/b;->b(Lt1/a;)Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_2

    :cond_9
    const/4 v2, 0x0

    :cond_a
    :goto_2
    if-eqz v2, :cond_b

    .line 11
    iget-object v0, p0, Lt1/f;->s:Lu1/f;

    invoke-virtual {p0}, Lt1/f;->l()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-interface {v0, v2}, Lu1/f;->i(Landroid/graphics/drawable/Drawable;)V

    :cond_b
    iput v1, p0, Lt1/f;->z:I

    return-void
.end method

.method public d()V
    .locals 4

    invoke-virtual {p0}, Lt1/f;->j()V

    iget-object v0, p0, Lt1/f;->h:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    sget v0, Lx1/d;->b:I

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    .line 2
    iput-wide v0, p0, Lt1/f;->y:J

    iget-object v0, p0, Lt1/f;->m:Ljava/lang/Object;

    const/4 v1, 0x3

    if-nez v0, :cond_2

    iget v0, p0, Lt1/f;->p:I

    iget v2, p0, Lt1/f;->q:I

    invoke-static {v0, v2}, Lx1/h;->i(II)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lt1/f;->p:I

    iput v0, p0, Lt1/f;->D:I

    iget v0, p0, Lt1/f;->q:I

    iput v0, p0, Lt1/f;->E:I

    :cond_0
    invoke-virtual {p0}, Lt1/f;->k()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v1, 0x5

    :cond_1
    new-instance v0, Ld1/p;

    const-string v2, "Received null model"

    invoke-direct {v0, v2}, Ld1/p;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v1}, Lt1/f;->q(Ld1/p;I)V

    return-void

    :cond_2
    iget v0, p0, Lt1/f;->z:I

    const/4 v2, 0x2

    if-eq v0, v2, :cond_a

    const/4 v3, 0x4

    if-ne v0, v3, :cond_3

    iget-object v0, p0, Lt1/f;->w:Ld1/t;

    sget-object v1, La1/a;->j:La1/a;

    invoke-virtual {p0, v0, v1}, Lt1/f;->f(Ld1/t;La1/a;)V

    return-void

    :cond_3
    iput v1, p0, Lt1/f;->z:I

    iget v0, p0, Lt1/f;->p:I

    iget v3, p0, Lt1/f;->q:I

    invoke-static {v0, v3}, Lx1/h;->i(II)Z

    move-result v0

    if-eqz v0, :cond_4

    iget v0, p0, Lt1/f;->p:I

    iget v3, p0, Lt1/f;->q:I

    invoke-virtual {p0, v0, v3}, Lt1/f;->h(II)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lt1/f;->s:Lu1/f;

    invoke-interface {v0, p0}, Lu1/f;->h(Lu1/e;)V

    :goto_0
    iget v0, p0, Lt1/f;->z:I

    if-eq v0, v2, :cond_5

    if-ne v0, v1, :cond_8

    .line 3
    :cond_5
    iget-object v0, p0, Lt1/f;->j:Lt1/b;

    if-eqz v0, :cond_7

    invoke-interface {v0, p0}, Lt1/b;->a(Lt1/a;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_1

    :cond_6
    const/4 v0, 0x0

    goto :goto_2

    :cond_7
    :goto_1
    const/4 v0, 0x1

    :goto_2
    if-eqz v0, :cond_8

    .line 4
    iget-object v0, p0, Lt1/f;->s:Lu1/f;

    invoke-virtual {p0}, Lt1/f;->l()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-interface {v0, v1}, Lu1/f;->d(Landroid/graphics/drawable/Drawable;)V

    :cond_8
    sget-boolean v0, Lt1/f;->G:Z

    if-eqz v0, :cond_9

    const-string v0, "finished run method in "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v1, p0, Lt1/f;->y:J

    invoke-static {v1, v2}, Lx1/d;->a(J)D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lt1/f;->p(Ljava/lang/String;)V

    :cond_9
    return-void

    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot restart a running request"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public e()Z
    .locals 2

    iget v0, p0, Lt1/f;->z:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public f(Ld1/t;La1/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/t<",
            "*>;",
            "La1/a;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lt1/f;->h:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    const/4 v0, 0x0

    iput-object v0, p0, Lt1/f;->x:Ld1/k$d;

    const/4 v0, 0x5

    if-nez p1, :cond_0

    new-instance p1, Ld1/p;

    const-string p2, "Expected to receive a Resource<R> with an object of "

    invoke-static {p2}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v1, p0, Lt1/f;->n:Ljava/lang/Class;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " inside, but instead got null."

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ld1/p;-><init>(Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p1, v0}, Lt1/f;->q(Ld1/p;I)V

    return-void

    .line 2
    :cond_0
    invoke-interface {p1}, Ld1/t;->c()Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_a

    iget-object v1, p0, Lt1/f;->n:Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-nez v1, :cond_1

    goto/16 :goto_2

    .line 3
    :cond_1
    iget-object v0, p0, Lt1/f;->j:Lt1/b;

    const/4 v1, 0x1

    const/4 v8, 0x0

    if-eqz v0, :cond_3

    invoke-interface {v0, p0}, Lt1/b;->c(Lt1/a;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v0, 0x1

    :goto_1
    const/4 v2, 0x4

    if-nez v0, :cond_4

    .line 4
    invoke-virtual {p0, p1}, Lt1/f;->r(Ld1/t;)V

    iput v2, p0, Lt1/f;->z:I

    return-void

    .line 5
    :cond_4
    invoke-virtual {p0}, Lt1/f;->n()Z

    move-result v0

    iput v2, p0, Lt1/f;->z:I

    iput-object p1, p0, Lt1/f;->w:Ld1/t;

    iget-object p1, p0, Lt1/f;->l:Lx0/e;

    .line 6
    iget p1, p1, Lx0/e;->g:I

    const/4 v2, 0x3

    if-gt p1, v2, :cond_5

    const-string p1, "Finished loading "

    .line 7
    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " from "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " for "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lt1/f;->m:Ljava/lang/Object;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " with size ["

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lt1/f;->D:I

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lt1/f;->E:I

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "] in "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lt1/f;->y:J

    invoke-static {v2, v3}, Lx1/d;->a(J)D

    move-result-wide v2

    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v2, " ms"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "Glide"

    invoke-static {v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5
    iput-boolean v1, p0, Lt1/f;->f:Z

    :try_start_0
    iget-object v1, p0, Lt1/f;->t:Lt1/c;

    if-eqz v1, :cond_6

    iget-object v3, p0, Lt1/f;->m:Ljava/lang/Object;

    iget-object v4, p0, Lt1/f;->s:Lu1/f;

    move-object v2, v7

    move-object v5, p2

    move v6, v0

    invoke-interface/range {v1 .. v6}, Lt1/c;->a(Ljava/lang/Object;Ljava/lang/Object;Lu1/f;La1/a;Z)Z

    move-result p1

    if-nez p1, :cond_8

    :cond_6
    iget-object v1, p0, Lt1/f;->i:Lt1/c;

    if-eqz v1, :cond_7

    iget-object v3, p0, Lt1/f;->m:Ljava/lang/Object;

    iget-object v4, p0, Lt1/f;->s:Lu1/f;

    move-object v2, v7

    move-object v5, p2

    move v6, v0

    invoke-interface/range {v1 .. v6}, Lt1/c;->a(Ljava/lang/Object;Ljava/lang/Object;Lu1/f;La1/a;Z)Z

    move-result p1

    if-nez p1, :cond_8

    :cond_7
    iget-object p1, p0, Lt1/f;->v:Lv1/c;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv1/a;->a:Lv1/a;

    iget-object p2, p0, Lt1/f;->s:Lu1/f;

    invoke-interface {p2, v7, p1}, Lu1/f;->a(Ljava/lang/Object;Lv1/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_8
    iput-boolean v8, p0, Lt1/f;->f:Z

    .line 8
    iget-object p1, p0, Lt1/f;->j:Lt1/b;

    if-eqz p1, :cond_9

    invoke-interface {p1, p0}, Lt1/b;->f(Lt1/a;)V

    :cond_9
    return-void

    :catchall_0
    move-exception p1

    .line 9
    iput-boolean v8, p0, Lt1/f;->f:Z

    throw p1

    .line 10
    :cond_a
    :goto_2
    invoke-virtual {p0, p1}, Lt1/f;->r(Ld1/t;)V

    new-instance p2, Ld1/p;

    const-string v1, "Expected to receive an object of "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lt1/f;->n:Ljava/lang/Class;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " but instead got "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ""

    if-eqz v7, :cond_b

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    goto :goto_3

    :cond_b
    move-object v3, v2

    :goto_3
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "{"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "} inside Resource{"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "}."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v7, :cond_c

    goto :goto_4

    :cond_c
    const-string v2, " To indicate failure return a null Resource object, rather than a Resource object containing null data."

    :goto_4
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ld1/p;-><init>(Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p2, v0}, Lt1/f;->q(Ld1/p;I)V

    return-void
.end method

.method public g()Ly1/d;
    .locals 1

    iget-object v0, p0, Lt1/f;->h:Ly1/d;

    return-object v0
.end method

.method public h(II)V
    .locals 30

    move-object/from16 v1, p0

    move/from16 v0, p1

    move/from16 v2, p2

    iget-object v3, v1, Lt1/f;->h:Ly1/d;

    invoke-virtual {v3}, Ly1/d;->a()V

    sget-boolean v3, Lt1/f;->G:Z

    if-eqz v3, :cond_0

    const-string v4, "Got onSizeReady in "

    invoke-static {v4}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-wide v5, v1, Lt1/f;->y:J

    invoke-static {v5, v6}, Lx1/d;->a(J)D

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Lt1/f;->p(Ljava/lang/String;)V

    :cond_0
    iget v4, v1, Lt1/f;->z:I

    const/4 v5, 0x3

    if-eq v4, v5, :cond_1

    return-void

    :cond_1
    const/4 v4, 0x2

    iput v4, v1, Lt1/f;->z:I

    iget-object v4, v1, Lt1/f;->o:Lt1/d;

    .line 1
    iget v4, v4, Lt1/d;->g:F

    const/high16 v5, -0x80000000

    if-ne v0, v5, :cond_2

    goto :goto_0

    :cond_2
    int-to-float v0, v0

    mul-float v0, v0, v4

    .line 2
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 3
    :goto_0
    iput v0, v1, Lt1/f;->D:I

    if-ne v2, v5, :cond_3

    move v0, v2

    goto :goto_1

    :cond_3
    int-to-float v0, v2

    mul-float v4, v4, v0

    .line 4
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 5
    :goto_1
    iput v0, v1, Lt1/f;->E:I

    if-eqz v3, :cond_4

    const-string v0, "finished setup for calling load in "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v4, v1, Lt1/f;->y:J

    invoke-static {v4, v5}, Lx1/d;->a(J)D

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lt1/f;->p(Ljava/lang/String;)V

    :cond_4
    iget-object v0, v1, Lt1/f;->u:Ld1/k;

    iget-object v2, v1, Lt1/f;->l:Lx0/e;

    iget-object v13, v1, Lt1/f;->m:Ljava/lang/Object;

    iget-object v4, v1, Lt1/f;->o:Lt1/d;

    .line 6
    iget-object v14, v4, Lt1/d;->q:La1/h;

    .line 7
    iget v15, v1, Lt1/f;->D:I

    iget v12, v1, Lt1/f;->E:I

    .line 8
    iget-object v11, v4, Lt1/d;->x:Ljava/lang/Class;

    .line 9
    iget-object v10, v1, Lt1/f;->n:Ljava/lang/Class;

    iget-object v9, v1, Lt1/f;->r:Lx0/f;

    .line 10
    iget-object v8, v4, Lt1/d;->h:Ld1/j;

    .line 11
    iget-object v7, v4, Lt1/d;->w:Ljava/util/Map;

    .line 12
    iget-boolean v6, v4, Lt1/d;->r:Z

    .line 13
    iget-boolean v5, v4, Lt1/d;->D:Z

    move/from16 v16, v3

    .line 14
    iget-object v3, v4, Lt1/d;->v:La1/j;

    move-object/from16 p1, v2

    .line 15
    iget-boolean v2, v4, Lt1/d;->n:Z

    .line 16
    iget-boolean v1, v4, Lt1/d;->B:Z

    move/from16 p2, v1

    .line 17
    iget-boolean v1, v4, Lt1/d;->E:Z

    .line 18
    iget-boolean v4, v4, Lt1/d;->C:Z

    .line 19
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move/from16 v17, v1

    .line 20
    sget-object v1, La1/a;->j:La1/a;

    invoke-static {}, Lx1/h;->a()V

    sget v18, Lx1/d;->b:I

    move-object/from16 v19, v1

    move/from16 v18, v2

    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v1

    move/from16 v20, v4

    .line 22
    iget-object v4, v0, Ld1/k;->b:Ls/d;

    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    new-instance v4, Ld1/n;

    move/from16 v21, v20

    move-object/from16 v20, v4

    move/from16 v22, v5

    move-object v5, v13

    move/from16 v23, v6

    move-object v6, v14

    move-object/from16 v24, v7

    move v7, v15

    move-object/from16 v25, v8

    move v8, v12

    move-object/from16 v26, v9

    move-object/from16 v9, v24

    move-object/from16 v27, v10

    move-object v10, v11

    move-object/from16 v28, v11

    move-object/from16 v11, v27

    move/from16 v29, v12

    move-object v12, v3

    invoke-direct/range {v4 .. v12}, Ld1/n;-><init>(Ljava/lang/Object;La1/h;IILjava/util/Map;Ljava/lang/Class;Ljava/lang/Class;La1/j;)V

    if-nez v18, :cond_5

    const/4 v4, 0x0

    move-object/from16 v6, v20

    goto :goto_3

    .line 24
    :cond_5
    iget-object v4, v0, Ld1/k;->g:Ld1/a;

    .line 25
    iget-object v5, v4, Ld1/a;->c:Ljava/util/Map;

    move-object/from16 v6, v20

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ld1/a$b;

    if-nez v5, :cond_6

    const/4 v4, 0x0

    goto :goto_2

    :cond_6
    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ld1/o;

    if-nez v7, :cond_7

    invoke-virtual {v4, v5}, Ld1/a;->b(Ld1/a$b;)V

    :cond_7
    move-object v4, v7

    :goto_2
    if-eqz v4, :cond_8

    .line 26
    invoke-virtual {v4}, Ld1/o;->b()V

    :cond_8
    :goto_3
    if-eqz v4, :cond_9

    move-object/from16 v5, p0

    move-object/from16 v8, v19

    .line 27
    invoke-virtual {v5, v4, v8}, Lt1/f;->f(Ld1/t;La1/a;)V

    const-string v0, "Engine"

    const/4 v3, 0x2

    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_f

    const-string v0, "Loaded resource from active resources"

    goto :goto_7

    :cond_9
    move-object/from16 v5, p0

    move/from16 v7, p2

    move-object/from16 v8, v19

    if-nez v18, :cond_a

    const/4 v4, 0x0

    move-object/from16 v19, v14

    move/from16 v20, v15

    goto :goto_6

    .line 28
    :cond_a
    iget-object v4, v0, Ld1/k;->c:Lf1/i;

    check-cast v4, Lf1/h;

    .line 29
    monitor-enter v4

    :try_start_0
    iget-object v9, v4, Lx1/e;->a:Ljava/util/Map;

    invoke-interface {v9, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-eqz v9, :cond_b

    iget-wide v10, v4, Lx1/e;->c:J

    invoke-virtual {v4, v9}, Lf1/h;->b(Ljava/lang/Object;)I

    move-result v12

    move-object/from16 v19, v14

    move/from16 v20, v15

    int-to-long v14, v12

    sub-long/2addr v10, v14

    iput-wide v10, v4, Lx1/e;->c:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_b
    move-object/from16 v19, v14

    move/from16 v20, v15

    :goto_4
    monitor-exit v4

    .line 30
    check-cast v9, Ld1/t;

    if-nez v9, :cond_c

    const/4 v4, 0x0

    goto :goto_5

    .line 31
    :cond_c
    instance-of v4, v9, Ld1/o;

    if-eqz v4, :cond_d

    check-cast v9, Ld1/o;

    move-object v4, v9

    goto :goto_5

    :cond_d
    new-instance v4, Ld1/o;

    const/4 v10, 0x1

    invoke-direct {v4, v9, v10, v10}, Ld1/o;-><init>(Ld1/t;ZZ)V

    :goto_5
    if-eqz v4, :cond_e

    .line 32
    invoke-virtual {v4}, Ld1/o;->b()V

    iget-object v9, v0, Ld1/k;->g:Ld1/a;

    invoke-virtual {v9, v6, v4}, Ld1/a;->a(La1/h;Ld1/o;)V

    :cond_e
    :goto_6
    if-eqz v4, :cond_10

    .line 33
    invoke-virtual {v5, v4, v8}, Lt1/f;->f(Ld1/t;La1/a;)V

    const-string v0, "Engine"

    const/4 v3, 0x2

    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_f

    const-string v0, "Loaded resource from cache"

    :goto_7
    invoke-static {v0, v1, v2, v6}, Ld1/k;->a(Ljava/lang/String;JLa1/h;)V

    :cond_f
    const/4 v0, 0x0

    goto :goto_8

    :cond_10
    iget-object v4, v0, Ld1/k;->a:Landroidx/appcompat/widget/y;

    move/from16 v8, v21

    .line 34
    invoke-virtual {v4, v8}, Landroidx/appcompat/widget/y;->a(Z)Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld1/l;

    if-eqz v4, :cond_12

    .line 35
    invoke-virtual {v4, v5}, Ld1/l;->a(Lt1/e;)V

    const-string v0, "Engine"

    const/4 v3, 0x2

    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_11

    const-string v0, "Added to existing load"

    invoke-static {v0, v1, v2, v6}, Ld1/k;->a(Ljava/lang/String;JLa1/h;)V

    :cond_11
    new-instance v0, Ld1/k$d;

    invoke-direct {v0, v5, v4}, Ld1/k$d;-><init>(Lt1/e;Ld1/l;)V

    :goto_8
    const/4 v1, 0x2

    goto/16 :goto_c

    :cond_12
    iget-object v4, v0, Ld1/k;->d:Ld1/k$b;

    .line 36
    iget-object v4, v4, Ld1/k$b;->f:Lf0/c;

    invoke-interface {v4}, Lf0/c;->b()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld1/l;

    const-string v9, "Argument must not be null"

    .line 37
    invoke-static {v4, v9}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    iput-object v6, v4, Ld1/l;->o:La1/h;

    move/from16 v9, v18

    iput-boolean v9, v4, Ld1/l;->p:Z

    iput-boolean v7, v4, Ld1/l;->q:Z

    move/from16 v7, v17

    iput-boolean v7, v4, Ld1/l;->r:Z

    iput-boolean v8, v4, Ld1/l;->s:Z

    .line 39
    iget-object v7, v0, Ld1/k;->f:Ld1/k$a;

    .line 40
    iget-object v9, v7, Ld1/k$a;->b:Lf0/c;

    invoke-interface {v9}, Lf0/c;->b()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ld1/h;

    const-string v10, "Argument must not be null"

    .line 41
    invoke-static {v9, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    iget v10, v7, Ld1/k$a;->c:I

    add-int/lit8 v11, v10, 0x1

    iput v11, v7, Ld1/k$a;->c:I

    .line 43
    iget-object v7, v9, Ld1/h;->f:Ld1/g;

    iget-object v11, v9, Ld1/h;->i:Ld1/h$d;

    move-object/from16 v12, p1

    .line 44
    iput-object v12, v7, Ld1/g;->c:Lx0/e;

    iput-object v13, v7, Ld1/g;->d:Ljava/lang/Object;

    move-object/from16 v13, v19

    iput-object v13, v7, Ld1/g;->n:La1/h;

    move/from16 v14, v20

    iput v14, v7, Ld1/g;->e:I

    move/from16 v15, v29

    iput v15, v7, Ld1/g;->f:I

    move-wide/from16 p1, v1

    move-object/from16 v1, v25

    iput-object v1, v7, Ld1/g;->p:Ld1/j;

    move-object/from16 v2, v28

    iput-object v2, v7, Ld1/g;->g:Ljava/lang/Class;

    iput-object v11, v7, Ld1/g;->h:Ld1/h$d;

    move-object/from16 v2, v27

    iput-object v2, v7, Ld1/g;->k:Ljava/lang/Class;

    move-object/from16 v2, v26

    iput-object v2, v7, Ld1/g;->o:Lx0/f;

    iput-object v3, v7, Ld1/g;->i:La1/j;

    move-object/from16 v11, v24

    iput-object v11, v7, Ld1/g;->j:Ljava/util/Map;

    move/from16 v11, v23

    iput-boolean v11, v7, Ld1/g;->q:Z

    move/from16 v11, v22

    iput-boolean v11, v7, Ld1/g;->r:Z

    .line 45
    iput-object v12, v9, Ld1/h;->m:Lx0/e;

    iput-object v13, v9, Ld1/h;->n:La1/h;

    iput-object v2, v9, Ld1/h;->o:Lx0/f;

    iput-object v6, v9, Ld1/h;->p:Ld1/n;

    iput v14, v9, Ld1/h;->q:I

    iput v15, v9, Ld1/h;->r:I

    iput-object v1, v9, Ld1/h;->s:Ld1/j;

    iput-boolean v8, v9, Ld1/h;->z:Z

    iput-object v3, v9, Ld1/h;->t:La1/j;

    iput-object v4, v9, Ld1/h;->u:Ld1/h$a;

    iput v10, v9, Ld1/h;->v:I

    const/4 v1, 0x1

    iput v1, v9, Ld1/h;->x:I

    .line 46
    iget-object v0, v0, Ld1/k;->a:Landroidx/appcompat/widget/y;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    iget-boolean v2, v4, Ld1/l;->s:Z

    .line 48
    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/y;->a(Z)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    invoke-virtual {v4, v5}, Ld1/l;->a(Lt1/e;)V

    .line 50
    iput-object v9, v4, Ld1/l;->A:Ld1/h;

    .line 51
    invoke-virtual {v9, v1}, Ld1/h;->i(I)I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_14

    const/4 v1, 0x3

    if-ne v0, v1, :cond_13

    goto :goto_9

    :cond_13
    const/4 v0, 0x0

    goto :goto_a

    :cond_14
    :goto_9
    const/4 v0, 0x1

    :goto_a
    if-eqz v0, :cond_15

    .line 52
    iget-object v0, v4, Ld1/l;->k:Lg1/a;

    goto :goto_b

    .line 53
    :cond_15
    iget-boolean v0, v4, Ld1/l;->q:Z

    if-eqz v0, :cond_16

    iget-object v0, v4, Ld1/l;->m:Lg1/a;

    goto :goto_b

    :cond_16
    iget-boolean v0, v4, Ld1/l;->r:Z

    if-eqz v0, :cond_17

    iget-object v0, v4, Ld1/l;->n:Lg1/a;

    goto :goto_b

    :cond_17
    iget-object v0, v4, Ld1/l;->l:Lg1/a;

    .line 54
    :goto_b
    iget-object v0, v0, Lg1/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, v9}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    const-string v0, "Engine"

    const/4 v1, 0x2

    .line 55
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_18

    const-string v0, "Started new load"

    move-wide/from16 v2, p1

    invoke-static {v0, v2, v3, v6}, Ld1/k;->a(Ljava/lang/String;JLa1/h;)V

    :cond_18
    new-instance v0, Ld1/k$d;

    invoke-direct {v0, v5, v4}, Ld1/k$d;-><init>(Lt1/e;Ld1/l;)V

    .line 56
    :goto_c
    iput-object v0, v5, Lt1/f;->x:Ld1/k$d;

    iget v0, v5, Lt1/f;->z:I

    if-eq v0, v1, :cond_19

    const/4 v0, 0x0

    iput-object v0, v5, Lt1/f;->x:Ld1/k$d;

    :cond_19
    if-eqz v16, :cond_1a

    const-string v0, "finished onSizeReady in "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v1, v5, Lt1/f;->y:J

    invoke-static {v1, v2}, Lx1/d;->a(J)D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Lt1/f;->p(Ljava/lang/String;)V

    :cond_1a
    return-void

    .line 57
    :goto_d
    monitor-exit v4

    throw v0
.end method

.method public i(Ld1/p;)V
    .locals 1

    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Lt1/f;->q(Ld1/p;I)V

    return-void
.end method

.method public isRunning()Z
    .locals 2

    iget v0, p0, Lt1/f;->z:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final j()V
    .locals 2

    iget-boolean v0, p0, Lt1/f;->f:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final k()Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, Lt1/f;->C:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_0

    iget-object v0, p0, Lt1/f;->o:Lt1/d;

    .line 1
    iget-object v1, v0, Lt1/d;->t:Landroid/graphics/drawable/Drawable;

    .line 2
    iput-object v1, p0, Lt1/f;->C:Landroid/graphics/drawable/Drawable;

    if-nez v1, :cond_0

    .line 3
    iget v0, v0, Lt1/d;->u:I

    if-lez v0, :cond_0

    .line 4
    invoke-virtual {p0, v0}, Lt1/f;->o(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lt1/f;->C:Landroid/graphics/drawable/Drawable;

    :cond_0
    iget-object v0, p0, Lt1/f;->C:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public final l()Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, Lt1/f;->B:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_0

    iget-object v0, p0, Lt1/f;->o:Lt1/d;

    .line 1
    iget-object v1, v0, Lt1/d;->l:Landroid/graphics/drawable/Drawable;

    .line 2
    iput-object v1, p0, Lt1/f;->B:Landroid/graphics/drawable/Drawable;

    if-nez v1, :cond_0

    .line 3
    iget v0, v0, Lt1/d;->m:I

    if-lez v0, :cond_0

    .line 4
    invoke-virtual {p0, v0}, Lt1/f;->o(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lt1/f;->B:Landroid/graphics/drawable/Drawable;

    :cond_0
    iget-object v0, p0, Lt1/f;->B:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public m(Lt1/a;)Z
    .locals 5

    instance-of v0, p1, Lt1/f;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    check-cast p1, Lt1/f;

    iget v0, p0, Lt1/f;->p:I

    iget v2, p1, Lt1/f;->p:I

    const/4 v3, 0x1

    if-ne v0, v2, :cond_4

    iget v0, p0, Lt1/f;->q:I

    iget v2, p1, Lt1/f;->q:I

    if-ne v0, v2, :cond_4

    iget-object v0, p0, Lt1/f;->m:Ljava/lang/Object;

    iget-object v2, p1, Lt1/f;->m:Ljava/lang/Object;

    sget-object v4, Lx1/h;->a:[C

    if-nez v0, :cond_1

    if-nez v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 1
    :cond_1
    instance-of v4, v0, Lh1/k;

    if-eqz v4, :cond_2

    check-cast v0, Lh1/k;

    invoke-interface {v0, v2}, Lh1/k;->a(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_4

    .line 2
    iget-object v0, p0, Lt1/f;->n:Ljava/lang/Class;

    iget-object v2, p1, Lt1/f;->n:Ljava/lang/Class;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lt1/f;->o:Lt1/d;

    iget-object v2, p1, Lt1/f;->o:Lt1/d;

    invoke-virtual {v0, v2}, Lt1/d;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lt1/f;->r:Lx0/f;

    iget-object v2, p1, Lt1/f;->r:Lx0/f;

    if-ne v0, v2, :cond_4

    iget-object v0, p0, Lt1/f;->t:Lt1/c;

    iget-object p1, p1, Lt1/f;->t:Lt1/c;

    if-eqz v0, :cond_3

    if-eqz p1, :cond_4

    goto :goto_1

    :cond_3
    if-nez p1, :cond_4

    :goto_1
    const/4 v1, 0x1

    :cond_4
    return v1
.end method

.method public final n()Z
    .locals 1

    iget-object v0, p0, Lt1/f;->j:Lt1/b;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lt1/b;->d()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final o(I)Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, Lt1/f;->o:Lt1/d;

    .line 1
    iget-object v0, v0, Lt1/d;->z:Landroid/content/res/Resources$Theme;

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lt1/f;->k:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    :goto_0
    iget-object v1, p0, Lt1/f;->l:Lx0/e;

    invoke-static {v1, p1, v0}, Lm1/a;->a(Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method public final p(Ljava/lang/String;)V
    .locals 1

    const-string v0, " this: "

    invoke-static {p1, v0}, Lp/g;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lt1/f;->g:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Request"

    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final q(Ld1/p;I)V
    .locals 7

    iget-object v0, p0, Lt1/f;->h:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    iget-object v0, p0, Lt1/f;->l:Lx0/e;

    .line 1
    iget v0, v0, Lx0/e;->g:I

    const/4 v1, 0x0

    if-gt v0, p2, :cond_0

    const-string p2, "Load failed for "

    .line 2
    invoke-static {p2}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v2, p0, Lt1/f;->m:Ljava/lang/Object;

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " with size ["

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lt1/f;->D:I

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lt1/f;->E:I

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "]"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v2, "Glide"

    invoke-static {v2, p2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 p2, 0x4

    if-gt v0, p2, :cond_0

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1, p1, p2}, Ld1/p;->a(Ljava/lang/Throwable;Ljava/util/List;)V

    .line 4
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_0

    const-string v4, "Root cause ("

    invoke-static {v4}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    add-int/lit8 v5, v3, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, " of "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, ")"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Throwable;

    invoke-static {v2, v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move v3, v5

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 5
    iput-object p2, p0, Lt1/f;->x:Ld1/k$d;

    const/4 p2, 0x5

    iput p2, p0, Lt1/f;->z:I

    const/4 p2, 0x1

    iput-boolean p2, p0, Lt1/f;->f:Z

    :try_start_0
    iget-object p2, p0, Lt1/f;->t:Lt1/c;

    if-eqz p2, :cond_1

    iget-object v0, p0, Lt1/f;->m:Ljava/lang/Object;

    iget-object v2, p0, Lt1/f;->s:Lu1/f;

    invoke-virtual {p0}, Lt1/f;->n()Z

    move-result v3

    invoke-interface {p2, p1, v0, v2, v3}, Lt1/c;->b(Ld1/p;Ljava/lang/Object;Lu1/f;Z)Z

    move-result p2

    if-nez p2, :cond_3

    :cond_1
    iget-object p2, p0, Lt1/f;->i:Lt1/c;

    if-eqz p2, :cond_2

    iget-object v0, p0, Lt1/f;->m:Ljava/lang/Object;

    iget-object v2, p0, Lt1/f;->s:Lu1/f;

    invoke-virtual {p0}, Lt1/f;->n()Z

    move-result v3

    invoke-interface {p2, p1, v0, v2, v3}, Lt1/c;->b(Ld1/p;Ljava/lang/Object;Lu1/f;Z)Z

    move-result p1

    if-nez p1, :cond_3

    :cond_2
    invoke-virtual {p0}, Lt1/f;->s()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    iput-boolean v1, p0, Lt1/f;->f:Z

    .line 6
    iget-object p1, p0, Lt1/f;->j:Lt1/b;

    if-eqz p1, :cond_4

    invoke-interface {p1, p0}, Lt1/b;->e(Lt1/a;)V

    :cond_4
    return-void

    :catchall_0
    move-exception p1

    .line 7
    iput-boolean v1, p0, Lt1/f;->f:Z

    throw p1
.end method

.method public final r(Ld1/t;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/t<",
            "*>;)V"
        }
    .end annotation

    iget-object v0, p0, Lt1/f;->u:Ld1/k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-static {}, Lx1/h;->a()V

    instance-of v0, p1, Ld1/o;

    if-eqz v0, :cond_0

    check-cast p1, Ld1/o;

    invoke-virtual {p1}, Ld1/o;->f()V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lt1/f;->w:Ld1/t;

    return-void

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot release anything but an EngineResource"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final s()V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/f;->j:Lt1/b;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0}, Lt1/b;->a(Lt1/a;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-nez v0, :cond_2

    return-void

    :cond_2
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lt1/f;->m:Ljava/lang/Object;

    if-nez v1, :cond_3

    invoke-virtual {p0}, Lt1/f;->k()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :cond_3
    if-nez v0, :cond_5

    .line 3
    iget-object v0, p0, Lt1/f;->A:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_4

    iget-object v0, p0, Lt1/f;->o:Lt1/d;

    .line 4
    iget-object v1, v0, Lt1/d;->j:Landroid/graphics/drawable/Drawable;

    .line 5
    iput-object v1, p0, Lt1/f;->A:Landroid/graphics/drawable/Drawable;

    if-nez v1, :cond_4

    .line 6
    iget v0, v0, Lt1/d;->k:I

    if-lez v0, :cond_4

    .line 7
    invoke-virtual {p0, v0}, Lt1/f;->o(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lt1/f;->A:Landroid/graphics/drawable/Drawable;

    :cond_4
    iget-object v0, p0, Lt1/f;->A:Landroid/graphics/drawable/Drawable;

    :cond_5
    if-nez v0, :cond_6

    .line 8
    invoke-virtual {p0}, Lt1/f;->l()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :cond_6
    iget-object v1, p0, Lt1/f;->s:Lu1/f;

    invoke-interface {v1, v0}, Lu1/f;->e(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method
