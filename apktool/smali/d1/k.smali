.class public Ld1/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/m;
.implements Lf1/i$a;
.implements Ld1/o$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/k$b;,
        Ld1/k$a;,
        Ld1/k$c;,
        Ld1/k$d;
    }
.end annotation


# instance fields
.field public final a:Landroidx/appcompat/widget/y;

.field public final b:Ls/d;

.field public final c:Lf1/i;

.field public final d:Ld1/k$b;

.field public final e:Ld1/w;

.field public final f:Ld1/k$a;

.field public final g:Ld1/a;


# direct methods
.method public constructor <init>(Lf1/i;Lf1/a$a;Lg1/a;Lg1/a;Lg1/a;Lg1/a;Z)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld1/k;->c:Lf1/i;

    new-instance v0, Ld1/k$c;

    invoke-direct {v0, p2}, Ld1/k$c;-><init>(Lf1/a$a;)V

    new-instance p2, Ld1/a;

    invoke-direct {p2, p7}, Ld1/a;-><init>(Z)V

    iput-object p2, p0, Ld1/k;->g:Ld1/a;

    .line 2
    iput-object p0, p2, Ld1/a;->d:Ld1/o$a;

    .line 3
    new-instance p2, Ls/d;

    invoke-direct {p2}, Ls/d;-><init>()V

    iput-object p2, p0, Ld1/k;->b:Ls/d;

    new-instance p2, Landroidx/appcompat/widget/y;

    const/4 p7, 0x1

    invoke-direct {p2, p7}, Landroidx/appcompat/widget/y;-><init>(I)V

    iput-object p2, p0, Ld1/k;->a:Landroidx/appcompat/widget/y;

    new-instance p2, Ld1/k$b;

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move-object v5, p6

    move-object v6, p0

    invoke-direct/range {v1 .. v6}, Ld1/k$b;-><init>(Lg1/a;Lg1/a;Lg1/a;Lg1/a;Ld1/m;)V

    iput-object p2, p0, Ld1/k;->d:Ld1/k$b;

    new-instance p2, Ld1/k$a;

    invoke-direct {p2, v0}, Ld1/k$a;-><init>(Ld1/h$d;)V

    iput-object p2, p0, Ld1/k;->f:Ld1/k$a;

    new-instance p2, Ld1/w;

    invoke-direct {p2}, Ld1/w;-><init>()V

    iput-object p2, p0, Ld1/k;->e:Ld1/w;

    check-cast p1, Lf1/h;

    .line 4
    iput-object p0, p1, Lf1/h;->d:Lf1/i$a;

    return-void
.end method

.method public static a(Ljava/lang/String;JLa1/h;)V
    .locals 1

    const-string v0, " in "

    invoke-static {p0, v0}, Lp/g;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-static {p1, p2}, Lx1/d;->a(J)D

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p1, "ms, key: "

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "Engine"

    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method


# virtual methods
.method public b(Ld1/l;La1/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/l<",
            "*>;",
            "La1/h;",
            ")V"
        }
    .end annotation

    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Ld1/k;->a:Landroidx/appcompat/widget/y;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    iget-boolean v1, p1, Ld1/l;->s:Z

    .line 2
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/y;->a(Z)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public c(Ld1/l;La1/h;Ld1/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/l<",
            "*>;",
            "La1/h;",
            "Ld1/o<",
            "*>;)V"
        }
    .end annotation

    invoke-static {}, Lx1/h;->a()V

    if-eqz p3, :cond_0

    .line 1
    iput-object p2, p3, Ld1/o;->i:La1/h;

    iput-object p0, p3, Ld1/o;->h:Ld1/o$a;

    .line 2
    iget-boolean v0, p3, Ld1/o;->f:Z

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Ld1/k;->g:Ld1/a;

    invoke-virtual {v0, p2, p3}, Ld1/a;->a(La1/h;Ld1/o;)V

    :cond_0
    iget-object p3, p0, Ld1/k;->a:Landroidx/appcompat/widget/y;

    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-boolean v0, p1, Ld1/l;->s:Z

    .line 5
    invoke-virtual {p3, v0}, Landroidx/appcompat/widget/y;->a(Z)Ljava/util/Map;

    move-result-object p3

    invoke-interface {p3, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-interface {p3, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public d(La1/h;Ld1/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/h;",
            "Ld1/o<",
            "*>;)V"
        }
    .end annotation

    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Ld1/k;->g:Ld1/a;

    .line 1
    iget-object v0, v0, Ld1/a;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld1/a$b;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    .line 2
    iput-object v1, v0, Ld1/a$b;->c:Ld1/t;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    .line 3
    :cond_0
    iget-boolean v0, p2, Ld1/o;->f:Z

    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, Ld1/k;->c:Lf1/i;

    check-cast v0, Lf1/h;

    .line 5
    invoke-virtual {v0, p1, p2}, Lx1/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ld1/t;

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p0, Ld1/k;->e:Ld1/w;

    invoke-virtual {p1, p2}, Ld1/w;->a(Ld1/t;)V

    :goto_0
    return-void
.end method
