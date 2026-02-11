package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum ebll {
    ABORTED("transaction aborted"),
    TRANSPORT_ERROR("transport error");

    public final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ebll(String str) {
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return this.c;
    }
}
