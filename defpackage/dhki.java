package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public enum dhki {
    UNKNOWN("UNKNOWN"),
    SINGLE_REG("SINGLE_REG"),
    DUAL_REG("DUAL_REG");

    public final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    dhki(String str) {
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dhki a(int i) {
        return i == 2 ? SINGLE_REG : i == 1 ? DUAL_REG : UNKNOWN;
    }
}
