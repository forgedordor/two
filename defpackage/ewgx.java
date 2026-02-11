package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewgx implements evst {
    IMS_EXCEPTION_CODE_ERROR_UNSPECIFIED(0),
    IMS_EXCEPTION_CODE_ERROR_SERVICE_UNAVAILABLE(1),
    IMS_EXCEPTION_CODE_ERROR_UNSUPPORTED_OPERATION(2),
    IMS_EXCEPTION_CODE_ERROR_INVALID_SUBSCRIPTION(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewgx(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewgx b(int i) {
        if (i == 0) {
            return IMS_EXCEPTION_CODE_ERROR_UNSPECIFIED;
        }
        if (i == 1) {
            return IMS_EXCEPTION_CODE_ERROR_SERVICE_UNAVAILABLE;
        }
        if (i == 2) {
            return IMS_EXCEPTION_CODE_ERROR_UNSUPPORTED_OPERATION;
        }
        if (i != 3) {
            return null;
        }
        return IMS_EXCEPTION_CODE_ERROR_INVALID_SUBSCRIPTION;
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
