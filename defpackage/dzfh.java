package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzfh {
    public final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzfh(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dzfh a(dzfh dzfhVar, dzfh dzfhVar2) {
        return new dzfh(String.valueOf(dzfhVar.a).concat(String.valueOf(dzfhVar2.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dzfh b(Class cls) {
        return !ejwk.c(null) ? new dzfh("null".concat(String.valueOf(cls.getSimpleName()))) : new dzfh(cls.getSimpleName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dzfh c(String str, Enum r2) {
        return !ejwk.c(str) ? new dzfh(str.concat(String.valueOf(r2.name()))) : new dzfh(r2.name());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(dzfh dzfhVar) {
        if (dzfhVar == null) {
            return null;
        }
        return dzfhVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dzfh) {
            return this.a.equals(((dzfh) obj).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a;
    }
}
