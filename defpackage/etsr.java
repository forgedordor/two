package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etsr {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (4 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (5 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (6 int)) ? ("UNRECOGNIZED") : ("PII_FORMAT_IGNORED")) : ("PII_FORMAT_FULL")) : ("PII_FORMAT_SHORT")) : ("PII_FORMAT_NONE")) : ("PII_FORMAT_UNDEFINED") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "UNRECOGNIZED" : "PII_FORMAT_IGNORED" : "PII_FORMAT_FULL" : "PII_FORMAT_SHORT" : "PII_FORMAT_NONE" : "PII_FORMAT_UNDEFINED";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i != 3) {
            return i != 4 ? 0 : 6;
        }
        return 5;
    }
}
