.class public Li1/a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh1/n<",
        "Lh1/f;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lh1/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/l<",
            "Lh1/f;",
            "Lh1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lh1/l;

    const-wide/16 v1, 0x1f4

    invoke-direct {v0, v1, v2}, Lh1/l;-><init>(J)V

    iput-object v0, p0, Li1/a$a;->a:Lh1/l;

    return-void
.end method


# virtual methods
.method public b(Lh1/q;)Lh1/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/q;",
            ")",
            "Lh1/m<",
            "Lh1/f;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    new-instance p1, Li1/a;

    iget-object v0, p0, Li1/a$a;->a:Lh1/l;

    invoke-direct {p1, v0}, Li1/a;-><init>(Lh1/l;)V

    return-object p1
.end method
