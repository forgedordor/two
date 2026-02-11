package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drfl {
    public static final drfz a = new drfz();
    public final drfz b;
    public final drgd c;
    private final drfk d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drfl(String str, drfz drfzVar, int i) {
        drgd drgdVar = new drgd(str);
        drfk drfkVar = new drfk(i);
        this.c = drgdVar;
        this.b = drfzVar;
        this.d = drfkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final int a() {
        return ((Integer) ((ejwt) this.d.a).a).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof drfl) {
            drfl drflVar = (drfl) obj;
            if (this.c.equals(drflVar.c) && this.b.equals(drflVar.b) && this.d.equals(drflVar.d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return rvk.f(this.c, rvk.f(this.b, this.d.hashCode()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        drfk drfkVar = this.d;
        drfz drfzVar = this.b;
        return "FifeModel{fifeUrl='" + this.c.toString() + "', fifeUrlOptions='" + drfzVar.toString() + "', accountInfo='" + drfkVar.toString() + "'}";
    }
}
