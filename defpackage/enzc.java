package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum enzc implements evst {
    UNKNOWN(0),
    RESTORE_WORKFLOW_OUT_OF_DATE(1),
    BACKUP_SCHEMA_OUT_OF_DATE(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    enzc(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.d);
    }
}
