package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amru extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ amsc c;
    final /* synthetic */ Instant d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amru(amsc amscVar, Instant instant, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = amscVar;
        this.d = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amru) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        if (r9 != r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ajts ajtsVar;
        amru amruVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.c.d.b();
            eijuVarB.getClass();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                amruVar = this;
                if (((Boolean) obj).booleanValue()) {
                    amruVar.c.j();
                }
                amruVar.c.f = amruVar.d;
                return fctx.a;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            ajtsVar = obj2;
            amsc amscVar = this.c;
            amlm amlmVar = (amlm) obj;
            amlmVar.getClass();
            ajtsVar.getClass();
            amscVar.h.set(new amss(amlmVar, ajtsVar));
            Instant instant = this.d;
            cmpx cmpxVar = cmpx.ACTIVE;
            instant.getClass();
            aoer aoerVarG = amlmVar.g();
            this.a = null;
            this.b = 3;
            amruVar = this;
            obj = amscVar.e(cmpxVar, instant, ajtsVar, amlmVar, aoerVarG, amruVar);
        }
        ajts ajtsVar2 = (ajts) obj;
        eiju eijuVarB2 = this.c.e.b();
        eijuVarB2.getClass();
        this.a = ajtsVar2;
        this.b = 2;
        Object objC = fdxs.c(eijuVarB2, this);
        if (objC != fcylVar) {
            ajtsVar = ajtsVar2;
            obj = objC;
            amsc amscVar2 = this.c;
            amlm amlmVar2 = (amlm) obj;
            amlmVar2.getClass();
            ajtsVar.getClass();
            amscVar2.h.set(new amss(amlmVar2, ajtsVar));
            Instant instant2 = this.d;
            cmpx cmpxVar2 = cmpx.ACTIVE;
            instant2.getClass();
            aoer aoerVarG2 = amlmVar2.g();
            this.a = null;
            this.b = 3;
            amruVar = this;
            obj = amscVar2.e(cmpxVar2, instant2, ajtsVar, amlmVar2, aoerVarG2, amruVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amru(this.c, this.d, fcxyVar);
    }
}
