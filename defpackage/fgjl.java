package defpackage;

import com.android.vcard.VCardConstants;
import j$.util.DesugarCollections;
import j$.util.Map;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgjl extends fgmf {
    private final fglj b = new fglj();
    public final fgjf a = new fgjf();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmi
    public final fgkk b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmi
    public final fgmh c(fgml fgmlVar) {
        fgin fginVar = (fgin) fgmlVar;
        if (fginVar.h) {
            return null;
        }
        return new fgid(fginVar.d, -1, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ca A[SYNTHETIC] */
    @Override // defpackage.fgmf, defpackage.fgmi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(fgly fglyVar) {
        fgjf fgjfVar = this.a;
        List list = fgjfVar.a;
        list.add(fglyVar);
        if (fgjfVar.h == 6) {
            return;
        }
        fgme fgmeVarG = fgme.g(fglz.c(fglyVar));
        while (fgmeVarG.j()) {
            int i = fgjfVar.h;
            int i2 = i - 1;
            if (i == 0) {
                throw null;
            }
            if (i2 == 0) {
                fgjfVar.c();
                fgmeVarG.d();
                if (!fgmeVarG.k('[')) {
                    fgjfVar.h = 6;
                    fgjfVar.c();
                    return;
                } else {
                    fgjfVar.h = 2;
                    fgjfVar.c = new StringBuilder();
                    if (!fgmeVarG.j()) {
                        fgjfVar.c.append('\n');
                    }
                }
            } else {
                if (i2 == 1) {
                    fgmd fgmdVarF = fgmeVarG.f();
                    if (fgkh.b(fgmeVarG)) {
                        fgjfVar.c.append(fgmeVarG.e(fgmdVarF, fgmeVarG.f()).a());
                        if (!fgmeVarG.j()) {
                            fgjfVar.c.append('\n');
                        } else if (fgmeVarG.k(']') && fgmeVarG.k(':') && fgjfVar.c.length() <= 999 && !fgkf.a(fgjfVar.c.toString()).isEmpty()) {
                            fgjfVar.h = 3;
                            fgmeVarG.d();
                        }
                    }
                    fgjfVar.h = 6;
                    fgjfVar.c();
                    return;
                }
                if (i2 == 2) {
                    fgmeVarG.d();
                    fgmd fgmdVarF2 = fgmeVarG.f();
                    if (fgkh.a(fgmeVarG)) {
                        String strA = fgmeVarG.e(fgmdVarF2, fgmeVarG.f()).a();
                        if (strA.startsWith("<")) {
                            strA = strA.substring(1, strA.length() - 1);
                        }
                        fgjfVar.d = strA;
                        int iD = fgmeVarG.d();
                        if (!fgmeVarG.j()) {
                            fgjfVar.g = true;
                            list.clear();
                        } else if (iD == 0) {
                        }
                        fgjfVar.h = 4;
                    }
                    fgjfVar.h = 6;
                    fgjfVar.c();
                    return;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("Unknown parsing state: ".concat(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "PARAGRAPH" : VCardConstants.PROPERTY_TITLE : "START_TITLE" : "DESTINATION" : VCardConstants.PROPERTY_LABEL : "START_DEFINITION"));
                    }
                    fgmd fgmdVarF3 = fgmeVarG.f();
                    if (fgkh.c(fgmeVarG, fgjfVar.e)) {
                        fgjfVar.f.append(fgmeVarG.e(fgmdVarF3, fgmeVarG.f()).a());
                        if (fgmeVarG.j()) {
                            fgmeVarG.h();
                            fgmeVarG.d();
                            if (fgmeVarG.j()) {
                                fgjfVar.f = null;
                            } else {
                                fgjfVar.g = true;
                                list.clear();
                                fgjfVar.h = 1;
                            }
                        } else {
                            fgjfVar.f.append('\n');
                        }
                    } else {
                        fgjfVar.f = null;
                    }
                    fgjfVar.h = 6;
                    fgjfVar.c();
                    return;
                }
                fgmeVarG.d();
                if (fgmeVarG.j()) {
                    fgjfVar.e = (char) 0;
                    char cA = fgmeVarG.a();
                    if (cA == '\"' || cA == '\'') {
                        fgjfVar.e = cA;
                        if (fgjfVar.e == 0) {
                            fgjfVar.h = 5;
                            fgjfVar.f = new StringBuilder();
                            fgmeVarG.h();
                            if (!fgmeVarG.j()) {
                                fgjfVar.f.append('\n');
                            }
                        } else {
                            fgjfVar.h = 1;
                        }
                    } else {
                        if (cA == '(') {
                            cA = ')';
                            fgjfVar.e = cA;
                        }
                        if (fgjfVar.e == 0) {
                        }
                    }
                } else {
                    fgjfVar.h = 1;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmf, defpackage.fgmi
    public final void e(fglr fglrVar) {
        fglz fglzVarB = this.a.b();
        if (fglzVarB.e()) {
            return;
        }
        fglrVar.a(fglzVarB, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmf, defpackage.fgmi
    public final boolean f() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmf, defpackage.fgmi
    public final void l() {
        fgjf fgjfVar = this.a;
        for (fglb fglbVar : fgjfVar.a()) {
            fglj fgljVar = this.b;
            fglbVar.k();
            fglbVar.h = fgljVar.h;
            fgle fgleVar = fglbVar.h;
            if (fgleVar != null) {
                fgleVar.i = fglbVar;
            }
            fglbVar.i = fgljVar;
            fgljVar.h = fglbVar;
            fglbVar.e = fgljVar.e;
            if (fglbVar.h == null) {
                fglbVar.e.f = fglbVar;
            }
        }
        if (fgjfVar.b().e()) {
            this.b.k();
        } else {
            this.b.j(fgjfVar.b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgmf, defpackage.fgmi
    public final List m() {
        fgkq fgkqVar = new fgkq(fglb.class);
        for (fglb fglbVar : this.a.a()) {
            Map.EL.putIfAbsent(fgkqVar.b, fgkf.a(fglbVar.a), fglbVar);
        }
        Object[] objArr = {fgkqVar};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        obj.getClass();
        arrayList.add(obj);
        return DesugarCollections.unmodifiableList(arrayList);
    }
}
