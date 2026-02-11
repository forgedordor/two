package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eaan {
    public static final eaan a = new eaan(ekoo.c);
    public final ekik b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaan(ekik ekikVar) {
        this.b = ekikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof eaan) {
            return this.b.equals(((eaan) obj).b);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ekpg.a(this.b);
    }
}
