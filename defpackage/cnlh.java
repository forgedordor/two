package defpackage;

import j$.util.Optional;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnlh {
    public final fdjx a;
    private final fcyh b;
    private final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final Optional h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnlh(fcyh fcyhVar, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, Optional optional) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.b = fcyhVar;
        this.c = fdjxVar;
        this.a = fdjxVar2;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object i(cnlh cnlhVar, aubq aubqVar, eqfh eqfhVar, fbrg fbrgVar, eqfw eqfwVar, fcxy fcxyVar, int i) {
        if ((i & 2) != 0) {
            eqfhVar = null;
        }
        if ((i & 4) != 0) {
            fbrgVar = null;
        }
        if ((i & 8) != 0) {
            eqfwVar = null;
        }
        return cnlhVar.f(aubqVar, eqfhVar, fbrgVar, eqfwVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ eiju j(cnlh cnlhVar, aubq aubqVar, cmzw cmzwVar, int i) {
        if ((i & 4) != 0) {
            cmzwVar = null;
        }
        return cnlhVar.h(aubqVar, cmzwVar, null);
    }

    /* JADX DEBUG: Class process forced to load method for inline: eqgl.a(ahkq, eqfy, eqcb, eqfw, eqfh, int):eqhr */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public final cnlm a(aubq aubqVar) throws IOException {
        aubqVar.getClass();
        ecem.b();
        fcsu fcsuVar = this.e;
        return new cnlm(eqgl.a((ahkq) this.d.b(), d(aubqVar, null), ((ahkr) fcsuVar.b()).a(aubqVar), null, null, 12), this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public final eiju b(aubq aubqVar) {
        aubqVar.getClass();
        return auvw.c(this.a, fcyi.a, fdjz.a, new cnlc(this, aubqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(aubq aubqVar, eqfh eqfhVar) {
        aubqVar.getClass();
        return auvw.c(this.a, fcyi.a, fdjz.a, new cnld(this, aubqVar, eqfhVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v4, types: [cnky, java.lang.Object] */
    public final eqfy d(aubq aubqVar, fbrg fbrgVar) throws IOException {
        cepu cepuVar = (cepu) this.g.b();
        aubp aubpVarB = aubp.b(aubqVar.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        if (aubpVarB != aubp.PHONE) {
            throw new cnlb();
        }
        dggl dgglVar = (dggl) this.f.b();
        String str = aubqVar.d;
        str.getClass();
        ceog ceogVarA = cepuVar.a(dgglVar.a(str));
        Optional optional = this.h;
        optional.isPresent();
        return new eqfy(optional.get().a(ceogVarA, fbrgVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(aubq aubqVar, eqfh eqfhVar, fcxy fcxyVar) {
        return i(this, aubqVar, eqfhVar, null, null, fcxyVar, 12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(aubq aubqVar, eqfh eqfhVar, fbrg fbrgVar, eqfw eqfwVar, fcxy fcxyVar) throws Throwable {
        cnlg cnlgVar;
        eqfw eqfwVar2;
        eqfh eqfhVar2;
        aubq aubqVar2 = aubqVar;
        if (fcxyVar instanceof cnlg) {
            cnlgVar = (cnlg) fcxyVar;
            int i = cnlgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnlgVar.d = i - Integer.MIN_VALUE;
            } else {
                cnlgVar = new cnlg(this, fcxyVar);
            }
        }
        Object objA = cnlgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cnlgVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            cnlf cnlfVar = new cnlf(null, this, aubqVar2, fbrgVar);
            cnlgVar.e = aubqVar2;
            cnlgVar.a = eqfhVar;
            cnlgVar.f = (csbh) eqfwVar;
            cnlgVar.d = 1;
            objA = fdin.a(fcyhVarA, cnlfVar, cnlgVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            eqfwVar2 = eqfwVar;
            eqfhVar2 = eqfhVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            csbh csbhVar = cnlgVar.f;
            Object obj = cnlgVar.a;
            aubq aubqVar3 = cnlgVar.e;
            fctl.b(objA);
            eqfwVar2 = csbhVar;
            aubqVar2 = aubqVar3;
            eqfhVar2 = obj;
        }
        eqfy eqfyVar = (eqfy) objA;
        eqcb eqcbVarA = ((ahkr) this.e.b()).a(aubqVar2);
        return (eqfhVar2 == null || eqfwVar2 == null) ? eqfhVar2 != null ? eqgl.a((ahkq) this.d.b(), eqfyVar, eqcbVarA, null, eqfhVar2, 4) : eqfwVar2 != null ? eqgl.a((ahkq) this.d.b(), eqfyVar, eqcbVarA, eqfwVar2, null, 8) : eqgl.a((ahkq) this.d.b(), eqfyVar, eqcbVarA, null, null, 12) : ((ahkq) this.d.b()).a(eqfyVar, eqcbVarA, eqfwVar2, eqfhVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public final eiju h(aubq aubqVar, cmzw cmzwVar, eqfw eqfwVar) {
        aubqVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new cnle(cmzwVar, this, aubqVar, eqfwVar, null));
    }
}
