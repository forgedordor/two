package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum azva implements evst {
    BACKUP_FEATURE_UNDEFINED(0),
    BACKUP_FEATURE_TEST(1),
    BACKUP_FEATURE_D2D(2),
    BACKUP_FEATURE_BACKUP_MANAGER(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    azva(int i) {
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
