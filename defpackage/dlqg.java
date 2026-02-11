package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlqg extends fcyy implements fdat {
    int a;
    final /* synthetic */ fdjx b;
    final /* synthetic */ boolean c;
    final /* synthetic */ fdap d;
    final /* synthetic */ dlqn e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlqg(fdjx fdjxVar, boolean z, fdap fdapVar, dlqn dlqnVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = fdjxVar;
        this.c = z;
        this.d = fdapVar;
        this.e = dlqnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlqg) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[Catch: irv -> 0x009b, TryCatch #0 {irv -> 0x009b, blocks: (B:6:0x000e, B:21:0x0066, B:23:0x006a, B:24:0x0077, B:26:0x0098, B:7:0x0012, B:17:0x0058, B:12:0x003c, B:14:0x0040, B:18:0x005b), top: B:31:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077 A[Catch: irv -> 0x009b, TryCatch #0 {irv -> 0x009b, blocks: (B:6:0x000e, B:21:0x0066, B:23:0x006a, B:24:0x0077, B:26:0x0098, B:7:0x0012, B:17:0x0058, B:12:0x003c, B:14:0x0040, B:18:0x005b), top: B:31:0x0008 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        ise iseVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.f;
            fdil.d(this.b, null, null, new dlqc(this.e, null), 3);
            this.f = ireVar;
            this.a = 1;
            if (dzm.g(ireVar, null, this, 2) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                iseVar = (ise) obj;
                if (iseVar != null) {
                }
                return fctx.a;
            }
            fctl.b(obj);
            iseVar = (ise) obj;
            if (iseVar != null) {
                fdil.d(this.b, null, null, new dlqd(this.e, null), 3);
            } else {
                fdil.d(this.b, null, null, new dlqe(this.e, null), 3);
                if (((Boolean) this.d.invoke(new ihs(iseVar.c))).booleanValue()) {
                    iseVar.b();
                }
            }
            return fctx.a;
        }
        ireVar = (ire) this.f;
        fctl.b(obj);
        if (!this.c) {
            this.f = null;
            this.a = 3;
            obj = dlqj.b(ireVar, this);
            if (obj == fcylVar) {
            }
            iseVar = (ise) obj;
            if (iseVar != null) {
            }
            return fctx.a;
        }
        long jF = ireVar.q().f();
        dlqf dlqfVar = new dlqf(null);
        this.f = null;
        this.a = 2;
        obj = ireVar.s(jF, dlqfVar, this);
        if (obj == fcylVar) {
        }
        iseVar = (ise) obj;
        if (iseVar != null) {
        }
        return fctx.a;
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dlqg dlqgVar = new dlqg(this.b, this.c, this.d, this.e, fcxyVar);
        dlqgVar.f = obj;
        return dlqgVar;
    }
}
