package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzbr extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bzbx c;
    final /* synthetic */ String d;
    final /* synthetic */ bzbz e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzbr(bzbx bzbxVar, String str, bzbz bzbzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bzbxVar;
        this.d = str;
        this.e = bzbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzbr) c((ainv) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objI;
        Object obj2;
        Object objM;
        boolean z;
        Object objB;
        Throwable thC;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            bzbx bzbxVar = this.c;
            String str = this.d;
            bzbz bzbzVar = this.e;
            this.a = bzbxVar;
            this.b = 1;
            objI = bzbxVar.i(str, bzbzVar, this);
            obj2 = bzbxVar;
            if (objI == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i != 1) {
                fctl.b(obj);
                objM = ((fctk) obj).a;
                bzbx bzbxVar2 = this.c;
                bzbz bzbzVar2 = this.e;
                bzbzVar2.getClass();
                List listB = !fctk.d(objM) ? fcva.b(bzbzVar2.a) : fcvo.a;
                z = objM instanceof fctj;
                if (z) {
                    Throwable thC2 = fctk.c(objM);
                    thC2.getClass();
                    if (bzgz.b(thC2)) {
                        fcva.b(bzbzVar2.a);
                    }
                }
                if (z) {
                    Throwable thC3 = fctk.c(objM);
                    thC3.getClass();
                    if (!bzgz.b(thC3)) {
                        fcva.b(bzbzVar2.a);
                    }
                }
                bzhe bzheVar = bzbxVar2.i;
                bzheVar.f.f(listB, bzbzVar2);
                bzff bzffVar = (bzff) (true != z ? objM : null);
                objB = bzheVar.b(objM, avbk.CMS_EVENT_TYPE_CREATE_TRIGGERED, bzbzVar2, (bzffVar != null || (obj3 = bzffVar.b) == null) ? Optional.empty() : Optional.of(obj3));
                bzheVar.g(objB, bzhh.c);
                bzheVar.e(objB, bzbzVar2);
                bzheVar.d(objB, bzbzVar2);
                if (fctk.d(objB)) {
                    bzff bzffVar2 = (bzff) objB;
                    if (bzffVar2.a.b) {
                        ((eksl) bzhe.a.j()).D("Unnecessary insertion; %s row %s was already present in CMS", bzheVar.e, bzffVar2.a());
                    } else {
                        ((eksl) bzhe.a.h()).D("Inserted %s row %s into CMS", bzheVar.e, bzffVar2.a());
                    }
                }
                thC = fctk.c(objB);
                if (thC != null) {
                    ((eksl) ((eksl) bzhe.a.j()).g(thC)).t("Could not insert %s row", bzheVar.e);
                }
                if (fctk.d(objM)) {
                    objM = ((bzff) objM).a;
                }
                return new fctk(objM);
            }
            Object obj4 = this.a;
            fctl.b(obj);
            objI = ((fctk) obj).a;
            obj2 = obj4;
        }
        String str2 = this.d;
        this.a = null;
        this.b = 2;
        objM = ((bzbx) obj2).m(objI, str2, this);
        if (objM == fcylVar) {
            return fcylVar;
        }
        bzbx bzbxVar22 = this.c;
        bzbz bzbzVar22 = this.e;
        bzbzVar22.getClass();
        if (!fctk.d(objM)) {
        }
        z = objM instanceof fctj;
        if (z) {
        }
        if (z) {
        }
        bzhe bzheVar2 = bzbxVar22.i;
        bzheVar2.f.f(listB, bzbzVar22);
        bzff bzffVar3 = (bzff) (true != z ? objM : null);
        objB = bzheVar2.b(objM, avbk.CMS_EVENT_TYPE_CREATE_TRIGGERED, bzbzVar22, (bzffVar3 != null || (obj3 = bzffVar3.b) == null) ? Optional.empty() : Optional.of(obj3));
        bzheVar2.g(objB, bzhh.c);
        bzheVar2.e(objB, bzbzVar22);
        bzheVar2.d(objB, bzbzVar22);
        if (fctk.d(objB)) {
        }
        thC = fctk.c(objB);
        if (thC != null) {
        }
        if (fctk.d(objM)) {
        }
        return new fctk(objM);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bzbr(this.c, this.d, this.e, fcxyVar);
    }
}
