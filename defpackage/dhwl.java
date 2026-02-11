package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhwl implements dhwf, dhro {
    private final dhnz a;
    private final dhwa b;
    private final dhrn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhwl(dhnz dhnzVar, dhwa dhwaVar, dhrn dhrnVar) {
        dhnzVar.getClass();
        this.a = dhnzVar;
        this.b = dhwaVar;
        this.c = dhrnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhob
    public final Object a(fcxy fcxyVar) {
        return new dhoa(this.a.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dhvz dhvzVar, fcxy fcxyVar) throws Throwable {
        dhwk dhwkVar;
        Object objA;
        if (fcxyVar instanceof dhwk) {
            dhwkVar = (dhwk) fcxyVar;
            int i = dhwkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhwkVar.c = i - Integer.MIN_VALUE;
            } else {
                dhwkVar = new dhwk(this, fcxyVar);
            }
        }
        dhwk dhwkVar2 = dhwkVar;
        Object obj = dhwkVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhwkVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            dhwa dhwaVar = this.b;
            dhwkVar2.c = 1;
            if (dhvzVar instanceof dhwd) {
                dhwd dhwdVar = (dhwd) dhvzVar;
                List list = dhwdVar.a;
                List list2 = dhwdVar.b;
                evqs evqsVar = dhwdVar.c;
                List list3 = dhwdVar.d;
                objA = dhvu.c((dhvu) dhwaVar, null, list, list2, evqsVar, null, dhwkVar2, 16);
            } else {
                if (!(dhvzVar instanceof dhvy)) {
                    throw new fctg();
                }
                objA = ((dhvu) dhwaVar).a((dhvy) dhvzVar, dhwkVar2);
            }
            obj = objA;
            if (obj == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return new dhwm(fdhs.a, (dhwb) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhro
    public final Object d(dhvy dhvyVar, fcxy fcxyVar) {
        return this.c.d(dhvyVar, fcxyVar);
    }
}
