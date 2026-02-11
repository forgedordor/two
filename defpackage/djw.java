package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class djw extends fcyz implements fdat {
    boolean a;
    int b;
    final /* synthetic */ dwn c;
    final /* synthetic */ long d;
    final /* synthetic */ dkd e;
    final /* synthetic */ ebk f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djw(dwn dwnVar, long j, ebk ebkVar, dkd dkdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dwnVar;
        this.d = j;
        this.f = ebkVar;
        this.e = dkdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((djw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008c, code lost:
    
        if (r14.a(r1, r13) != r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ad, code lost:
    
        if (r2.a(r14, r13) == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdlr fdlrVarD;
        boolean z;
        ebn ebnVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdlrVarD = fdil.d((fdjx) this.g, null, null, new djv(this.e, this.d, this.f, null), 3);
            dwn dwnVar = this.c;
            this.g = fdlrVarD;
            this.b = 1;
            obj = dwnVar.b(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fdlrVarD = (fdlr) this.g;
            fctl.b(obj);
        } else {
            if (i == 2) {
                z = this.a;
                fctl.b(obj);
                if (z) {
                    ebm ebmVar = new ebm(this.d);
                    ebnVar = new ebn(ebmVar);
                    ebk ebkVar = this.f;
                    this.g = ebnVar;
                    this.b = 3;
                    if (ebkVar.a(ebmVar, this) != fcylVar) {
                        ebk ebkVar2 = this.f;
                        this.g = null;
                        this.b = 4;
                    }
                    return fcylVar;
                }
                this.e.f = null;
                return fctx.a;
            }
            if (i != 3) {
                fctl.b(obj);
                this.e.f = null;
                return fctx.a;
            }
            ebnVar = (ebn) this.g;
            fctl.b(obj);
            ebk ebkVar22 = this.f;
            this.g = null;
            this.b = 4;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!fdlrVarD.v()) {
            ebm ebmVar2 = this.e.f;
            if (ebmVar2 != null) {
                ebk ebkVar3 = this.f;
                ebj ebnVar2 = zBooleanValue ? new ebn(ebmVar2) : new ebl(ebmVar2);
                this.g = null;
                this.b = 5;
            }
            this.e.f = null;
            return fctx.a;
        }
        this.g = null;
        this.a = zBooleanValue;
        this.b = 2;
        if (fdlw.a(fdlrVarD, this) != fcylVar) {
            z = zBooleanValue;
            if (z) {
            }
            this.e.f = null;
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        djw djwVar = new djw(this.c, this.d, this.f, this.e, fcxyVar);
        djwVar.g = obj;
        return djwVar;
    }
}
