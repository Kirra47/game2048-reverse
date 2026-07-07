.class public final Lh1/d$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh1/n<",
        "Ljava/lang/String;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lh1/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/d$a<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lh1/d$c$a;

    invoke-direct {v0, p0}, Lh1/d$c$a;-><init>(Lh1/d$c;)V

    iput-object v0, p0, Lh1/d$c;->a:Lh1/d$a;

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
            "Ljava/lang/String;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    new-instance p1, Lh1/d;

    iget-object v0, p0, Lh1/d$c;->a:Lh1/d$a;

    invoke-direct {p1, v0}, Lh1/d;-><init>(Lh1/d$a;)V

    return-object p1
.end method
