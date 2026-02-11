package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum enbj implements evst {
    MLS_EXTENSION_ERROR_UNKNOWN(0),
    MLS_EXTENSION_ERROR_EXTENSION_SERIALIZATION_ERROR(1),
    MLS_EXTENSION_ERROR_EXTENSION_DESERIALIZATION_ERROR(2),
    MLS_EXTENSION_ERROR_EXTENSION_INCORRECT_TYPE(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    enbj(int i) {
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
