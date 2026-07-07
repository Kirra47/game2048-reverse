.class public interface abstract Lx3/b;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final c:Lx3/b;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lv2/e;

    invoke-direct {v0}, Lv2/e;-><init>()V

    sput-object v0, Lx3/b;->c:Lx3/b;

    const/4 v0, 0x1

    and-int/2addr v0, v0

    if-eqz v0, :cond_0

    .line 1
    sget-object v0, Lx3/n;->e:Lx3/n;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "defaultDns"

    .line 2
    invoke-static {v0, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public abstract a(Lx3/b0;Lx3/y;)Lx3/x;
.end method
