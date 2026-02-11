package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lkl extends lmn {
    public List a;
    final /* synthetic */ llo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lkl(llo lloVar, List list) {
        this.b = lloVar;
        this.a = fcva.ao(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (r7 != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r7 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.lmn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final Object a(fcxy fcxyVar) throws Throwable {
        lkh lkhVar;
        ljt ljtVar;
        if (fcxyVar instanceof lkh) {
            lkhVar = (lkh) fcxyVar;
            int i = lkhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                lkhVar.c = i - Integer.MIN_VALUE;
            } else {
                lkhVar = new lkh(this, fcxyVar);
            }
        }
        Object objK = lkhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = lkhVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            List list = this.a;
            if (list == null || list.isEmpty()) {
                llo lloVar = this.b;
                lkhVar.c = 1;
                objK = lloVar.k(false, lkhVar);
            } else {
                llo lloVar2 = this.b;
                lmg lmgVarC = lloVar2.c();
                lkk lkkVar = new lkk(lloVar2, this, null);
                lkhVar.c = 2;
                objK = lmgVarC.a(lkkVar, lkhVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objK);
            ljtVar = (ljt) objK;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
            ljtVar = (ljt) objK;
        }
        this.b.c.b(ljtVar);
        return fctx.a;
    }
}
