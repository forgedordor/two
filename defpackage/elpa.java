package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elpa implements evst {
    UNKNOWN_SATELLITE_TYPE(0),
    QUESTIONNAIRE(1),
    SOS_MESSAGE(2),
    END_OF_EMERGENCY(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elpa(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static elpa b(int i) {
        if (i == 0) {
            return UNKNOWN_SATELLITE_TYPE;
        }
        if (i == 1) {
            return QUESTIONNAIRE;
        }
        if (i == 2) {
            return SOS_MESSAGE;
        }
        if (i != 3) {
            return null;
        }
        return END_OF_EMERGENCY;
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
