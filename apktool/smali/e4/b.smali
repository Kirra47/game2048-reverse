.class public final enum Le4/b;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Le4/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum g:Le4/b;

.field public static final enum h:Le4/b;

.field public static final enum i:Le4/b;

.field public static final enum j:Le4/b;

.field public static final enum k:Le4/b;

.field public static final enum l:Le4/b;

.field public static final synthetic m:[Le4/b;


# instance fields
.field public final f:I


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    const/16 v0, 0xe

    new-array v0, v0, [Le4/b;

    new-instance v1, Le4/b;

    const-string v2, "NO_ERROR"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le4/b;->g:Le4/b;

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "PROTOCOL_ERROR"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le4/b;->h:Le4/b;

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "INTERNAL_ERROR"

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le4/b;->i:Le4/b;

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "FLOW_CONTROL_ERROR"

    const/4 v3, 0x3

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le4/b;->j:Le4/b;

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "SETTINGS_TIMEOUT"

    const/4 v3, 0x4

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "STREAM_CLOSED"

    const/4 v3, 0x5

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "FRAME_SIZE_ERROR"

    const/4 v3, 0x6

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "REFUSED_STREAM"

    const/4 v3, 0x7

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le4/b;->k:Le4/b;

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "CANCEL"

    const/16 v3, 0x8

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    sput-object v1, Le4/b;->l:Le4/b;

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "COMPRESSION_ERROR"

    const/16 v3, 0x9

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "CONNECT_ERROR"

    const/16 v3, 0xa

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "ENHANCE_YOUR_CALM"

    const/16 v3, 0xb

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "INADEQUATE_SECURITY"

    const/16 v3, 0xc

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    new-instance v1, Le4/b;

    const-string v2, "HTTP_1_1_REQUIRED"

    const/16 v3, 0xd

    invoke-direct {v1, v2, v3, v3}, Le4/b;-><init>(Ljava/lang/String;II)V

    aput-object v1, v0, v3

    sput-object v0, Le4/b;->m:[Le4/b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Le4/b;->f:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Le4/b;
    .locals 1

    const-class v0, Le4/b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Le4/b;

    return-object p0
.end method

.method public static values()[Le4/b;
    .locals 1

    sget-object v0, Le4/b;->m:[Le4/b;

    invoke-virtual {v0}, [Le4/b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Le4/b;

    return-object v0
.end method
