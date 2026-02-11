package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ooe implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ oog b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ooe(fdpm fdpmVar, oog oogVar) {
        this.b = oogVar;
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v14, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        if (r8.fO(r2, r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082 A[PHI: r2 r8
      0x0082: PHI (r2v4 opc) = (r2v2 opc), (r2v3 opc), (r2v6 opc) binds: [B:26:0x0081, B:24:0x007e, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r8v10 fdpm) = (r8v6 fdpm), (r8v16 fdpm), (r8v17 fdpm) binds: [B:26:0x0081, B:24:0x007e, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ood oodVar;
        opc opcVar;
        fdpm fdpmVar;
        fdpm fdpmVar2;
        oog oogVar;
        onz onzVar;
        if (fcxyVar instanceof ood) {
            oodVar = (ood) fcxyVar;
            int i = oodVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                oodVar.b = i - Integer.MIN_VALUE;
            } else {
                oodVar = new ood(this, fcxyVar);
            }
        }
        Object obj2 = oodVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = oodVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar3 = this.a;
            opcVar = (opc) obj;
            if (((Boolean) this.b.d.c()).booleanValue()) {
                oodVar.e = opcVar;
                oodVar.d = fdpmVar3;
                oodVar.b = 1;
                if (fdnh.a(oodVar) != fcylVar) {
                    fdpmVar2 = fdpmVar3;
                    oogVar = this.b;
                    onzVar = new onz(null);
                    oodVar.e = opcVar;
                    oodVar.d = fdpmVar2;
                    oodVar.b = 2;
                    fdpmVar = fdpmVar2;
                    if (fdtc.d(oogVar.d, onzVar, oodVar) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            fdpmVar = fdpmVar3;
            oodVar.e = null;
            oodVar.d = null;
            oodVar.b = 3;
        } else {
            if (i2 == 1) {
                Object obj3 = oodVar.d;
                opcVar = oodVar.e;
                fctl.b(obj2);
                fdpmVar2 = obj3;
                oogVar = this.b;
                onzVar = new onz(null);
                oodVar.e = opcVar;
                oodVar.d = fdpmVar2;
                oodVar.b = 2;
                fdpmVar = fdpmVar2;
                if (fdtc.d(oogVar.d, onzVar, oodVar) != fcylVar) {
                    oodVar.e = null;
                    oodVar.d = null;
                    oodVar.b = 3;
                }
                return fcylVar;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj4 = oodVar.d;
            opcVar = oodVar.e;
            fctl.b(obj2);
            fdpmVar = obj4;
            oodVar.e = null;
            oodVar.d = null;
            oodVar.b = 3;
        }
    }
}
