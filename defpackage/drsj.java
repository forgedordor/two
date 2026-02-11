package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drsj {
    public static final drsj a = new drsj();
    public static final drsj b = new drsj(null);
    public final Integer c = null;
    public final boolean d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private drsj() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this.c != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        drsj drsjVar = (drsj) obj;
        return ejwh.a(this.c, drsjVar.c) && this.d == drsjVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Integer num = this.c;
        if (num == null) {
            return Integer.MIN_VALUE;
        }
        int i = true != this.d ? 0 : Integer.MIN_VALUE;
        num.intValue();
        return Integer.MAX_VALUE ^ i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        if (equals(a)) {
            return "Disabled";
        }
        ejwf ejwfVarB = ejwg.b(this);
        ejwfVarB.b("metaVersion", this.c);
        ejwfVarB.h("replaceAll", this.d);
        return ejwfVarB.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public drsj(byte[] bArr) {
    }
}
