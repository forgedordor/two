package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akne extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aknj c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akne(aknj aknjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aknjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akne) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdkf fdkfVarB;
        ajts ajtsVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.d;
            aknj aknjVar = this.c;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fdkf fdkfVarB2 = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new aknc(null, aknjVar));
            fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new aknd(null, aknjVar));
            this.d = fdkfVarB;
            this.b = 1;
            obj = fdkfVarB2.c(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj2 = this.a;
                ajtsVar = (ajts) this.d;
                fctl.b(obj);
                cgrc cgrcVar = !((ewto) this.c.c.b()).b.contains(((aubq) ((ResolvedRecipient) ((ekgb) obj).get(0)).g().e().get()).d) ? cgrc.e : cgrc.a;
                ajtsVar.getClass();
                obj2.getClass();
                return new akmb(ajtsVar, (asqe) obj2, cgrcVar);
            }
            ajtsVar = (ajts) this.d;
            fctl.b(obj);
            asqe asqeVar = (asqe) obj;
            if (!ajtsVar.z()) {
                ajtsVar.getClass();
                asqeVar.getClass();
                return new akmb(ajtsVar, asqeVar, cgrc.a);
            }
            eiju eijuVarB = this.c.d.i().b();
            eijuVarB.getClass();
            this.d = ajtsVar;
            this.a = asqeVar;
            this.b = 3;
            Object objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
                obj2 = asqeVar;
                obj = objC;
                if (!((ewto) this.c.c.b()).b.contains(((aubq) ((ResolvedRecipient) ((ekgb) obj).get(0)).g().e().get()).d)) {
                }
                ajtsVar.getClass();
                obj2.getClass();
                return new akmb(ajtsVar, (asqe) obj2, cgrcVar);
            }
            return fcylVar;
        }
        fdkfVarB = (fdkf) this.d;
        fctl.b(obj);
        ajts ajtsVar2 = (ajts) obj;
        this.d = ajtsVar2;
        this.b = 2;
        Object objC2 = fdkfVarB.c(this);
        if (objC2 != fcylVar) {
            ajtsVar = ajtsVar2;
            obj = objC2;
            asqe asqeVar2 = (asqe) obj;
            if (!ajtsVar.z()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        akne akneVar = new akne(this.c, fcxyVar);
        akneVar.d = obj;
        return akneVar;
    }
}
