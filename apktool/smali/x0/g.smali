.class public Lx0/g;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx0/g$b;,
        Lx0/g$a;,
        Lx0/g$e;,
        Lx0/g$d;,
        Lx0/g$c;
    }
.end annotation


# instance fields
.field public final a:Lh1/o;

.field public final b:Ls1/a;

.field public final c:Ls1/c;

.field public final d:Ls1/d;

.field public final e:Lb1/e;

.field public final f:Lp1/c;

.field public final g:Ld/r;

.field public final h:Landroidx/appcompat/widget/y;

.field public final i:Ls1/b;

.field public final j:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/appcompat/widget/y;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroidx/appcompat/widget/y;-><init>(I)V

    iput-object v0, p0, Lx0/g;->h:Landroidx/appcompat/widget/y;

    new-instance v0, Ls1/b;

    invoke-direct {v0}, Ls1/b;-><init>()V

    iput-object v0, p0, Lx0/g;->i:Ls1/b;

    .line 1
    new-instance v0, Lf0/d;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Lf0/d;-><init>(I)V

    new-instance v1, Ly1/b;

    invoke-direct {v1}, Ly1/b;-><init>()V

    new-instance v2, Ly1/c;

    invoke-direct {v2}, Ly1/c;-><init>()V

    .line 2
    new-instance v3, Ly1/a$c;

    invoke-direct {v3, v0, v1, v2}, Ly1/a$c;-><init>(Lf0/c;Ly1/a$b;Ly1/a$e;)V

    .line 3
    iput-object v3, p0, Lx0/g;->j:Lf0/c;

    new-instance v0, Lh1/o;

    invoke-direct {v0, v3}, Lh1/o;-><init>(Lf0/c;)V

    iput-object v0, p0, Lx0/g;->a:Lh1/o;

    new-instance v0, Ls1/a;

    invoke-direct {v0}, Ls1/a;-><init>()V

    iput-object v0, p0, Lx0/g;->b:Ls1/a;

    new-instance v0, Ls1/c;

    invoke-direct {v0}, Ls1/c;-><init>()V

    iput-object v0, p0, Lx0/g;->c:Ls1/c;

    new-instance v1, Ls1/d;

    invoke-direct {v1}, Ls1/d;-><init>()V

    iput-object v1, p0, Lx0/g;->d:Ls1/d;

    new-instance v1, Lb1/e;

    invoke-direct {v1}, Lb1/e;-><init>()V

    iput-object v1, p0, Lx0/g;->e:Lb1/e;

    new-instance v1, Lp1/c;

    invoke-direct {v1}, Lp1/c;-><init>()V

    iput-object v1, p0, Lx0/g;->f:Lp1/c;

    new-instance v1, Ld/r;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, Ld/r;-><init>(I)V

    iput-object v1, p0, Lx0/g;->g:Ld/r;

    const-string v1, "Gif"

    const-string v2, "Bitmap"

    const-string v3, "BitmapDrawable"

    filled-new-array {v1, v2, v3}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v1, "legacy_prepend_all"

    const/4 v3, 0x0

    invoke-virtual {v2, v3, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    const-string v1, "legacy_append"

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 5
    monitor-enter v0

    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, v0, Ls1/c;->a:Ljava/util/List;

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v3, v0, Ls1/c;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->clear()V

    iget-object v3, v0, Ls1/c;->a:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v4, v0, Ls1/c;->a:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method


# virtual methods
.method public a(Ljava/lang/Class;La1/d;)Lx0/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TData;>;",
            "La1/d<",
            "TData;>;)",
            "Lx0/g;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->b:Ls1/a;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Ls1/a;->a:Ljava/util/List;

    new-instance v2, Ls1/a$a;

    invoke-direct {v2, p1, p2}, Ls1/a$a;-><init>(Ljava/lang/Class;La1/d;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public b(Ljava/lang/Class;La1/l;)Lx0/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResource:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TTResource;>;",
            "La1/l<",
            "TTResource;>;)",
            "Lx0/g;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->d:Ls1/d;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Ls1/d;->a:Ljava/util/List;

    new-instance v2, Ls1/d$a;

    invoke-direct {v2, p1, p2}, Ls1/d$a;-><init>(Ljava/lang/Class;La1/l;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Model:",
            "Ljava/lang/Object;",
            "Data:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TModel;>;",
            "Ljava/lang/Class<",
            "TData;>;",
            "Lh1/n<",
            "TModel;TData;>;)",
            "Lx0/g;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->a:Lh1/o;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lh1/o;->a:Lh1/q;

    .line 2
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    new-instance v2, Lh1/q$b;

    invoke-direct {v2, p1, p2, p3}, Lh1/q$b;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)V

    iget-object p1, v1, Lh1/q;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p2

    invoke-interface {p1, p2, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    :try_start_2
    monitor-exit v1

    .line 5
    iget-object p1, v0, Lh1/o;->b:Lh1/o$a;

    .line 6
    iget-object p1, p1, Lh1/o$a;->a:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 7
    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p1

    .line 8
    :try_start_3
    monitor-exit v1

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Data:",
            "Ljava/lang/Object;",
            "TResource:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TData;>;",
            "Ljava/lang/Class<",
            "TTResource;>;",
            "La1/k<",
            "TData;TTResource;>;)",
            "Lx0/g;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->c:Ls1/c;

    .line 1
    monitor-enter v0

    :try_start_0
    invoke-virtual {v0, p1}, Ls1/c;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    new-instance v1, Ls1/c$a;

    invoke-direct {v1, p2, p3, p4}, Ls1/c$a;-><init>(Ljava/lang/Class;Ljava/lang/Class;La1/k;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public e()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "La1/f;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->g:Ld/r;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Ld/r;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    .line 2
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Lx0/g$b;

    invoke-direct {v0}, Lx0/g$b;-><init>()V

    throw v0

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0

    throw v1
.end method

.method public f(Ljava/lang/Object;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Model:",
            "Ljava/lang/Object;",
            ">(TModel;)",
            "Ljava/util/List<",
            "Lh1/m<",
            "TModel;*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->a:Lh1/o;

    .line 1
    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Lh1/o;->a(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_1

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh1/m;

    invoke-interface {v5, p1}, Lh1/m;->b(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    monitor-exit v0

    .line 4
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    return-object v3

    :cond_2
    new-instance v0, Lx0/g$c;

    invoke-direct {v0, p1}, Lx0/g$c;-><init>(Ljava/lang/Object;)V

    throw v0

    :catchall_0
    move-exception p1

    .line 5
    monitor-exit v0

    throw p1
.end method

.method public g(Lb1/d$a;)Lx0/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb1/d$a<",
            "*>;)",
            "Lx0/g;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->e:Lb1/e;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lb1/e;->a:Ljava/util/Map;

    invoke-interface {p1}, Lb1/d$a;->a()Ljava/lang/Class;

    move-result-object v2

    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public h(Ljava/lang/Class;Ljava/lang/Class;Lp1/b;)Lx0/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TResource:",
            "Ljava/lang/Object;",
            "Transcode:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TTResource;>;",
            "Ljava/lang/Class<",
            "TTranscode;>;",
            "Lp1/b<",
            "TTResource;TTranscode;>;)",
            "Lx0/g;"
        }
    .end annotation

    iget-object v0, p0, Lx0/g;->f:Lp1/c;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lp1/c;->a:Ljava/util/List;

    new-instance v2, Lp1/c$a;

    invoke-direct {v2, p1, p2, p3}, Lp1/c$a;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lp1/b;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method
