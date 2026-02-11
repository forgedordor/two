package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejuy extends ejuz {
    public static final ejvf a = new ejuy();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ejuy() {
        super("CharMatcher.javaIsoControl()");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final boolean c(char c) {
        if (c > 31) {
            return c >= 127 && c <= 159;
        }
        return true;
    }
}
