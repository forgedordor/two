package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dloq extends fcyz implements fdat {
    int a;
    final /* synthetic */ dloh b;
    final /* synthetic */ dew c;
    final /* synthetic */ dew d;
    final /* synthetic */ hox e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dloq(dloh dlohVar, dew dewVar, dew dewVar2, hox hoxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dlohVar;
        this.c = dewVar;
        this.d = dewVar2;
        this.e = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dloq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r10 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r10 == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            if (this.b.e) {
                ddp ddpVarA = dlor.a(this.e);
                Float f = new Float(0.25f);
                dew dewVar = this.c;
                this.a = 1;
                obj = ddp.k(ddpVarA, f, dewVar, null, this, 12);
            } else {
                ddp ddpVarA2 = dlor.a(this.e);
                Float f2 = new Float(1.0f);
                dew dewVar2 = this.d;
                this.a = 2;
                obj = ddp.k(ddpVarA2, f2, dewVar2, null, this, 12);
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dloq(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
