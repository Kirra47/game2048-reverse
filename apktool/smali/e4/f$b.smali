.class public final Le4/f$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/net/Socket;

.field public b:Ljava/lang/String;

.field public c:Lj4/g;

.field public d:Lj4/f;

.field public e:Le4/f$c;

.field public f:Le4/r;

.field public g:I

.field public h:Z

.field public final i:La4/d;


# direct methods
.method public constructor <init>(ZLa4/d;)V
    .locals 1

    const-string v0, "taskRunner"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Le4/f$b;->h:Z

    iput-object p2, p0, Le4/f$b;->i:La4/d;

    sget-object p1, Le4/f$c;->a:Le4/f$c;

    iput-object p1, p0, Le4/f$b;->e:Le4/f$c;

    sget-object p1, Le4/r;->a:Le4/r;

    iput-object p1, p0, Le4/f$b;->f:Le4/r;

    return-void
.end method
