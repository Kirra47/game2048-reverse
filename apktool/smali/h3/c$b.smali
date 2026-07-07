.class public final Lh3/c$b;
.super Ls3/c;
.source ""

# interfaces
.implements Lr3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls3/c;",
        "Lr3/a<",
        "Lf3/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final g:Lh3/c$b;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lh3/c$b;

    invoke-direct {v0}, Lh3/c$b;-><init>()V

    sput-object v0, Lh3/c$b;->g:Lh3/c$b;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ls3/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public b()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lf3/b$a;->b:Lf3/b$a;

    .line 2
    sget-object v0, Lf3/b$a;->a:Lf3/b;

    return-object v0
.end method
