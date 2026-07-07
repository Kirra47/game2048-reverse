.class public final Le4/g;
.super La4/a;
.source ""


# instance fields
.field public final synthetic e:Le4/f$d;

.field public final synthetic f:Ls3/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f$d;Ls3/e;ZLe4/s;Ls3/d;Ls3/e;)V
    .locals 0

    iput-object p5, p0, Le4/g;->e:Le4/f$d;

    iput-object p6, p0, Le4/g;->f:Ls3/e;

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 3

    iget-object v0, p0, Le4/g;->e:Le4/f$d;

    iget-object v0, v0, Le4/f$d;->g:Le4/f;

    .line 1
    iget-object v1, v0, Le4/f;->g:Le4/f$c;

    .line 2
    iget-object v2, p0, Le4/g;->f:Ls3/e;

    iget-object v2, v2, Ls3/e;->f:Ljava/lang/Object;

    check-cast v2, Le4/s;

    invoke-virtual {v1, v0, v2}, Le4/f$c;->a(Le4/f;Le4/s;)V

    const-wide/16 v0, -0x1

    return-wide v0
.end method
