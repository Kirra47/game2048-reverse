.class public Ld1/s$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ly1/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ly1/a$b<",
        "Ld1/s<",
        "*>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ld1/s;

    invoke-direct {v0}, Ld1/s;-><init>()V

    return-object v0
.end method
