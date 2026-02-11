package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dayl extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ daym c;
    final /* synthetic */ chnc d;
    final /* synthetic */ ctcj e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dayl(daym daymVar, chnc chncVar, ctcj ctcjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = daymVar;
        this.d = chncVar;
        this.e = ctcjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dayl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        if (r8 != r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069 A[PHI: r1
      0x0069: PHI (r1v6 java.lang.Object) = (r1v5 java.lang.Object), (r1v16 java.lang.Object) binds: [B:17:0x0067, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        chnc chncVarB;
        Object obj2;
        chna chnaVar;
        chnc chncVar;
        daym daymVar;
        Object objC;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            daym daymVar2 = this.c;
            ((daxj) daymVar2.g.b()).a(this.d);
            if (this.e == ctcj.WELCOME_FLOW_SETTINGS) {
                chna chnaVar2 = (chna) daymVar2.h.b();
                this.b = 1;
                obj = chnaVar2.a(this);
                if (obj != fcylVar) {
                    chncVarB = chnc.b(((chmw) obj).c);
                    if (chncVarB == null) {
                    }
                    obj2 = chncVarB;
                    obj2.getClass();
                    chnaVar = (chna) this.c.h.b();
                    chncVar = this.d;
                    this.a = obj2;
                    this.b = 2;
                    if (chnaVar.b(chncVar, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i == 1) {
            fctl.b(obj);
            chncVarB = chnc.b(((chmw) obj).c);
            if (chncVarB == null) {
                chncVarB = chnc.SHARE_TO_UNKNOWN;
            }
            obj2 = chncVarB;
            obj2.getClass();
            chnaVar = (chna) this.c.h.b();
            chncVar = this.d;
            this.a = obj2;
            this.b = 2;
            if (chnaVar.b(chncVar, this) != fcylVar) {
                daymVar = this.c;
                chnc chncVar2 = this.d;
                this.a = null;
                this.b = 3;
                if (daymVar.i.isPresent()) {
                }
            }
            return fcylVar;
        }
        if (i != 2) {
            fctl.b(obj);
            return fctx.a;
        }
        obj2 = this.a;
        fctl.b(obj);
        daymVar = this.c;
        chnc chncVar22 = this.d;
        this.a = null;
        this.b = 3;
        if (daymVar.i.isPresent()) {
            objC = fctx.a;
        } else {
            int iOrdinal = ((chnc) obj2).ordinal();
            if (iOrdinal == 2) {
                daymVar.o.set(true);
            } else if (iOrdinal == 3) {
                daymVar.n.set(true);
            }
            int iOrdinal2 = chncVar22.ordinal();
            if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3 || (objC = daymVar.b(this)) != fcylVar) {
                    objC = fctx.a;
                }
            } else if (daymVar.o.getAndSet(true) || daymVar.n.get()) {
                objC = fctx.a;
            } else {
                eiju eijuVarT = ((anty) daymVar.j.b()).t();
                eijuVarT.getClass();
                objC = fdxs.c(eijuVarT, this);
                if (objC != fcylVar) {
                    objC = fctx.a;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dayl(this.c, this.d, this.e, fcxyVar);
    }
}
