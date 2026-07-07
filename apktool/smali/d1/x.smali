.class public Ld1/x;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/f;
.implements Lb1/c$a;
.implements Ld1/f$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld1/f;",
        "Lb1/c$a<",
        "Ljava/lang/Object;",
        ">;",
        "Ld1/f$a;"
    }
.end annotation


# instance fields
.field public final f:Ld1/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/g<",
            "*>;"
        }
    .end annotation
.end field

.field public final g:Ld1/f$a;

.field public h:I

.field public i:Ld1/c;

.field public j:Ljava/lang/Object;

.field public volatile k:Lh1/m$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/m$a<",
            "*>;"
        }
    .end annotation
.end field

.field public l:Ld1/d;


# direct methods
.method public constructor <init>(Ld1/g;Ld1/f$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/g<",
            "*>;",
            "Ld1/f$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld1/x;->f:Ld1/g;

    iput-object p2, p0, Ld1/x;->g:Ld1/f$a;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 11

    iget-object v0, p0, Ld1/x;->j:Ljava/lang/Object;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iput-object v1, p0, Ld1/x;->j:Ljava/lang/Object;

    const-string v2, "SourceGenerator"

    .line 1
    sget v3, Lx1/d;->b:I

    .line 2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v3

    .line 3
    :try_start_0
    iget-object v5, p0, Ld1/x;->f:Ld1/g;

    invoke-virtual {v5, v0}, Ld1/g;->e(Ljava/lang/Object;)La1/d;

    move-result-object v5

    new-instance v6, Ld1/e;

    iget-object v7, p0, Ld1/x;->f:Ld1/g;

    .line 4
    iget-object v7, v7, Ld1/g;->i:La1/j;

    .line 5
    invoke-direct {v6, v5, v0, v7}, Ld1/e;-><init>(La1/d;Ljava/lang/Object;La1/j;)V

    new-instance v7, Ld1/d;

    iget-object v8, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v8, v8, Lh1/m$a;->a:La1/h;

    iget-object v9, p0, Ld1/x;->f:Ld1/g;

    .line 6
    iget-object v10, v9, Ld1/g;->n:La1/h;

    .line 7
    invoke-direct {v7, v8, v10}, Ld1/d;-><init>(La1/h;La1/h;)V

    iput-object v7, p0, Ld1/x;->l:Ld1/d;

    invoke-virtual {v9}, Ld1/g;->b()Lf1/a;

    move-result-object v7

    iget-object v8, p0, Ld1/x;->l:Ld1/d;

    invoke-interface {v7, v8, v6}, Lf1/a;->b(La1/h;Lf1/a$b;)V

    const/4 v6, 0x2

    invoke-static {v2, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v6

    if-eqz v6, :cond_0

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Finished encoding source to cache, key: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, p0, Ld1/x;->l:Ld1/d;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, ", data: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", encoder: "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", duration: "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v3, v4}, Lx1/d;->a(J)D

    move-result-wide v3

    invoke-virtual {v6, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    iget-object v0, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v0}, Lb1/c;->b()V

    new-instance v0, Ld1/c;

    iget-object v2, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v2, v2, Lh1/m$a;->a:La1/h;

    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    iget-object v3, p0, Ld1/x;->f:Ld1/g;

    invoke-direct {v0, v2, v3, p0}, Ld1/c;-><init>(Ljava/util/List;Ld1/g;Ld1/f$a;)V

    iput-object v0, p0, Ld1/x;->i:Ld1/c;

    goto :goto_0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v1, v1, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v1}, Lb1/c;->b()V

    throw v0

    .line 8
    :cond_1
    :goto_0
    iget-object v0, p0, Ld1/x;->i:Ld1/c;

    const/4 v2, 0x1

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ld1/c;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    return v2

    :cond_2
    iput-object v1, p0, Ld1/x;->i:Ld1/c;

    iput-object v1, p0, Ld1/x;->k:Lh1/m$a;

    const/4 v0, 0x0

    const/4 v1, 0x0

    :cond_3
    :goto_1
    if-nez v1, :cond_6

    .line 9
    iget v3, p0, Ld1/x;->h:I

    iget-object v4, p0, Ld1/x;->f:Ld1/g;

    invoke-virtual {v4}, Ld1/g;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_4

    const/4 v3, 0x1

    goto :goto_2

    :cond_4
    const/4 v3, 0x0

    :goto_2
    if-eqz v3, :cond_6

    .line 10
    iget-object v3, p0, Ld1/x;->f:Ld1/g;

    invoke-virtual {v3}, Ld1/g;->c()Ljava/util/List;

    move-result-object v3

    iget v4, p0, Ld1/x;->h:I

    add-int/lit8 v5, v4, 0x1

    iput v5, p0, Ld1/x;->h:I

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh1/m$a;

    iput-object v3, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v3, p0, Ld1/x;->k:Lh1/m$a;

    if-eqz v3, :cond_3

    iget-object v3, p0, Ld1/x;->f:Ld1/g;

    .line 11
    iget-object v3, v3, Ld1/g;->p:Ld1/j;

    .line 12
    iget-object v4, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v4, v4, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v4}, Lb1/c;->d()La1/a;

    move-result-object v4

    invoke-virtual {v3, v4}, Ld1/j;->c(La1/a;)Z

    move-result v3

    if-nez v3, :cond_5

    iget-object v3, p0, Ld1/x;->f:Ld1/g;

    iget-object v4, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v4, v4, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v4}, Lb1/c;->a()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v3, v4}, Ld1/g;->g(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_3

    :cond_5
    iget-object v1, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v1, v1, Lh1/m$a;->c:Lb1/c;

    iget-object v3, p0, Ld1/x;->f:Ld1/g;

    .line 13
    iget-object v3, v3, Ld1/g;->o:Lx0/f;

    .line 14
    invoke-interface {v1, v3, p0}, Lb1/c;->c(Lx0/f;Lb1/c$a;)V

    const/4 v1, 0x1

    goto :goto_1

    :cond_6
    return v1
.end method

.method public b()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public c(La1/h;Ljava/lang/Exception;Lb1/c;La1/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ljava/lang/Exception;",
            "Lb1/c<",
            "*>;",
            "La1/a;",
            ")V"
        }
    .end annotation

    iget-object p4, p0, Ld1/x;->g:Ld1/f$a;

    iget-object v0, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v0}, Lb1/c;->d()La1/a;

    move-result-object v0

    invoke-interface {p4, p1, p2, p3, v0}, Ld1/f$a;->c(La1/h;Ljava/lang/Exception;Lb1/c;La1/a;)V

    return-void
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, Ld1/x;->k:Lh1/m$a;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v0}, Lb1/c;->cancel()V

    :cond_0
    return-void
.end method

.method public d(La1/h;Ljava/lang/Object;Lb1/c;La1/a;La1/h;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ljava/lang/Object;",
            "Lb1/c<",
            "*>;",
            "La1/a;",
            "La1/h;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Ld1/x;->g:Ld1/f$a;

    iget-object p4, p0, Ld1/x;->k:Lh1/m$a;

    iget-object p4, p4, Lh1/m$a;->c:Lb1/c;

    invoke-interface {p4}, Lb1/c;->d()La1/a;

    move-result-object v4

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p1

    invoke-interface/range {v0 .. v5}, Ld1/f$a;->d(La1/h;Ljava/lang/Object;Lb1/c;La1/a;La1/h;)V

    return-void
.end method

.method public e(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Ld1/x;->g:Ld1/f$a;

    iget-object v1, p0, Ld1/x;->l:Ld1/d;

    iget-object v2, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v2, v2, Lh1/m$a;->c:Lb1/c;

    iget-object v3, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v3, v3, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v3}, Lb1/c;->d()La1/a;

    move-result-object v3

    invoke-interface {v0, v1, p1, v2, v3}, Ld1/f$a;->c(La1/h;Ljava/lang/Exception;Lb1/c;La1/a;)V

    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Ld1/x;->f:Ld1/g;

    .line 1
    iget-object v0, v0, Ld1/g;->p:Ld1/j;

    if-eqz p1, :cond_0

    .line 2
    iget-object v1, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v1, v1, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v1}, Lb1/c;->d()La1/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Ld1/j;->c(La1/a;)Z

    move-result v0

    if-eqz v0, :cond_0

    iput-object p1, p0, Ld1/x;->j:Ljava/lang/Object;

    iget-object p1, p0, Ld1/x;->g:Ld1/f$a;

    invoke-interface {p1}, Ld1/f$a;->b()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ld1/x;->g:Ld1/f$a;

    iget-object v1, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v1, v1, Lh1/m$a;->a:La1/h;

    iget-object v2, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v3, v2, Lh1/m$a;->c:Lb1/c;

    iget-object v2, p0, Ld1/x;->k:Lh1/m$a;

    iget-object v2, v2, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v2}, Lb1/c;->d()La1/a;

    move-result-object v4

    iget-object v5, p0, Ld1/x;->l:Ld1/d;

    move-object v2, p1

    invoke-interface/range {v0 .. v5}, Ld1/f$a;->d(La1/h;Ljava/lang/Object;Lb1/c;La1/a;La1/h;)V

    :goto_0
    return-void
.end method
