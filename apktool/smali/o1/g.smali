.class public Lo1/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La1/k<",
        "Ljava/io/InputStream;",
        "Lo1/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "La1/f;",
            ">;"
        }
    .end annotation
.end field

.field public final b:La1/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/k<",
            "Ljava/nio/ByteBuffer;",
            "Lo1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Le1/b;


# direct methods
.method public constructor <init>(Ljava/util/List;La1/k;Le1/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "La1/f;",
            ">;",
            "La1/k<",
            "Ljava/nio/ByteBuffer;",
            "Lo1/c;",
            ">;",
            "Le1/b;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/g;->a:Ljava/util/List;

    iput-object p2, p0, Lo1/g;->b:La1/k;

    iput-object p3, p0, Lo1/g;->c:Le1/b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Ld1/t;
    .locals 5

    check-cast p1, Ljava/io/InputStream;

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x4000

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    const/4 v2, 0x0

    :try_start_0
    new-array v1, v1, [B

    :goto_0
    invoke-virtual {p1, v1}, Ljava/io/InputStream;->read([B)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_0

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v4, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    goto :goto_1

    :catch_0
    move-exception p1

    const/4 v0, 0x5

    const-string v1, "StreamGifDecoder"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "Error reading data from stream"

    invoke-static {v1, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    move-object p1, v2

    :goto_1
    if-nez p1, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p1

    iget-object v0, p0, Lo1/g;->b:La1/k;

    invoke-interface {v0, p1, p2, p3, p4}, La1/k;->a(Ljava/lang/Object;IILa1/j;)Ld1/t;

    move-result-object v2

    :goto_2
    return-object v2
.end method

.method public b(Ljava/lang/Object;La1/j;)Z
    .locals 1

    check-cast p1, Ljava/io/InputStream;

    .line 1
    sget-object v0, Lo1/f;->b:La1/i;

    invoke-virtual {p2, v0}, La1/j;->c(La1/i;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_0

    iget-object p2, p0, Lo1/g;->a:Ljava/util/List;

    iget-object v0, p0, Lo1/g;->c:Le1/b;

    invoke-static {p2, p1, v0}, La1/g;->b(Ljava/util/List;Ljava/io/InputStream;Le1/b;)La1/f$a;

    move-result-object p1

    sget-object p2, La1/f$a;->g:La1/f$a;

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
