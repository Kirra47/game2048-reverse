.class public Lx0/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lq1/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx0/i$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lq1/g;"
    }
.end annotation


# static fields
.field public static final k:Lt1/d;


# instance fields
.field public final a:Lx0/c;

.field public final b:Landroid/content/Context;

.field public final c:Lq1/f;

.field public final d:Lq1/l;

.field public final e:Lq1/k;

.field public final f:Lq1/n;

.field public final g:Ljava/lang/Runnable;

.field public final h:Landroid/os/Handler;

.field public final i:Lq1/b;

.field public j:Lt1/d;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    const-class v0, Landroid/graphics/Bitmap;

    .line 1
    new-instance v1, Lt1/d;

    invoke-direct {v1}, Lt1/d;-><init>()V

    invoke-virtual {v1, v0}, Lt1/d;->d(Ljava/lang/Class;)Lt1/d;

    move-result-object v0

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Lt1/d;->y:Z

    .line 3
    sput-object v0, Lx0/i;->k:Lt1/d;

    const-class v0, Lo1/c;

    .line 4
    new-instance v2, Lt1/d;

    invoke-direct {v2}, Lt1/d;-><init>()V

    invoke-virtual {v2, v0}, Lt1/d;->d(Ljava/lang/Class;)Lt1/d;

    move-result-object v0

    .line 5
    iput-boolean v1, v0, Lt1/d;->y:Z

    .line 6
    sget-object v0, Ld1/j;->b:Ld1/j;

    .line 7
    new-instance v2, Lt1/d;

    invoke-direct {v2}, Lt1/d;-><init>()V

    invoke-virtual {v2, v0}, Lt1/d;->e(Ld1/j;)Lt1/d;

    move-result-object v0

    .line 8
    sget-object v2, Lx0/f;->i:Lx0/f;

    invoke-virtual {v0, v2}, Lt1/d;->i(Lx0/f;)Lt1/d;

    move-result-object v0

    invoke-virtual {v0, v1}, Lt1/d;->m(Z)Lt1/d;

    return-void
.end method

.method public constructor <init>(Lx0/c;Lq1/f;Lq1/k;Landroid/content/Context;)V
    .locals 5

    new-instance v0, Lq1/l;

    invoke-direct {v0}, Lq1/l;-><init>()V

    .line 1
    iget-object v1, p1, Lx0/c;->l:Lq1/c;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lq1/n;

    invoke-direct {v2}, Lq1/n;-><init>()V

    iput-object v2, p0, Lx0/i;->f:Lq1/n;

    new-instance v2, Lx0/i$a;

    invoke-direct {v2, p0}, Lx0/i$a;-><init>(Lx0/i;)V

    iput-object v2, p0, Lx0/i;->g:Ljava/lang/Runnable;

    new-instance v3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v3, p0, Lx0/i;->h:Landroid/os/Handler;

    iput-object p1, p0, Lx0/i;->a:Lx0/c;

    iput-object p2, p0, Lx0/i;->c:Lq1/f;

    iput-object p3, p0, Lx0/i;->e:Lq1/k;

    iput-object v0, p0, Lx0/i;->d:Lq1/l;

    iput-object p4, p0, Lx0/i;->b:Landroid/content/Context;

    invoke-virtual {p4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    new-instance p4, Lx0/i$c;

    invoke-direct {p4, v0}, Lx0/i$c;-><init>(Lq1/l;)V

    check-cast v1, Lq1/e;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "android.permission.ACCESS_NETWORK_STATE"

    .line 3
    invoke-static {p3, v0}, Lx/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x3

    const-string v4, "ConnectivityMonitor"

    invoke-static {v4, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_2

    if-eqz v0, :cond_1

    const-string v1, "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor"

    goto :goto_1

    :cond_1
    const-string v1, "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor"

    :goto_1
    invoke-static {v4, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    if-eqz v0, :cond_3

    new-instance v0, Lq1/d;

    invoke-direct {v0, p3, p4}, Lq1/d;-><init>(Landroid/content/Context;Lq1/b$a;)V

    goto :goto_2

    :cond_3
    new-instance v0, Lq1/h;

    invoke-direct {v0}, Lq1/h;-><init>()V

    .line 4
    :goto_2
    iput-object v0, p0, Lx0/i;->i:Lq1/b;

    invoke-static {}, Lx1/h;->g()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-virtual {v3, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_3

    :cond_4
    invoke-interface {p2, p0}, Lq1/f;->d(Lq1/g;)V

    :goto_3
    invoke-interface {p2, v0}, Lq1/f;->d(Lq1/g;)V

    .line 5
    iget-object p2, p1, Lx0/c;->h:Lx0/e;

    .line 6
    iget-object p2, p2, Lx0/e;->d:Lt1/d;

    .line 7
    invoke-virtual {p2}, Lt1/d;->c()Lt1/d;

    move-result-object p2

    invoke-virtual {p2}, Lt1/d;->b()Lt1/d;

    iput-object p2, p0, Lx0/i;->j:Lt1/d;

    .line 8
    iget-object p2, p1, Lx0/c;->m:Ljava/util/List;

    monitor-enter p2

    :try_start_0
    iget-object p3, p1, Lx0/c;->m:Ljava/util/List;

    invoke-interface {p3, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_5

    iget-object p1, p1, Lx0/c;->m:Ljava/util/List;

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    monitor-exit p2

    return-void

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p3, "Cannot register already registered manager"

    invoke-direct {p1, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method


# virtual methods
.method public f()V
    .locals 4

    .line 1
    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Lx0/i;->d:Lq1/l;

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Lq1/l;->c:Z

    iget-object v1, v0, Lq1/l;->a:Ljava/util/Set;

    invoke-static {v1}, Lx1/h;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt1/a;

    invoke-interface {v2}, Lt1/a;->isRunning()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Lt1/a;->c()V

    iget-object v3, v0, Lq1/l;->b:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 3
    :cond_1
    iget-object v0, p0, Lx0/i;->f:Lq1/n;

    invoke-virtual {v0}, Lq1/n;->f()V

    return-void
.end method

.method public j()V
    .locals 4

    .line 1
    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Lx0/i;->d:Lq1/l;

    const/4 v1, 0x0

    .line 2
    iput-boolean v1, v0, Lq1/l;->c:Z

    iget-object v1, v0, Lq1/l;->a:Ljava/util/Set;

    invoke-static {v1}, Lx1/h;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt1/a;

    invoke-interface {v2}, Lt1/a;->e()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, Lt1/a;->b()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, Lt1/a;->isRunning()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, Lt1/a;->d()V

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lq1/l;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 3
    iget-object v0, p0, Lx0/i;->f:Lq1/n;

    invoke-virtual {v0}, Lq1/n;->j()V

    return-void
.end method

.method public k()V
    .locals 4

    iget-object v0, p0, Lx0/i;->f:Lq1/n;

    invoke-virtual {v0}, Lq1/n;->k()V

    iget-object v0, p0, Lx0/i;->f:Lq1/n;

    .line 1
    iget-object v0, v0, Lq1/n;->a:Ljava/util/Set;

    invoke-static {v0}, Lx1/h;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    .line 2
    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu1/f;

    invoke-virtual {p0, v1}, Lx0/i;->l(Lu1/f;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lx0/i;->f:Lq1/n;

    .line 3
    iget-object v0, v0, Lq1/n;->a:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    iget-object v0, p0, Lx0/i;->d:Lq1/l;

    .line 5
    iget-object v1, v0, Lq1/l;->a:Ljava/util/Set;

    invoke-static {v1}, Lx1/h;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt1/a;

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Lq1/l;->a(Lt1/a;Z)Z

    goto :goto_1

    :cond_1
    iget-object v0, v0, Lq1/l;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    iget-object v0, p0, Lx0/i;->c:Lq1/f;

    invoke-interface {v0, p0}, Lq1/f;->e(Lq1/g;)V

    iget-object v0, p0, Lx0/i;->c:Lq1/f;

    iget-object v1, p0, Lx0/i;->i:Lq1/b;

    invoke-interface {v0, v1}, Lq1/f;->e(Lq1/g;)V

    iget-object v0, p0, Lx0/i;->h:Landroid/os/Handler;

    iget-object v1, p0, Lx0/i;->g:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lx0/i;->a:Lx0/c;

    .line 7
    iget-object v1, v0, Lx0/c;->m:Ljava/util/List;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lx0/c;->m:Ljava/util/List;

    invoke-interface {v2, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v0, v0, Lx0/c;->m:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    monitor-exit v1

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Cannot unregister not yet registered manager"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public l(Lu1/f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu1/f<",
            "*>;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lx1/h;->h()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 1
    invoke-virtual {p0, p1}, Lx0/i;->m(Lu1/f;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lx0/i;->a:Lx0/c;

    .line 2
    iget-object v1, v0, Lx0/c;->m:Ljava/util/List;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, Lx0/c;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lx0/i;

    invoke-virtual {v2, p1}, Lx0/i;->m(Lu1/f;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x1

    monitor-exit v1

    goto :goto_0

    :cond_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_4

    .line 3
    invoke-interface {p1}, Lu1/f;->g()Lt1/a;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Lu1/f;->g()Lt1/a;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1, v1}, Lu1/f;->c(Lt1/a;)V

    invoke-interface {v0}, Lt1/a;->clear()V

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 4
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    .line 5
    :cond_3
    iget-object v0, p0, Lx0/i;->h:Landroid/os/Handler;

    new-instance v1, Lx0/i$b;

    invoke-direct {v1, p0, p1}, Lx0/i$b;-><init>(Lx0/i;Lu1/f;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_4
    :goto_1
    return-void
.end method

.method public m(Lu1/f;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu1/f<",
            "*>;)Z"
        }
    .end annotation

    invoke-interface {p1}, Lu1/f;->g()Lt1/a;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v2, p0, Lx0/i;->d:Lq1/l;

    .line 1
    invoke-virtual {v2, v0, v1}, Lq1/l;->a(Lt1/a;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lx0/i;->f:Lq1/n;

    .line 3
    iget-object v0, v0, Lq1/n;->a:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    .line 4
    invoke-interface {p1, v0}, Lu1/f;->c(Lt1/a;)V

    return v1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{tracker="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx0/i;->d:Lq1/l;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", treeNode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx0/i;->e:Lq1/k;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
