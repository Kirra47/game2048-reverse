.class public final Le4/f$c$a;
.super Le4/f$c;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/f$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Le4/f$c;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Le4/o;)V
    .locals 2

    const-string v0, "stream"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Le4/b;->k:Le4/b;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Le4/o;->c(Le4/b;Ljava/io/IOException;)V

    return-void
.end method
