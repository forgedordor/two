package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum eyfu implements evst {
    UNKNOWN(0),
    SUCCESS(1),
    FAILED_TO_DECRYPT(2),
    NOT_INTENDED_RECIPIENT(3),
    READ(4);

    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eyfu(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eyfu b(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i == 2) {
            return FAILED_TO_DECRYPT;
        }
        if (i == 3) {
            return NOT_INTENDED_RECIPIENT;
        }
        if (i != 4) {
            return null;
        }
        return READ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
