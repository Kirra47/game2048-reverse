.class public Lq1/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq1/j$b;
    }
.end annotation


# static fields
.field public static final f:Lq1/j$b;


# instance fields
.field public volatile a:Lx0/i;

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/app/FragmentManager;",
            "Lq1/i;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/fragment/app/a0;",
            "Lq1/m;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroid/os/Handler;

.field public final e:Lq1/j$b;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq1/j$a;

    invoke-direct {v0}, Lq1/j$a;-><init>()V

    sput-object v0, Lq1/j;->f:Lq1/j$b;

    return-void
.end method

.method public constructor <init>(Lq1/j$b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lq1/j;->b:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lq1/j;->c:Ljava/util/Map;

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lq1/j;->f:Lq1/j$b;

    :goto_0
    iput-object p1, p0, Lq1/j;->e:Lq1/j$b;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p1, p0, Lq1/j;->d:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)Lx0/i;
    .locals 5

    if-eqz p1, :cond_8

    invoke-static {}, Lx1/h;->h()Z

    move-result v0

    if-eqz v0, :cond_5

    instance-of v0, p1, Landroid/app/Application;

    if-nez v0, :cond_5

    instance-of v0, p1, Landroidx/fragment/app/p;

    if-eqz v0, :cond_0

    check-cast p1, Landroidx/fragment/app/p;

    invoke-virtual {p0, p1}, Lq1/j;->b(Landroidx/fragment/app/p;)Lx0/i;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, Landroid/app/Activity;

    if-eqz v0, :cond_4

    check-cast p1, Landroid/app/Activity;

    .line 1
    invoke-static {}, Lx1/h;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lq1/j;->a(Landroid/content/Context;)Lx0/i;

    move-result-object p1

    goto :goto_0

    .line 2
    :cond_1
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_3

    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lq1/j;->c(Landroid/app/FragmentManager;Landroid/app/Fragment;)Lq1/i;

    move-result-object v0

    .line 5
    iget-object v1, v0, Lq1/i;->i:Lx0/i;

    if-nez v1, :cond_2

    .line 6
    invoke-static {p1}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v1

    iget-object v2, p0, Lq1/j;->e:Lq1/j$b;

    .line 7
    iget-object v3, v0, Lq1/i;->f:Lq1/a;

    .line 8
    iget-object v4, v0, Lq1/i;->g:Lq1/k;

    .line 9
    check-cast v2, Lq1/j$a;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    new-instance v2, Lx0/i;

    invoke-direct {v2, v1, v3, v4, p1}, Lx0/i;-><init>(Lx0/c;Lq1/f;Lq1/k;Landroid/content/Context;)V

    .line 11
    iput-object v2, v0, Lq1/i;->i:Lx0/i;

    move-object p1, v2

    goto :goto_0

    :cond_2
    move-object p1, v1

    :goto_0
    return-object p1

    .line 12
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 13
    :cond_4
    instance-of v0, p1, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_5

    check-cast p1, Landroid/content/ContextWrapper;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lq1/j;->a(Landroid/content/Context;)Lx0/i;

    move-result-object p1

    return-object p1

    .line 14
    :cond_5
    iget-object v0, p0, Lq1/j;->a:Lx0/i;

    if-nez v0, :cond_7

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lq1/j;->a:Lx0/i;

    if-nez v0, :cond_6

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v0

    iget-object v1, p0, Lq1/j;->e:Lq1/j$b;

    new-instance v2, Ls/d;

    invoke-direct {v2}, Ls/d;-><init>()V

    new-instance v3, Lv2/e;

    invoke-direct {v3}, Lv2/e;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast v1, Lq1/j$a;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    new-instance v1, Lx0/i;

    invoke-direct {v1, v0, v2, v3, p1}, Lx0/i;-><init>(Lx0/c;Lq1/f;Lq1/k;Landroid/content/Context;)V

    .line 16
    iput-object v1, p0, Lq1/j;->a:Lx0/i;

    :cond_6
    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_7
    :goto_1
    iget-object p1, p0, Lq1/j;->a:Lx0/i;

    return-object p1

    .line 17
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load on a null Context"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b(Landroidx/fragment/app/p;)Lx0/i;
    .locals 5

    invoke-static {}, Lx1/h;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lq1/j;->a(Landroid/content/Context;)Lx0/i;

    move-result-object p1

    return-object p1

    .line 1
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_2

    .line 2
    invoke-virtual {p1}, Landroidx/fragment/app/p;->m()Landroidx/fragment/app/a0;

    move-result-object v0

    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lq1/j;->d(Landroidx/fragment/app/a0;Landroidx/fragment/app/m;)Lq1/m;

    move-result-object v0

    .line 4
    iget-object v1, v0, Lq1/m;->b0:Lx0/i;

    if-nez v1, :cond_1

    .line 5
    invoke-static {p1}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v1

    iget-object v2, p0, Lq1/j;->e:Lq1/j$b;

    .line 6
    iget-object v3, v0, Lq1/m;->X:Lq1/a;

    .line 7
    iget-object v4, v0, Lq1/m;->Y:Lq1/k;

    .line 8
    check-cast v2, Lq1/j$a;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance v2, Lx0/i;

    invoke-direct {v2, v1, v3, v4, p1}, Lx0/i;-><init>(Lx0/c;Lq1/f;Lq1/k;Landroid/content/Context;)V

    .line 10
    iput-object v2, v0, Lq1/m;->b0:Lx0/i;

    move-object v1, v2

    :cond_1
    return-object v1

    .line 11
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public c(Landroid/app/FragmentManager;Landroid/app/Fragment;)Lq1/i;
    .locals 3

    const-string v0, "com.bumptech.glide.manager"

    invoke-virtual {p1, v0}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    check-cast v1, Lq1/i;

    if-nez v1, :cond_1

    iget-object v1, p0, Lq1/j;->b:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq1/i;

    if-nez v1, :cond_1

    new-instance v1, Lq1/i;

    invoke-direct {v1}, Lq1/i;-><init>()V

    .line 1
    iput-object p2, v1, Lq1/i;->k:Landroid/app/Fragment;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {p2}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object p2

    invoke-virtual {v1, p2}, Lq1/i;->a(Landroid/app/Activity;)V

    .line 2
    :cond_0
    iget-object p2, p0, Lq1/j;->b:Ljava/util/Map;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object p2

    invoke-virtual {p2, v1, v0}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    iget-object p2, p0, Lq1/j;->d:Landroid/os/Handler;

    const/4 v0, 0x1

    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_1
    return-object v1
.end method

.method public d(Landroidx/fragment/app/a0;Landroidx/fragment/app/m;)Lq1/m;
    .locals 4

    const-string v0, "com.bumptech.glide.manager"

    invoke-virtual {p1, v0}, Landroidx/fragment/app/a0;->I(Ljava/lang/String;)Landroidx/fragment/app/m;

    move-result-object v1

    check-cast v1, Lq1/m;

    if-nez v1, :cond_1

    iget-object v1, p0, Lq1/j;->c:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq1/m;

    if-nez v1, :cond_1

    new-instance v1, Lq1/m;

    invoke-direct {v1}, Lq1/m;-><init>()V

    .line 1
    iput-object p2, v1, Lq1/m;->c0:Landroidx/fragment/app/m;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroidx/fragment/app/m;->g()Landroidx/fragment/app/p;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {p2}, Landroidx/fragment/app/m;->g()Landroidx/fragment/app/p;

    move-result-object p2

    invoke-virtual {v1, p2}, Lq1/m;->g0(Landroidx/fragment/app/p;)V

    .line 2
    :cond_0
    iget-object p2, p0, Lq1/j;->c:Ljava/util/Map;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance p2, Landroidx/fragment/app/a;

    invoke-direct {p2, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/a0;)V

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 4
    invoke-virtual {p2, v2, v1, v0, v3}, Landroidx/fragment/app/a;->e(ILandroidx/fragment/app/m;Ljava/lang/String;I)V

    .line 5
    invoke-virtual {p2, v3}, Landroidx/fragment/app/a;->d(Z)I

    .line 6
    iget-object p2, p0, Lq1/j;->d:Landroid/os/Handler;

    const/4 v0, 0x2

    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_1
    return-object v1
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 5

    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    const/4 v2, 0x0

    move-object p1, v1

    goto :goto_1

    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Landroidx/fragment/app/a0;

    iget-object p1, p0, Lq1/j;->c:Ljava/util/Map;

    goto :goto_0

    :cond_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Landroid/app/FragmentManager;

    iget-object p1, p0, Lq1/j;->b:Ljava/util/Map;

    :goto_0
    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v4, v1

    move-object v1, p1

    move-object p1, v4

    :goto_1
    if-eqz v2, :cond_2

    if-nez v1, :cond_2

    const/4 v0, 0x5

    const-string v1, "RMRetriever"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to remove expected request manager fragment, manager: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    return v2
.end method
