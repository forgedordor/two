package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public enum bit {
    RELEASED(false),
    RELEASING(true),
    CLOSED(false),
    PENDING_OPEN(false),
    CLOSING(true),
    OPENING(true),
    OPEN(true),
    CONFIGURED(true);

    public final boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    bit(boolean z) {
        this.i = z;
    }
}
