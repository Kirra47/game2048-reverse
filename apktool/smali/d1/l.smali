.class public Ld1/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/h$a;
.implements Ly1/a$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/l$b;,
        Ld1/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ld1/h$a<",
        "TR;>;",
        "Ly1/a$d;"
    }
.end annotation


# static fields
.field public static final C:Ld1/l$a;

.field public static final D:Landroid/os/Handler;


# instance fields
.field public A:Ld1/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/h<",
            "TR;>;"
        }
    .end annotation
.end field

.field public volatile B:Z

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lt1/e;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ly1/d;

.field public final h:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ld1/l<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final i:Ld1/l$a;

.field public final j:Ld1/m;

.field public final k:Lg1/a;

.field public final l:Lg1/a;

.field public final m:Lg1/a;

.field public final n:Lg1/a;

.field public o:La1/h;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Ld1/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/t<",
            "*>;"
        }
    .end annotation
.end field

.field public u:La1/a;

.field public v:Z

.field public w:Ld1/p;

.field public x:Z

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lt1/e;",
            ">;"
        }
    .end annotation
.end field

.field public z:Ld1/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/o<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Ld1/l$a;

    invoke-direct {v0}, Ld1/l$a;-><init>()V

    sput-object v0, Ld1/l;->C:Ld1/l$a;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    new-instance v2, Ld1/l$b;

    invoke-direct {v2}, Ld1/l$b;-><init>()V

    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    sput-object v0, Ld1/l;->D:Landroid/os/Handler;

    return-void
.end method

.method public constructor <init>(Lg1/a;Lg1/a;Lg1/a;Lg1/a;Ld1/m;Lf0/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg1/a;",
            "Lg1/a;",
            "Lg1/a;",
            "Lg1/a;",
            "Ld1/m;",
            "Lf0/c<",
            "Ld1/l<",
            "*>;>;)V"
        }
    .end annotation

    sget-object v0, Ld1/l;->C:Ld1/l$a;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Ld1/l;->f:Ljava/util/List;

    .line 2
    new-instance v1, Ly1/d$b;

    invoke-direct {v1}, Ly1/d$b;-><init>()V

    .line 3
    iput-object v1, p0, Ld1/l;->g:Ly1/d;

    iput-object p1, p0, Ld1/l;->k:Lg1/a;

    iput-object p2, p0, Ld1/l;->l:Lg1/a;

    iput-object p3, p0, Ld1/l;->m:Lg1/a;

    iput-object p4, p0, Ld1/l;->n:Lg1/a;

    iput-object p5, p0, Ld1/l;->j:Ld1/m;

    iput-object p6, p0, Ld1/l;->h:Lf0/c;

    iput-object v0, p0, Ld1/l;->i:Ld1/l$a;

    return-void
.end method


# virtual methods
.method public a(Lt1/e;)V
    .locals 2

    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Ld1/l;->g:Ly1/d;

    invoke-virtual {v0}, Ly1/d;->a()V

    iget-boolean v0, p0, Ld1/l;->v:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/l;->z:Ld1/o;

    iget-object v1, p0, Ld1/l;->u:La1/a;

    invoke-interface {p1, v0, v1}, Lt1/e;->f(Ld1/t;La1/a;)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Ld1/l;->x:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Ld1/l;->w:Ld1/p;

    invoke-interface {p1, v0}, Lt1/e;->i(Ld1/p;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method

.method public final b(Z)V
    .locals 4

    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Ld1/l;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, Ld1/l;->o:La1/h;

    iput-object v0, p0, Ld1/l;->z:Ld1/o;

    iput-object v0, p0, Ld1/l;->t:Ld1/t;

    iget-object v1, p0, Ld1/l;->y:Ljava/util/List;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Ljava/util/List;->clear()V

    :cond_0
    const/4 v1, 0x0

    iput-boolean v1, p0, Ld1/l;->x:Z

    iput-boolean v1, p0, Ld1/l;->B:Z

    iput-boolean v1, p0, Ld1/l;->v:Z

    iget-object v1, p0, Ld1/l;->A:Ld1/h;

    .line 1
    iget-object v2, v1, Ld1/h;->l:Ld1/h$e;

    .line 2
    monitor-enter v2

    const/4 v3, 0x1

    :try_start_0
    iput-boolean v3, v2, Ld1/h$e;->a:Z

    invoke-virtual {v2, p1}, Ld1/h$e;->a(Z)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {v1}, Ld1/h;->l()V

    .line 4
    :cond_1
    iput-object v0, p0, Ld1/l;->A:Ld1/h;

    iput-object v0, p0, Ld1/l;->w:Ld1/p;

    iput-object v0, p0, Ld1/l;->u:La1/a;

    iget-object p1, p0, Ld1/l;->h:Lf0/c;

    invoke-interface {p1, p0}, Lf0/c;->a(Ljava/lang/Object;)Z

    return-void

    :catchall_0
    move-exception p1

    .line 5
    monitor-exit v2

    throw p1
.end method

.method public c(Ld1/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/h<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Ld1/l;->q:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/l;->m:Lg1/a;

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Ld1/l;->r:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Ld1/l;->n:Lg1/a;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Ld1/l;->l:Lg1/a;

    .line 2
    :goto_0
    iget-object v0, v0, Lg1/a;->a:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public g()Ly1/d;
    .locals 1

    iget-object v0, p0, Ld1/l;->g:Ly1/d;

    return-object v0
.end method
