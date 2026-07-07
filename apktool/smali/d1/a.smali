.class public final Ld1/a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/a$b;
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "La1/h;",
            "Ld1/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ld1/o$a;

.field public e:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Ld1/o<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Z)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    new-instance v2, Ld1/a$a;

    invoke-direct {v2, p0}, Ld1/a$a;-><init>(Ld1/a;)V

    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object v0, p0, Ld1/a;->b:Landroid/os/Handler;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ld1/a;->c:Ljava/util/Map;

    iput-boolean p1, p0, Ld1/a;->a:Z

    return-void
.end method


# virtual methods
.method public a(La1/h;Ld1/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ld1/o<",
            "*>;)V"
        }
    .end annotation

    new-instance v0, Ld1/a$b;

    .line 1
    iget-object v1, p0, Ld1/a;->e:Ljava/lang/ref/ReferenceQueue;

    if-nez v1, :cond_0

    new-instance v1, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v1}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object v1, p0, Ld1/a;->e:Ljava/lang/ref/ReferenceQueue;

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Ld1/b;

    invoke-direct {v2, p0}, Ld1/b;-><init>(Ld1/a;)V

    const-string v3, "glide-active-resources"

    invoke-direct {v1, v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    :cond_0
    iget-object v1, p0, Ld1/a;->e:Ljava/lang/ref/ReferenceQueue;

    .line 2
    iget-boolean v2, p0, Ld1/a;->a:Z

    invoke-direct {v0, p1, p2, v1, v2}, Ld1/a$b;-><init>(La1/h;Ld1/o;Ljava/lang/ref/ReferenceQueue;Z)V

    iget-object p2, p0, Ld1/a;->c:Ljava/util/Map;

    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ld1/a$b;

    if-eqz p1, :cond_1

    const/4 p2, 0x0

    .line 3
    iput-object p2, p1, Ld1/a$b;->c:Ld1/t;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->clear()V

    :cond_1
    return-void
.end method

.method public b(Ld1/a$b;)V
    .locals 4

    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Ld1/a;->c:Ljava/util/Map;

    iget-object v1, p1, Ld1/a$b;->a:La1/h;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v0, p1, Ld1/a$b;->b:Z

    if-eqz v0, :cond_1

    iget-object v0, p1, Ld1/a$b;->c:Ld1/t;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ld1/o;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v1, v0, v2, v3}, Ld1/o;-><init>(Ld1/t;ZZ)V

    iget-object p1, p1, Ld1/a$b;->a:La1/h;

    iget-object v0, p0, Ld1/a;->d:Ld1/o$a;

    .line 1
    iput-object p1, v1, Ld1/o;->i:La1/h;

    iput-object v0, v1, Ld1/o;->h:Ld1/o$a;

    .line 2
    check-cast v0, Ld1/k;

    invoke-virtual {v0, p1, v1}, Ld1/k;->d(La1/h;Ld1/o;)V

    :cond_1
    :goto_0
    return-void
.end method
