package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgiq extends fgmg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    @Override // defpackage.fgmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fgmk a(fgml fgmlVar, fgil fgilVar) {
        fgir fgirVar;
        fgin fginVar = (fgin) fgmlVar;
        if (fginVar.g < 4) {
            fgly fglyVar = fginVar.c;
            int i = fginVar.f;
            CharSequence charSequence = fglyVar.a;
            if (charSequence.charAt(i) == '#') {
                fgme fgmeVarG = fgme.g(fglz.c(fglyVar.a(i, charSequence.length())));
                int iC = fgmeVarG.c('#');
                if (iC == 0 || iC > 6) {
                    fgirVar = null;
                    if (fgirVar != null) {
                        fgig fgigVar = new fgig(fgirVar);
                        fgigVar.b = charSequence.length();
                        return fgigVar;
                    }
                } else {
                    if (fgmeVarG.j()) {
                        char cA = fgmeVarG.a();
                        if (cA == ' ' || cA == '\t') {
                            fgmeVarG.d();
                            fgmd fgmdVarF = fgmeVarG.f();
                            fgmd fgmdVarF2 = fgmdVarF;
                            loop0: while (true) {
                                boolean z = true;
                                while (fgmeVarG.j()) {
                                    char cA2 = fgmeVarG.a();
                                    if (cA2 == '\t' || cA2 == ' ') {
                                        fgmeVarG.h();
                                    } else {
                                        if (cA2 != '#') {
                                            fgmeVarG.h();
                                            fgmdVarF2 = fgmeVarG.f();
                                        } else if (z) {
                                            fgmeVarG.c('#');
                                            int iD = fgmeVarG.d();
                                            if (fgmeVarG.j()) {
                                                fgmdVarF2 = fgmeVarG.f();
                                            }
                                            if (iD > 0) {
                                                break;
                                            }
                                        } else {
                                            fgmeVarG.h();
                                            fgmdVarF2 = fgmeVarG.f();
                                        }
                                        z = false;
                                    }
                                }
                                break loop0;
                            }
                            fglz fglzVarE = fgmeVarG.e(fgmdVarF, fgmdVarF2);
                            fgirVar = fglzVarE.a().isEmpty() ? new fgir(new fglz()) : new fgir(fglzVarE);
                        }
                    } else {
                        fgirVar = new fgir(new fglz());
                    }
                    if (fgirVar != null) {
                    }
                }
            }
            char cCharAt = charSequence.charAt(i);
            if (cCharAt == '-' ? fgir.i(charSequence, i + 1, '-') : !(cCharAt != '=' || !fgir.i(charSequence, i + 1, '='))) {
                fglz fglzVarA = fgilVar.a();
                if (!fglzVarA.e()) {
                    fgig fgigVar2 = new fgig(new fgir(fglzVarA));
                    fgigVar2.b = charSequence.length();
                    fgigVar2.a();
                    return fgigVar2;
                }
            }
        }
        return null;
    }
}
