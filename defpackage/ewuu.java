package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewuu implements evst {
    CUSTOM_STORAGE_TYPE_UNKNOWN(0),
    CUSTOM_STORAGE_TYPE_PROTODATASTORE(1),
    CUSTOM_STORAGE_TYPE_GDD(2);

    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewuu(int i) {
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
