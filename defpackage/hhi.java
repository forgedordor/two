package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hhi extends fcyy implements fdat {
    Object a;
    Object b;
    long c;
    int d;
    final /* synthetic */ fdjx e;
    final /* synthetic */ hcj f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhi(fdjx fdjxVar, hcj hcjVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.e = fdjxVar;
        this.f = hcjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((hhi) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2 A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #4 {all -> 0x001c, blocks: (B:7:0x0017, B:35:0x00be, B:37:0x00c2), top: B:48:0x0017 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fduf fdufVarA;
        iru iruVar;
        long j;
        ire ireVar;
        fduf fdufVar;
        fduf fdufVar2;
        ise iseVar;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            ire ireVar2 = (ire) this.g;
            fdufVarA = fdvf.a(false);
            long jF = ireVar2.q().f();
            iruVar = iru.a;
            this.g = ireVar2;
            this.a = fdufVarA;
            this.b = iruVar;
            this.c = jF;
            this.d = 1;
            Object objG = dzm.g(ireVar2, iruVar, this, 1);
            if (objG != fcylVar) {
                j = jF;
                ireVar = ireVar2;
                obj = objG;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fdufVar2 = (fduf) this.g;
                try {
                    fctl.b(obj);
                    iseVar = (ise) obj;
                    if (iseVar != null) {
                        iseVar.b();
                    }
                    fdufVar2.h(false);
                    return fctx.a;
                } catch (Throwable th) {
                    th = th;
                    fdufVar2.h(false);
                    throw th;
                }
            }
            Object obj2 = this.b;
            Object obj3 = this.a;
            ireVar = (ire) this.g;
            try {
                fctl.b(obj);
                fdufVar = obj3;
                fdufVar.h(false);
            } catch (irv unused) {
                iruVar = obj2;
                fdufVarA = obj3;
                fdil.d(this.e, null, fdjz.d, new hhh(fdufVarA, this.f, null), 1);
                this.g = fdufVarA;
                this.a = null;
                this.b = null;
                this.d = 3;
                obj = dzm.f(ireVar, iruVar, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                fdufVar2 = obj3;
                fdufVar2.h(false);
                throw th;
            }
            return fctx.a;
        }
        long j2 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.a;
        ire ireVar3 = (ire) this.g;
        fctl.b(obj);
        iruVar = obj4;
        fdufVarA = obj5;
        j = j2;
        ireVar = ireVar3;
        long j3 = j;
        int i2 = ((ise) obj).i;
        if (ita.b(i2, 1) || ita.b(i2, 3)) {
            try {
                try {
                    hhf hhfVar = new hhf(iruVar, null);
                    this.g = ireVar;
                    this.a = fdufVarA;
                    this.b = iruVar;
                    this.d = 2;
                    if (ireVar.s(j3, hhfVar, this) != fcylVar) {
                        fdufVar = fdufVarA;
                        fdufVar.h(false);
                    }
                } catch (irv unused2) {
                    fdil.d(this.e, null, fdjz.d, new hhh(fdufVarA, this.f, null), 1);
                    this.g = fdufVarA;
                    this.a = null;
                    this.b = null;
                    this.d = 3;
                    obj = dzm.f(ireVar, iruVar, this);
                    if (obj != fcylVar) {
                        fdufVar2 = fdufVarA;
                        iseVar = (ise) obj;
                        if (iseVar != null) {
                        }
                        fdufVar2.h(false);
                        return fctx.a;
                    }
                    return fcylVar;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                fdufVar2 = fdufVarA;
                fdufVar2.h(false);
                throw th;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        hhi hhiVar = new hhi(this.e, this.f, fcxyVar);
        hhiVar.g = obj;
        return hhiVar;
    }
}
