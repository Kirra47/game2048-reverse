.class public final Lj4/a;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:[B


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    sget-object v0, Lj4/h;->j:Lj4/h$a;

    const-string v1, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    .line 1
    iget-object v1, v1, Lj4/h;->h:[B

    .line 2
    sput-object v1, Lj4/a;->a:[B

    const-string v1, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    return-void
.end method
