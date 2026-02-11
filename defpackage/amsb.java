package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amsb extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ amsc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amsb(amsc amscVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = amscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amsb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        amsc amscVar;
        eiju eijuVar;
        amlm amlmVar;
        amsc amscVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            amsc amscVar3 = this.d;
            if (amscVar3.i.get()) {
                return null;
            }
            anpj anpjVar = amscVar3.e;
            anpj anpjVar2 = amscVar3.d;
            eiju eijuVarB = anpjVar.b();
            eiju eijuVarB2 = anpjVar2.b();
            eijuVarB.getClass();
            this.a = eijuVarB2;
            this.b = amscVar3;
            this.c = 1;
            Object objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
                amscVar = amscVar3;
                obj = objC;
                eijuVar = eijuVarB2;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return null;
            }
            amlmVar = (amlm) this.b;
            amscVar2 = (amsc) this.a;
            fctl.b(obj);
            obj.getClass();
            this.a = null;
            this.b = null;
            this.c = 3;
            eksp ekspVar = amsc.a;
            if (amscVar2.h(amlmVar, (ajts) obj, this) != fcylVar) {
                return fcylVar;
            }
            return null;
        }
        amscVar = (amsc) this.b;
        eijuVar = (eiju) this.a;
        fctl.b(obj);
        obj.getClass();
        amlm amlmVar2 = (amlm) obj;
        eijuVar.getClass();
        this.a = amscVar;
        this.b = amlmVar2;
        this.c = 2;
        Object objC2 = fdxs.c(eijuVar, this);
        if (objC2 != fcylVar) {
            amsc amscVar4 = amscVar;
            amlmVar = amlmVar2;
            obj = objC2;
            amscVar2 = amscVar4;
            obj.getClass();
            this.a = null;
            this.b = null;
            this.c = 3;
            eksp ekspVar2 = amsc.a;
            if (amscVar2.h(amlmVar, (ajts) obj, this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amsb(this.d, fcxyVar);
    }
}
