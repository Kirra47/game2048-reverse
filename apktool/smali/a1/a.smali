.class public final enum La1/a;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "La1/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum f:La1/a;

.field public static final enum g:La1/a;

.field public static final enum h:La1/a;

.field public static final enum i:La1/a;

.field public static final enum j:La1/a;

.field public static final synthetic k:[La1/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 11

    new-instance v0, La1/a;

    const-string v1, "LOCAL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, La1/a;-><init>(Ljava/lang/String;I)V

    sput-object v0, La1/a;->f:La1/a;

    new-instance v1, La1/a;

    const-string v3, "REMOTE"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, La1/a;-><init>(Ljava/lang/String;I)V

    sput-object v1, La1/a;->g:La1/a;

    new-instance v3, La1/a;

    const-string v5, "DATA_DISK_CACHE"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, La1/a;-><init>(Ljava/lang/String;I)V

    sput-object v3, La1/a;->h:La1/a;

    new-instance v5, La1/a;

    const-string v7, "RESOURCE_DISK_CACHE"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, La1/a;-><init>(Ljava/lang/String;I)V

    sput-object v5, La1/a;->i:La1/a;

    new-instance v7, La1/a;

    const-string v9, "MEMORY_CACHE"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, La1/a;-><init>(Ljava/lang/String;I)V

    sput-object v7, La1/a;->j:La1/a;

    const/4 v9, 0x5

    new-array v9, v9, [La1/a;

    aput-object v0, v9, v2

    aput-object v1, v9, v4

    aput-object v3, v9, v6

    aput-object v5, v9, v8

    aput-object v7, v9, v10

    sput-object v9, La1/a;->k:[La1/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)La1/a;
    .locals 1

    const-class v0, La1/a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, La1/a;

    return-object p0
.end method

.method public static values()[La1/a;
    .locals 1

    sget-object v0, La1/a;->k:[La1/a;

    invoke-virtual {v0}, [La1/a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [La1/a;

    return-object v0
.end method
