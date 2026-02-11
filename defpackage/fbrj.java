package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum fbrj {
    UNARY,
    CLIENT_STREAMING,
    SERVER_STREAMING,
    BIDI_STREAMING,
    UNKNOWN;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this == UNARY || this == SERVER_STREAMING;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return this == UNARY || this == CLIENT_STREAMING;
    }
}
