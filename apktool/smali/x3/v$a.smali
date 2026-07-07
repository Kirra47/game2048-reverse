.class public final Lx3/v$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx3/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Lx3/m;

.field public b:Ld/r;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/t;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/t;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lx3/o$b;

.field public f:Z

.field public g:Lx3/b;

.field public h:Z

.field public i:Z

.field public j:Lx3/l;

.field public k:Lx3/n;

.field public l:Lx3/b;

.field public m:Ljavax/net/SocketFactory;

.field public n:Ljavax/net/ssl/SSLSocketFactory;

.field public o:Ljavax/net/ssl/X509TrustManager;

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx3/j;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lx3/w;",
            ">;"
        }
    .end annotation
.end field

.field public r:Ljavax/net/ssl/HostnameVerifier;

.field public s:Lx3/f;

.field public t:Landroidx/activity/result/d;

.field public u:I

.field public v:I

.field public w:I

.field public x:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lx3/m;

    invoke-direct {v0}, Lx3/m;-><init>()V

    iput-object v0, p0, Lx3/v$a;->a:Lx3/m;

    new-instance v0, Ld/r;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Ld/r;-><init>(I)V

    iput-object v0, p0, Lx3/v$a;->b:Ld/r;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lx3/v$a;->c:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lx3/v$a;->d:Ljava/util/List;

    sget-object v0, Lx3/o;->a:Lx3/o;

    sget-object v1, Ly3/c;->a:[B

    .line 1
    new-instance v1, Ly3/a;

    invoke-direct {v1, v0}, Ly3/a;-><init>(Lx3/o;)V

    .line 2
    iput-object v1, p0, Lx3/v$a;->e:Lx3/o$b;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lx3/v$a;->f:Z

    sget-object v1, Lx3/b;->c:Lx3/b;

    iput-object v1, p0, Lx3/v$a;->g:Lx3/b;

    iput-boolean v0, p0, Lx3/v$a;->h:Z

    iput-boolean v0, p0, Lx3/v$a;->i:Z

    sget-object v0, Lx3/l;->d:Lx3/l;

    iput-object v0, p0, Lx3/v$a;->j:Lx3/l;

    sget-object v0, Lx3/n;->e:Lx3/n;

    iput-object v0, p0, Lx3/v$a;->k:Lx3/n;

    iput-object v1, p0, Lx3/v$a;->l:Lx3/b;

    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    move-result-object v0

    const-string v1, "SocketFactory.getDefault()"

    invoke-static {v0, v1}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lx3/v$a;->m:Ljavax/net/SocketFactory;

    sget-object v0, Lx3/v;->G:Lx3/v$b;

    .line 3
    sget-object v0, Lx3/v;->F:Ljava/util/List;

    .line 4
    iput-object v0, p0, Lx3/v$a;->p:Ljava/util/List;

    .line 5
    sget-object v0, Lx3/v;->E:Ljava/util/List;

    .line 6
    iput-object v0, p0, Lx3/v$a;->q:Ljava/util/List;

    sget-object v0, Li4/c;->a:Li4/c;

    iput-object v0, p0, Lx3/v$a;->r:Ljavax/net/ssl/HostnameVerifier;

    sget-object v0, Lx3/f;->c:Lx3/f;

    iput-object v0, p0, Lx3/v$a;->s:Lx3/f;

    const/16 v0, 0x2710

    iput v0, p0, Lx3/v$a;->u:I

    iput v0, p0, Lx3/v$a;->v:I

    iput v0, p0, Lx3/v$a;->w:I

    const-wide/16 v0, 0x400

    iput-wide v0, p0, Lx3/v$a;->x:J

    return-void
.end method
