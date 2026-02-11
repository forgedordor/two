package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum aasn {
    DIGIT(0),
    URL(1),
    EMAIL(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    aasn(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aasn a(int i) {
        for (aasn aasnVar : values()) {
            if (aasnVar.d == i) {
                return aasnVar;
            }
        }
        throw new IllegalArgumentException();
    }
}
