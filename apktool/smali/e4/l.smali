.class public final Le4/l;
.super La4/a;
.source ""


# instance fields
.field public final synthetic e:Le4/f;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f;)V
    .locals 0

    iput-object p5, p0, Le4/l;->e:Le4/f;

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 3

    iget-object v0, p0, Le4/l;->e:Le4/f;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-virtual {v0, v1, v2, v1}, Le4/f;->F(ZII)V

    const-wide/16 v0, -0x1

    return-wide v0
.end method
