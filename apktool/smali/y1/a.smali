.class public final Ly1/a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly1/a$c;,
        Ly1/a$d;,
        Ly1/a$e;,
        Ly1/a$b;
    }
.end annotation


# static fields
.field public static final a:Ly1/a$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly1/a$e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ly1/a$a;

    invoke-direct {v0}, Ly1/a$a;-><init>()V

    sput-object v0, Ly1/a;->a:Ly1/a$e;

    return-void
.end method

.method public static a(ILy1/a$b;)Lf0/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ly1/a$d;",
            ">(I",
            "Ly1/a$b<",
            "TT;>;)",
            "Lf0/c<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Lp/e;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lp/e;-><init>(II)V

    .line 1
    sget-object p0, Ly1/a;->a:Ly1/a$e;

    .line 2
    new-instance v1, Ly1/a$c;

    invoke-direct {v1, v0, p1, p0}, Ly1/a$c;-><init>(Lf0/c;Ly1/a$b;Ly1/a$e;)V

    return-object v1
.end method
