.class public Lx3/v;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx3/v$a;,
        Lx3/v$b;
    }
.end annotation


# static fields
.field public static final E:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/w;",
            ">;"
        }
    .end annotation
.end field

.field public static final F:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/j;",
            ">;"
        }
    .end annotation
.end field

.field public static final G:Lx3/v$b;


# instance fields
.field public final A:I

.field public final B:I

.field public final C:I

.field public final D:Lb4/k;

.field public final f:Lx3/m;

.field public final g:Ld/r;

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/t;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/t;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lx3/o$b;

.field public final k:Z

.field public final l:Lx3/b;

.field public final m:Z

.field public final n:Z

.field public final o:Lx3/l;

.field public final p:Lx3/n;

.field public final q:Ljava/net/ProxySelector;

.field public final r:Lx3/b;

.field public final s:Ljavax/net/SocketFactory;

.field public final t:Ljavax/net/ssl/SSLSocketFactory;

.field public final u:Ljavax/net/ssl/X509TrustManager;

.field public final v:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/j;",
            ">;"
        }
    .end annotation
.end field

.field public final w:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/w;",
            ">;"
        }
    .end annotation
.end field

.field public final x:Ljavax/net/ssl/HostnameVerifier;

.field public final y:Lx3/f;

.field public final z:Landroidx/activity/result/d;


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    new-instance v0, Lx3/v$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lx3/v$b;-><init>(Lv2/e;)V

    sput-object v0, Lx3/v;->G:Lx3/v$b;

    const/4 v0, 0x2

    new-array v1, v0, [Lx3/w;

    sget-object v2, Lx3/w;->j:Lx3/w;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Lx3/w;->h:Lx3/w;

    const/4 v4, 0x1

    aput-object v2, v1, v4

    invoke-static {v1}, Ly3/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lx3/v;->E:Ljava/util/List;

    new-array v0, v0, [Lx3/j;

    sget-object v1, Lx3/j;->e:Lx3/j;

    aput-object v1, v0, v3

    sget-object v1, Lx3/j;->f:Lx3/j;

    aput-object v1, v0, v4

    invoke-static {v0}, Ly3/c;->l([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lx3/v;->F:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    new-instance v0, Lx3/v$a;

    invoke-direct {v0}, Lx3/v$a;-><init>()V

    invoke-direct {p0, v0}, Lx3/v;-><init>(Lx3/v$a;)V

    return-void
.end method

.method public constructor <init>(Lx3/v$a;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iget-object v0, p1, Lx3/v$a;->a:Lx3/m;

    .line 2
    iput-object v0, p0, Lx3/v;->f:Lx3/m;

    .line 3
    iget-object v0, p1, Lx3/v$a;->b:Ld/r;

    .line 4
    iput-object v0, p0, Lx3/v;->g:Ld/r;

    .line 5
    iget-object v0, p1, Lx3/v$a;->c:Ljava/util/List;

    .line 6
    invoke-static {v0}, Ly3/c;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lx3/v;->h:Ljava/util/List;

    .line 7
    iget-object v0, p1, Lx3/v$a;->d:Ljava/util/List;

    .line 8
    invoke-static {v0}, Ly3/c;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lx3/v;->i:Ljava/util/List;

    .line 9
    iget-object v0, p1, Lx3/v$a;->e:Lx3/o$b;

    .line 10
    iput-object v0, p0, Lx3/v;->j:Lx3/o$b;

    .line 11
    iget-boolean v0, p1, Lx3/v$a;->f:Z

    .line 12
    iput-boolean v0, p0, Lx3/v;->k:Z

    .line 13
    iget-object v0, p1, Lx3/v$a;->g:Lx3/b;

    .line 14
    iput-object v0, p0, Lx3/v;->l:Lx3/b;

    .line 15
    iget-boolean v0, p1, Lx3/v$a;->h:Z

    .line 16
    iput-boolean v0, p0, Lx3/v;->m:Z

    .line 17
    iget-boolean v0, p1, Lx3/v$a;->i:Z

    .line 18
    iput-boolean v0, p0, Lx3/v;->n:Z

    .line 19
    iget-object v0, p1, Lx3/v$a;->j:Lx3/l;

    .line 20
    iput-object v0, p0, Lx3/v;->o:Lx3/l;

    .line 21
    iget-object v0, p1, Lx3/v$a;->k:Lx3/n;

    .line 22
    iput-object v0, p0, Lx3/v;->p:Lx3/n;

    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lh4/a;->a:Lh4/a;

    :goto_0
    iput-object v0, p0, Lx3/v;->q:Ljava/net/ProxySelector;

    .line 23
    iget-object v0, p1, Lx3/v$a;->l:Lx3/b;

    .line 24
    iput-object v0, p0, Lx3/v;->r:Lx3/b;

    .line 25
    iget-object v0, p1, Lx3/v$a;->m:Ljavax/net/SocketFactory;

    .line 26
    iput-object v0, p0, Lx3/v;->s:Ljavax/net/SocketFactory;

    .line 27
    iget-object v0, p1, Lx3/v$a;->p:Ljava/util/List;

    .line 28
    iput-object v0, p0, Lx3/v;->v:Ljava/util/List;

    .line 29
    iget-object v1, p1, Lx3/v$a;->q:Ljava/util/List;

    .line 30
    iput-object v1, p0, Lx3/v;->w:Ljava/util/List;

    .line 31
    iget-object v1, p1, Lx3/v$a;->r:Ljavax/net/ssl/HostnameVerifier;

    .line 32
    iput-object v1, p0, Lx3/v;->x:Ljavax/net/ssl/HostnameVerifier;

    .line 33
    iget v1, p1, Lx3/v$a;->u:I

    .line 34
    iput v1, p0, Lx3/v;->A:I

    .line 35
    iget v1, p1, Lx3/v$a;->v:I

    .line 36
    iput v1, p0, Lx3/v;->B:I

    .line 37
    iget v1, p1, Lx3/v$a;->w:I

    .line 38
    iput v1, p0, Lx3/v;->C:I

    new-instance v1, Lb4/k;

    invoke-direct {v1}, Lb4/k;-><init>()V

    iput-object v1, p0, Lx3/v;->D:Lb4/k;

    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx3/j;

    .line 39
    iget-boolean v1, v1, Lx3/j;->a:Z

    if-eqz v1, :cond_2

    const/4 v0, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    const/4 v0, 0x1

    :goto_2
    const/4 v1, 0x0

    if-eqz v0, :cond_4

    .line 40
    iput-object v1, p0, Lx3/v;->t:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v1, p0, Lx3/v;->z:Landroidx/activity/result/d;

    iput-object v1, p0, Lx3/v;->u:Ljavax/net/ssl/X509TrustManager;

    sget-object p1, Lx3/f;->c:Lx3/f;

    goto :goto_4

    .line 41
    :cond_4
    iget-object v0, p1, Lx3/v$a;->n:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_5

    .line 42
    iput-object v0, p0, Lx3/v;->t:Ljavax/net/ssl/SSLSocketFactory;

    .line 43
    iget-object v0, p1, Lx3/v$a;->t:Landroidx/activity/result/d;

    .line 44
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iput-object v0, p0, Lx3/v;->z:Landroidx/activity/result/d;

    .line 45
    iget-object v3, p1, Lx3/v$a;->o:Ljavax/net/ssl/X509TrustManager;

    .line 46
    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    iput-object v3, p0, Lx3/v;->u:Ljavax/net/ssl/X509TrustManager;

    .line 47
    iget-object p1, p1, Lx3/v$a;->s:Lx3/f;

    goto :goto_3

    .line 48
    :cond_5
    sget-object v0, Lf4/h;->c:Lf4/h$a;

    .line 49
    sget-object v0, Lf4/h;->a:Lf4/h;

    .line 50
    invoke-virtual {v0}, Lf4/h;->n()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    iput-object v0, p0, Lx3/v;->u:Ljavax/net/ssl/X509TrustManager;

    .line 51
    sget-object v3, Lf4/h;->a:Lf4/h;

    .line 52
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v3, v0}, Lf4/h;->m(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v3

    iput-object v3, p0, Lx3/v;->t:Ljavax/net/ssl/SSLSocketFactory;

    .line 53
    sget-object v3, Lf4/h;->a:Lf4/h;

    .line 54
    invoke-virtual {v3, v0}, Lf4/h;->b(Ljavax/net/ssl/X509TrustManager;)Landroidx/activity/result/d;

    move-result-object v0

    .line 55
    iput-object v0, p0, Lx3/v;->z:Landroidx/activity/result/d;

    .line 56
    iget-object p1, p1, Lx3/v$a;->s:Lx3/f;

    .line 57
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    :goto_3
    invoke-virtual {p1, v0}, Lx3/f;->b(Landroidx/activity/result/d;)Lx3/f;

    move-result-object p1

    :goto_4
    iput-object p1, p0, Lx3/v;->y:Lx3/f;

    .line 58
    iget-object p1, p0, Lx3/v;->h:Ljava/util/List;

    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_15

    iget-object p1, p0, Lx3/v;->i:Ljava/util/List;

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_14

    iget-object p1, p0, Lx3/v;->v:Ljava/util/List;

    instance-of v0, p1, Ljava/util/Collection;

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_5

    :cond_6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx3/j;

    .line 59
    iget-boolean v0, v0, Lx3/j;->a:Z

    if-eqz v0, :cond_7

    const/4 p1, 0x0

    goto :goto_6

    :cond_8
    :goto_5
    const/4 p1, 0x1

    :goto_6
    if-eqz p1, :cond_10

    .line 60
    iget-object p1, p0, Lx3/v;->t:Ljavax/net/ssl/SSLSocketFactory;

    if-nez p1, :cond_9

    const/4 p1, 0x1

    goto :goto_7

    :cond_9
    const/4 p1, 0x0

    :goto_7
    const-string v0, "Check failed."

    if-eqz p1, :cond_f

    iget-object p1, p0, Lx3/v;->z:Landroidx/activity/result/d;

    if-nez p1, :cond_a

    const/4 p1, 0x1

    goto :goto_8

    :cond_a
    const/4 p1, 0x0

    :goto_8
    if-eqz p1, :cond_e

    iget-object p1, p0, Lx3/v;->u:Ljavax/net/ssl/X509TrustManager;

    if-nez p1, :cond_b

    const/4 v2, 0x1

    :cond_b
    if-eqz v2, :cond_d

    iget-object p1, p0, Lx3/v;->y:Lx3/f;

    sget-object v1, Lx3/f;->c:Lx3/f;

    invoke-static {p1, v1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    goto :goto_9

    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    iget-object p1, p0, Lx3/v;->t:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz p1, :cond_13

    iget-object p1, p0, Lx3/v;->z:Landroidx/activity/result/d;

    if-eqz p1, :cond_12

    iget-object p1, p0, Lx3/v;->u:Ljavax/net/ssl/X509TrustManager;

    if-eqz p1, :cond_11

    :goto_9
    return-void

    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "x509TrustManager == null"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "certificateChainCleaner == null"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_13
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "sslSocketFactory == null"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_14
    const-string p1, "Null network interceptor: "

    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lx3/v;->i:Ljava/util/List;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_15
    const-string p1, "Null interceptor: "

    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v0, p0, Lx3/v;->h:Ljava/util/List;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 1

    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
