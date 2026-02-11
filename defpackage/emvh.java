package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emvh implements evst {
    FORKING_REASON_UNSPECIFIED(0),
    SELF_NOT_RCS_CAPABLE(1),
    RECIPIENT_NOT_RCS_CAPABLE(2),
    OTHER_FORKING_REASON(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emvh(int i) {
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
