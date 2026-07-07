.class public final Lb4/c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb4/c$a;,
        Lb4/c$b;
    }
.end annotation


# instance fields
.field public a:Z

.field public final b:Lb4/i;

.field public final c:Lb4/e;

.field public final d:Lx3/o;

.field public final e:Lb4/d;

.field public final f:Lc4/d;


# direct methods
.method public constructor <init>(Lb4/e;Lx3/o;Lb4/d;Lc4/d;)V
    .locals 1

    const-string v0, "eventListener"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb4/c;->c:Lb4/e;

    iput-object p2, p0, Lb4/c;->d:Lx3/o;

    iput-object p3, p0, Lb4/c;->e:Lb4/d;

    iput-object p4, p0, Lb4/c;->f:Lc4/d;

    invoke-interface {p4}, Lc4/d;->h()Lb4/i;

    move-result-object p1

    iput-object p1, p0, Lb4/c;->b:Lb4/i;

    return-void
.end method


# virtual methods
.method public final a(JZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(JZZTE;)TE;"
        }
    .end annotation

    if-eqz p5, :cond_0

    invoke-virtual {p0, p5}, Lb4/c;->e(Ljava/io/IOException;)V

    :cond_0
    const-string p1, "call"

    if-eqz p4, :cond_2

    iget-object p2, p0, Lb4/c;->d:Lx3/o;

    iget-object v0, p0, Lb4/c;->c:Lb4/e;

    if-eqz p5, :cond_1

    invoke-virtual {p2, v0, p5}, Lx3/o;->b(Lx3/d;Ljava/io/IOException;)V

    goto :goto_0

    :cond_1
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-static {v0, p1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_2
    :goto_0
    if-eqz p3, :cond_4

    if-eqz p5, :cond_3

    .line 2
    iget-object p1, p0, Lb4/c;->d:Lx3/o;

    iget-object p2, p0, Lb4/c;->c:Lb4/e;

    invoke-virtual {p1, p2, p5}, Lx3/o;->c(Lx3/d;Ljava/io/IOException;)V

    goto :goto_1

    :cond_3
    iget-object p2, p0, Lb4/c;->d:Lx3/o;

    iget-object v0, p0, Lb4/c;->c:Lb4/e;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {v0, p1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    :cond_4
    :goto_1
    iget-object p1, p0, Lb4/c;->c:Lb4/e;

    invoke-virtual {p1, p0, p4, p3, p5}, Lb4/e;->g(Lb4/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1
.end method

.method public final b(Lx3/x;Z)Lj4/w;
    .locals 3

    iput-boolean p2, p0, Lb4/c;->a:Z

    .line 1
    iget-object p2, p1, Lx3/x;->e:Landroidx/activity/result/d;

    .line 2
    invoke-static {p2}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {p2}, Landroidx/activity/result/d;->j()J

    move-result-wide v0

    iget-object p2, p0, Lb4/c;->d:Lx3/o;

    iget-object v2, p0, Lb4/c;->c:Lb4/e;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string p2, "call"

    .line 3
    invoke-static {v2, p2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object p2, p0, Lb4/c;->f:Lc4/d;

    invoke-interface {p2, p1, v0, v1}, Lc4/d;->e(Lx3/x;J)Lj4/w;

    move-result-object p1

    new-instance p2, Lb4/c$a;

    invoke-direct {p2, p0, p1, v0, v1}, Lb4/c$a;-><init>(Lb4/c;Lj4/w;J)V

    return-object p2
.end method

.method public final c(Z)Lx3/y$a;
    .locals 2

    :try_start_0
    iget-object v0, p0, Lb4/c;->f:Lc4/d;

    invoke-interface {v0, p1}, Lc4/d;->g(Z)Lx3/y$a;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 1
    iput-object p0, p1, Lx3/y$a;->m:Lb4/c;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-object p1

    :catch_0
    move-exception p1

    .line 2
    iget-object v0, p0, Lb4/c;->d:Lx3/o;

    iget-object v1, p0, Lb4/c;->c:Lb4/e;

    invoke-virtual {v0, v1, p1}, Lx3/o;->c(Lx3/d;Ljava/io/IOException;)V

    invoke-virtual {p0, p1}, Lb4/c;->e(Ljava/io/IOException;)V

    throw p1
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lb4/c;->d:Lx3/o;

    iget-object v1, p0, Lb4/c;->c:Lb4/e;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "call"

    .line 1
    invoke-static {v1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final e(Ljava/io/IOException;)V
    .locals 5

    iget-object v0, p0, Lb4/c;->e:Lb4/d;

    invoke-virtual {v0, p1}, Lb4/d;->c(Ljava/io/IOException;)V

    iget-object v0, p0, Lb4/c;->f:Lc4/d;

    invoke-interface {v0}, Lc4/d;->h()Lb4/i;

    move-result-object v0

    iget-object v1, p0, Lb4/c;->c:Lb4/e;

    .line 1
    monitor-enter v0

    :try_start_0
    const-string v2, "call"

    invoke-static {v1, v2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v2, p1, Le4/t;

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    move-object v2, p1

    check-cast v2, Le4/t;

    iget-object v2, v2, Le4/t;->f:Le4/b;

    sget-object v4, Le4/b;->k:Le4/b;

    if-ne v2, v4, :cond_1

    iget p1, v0, Lb4/i;->m:I

    add-int/2addr p1, v3

    iput p1, v0, Lb4/i;->m:I

    if-le p1, v3, :cond_4

    :cond_0
    iput-boolean v3, v0, Lb4/i;->i:Z

    goto :goto_0

    :cond_1
    check-cast p1, Le4/t;

    iget-object p1, p1, Le4/t;->f:Le4/b;

    sget-object v2, Le4/b;->l:Le4/b;

    if-ne p1, v2, :cond_0

    .line 2
    iget-boolean p1, v1, Lb4/e;->r:Z

    if-eqz p1, :cond_0

    goto :goto_1

    .line 3
    :cond_2
    invoke-virtual {v0}, Lb4/i;->j()Z

    move-result v2

    if-eqz v2, :cond_3

    instance-of v2, p1, Le4/a;

    if-eqz v2, :cond_4

    :cond_3
    iput-boolean v3, v0, Lb4/i;->i:Z

    iget v2, v0, Lb4/i;->l:I

    if-nez v2, :cond_4

    .line 4
    iget-object v1, v1, Lb4/e;->u:Lx3/v;

    .line 5
    iget-object v2, v0, Lb4/i;->q:Lx3/b0;

    invoke-virtual {v0, v1, v2, p1}, Lb4/i;->d(Lx3/v;Lx3/b0;Ljava/io/IOException;)V

    :goto_0
    iget p1, v0, Lb4/i;->k:I

    add-int/2addr p1, v3

    iput p1, v0, Lb4/i;->k:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
