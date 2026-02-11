package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asrt implements asrp {
    private final awjh a;
    private final awnf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asrt(awjh awjhVar, awnf awnfVar) {
        awjhVar.getClass();
        awnfVar.getClass();
        this.a = awjhVar;
        this.b = awnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r9 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.asrp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(asrg asrgVar, fcxy fcxyVar) throws Throwable {
        asrs asrsVar;
        awpx awpxVar;
        if (fcxyVar instanceof asrs) {
            asrsVar = (asrs) fcxyVar;
            int i = asrsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                asrsVar.d = i - Integer.MIN_VALUE;
            } else {
                asrsVar = new asrs(this, fcxyVar);
            }
        }
        Object objM = asrsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = asrsVar.d;
        if (i2 == 0) {
            fctl.b(objM);
            if (asrgVar.d()) {
                awnf awnfVar = this.b;
                String str = asrgVar.b().c;
                str.getClass();
                asrsVar.a = asrgVar;
                asrsVar.d = 2;
                objM = awnfVar.m(str, asrsVar);
                if (objM != fcylVar) {
                    awpx awpxVar2 = (awpx) objM;
                    if (asrgVar.b) {
                    }
                }
            } else {
                awjh awjhVar = this.a;
                aubq aubqVarA = asrgVar.a();
                aubqVarA.getClass();
                asrsVar.d = 1;
                objM = awjhVar.c(aubqVarA, asrsVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objM);
            return new chbs((awjl) objM, null);
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awpxVar = (awpx) asrsVar.a;
            fctl.b(objM);
            return new chbs((awjl) objM, awpxVar);
        }
        asrgVar = (asrg) asrsVar.a;
        fctl.b(objM);
        awpx awpxVar22 = (awpx) objM;
        if (asrgVar.b) {
            return new chbs(this.b.a(awpxVar22), awpxVar22);
        }
        if (asrgVar.c().size() != 1) {
            throw new IllegalStateException("Extracting for multiple private endpoints within a group context is not supported.");
        }
        awjh awjhVar2 = this.a;
        ekgb ekgbVarC = asrgVar.c();
        ekgbVarC.getClass();
        Object objX = fcva.X(ekgbVarC);
        objX.getClass();
        asrsVar.a = awpxVar22;
        asrsVar.d = 3;
        Object objC = awjhVar2.c((aubq) objX, asrsVar);
        if (objC != fcylVar) {
            objM = objC;
            awpxVar = awpxVar22;
            return new chbs((awjl) objM, awpxVar);
        }
        return fcylVar;
    }
}
