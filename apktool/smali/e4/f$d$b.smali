.class public final Le4/f$d$b;
.super La4/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le4/f$d;->h(ZII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e:Le4/f$d;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLe4/f$d;II)V
    .locals 0

    iput-object p5, p0, Le4/f$d$b;->e:Le4/f$d;

    iput p6, p0, Le4/f$d$b;->f:I

    iput p7, p0, Le4/f$d$b;->g:I

    invoke-direct {p0, p3, p4}, La4/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 4

    iget-object v0, p0, Le4/f$d$b;->e:Le4/f$d;

    iget-object v0, v0, Le4/f$d;->g:Le4/f;

    iget v1, p0, Le4/f$d$b;->f:I

    iget v2, p0, Le4/f$d$b;->g:I

    const/4 v3, 0x1

    invoke-virtual {v0, v3, v1, v2}, Le4/f;->F(ZII)V

    const-wide/16 v0, -0x1

    return-wide v0
.end method
