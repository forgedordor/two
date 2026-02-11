package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afwl implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ afwu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afwl(fdpm fdpmVar, afwu afwuVar) {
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
        afwk afwkVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof afwk) {
            afwkVar = (afwk) fcxyVar;
            int i = afwkVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afwkVar.b = i - Integer.MIN_VALUE;
            } else {
                afwkVar = new afwk(this, fcxyVar);
            }
        }
        Object obj2 = afwkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afwkVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            afvq afvqVar = (afvq) obj;
            afwu afwuVar = this.b;
            String str = afvqVar.a;
            Pattern pattern = afvqVar.b;
            afwkVar.c = fdpmVar2;
            afwkVar.b = 1;
            Object objD = afwuVar.d(str, pattern, afwkVar);
            if (objD != fcylVar) {
                obj2 = objD;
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
        Object obj3 = afwkVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        afwkVar.c = null;
        afwkVar.b = 2;
    }
}
