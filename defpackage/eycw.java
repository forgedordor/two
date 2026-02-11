package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum eycw {
    BAD_URL(false),
    CANCELED(false),
    REQUEST_BODY_READ_ERROR(false),
    CONNECTION_ERROR(true),
    SERVER_ERROR(true),
    UNKNOWN(false);

    public final boolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eycw(boolean z) {
        this.g = z;
    }
}
