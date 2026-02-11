package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evvr extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evvr() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evtj a() {
        return new evtj(getMessage());
    }
}
