package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewwt implements evst {
    RCS_TRANSPORT_TYPE_UNKNOWN(0),
    RCS_TRANSPORT_TYPE_DUAL_REGISTRATION(1),
    RCS_TRANSPORT_TYPE_SINGLE_REGISTRATION(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewwt(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewwt b(int i) {
        if (i == 0) {
            return RCS_TRANSPORT_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return RCS_TRANSPORT_TYPE_DUAL_REGISTRATION;
        }
        if (i != 2) {
            return null;
        }
        return RCS_TRANSPORT_TYPE_SINGLE_REGISTRATION;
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
