package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public enum dhly {
    OPEN("open"),
    CLOSED("closed");

    public final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    dhly(String str) {
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dhly a(String str) {
        dhly[] dhlyVarArrValues = values();
        for (int i = 0; i < dhlyVarArrValues.length; i++) {
            if (dhlyVarArrValues[i].c.equalsIgnoreCase(str)) {
                return dhlyVarArrValues[i];
            }
        }
        return null;
    }
}
