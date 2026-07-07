.class public abstract Lx3/o;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx3/o$b;
    }
.end annotation


# static fields
.field public static final a:Lx3/o;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lx3/o$a;

    invoke-direct {v0}, Lx3/o$a;-><init>()V

    sput-object v0, Lx3/o;->a:Lx3/o;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lx3/d;Lx3/i;)V
    .locals 0

    const-string p2, "call"

    invoke-static {p1, p2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public b(Lx3/d;Ljava/io/IOException;)V
    .locals 0

    const-string p2, "call"

    invoke-static {p1, p2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public c(Lx3/d;Ljava/io/IOException;)V
    .locals 0

    const-string p2, "call"

    invoke-static {p1, p2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
