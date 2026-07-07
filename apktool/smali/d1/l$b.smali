.class public Ld1/l$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 7

    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Ld1/l;

    iget v1, p1, Landroid/os/Message;->what:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v1, v3, :cond_9

    const/4 v4, 0x2

    if-eq v1, v4, :cond_2

    const/4 v4, 0x3

    if-ne v1, v4, :cond_1

    .line 1
    iget-object p1, v0, Ld1/l;->g:Ly1/d;

    invoke-virtual {p1}, Ly1/d;->a()V

    iget-boolean p1, v0, Ld1/l;->B:Z

    if-eqz p1, :cond_0

    iget-object p1, v0, Ld1/l;->j:Ld1/m;

    iget-object v1, v0, Ld1/l;->o:La1/h;

    check-cast p1, Ld1/k;

    invoke-virtual {p1, v0, v1}, Ld1/k;->b(Ld1/l;La1/h;)V

    invoke-virtual {v0, v2}, Ld1/l;->b(Z)V

    goto/16 :goto_6

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Not cancelled"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unrecognized message: "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget p1, p1, Landroid/os/Message;->what:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object p1, v0, Ld1/l;->g:Ly1/d;

    invoke-virtual {p1}, Ly1/d;->a()V

    iget-boolean p1, v0, Ld1/l;->B:Z

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    iget-object p1, v0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_8

    iget-boolean p1, v0, Ld1/l;->x:Z

    if-nez p1, :cond_7

    iput-boolean v3, v0, Ld1/l;->x:Z

    iget-object p1, v0, Ld1/l;->j:Ld1/m;

    iget-object v1, v0, Ld1/l;->o:La1/h;

    const/4 v4, 0x0

    check-cast p1, Ld1/k;

    invoke-virtual {p1, v0, v1, v4}, Ld1/k;->c(Ld1/l;La1/h;Ld1/o;)V

    iget-object p1, v0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lt1/e;

    .line 4
    iget-object v4, v0, Ld1/l;->y:Ljava/util/List;

    if-eqz v4, :cond_5

    invoke-interface {v4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v4, 0x1

    goto :goto_1

    :cond_5
    const/4 v4, 0x0

    :goto_1
    if-nez v4, :cond_4

    .line 5
    iget-object v4, v0, Ld1/l;->w:Ld1/p;

    invoke-interface {v1, v4}, Lt1/e;->i(Ld1/p;)V

    goto :goto_0

    :cond_6
    :goto_2
    invoke-virtual {v0, v2}, Ld1/l;->b(Z)V

    goto/16 :goto_6

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Already failed once"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Received an exception without any callbacks to notify"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_9
    iget-object p1, v0, Ld1/l;->g:Ly1/d;

    invoke-virtual {p1}, Ly1/d;->a()V

    iget-boolean p1, v0, Ld1/l;->B:Z

    if-eqz p1, :cond_a

    iget-object p1, v0, Ld1/l;->t:Ld1/t;

    invoke-interface {p1}, Ld1/t;->a()V

    goto :goto_5

    :cond_a
    iget-object p1, v0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_f

    iget-boolean p1, v0, Ld1/l;->v:Z

    if-nez p1, :cond_e

    iget-object p1, v0, Ld1/l;->i:Ld1/l$a;

    iget-object v1, v0, Ld1/l;->t:Ld1/t;

    iget-boolean v4, v0, Ld1/l;->p:Z

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    new-instance p1, Ld1/o;

    invoke-direct {p1, v1, v4, v3}, Ld1/o;-><init>(Ld1/t;ZZ)V

    .line 8
    iput-object p1, v0, Ld1/l;->z:Ld1/o;

    iput-boolean v3, v0, Ld1/l;->v:Z

    invoke-virtual {p1}, Ld1/o;->b()V

    iget-object p1, v0, Ld1/l;->j:Ld1/m;

    iget-object v1, v0, Ld1/l;->o:La1/h;

    iget-object v4, v0, Ld1/l;->z:Ld1/o;

    check-cast p1, Ld1/k;

    invoke-virtual {p1, v0, v1, v4}, Ld1/k;->c(Ld1/l;La1/h;Ld1/o;)V

    iget-object p1, v0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p1, :cond_d

    iget-object v4, v0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lt1/e;

    .line 9
    iget-object v5, v0, Ld1/l;->y:Ljava/util/List;

    if-eqz v5, :cond_b

    invoke-interface {v5, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    const/4 v5, 0x1

    goto :goto_4

    :cond_b
    const/4 v5, 0x0

    :goto_4
    if-nez v5, :cond_c

    .line 10
    iget-object v5, v0, Ld1/l;->z:Ld1/o;

    invoke-virtual {v5}, Ld1/o;->b()V

    iget-object v5, v0, Ld1/l;->z:Ld1/o;

    iget-object v6, v0, Ld1/l;->u:La1/a;

    invoke-interface {v4, v5, v6}, Lt1/e;->f(Ld1/t;La1/a;)V

    :cond_c
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_d
    iget-object p1, v0, Ld1/l;->z:Ld1/o;

    invoke-virtual {p1}, Ld1/o;->f()V

    :goto_5
    invoke-virtual {v0, v2}, Ld1/l;->b(Z)V

    :goto_6
    return v3

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Already have resource"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Received a resource without any callbacks to notify"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
