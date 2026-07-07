.class public final Lf1/k$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ly1/a$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf1/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final f:Ljava/security/MessageDigest;

.field public final g:Ly1/d;


# direct methods
.method public constructor <init>(Ljava/security/MessageDigest;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Ly1/d$b;

    invoke-direct {v0}, Ly1/d$b;-><init>()V

    .line 2
    iput-object v0, p0, Lf1/k$b;->g:Ly1/d;

    iput-object p1, p0, Lf1/k$b;->f:Ljava/security/MessageDigest;

    return-void
.end method


# virtual methods
.method public g()Ly1/d;
    .locals 1

    iget-object v0, p0, Lf1/k$b;->g:Ly1/d;

    return-object v0
.end method
