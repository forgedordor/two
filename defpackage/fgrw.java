package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
abstract class fgrw extends fgry {
    Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h() {
        if (G()) {
            return;
        }
        Object obj = this.a;
        fgrh fgrhVar = new fgrh();
        this.a = fgrhVar;
        if (obj != null) {
            fgrhVar.p(a(), (String) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    protected final boolean G() {
        return this.a instanceof fgrh;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public void g() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public int hP() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public String hR(String str) {
        h();
        return super.hR(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public String hS(String str) {
        return !G() ? a().equals(str) ? (String) this.a : "" : super.hS(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public String l() {
        return X() ? A().l() : "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String m() {
        return hS(a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(String str, String str2) {
        if (!G() && str.equals(a())) {
            this.a = str2;
            return;
        }
        h();
        fgsj fgsjVar = fgrz.b(this).c;
        String strTrim = str.trim();
        if (!fgsjVar.d) {
            strTrim = fgrb.a(strTrim);
        }
        fgrh fgrhVarV = v();
        int iB = fgrhVarV.b(strTrim);
        if (iB == -1) {
            fgrhVarV.i(strTrim, str2);
            return;
        }
        fgrhVarV.c[iB] = str2;
        if (fgrhVarV.b[iB].equals(strTrim)) {
            return;
        }
        fgrhVarV.b[iB] = strTrim;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public final List u() {
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    public final fgrh v() {
        h();
        return (fgrh) this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgry
    protected final /* bridge */ /* synthetic */ fgry z(fgry fgryVar) {
        fgrw fgrwVar = (fgrw) super.z(fgryVar);
        if (G()) {
            fgrwVar.a = ((fgrh) this.a).clone();
        }
        return fgrwVar;
    }

    @Override // defpackage.fgry
    protected final void F(String str) {
    }
}
