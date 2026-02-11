package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yif implements fdat {
    final /* synthetic */ yhz a;
    final /* synthetic */ dldx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yif(yhz yhzVar, dldx dldxVar) {
        this.a = yhzVar;
        this.b = dldxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        boolean z;
        dldx dldxVar;
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            yhz yhzVar = this.a;
            if (yhzVar.e == 1 || (dldxVar = this.b) == null) {
                hmlVar.v(2110695388);
                hmlVar.v(-2010121262);
                if (yhzVar.f.b) {
                    z = false;
                    hmlVar.o();
                    dleh.a(this.b, null, null, z, hxe.d(-326081386, new yie(yhzVar), hmlVar), hmlVar, 24576, 6);
                    hmlVar.o();
                } else {
                    zty ztyVar = (zty) fdct.b(yhzVar.d);
                    fdpl fdplVarA = ztyVar != null ? ztyVar.a() : null;
                    hsf hsfVarB = fdplVarA != null ? hsb.b(fdplVarA, false, null, hmlVar, 2) : null;
                    if (hsfVarB != null && ((Boolean) hsfVarB.a()).booleanValue()) {
                        z = true;
                    }
                    hmlVar.o();
                    dleh.a(this.b, null, null, z, hxe.d(-326081386, new yie(yhzVar), hmlVar), hmlVar, 24576, 6);
                    hmlVar.o();
                }
            } else {
                List list = dldxVar.a;
                if (list.size() > 5) {
                    hmlVar.v(2111672632);
                    dleh.a(new dldx(fcva.am(list, list.size() / 2)), null, null, false, null, hmlVar, 0, 30);
                    dleh.a(new dldx(list.subList(list.size() / 2, list.size())), null, null, false, null, hmlVar, 0, 30);
                    hmlVar.o();
                }
            }
        }
        return fctx.a;
    }
}
