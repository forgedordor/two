package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebos extends ebnk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebos() {
        super("To");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebnk, defpackage.ebob
    public final String a() {
        eblv eblvVar = this.a;
        int i = eblvVar.c;
        String strC = eblvVar.c();
        int i2 = this.a.c;
        String strConcat = (i != 1 ? "<" : "").concat(strC);
        if (i2 != 1) {
            strConcat = strConcat.concat(">");
        }
        if (this.e.h()) {
            return strConcat;
        }
        return strConcat + ";" + this.e.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.e.i("tag");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebnk, defpackage.ebog, defpackage.ebob
    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj.getClass().equals(getClass())) {
            return super.equals(obj);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str) {
        k("tag", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebnk, defpackage.ebog, defpackage.ebob
    public final int hashCode() {
        return 89076;
    }
}
