package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public enum cpyo implements evst {
    CMS_FEATURE_UNDEFINED(0),
    CMS_FEATURE_MULTI_DEVICE(1),
    CMS_FEATURE_BACKUP_AND_RESTORE(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cpyo(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cpyo b(int i) {
        if (i == 0) {
            return CMS_FEATURE_UNDEFINED;
        }
        if (i == 1) {
            return CMS_FEATURE_MULTI_DEVICE;
        }
        if (i != 2) {
            return null;
        }
        return CMS_FEATURE_BACKUP_AND_RESTORE;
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
