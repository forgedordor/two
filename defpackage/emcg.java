package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum emcg implements evst {
    UNKNOWN(0),
    FI_MULTI_DEVICE(1),
    BACKUP_AND_RESTORE(2),
    MULTI_DEVICE(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    emcg(int i) {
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
