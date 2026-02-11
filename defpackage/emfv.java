package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emfv implements evst {
    UNKNOWN_CONTENT_TYPE(0),
    TEXT(1),
    ATTACHMENT(2),
    READ_RECEIPT(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emfv(int i) {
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
