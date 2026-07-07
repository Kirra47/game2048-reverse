.class public abstract Le4/f$c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation


# static fields
.field public static final a:Le4/f$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Le4/f$c$a;

    invoke-direct {v0}, Le4/f$c$a;-><init>()V

    sput-object v0, Le4/f$c;->a:Le4/f$c;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Le4/f;Le4/s;)V
    .locals 1

    const-string v0, "connection"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "settings"

    invoke-static {p2, p1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public abstract b(Le4/o;)V
.end method
