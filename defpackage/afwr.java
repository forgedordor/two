package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afwr implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ afwu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afwr(fdpm fdpmVar, afwu afwuVar) {
        this.a = fdpmVar;
        this.b = afwuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afwq afwqVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof afwq) {
            afwqVar = (afwq) fcxyVar;
            int i = afwqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afwqVar.b = i - Integer.MIN_VALUE;
            } else {
                afwqVar = new afwq(this, fcxyVar);
            }
        }
        Object obj2 = afwqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afwqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            afvq afvqVar = (afvq) obj;
            afwu afwuVar = this.b;
            String str = afvqVar.a;
            Pattern pattern = afvqVar.b;
            afwqVar.c = fdpmVar2;
            afwqVar.b = 1;
            Object objC = afwuVar.c(str, pattern, afwqVar);
            if (objC != fcylVar) {
                obj2 = objC;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = afwqVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        afwqVar.c = null;
        afwqVar.b = 2;
    }
}
