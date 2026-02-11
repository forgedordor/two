package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amrx extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ amsc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amrx(amsc amscVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = amscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amrx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e8 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        amsc amscVar;
        cmpx cmpxVar;
        eiju eijuVar;
        Instant instant;
        ajts ajtsVar;
        Instant instant2;
        Object objC;
        amlm amlmVar;
        cmpx cmpxVar2;
        ajts ajtsVar2;
        amsc amscVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        if (i == 0) {
            fctl.b(obj);
            amscVar = this.g;
            eiju eijuVarB = amscVar.d.b();
            eiju eijuVarB2 = amscVar.e.b();
            cmpx cmpxVar3 = cmpx.IDLE;
            Instant instant3 = Instant.EPOCH;
            instant3.getClass();
            eijuVarB.getClass();
            this.a = eijuVarB2;
            this.b = amscVar;
            this.c = cmpxVar3;
            this.d = instant3;
            this.f = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
                cmpxVar = cmpxVar3;
                eijuVar = eijuVarB2;
                instant = instant3;
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    fctl.b(obj);
                    return obj;
                }
                amlm amlmVar2 = (amlm) this.e;
                ajts ajtsVar3 = (ajts) this.d;
                instant2 = (Instant) this.c;
                cmpx cmpxVar4 = (cmpx) this.b;
                amsc amscVar3 = (amsc) this.a;
                fctl.b(obj);
                amlmVar = amlmVar2;
                amscVar2 = amscVar3;
                ajtsVar2 = ajtsVar3;
                cmpxVar2 = cmpxVar4;
                aoer aoerVarG = ((amlm) obj).g();
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = 4;
                eksp ekspVar = amsc.a;
                Object objE = amscVar2.e(cmpxVar2, instant2, ajtsVar2, amlmVar, aoerVarG, this);
                return objE != fcylVar ? fcylVar : objE;
            }
            ajtsVar = (ajts) this.e;
            instant2 = (Instant) this.d;
            cmpxVar = (cmpx) this.c;
            amscVar = (amsc) this.b;
            eijuVar = (eiju) this.a;
            fctl.b(obj);
            obj.getClass();
            amlm amlmVar3 = (amlm) obj;
            eijuVar.getClass();
            this.a = amscVar;
            this.b = cmpxVar;
            this.c = instant2;
            this.d = ajtsVar;
            this.e = amlmVar3;
            this.f = 3;
            objC = fdxs.c(eijuVar, this);
            if (objC != fcylVar) {
                amsc amscVar4 = amscVar;
                amlmVar = amlmVar3;
                obj = objC;
                cmpxVar2 = cmpxVar;
                ajtsVar2 = ajtsVar;
                amscVar2 = amscVar4;
                aoer aoerVarG2 = ((amlm) obj).g();
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = 4;
                eksp ekspVar2 = amsc.a;
                Object objE2 = amscVar2.e(cmpxVar2, instant2, ajtsVar2, amlmVar, aoerVarG2, this);
                if (objE2 != fcylVar) {
                }
            }
        }
        instant = (Instant) this.d;
        cmpxVar = (cmpx) this.c;
        amscVar = (amsc) this.b;
        eijuVar = (eiju) this.a;
        fctl.b(obj);
        obj.getClass();
        ajts ajtsVar4 = (ajts) obj;
        eijuVar.getClass();
        this.a = eijuVar;
        this.b = amscVar;
        this.c = cmpxVar;
        this.d = instant;
        this.e = ajtsVar4;
        this.f = 2;
        Object objC2 = fdxs.c(eijuVar, this);
        if (objC2 != fcylVar) {
            Instant instant4 = instant;
            ajtsVar = ajtsVar4;
            obj = objC2;
            instant2 = instant4;
            obj.getClass();
            amlm amlmVar32 = (amlm) obj;
            eijuVar.getClass();
            this.a = amscVar;
            this.b = cmpxVar;
            this.c = instant2;
            this.d = ajtsVar;
            this.e = amlmVar32;
            this.f = 3;
            objC = fdxs.c(eijuVar, this);
            if (objC != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amrx(this.g, fcxyVar);
    }
}
