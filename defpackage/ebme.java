package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebme {
    public String a;
    public int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebme() {
        this.b = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(String str) {
        return str.charAt(0) == '[' && str.charAt(str.length() + (-1)) == ']';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof ebme)) {
            return ejwh.a(this.a, ((ebme) obj).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ebme(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null host name");
        }
        this.a = str;
        this.b = str.indexOf(58) != -1 ? 3 : 2;
    }
}
