.class public final Lc4/g;
.super Lx3/a0;
.source ""


# instance fields
.field public final f:Ljava/lang/String;

.field public final g:J

.field public final h:Lj4/g;


# direct methods
.method public constructor <init>(Ljava/lang/String;JLj4/g;)V
    .locals 0

    invoke-direct {p0}, Lx3/a0;-><init>()V

    iput-object p1, p0, Lc4/g;->f:Ljava/lang/String;

    iput-wide p2, p0, Lc4/g;->g:J

    iput-object p4, p0, Lc4/g;->h:Lj4/g;

    return-void
.end method


# virtual methods
.method public A()Lx3/u;
    .locals 3

    iget-object v0, p0, Lc4/g;->f:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v2, Lx3/u;->e:Lx3/u;

    .line 1
    :try_start_0
    invoke-static {v0}, Lx3/u;->a(Ljava/lang/String;)Lx3/u;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-object v1
.end method

.method public B()Lj4/g;
    .locals 1

    iget-object v0, p0, Lc4/g;->h:Lj4/g;

    return-object v0
.end method

.method public z()J
    .locals 2

    iget-wide v0, p0, Lc4/g;->g:J

    return-wide v0
.end method
