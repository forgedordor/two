package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzlo extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bzlp c;
    final /* synthetic */ cayy d;
    final /* synthetic */ bzzx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzlo(bzlp bzlpVar, cayy cayyVar, bzzx bzzxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bzlpVar;
        this.d = cayyVar;
        this.e = bzzxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzlo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r6 != r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[Catch: Exception -> 0x0022, PHI: r6
      0x0070: PHI (r6v24 java.lang.Object) = (r6v23 java.lang.Object), (r6v0 java.lang.Object) binds: [B:28:0x006e, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x0022, blocks: (B:8:0x0014, B:29:0x0070, B:11:0x001a, B:22:0x0051, B:24:0x005c, B:27:0x0063, B:39:0x00a9, B:12:0x001e, B:20:0x003a, B:17:0x0028), top: B:50:0x0007 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
            if (i == 0) {
                fctl.b(obj);
                eiju eijuVarA = this.c.b.a();
                this.b = 1;
                obj = fdxs.c(eijuVarA, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i == 1) {
                fctl.b(obj);
            } else {
                if (i == 2) {
                    obj2 = this.a;
                    fctl.b(obj);
                    Boolean bool = (Boolean) obj;
                    if (((Boolean) obj2).booleanValue() && bool.booleanValue()) {
                        bzlp bzlpVar = this.c;
                        this.a = null;
                        this.b = 3;
                        obj = bzlpVar.k(this);
                        if (obj != fcylVar) {
                            aumf aumfVar = (aumf) obj;
                            bzlp bzlpVar2 = this.c;
                            int i2 = this.e.c;
                            this.b = 4;
                            obj = bzlpVar2.c.b(i2, aumfVar, this);
                        }
                        return fcylVar;
                    }
                    cqbd cqbdVarE = this.c.f.e();
                    cqbdVarE.I("Stop dropping unscheduled items To Dlq due to no linked account or CMS has disabled.");
                    obj2.getClass();
                    cqbdVarE.B("hasLinkedAccount", ((Boolean) obj2).booleanValue());
                    bool.getClass();
                    cqbdVarE.B("isCmsEnabled", bool.booleanValue());
                    cqbdVarE.r();
                    return cbcw.i();
                }
                if (i != 3) {
                    fctl.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return cbcw.j(ekgb.r(cbcu.f("cms_drop_unscheduled_item_to_dlq", this.e)));
                    }
                    this.c.d.isPresent();
                    return cbcw.i();
                }
                fctl.b(obj);
                aumf aumfVar2 = (aumf) obj;
                bzlp bzlpVar22 = this.c;
                int i22 = this.e.c;
                this.b = 4;
                obj = bzlpVar22.c.b(i22, aumfVar2, this);
            }
            obj2 = (Boolean) obj;
            eiju eijuVarA2 = this.c.a.m.a();
            this.a = obj2;
            this.b = 2;
            obj = fdxs.c(eijuVarA2, this);
            if (obj != fcylVar) {
                Boolean bool2 = (Boolean) obj;
                if (((Boolean) obj2).booleanValue()) {
                    bzlp bzlpVar3 = this.c;
                    this.a = null;
                    this.b = 3;
                    obj = bzlpVar3.k(this);
                    if (obj != fcylVar) {
                    }
                }
                cqbd cqbdVarE2 = this.c.f.e();
                cqbdVarE2.I("Stop dropping unscheduled items To Dlq due to no linked account or CMS has disabled.");
                obj2.getClass();
                cqbdVarE2.B("hasLinkedAccount", ((Boolean) obj2).booleanValue());
                bool2.getClass();
                cqbdVarE2.B("isCmsEnabled", bool2.booleanValue());
                cqbdVarE2.r();
                return cbcw.i();
            }
            return fcylVar;
        } catch (Exception e) {
            bzlp bzlpVar4 = this.c;
            cqbd cqbdVarE3 = bzlpVar4.f.e();
            cqbdVarE3.I("Not able to get batch backup metadata");
            cqbdVarE3.s(e);
            int i3 = ((caxm) this.d.a()).c;
            Integer num = (Integer) bzlq.a.e();
            if (num != null && i3 == num.intValue()) {
                bzlpVar4.e.c("Bugle.Cms.BatchBackup.Drop.DlqWorkHandler.Abort");
            }
            return cbcw.m();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bzlo(this.c, this.d, this.e, fcxyVar);
    }
}
