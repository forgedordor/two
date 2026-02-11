package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnvm implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ dnvp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnvm(fdpm fdpmVar, dnvp dnvpVar) {
        this.a = fdpmVar;
        this.b = dnvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v15, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r9.fO(r8, r0) != r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dnvl dnvlVar;
        fdpm fdpmVar;
        dnvg dnvgVar;
        dnwt dnwtVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof dnvl) {
            dnvlVar = (dnvl) fcxyVar;
            int i = dnvlVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnvlVar.b = i - Integer.MIN_VALUE;
            } else {
                dnvlVar = new dnvl(this, fcxyVar);
            }
        }
        Object obj2 = dnvlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnvlVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpmVar = this.a;
            dnes dnesVar = (dnes) fdey.f((fdev) obj);
            if (dnesVar != null && (dnwtVar = (dnwt) dnesVar.a) != null) {
                dnvp dnvpVar = this.b;
                dnvlVar.c = fdpmVar;
                dnvlVar.b = 1;
                Object objC = dnvpVar.a.c(dnwtVar.a, dnvlVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    fdpmVar2 = fdpmVar;
                }
                return fcylVar;
            }
            dnvgVar = null;
            dnvlVar.c = null;
            dnvlVar.b = 2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj3 = dnvlVar.c;
            fctl.b(obj2);
            fdpmVar2 = obj3;
        }
        dnvg dnvgVar2 = (dnvg) obj2;
        fdpmVar = fdpmVar2;
        dnvgVar = dnvgVar2;
        dnvlVar.c = null;
        dnvlVar.b = 2;
    }
}
