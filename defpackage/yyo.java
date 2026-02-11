package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yyo extends fcyz implements fdat {
    boolean a;
    int b;
    final /* synthetic */ yyp c;
    final /* synthetic */ yyq d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yyo(yyp yypVar, yyq yyqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = yypVar;
        this.d = yyqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((yyo) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r2.fO(r4, r7) != r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        boolean z;
        fdpm fdpmVar2;
        aoer aoerVar;
        anho anhoVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpm fdpmVar3 = (fdpm) this.e;
            yyp yypVar = this.c;
            this.e = fdpmVar3;
            this.b = 1;
            Object objA = yypVar.f.a(this);
            if (objA != fcylVar) {
                fdpmVar = fdpmVar3;
                obj = objA;
            }
            return fcylVar;
        }
        if (i == 1) {
            fdpmVar = (fdpm) this.e;
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            z = this.a;
            fdpmVar2 = (fdpm) this.e;
            fctl.b(obj);
            aoerVar = (aoer) obj;
            if (aoerVar != null) {
                yyp yypVar2 = this.c;
                yyq yyqVar = this.d;
                if (((arxn) yypVar2.g.b()).a()) {
                    angr angrVar = yyqVar.d;
                    if (angrVar != null) {
                        anhoVar = angrVar.c(aoerVar);
                    }
                    yyg yygVar = new yyg(z, anhoVar);
                    this.e = null;
                    this.b = 3;
                } else {
                    angr angrVar2 = yyqVar.d;
                    anhj anhjVarB = angrVar2 != null ? angrVar2.b(aoerVar) : null;
                    if (anhjVarB != null) {
                        anhoVar = new anho(anhjVarB, null);
                    }
                    yyg yygVar2 = new yyg(z, anhoVar);
                    this.e = null;
                    this.b = 3;
                }
            }
            anhoVar = null;
            yyg yygVar22 = new yyg(z, anhoVar);
            this.e = null;
            this.b = 3;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        yyp yypVar3 = this.c;
        this.e = fdpmVar;
        this.a = zBooleanValue;
        this.b = 2;
        Object objA2 = fdtc.a(yypVar3.i, this);
        if (objA2 != fcylVar) {
            fdpm fdpmVar4 = fdpmVar;
            z = zBooleanValue;
            obj = objA2;
            fdpmVar2 = fdpmVar4;
            aoerVar = (aoer) obj;
            if (aoerVar != null) {
            }
            anhoVar = null;
            yyg yygVar222 = new yyg(z, anhoVar);
            this.e = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        yyo yyoVar = new yyo(this.c, this.d, fcxyVar);
        yyoVar.e = obj;
        return yyoVar;
    }
}
