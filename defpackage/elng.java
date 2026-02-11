package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elng implements evst {
    UNKNOWN_CLOUD_SYNC_STATUS(0),
    NOT_ENABLED(1),
    ENABLED(2),
    IN_INITIAL_SYNC(3),
    FI_ENABLED(4),
    FI_INITIAL_SYNC_IN_PROGRESS(5),
    BNR_ENABLED(6),
    BNR_INITIAL_SYNC_IN_PROGRESS(7);

    public final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elng(int i) {
        this.i = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.i);
    }
}
