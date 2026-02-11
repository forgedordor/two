package defpackage;

import android.accounts.Account;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edzg implements fdat {
    final /* synthetic */ edzh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edzg(edzh edzhVar) {
        this.a = edzhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        edxi edxiVar;
        edvs edvsVar;
        edvs edvsVar2;
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            hmlVar.v(755560772);
            edzh edzhVar = this.a;
            if (edzhVar.k().b()) {
                edxi edxiVar2 = edzhVar.g;
                if (edxiVar2 == null) {
                    fdbq.c("viewModel");
                    edxiVar2 = null;
                }
                if (edxiVar2.e.a() instanceof edwv) {
                }
                hmlVar.o();
                exwb exwbVar = edzhVar.c;
                String str = edzhVar.d;
                gun gunVar = edzhVar.b;
                Account account = edzhVar.a;
                edxiVar = edzhVar.g;
                if (edxiVar == null) {
                }
                dswt dswtVarC = edzhVar.c();
                edvsVar = edzhVar.i;
                if (edvsVar != null) {
                }
                eeax.g(exwbVar, str, gunVar, account, edxiVar, dswtVarC, edvsVar2, null, hmlVar, 32768);
            } else {
                Account account2 = edzhVar.a;
                hmlVar.v(5004770);
                boolean zF = hmlVar.F(edzhVar);
                Object objF = hmlVar.f();
                if (zF || objF == hmk.a) {
                    objF = new edzf(edzhVar, null);
                    hmlVar.y(objF);
                }
                hmlVar.o();
                hob.g(account2, (fdat) objF, hmlVar);
                hmlVar.o();
                exwb exwbVar2 = edzhVar.c;
                String str2 = edzhVar.d;
                gun gunVar2 = edzhVar.b;
                Account account3 = edzhVar.a;
                edxiVar = edzhVar.g;
                if (edxiVar == null) {
                    fdbq.c("viewModel");
                    edxiVar = null;
                }
                dswt dswtVarC2 = edzhVar.c();
                edvsVar = edzhVar.i;
                if (edvsVar != null) {
                    fdbq.c("helpAndFeedbackLauncher");
                    edvsVar2 = null;
                } else {
                    edvsVar2 = edvsVar;
                }
                eeax.g(exwbVar2, str2, gunVar2, account3, edxiVar, dswtVarC2, edvsVar2, null, hmlVar, 32768);
            }
        }
        return fctx.a;
    }
}
