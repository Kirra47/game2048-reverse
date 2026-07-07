.class public final Le4/f$d$a;
.super La4/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le4/f$d;->a(ZIILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e:Le4/o;

.field public final synthetic f:Le4/f$d;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/o;Le4/f$d;Le4/o;ILjava/util/List;Z)V
    .locals 0

    iput-object p5, p0, Le4/f$d$a;->e:Le4/o;

    iput-object p6, p0, Le4/f$d$a;->f:Le4/f$d;

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 4

    :try_start_0
    iget-object v0, p0, Le4/f$d$a;->f:Le4/f$d;

    iget-object v0, v0, Le4/f$d;->g:Le4/f;

    .line 1
    iget-object v0, v0, Le4/f;->g:Le4/f$c;

    .line 2
    iget-object v1, p0, Le4/f$d$a;->e:Le4/o;

    invoke-virtual {v0, v1}, Le4/f$c;->b(Le4/o;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    sget-object v1, Lf4/h;->c:Lf4/h$a;

    .line 3
    sget-object v1, Lf4/h;->a:Lf4/h;

    const-string v2, "Http2Connection.Listener failure for "

    .line 4
    invoke-static {v2}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Le4/f$d$a;->f:Le4/f$d;

    iget-object v3, v3, Le4/f$d;->g:Le4/f;

    .line 5
    iget-object v3, v3, Le4/f;->i:Ljava/lang/String;

    .line 6
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x4

    invoke-virtual {v1, v2, v3, v0}, Lf4/h;->i(Ljava/lang/String;ILjava/lang/Throwable;)V

    :try_start_1
    iget-object v1, p0, Le4/f$d$a;->e:Le4/o;

    sget-object v2, Le4/b;->h:Le4/b;

    invoke-virtual {v1, v2, v0}, Le4/o;->c(Le4/b;Ljava/io/IOException;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :goto_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method
