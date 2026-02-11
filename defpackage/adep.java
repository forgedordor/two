package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adep extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ adfc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adep(adfc adfcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = adfcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((adep) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r6 == r0) goto L33;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        adel adejVar;
        adel adekVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            adfc adfcVar = this.c;
            this.a = adfcVar;
            this.b = 1;
            obj = adfcVar.b.a(this);
            obj2 = adfcVar;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj3 = this.a;
        fctl.b(obj);
        obj2 = obj3;
        adef adefVar = (adef) obj;
        if (adefVar instanceof adec) {
            adekVar = null;
        } else if (adefVar instanceof adee) {
            adekVar = new adek();
        } else {
            if (adefVar instanceof adeb) {
                adejVar = new adeh(((adeb) adefVar).a);
            } else {
                if (!(adefVar instanceof aded)) {
                    throw new fctg();
                }
                adejVar = new adej(((aded) adefVar).a);
            }
            adekVar = adejVar;
        }
        ((adfc) obj2).d(adekVar);
        adfc adfcVar2 = this.c;
        if (((adel) adfcVar2.g.c(adfc.a[1])) != null) {
            adfd adfdVar = adfcVar2.b;
            this.a = null;
            this.b = 2;
            adfk adfkVar = (adfk) adfdVar;
            Object objA = fdin.a(eicg.a(adfkVar.a), new adfh(null, adfkVar), this);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new adep(this.c, fcxyVar);
    }
}
