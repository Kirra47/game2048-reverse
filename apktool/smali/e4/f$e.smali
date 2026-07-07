.class public final Le4/f$e;
.super La4/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le4/f;->G(ILe4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e:Le4/f;

.field public final synthetic f:I

.field public final synthetic g:Le4/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f;ILe4/b;)V
    .locals 0

    iput-object p5, p0, Le4/f$e;->e:Le4/f;

    iput p6, p0, Le4/f$e;->f:I

    iput-object p7, p0, Le4/f$e;->g:Le4/b;

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 4

    :try_start_0
    iget-object v0, p0, Le4/f$e;->e:Le4/f;

    iget v1, p0, Le4/f$e;->f:I

    iget-object v2, p0, Le4/f$e;->g:Le4/b;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "statusCode"

    .line 1
    invoke-static {v2, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Le4/f;->E:Le4/p;

    invoke-virtual {v0, v1, v2}, Le4/p;->E(ILe4/b;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 2
    iget-object v1, p0, Le4/f$e;->e:Le4/f;

    .line 3
    sget-object v2, Le4/b;->h:Le4/b;

    invoke-virtual {v1, v2, v2, v0}, Le4/f;->y(Le4/b;Le4/b;Ljava/io/IOException;)V

    :goto_0
    const-wide/16 v0, -0x1

    return-wide v0
.end method
