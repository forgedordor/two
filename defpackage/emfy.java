package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emfy implements evst {
    UNKNOWN_MESSAGE_TYPE(0),
    BASIC_MESSAGE(1),
    REACTION(2),
    REPLY(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emfy(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
