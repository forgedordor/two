package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctza implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctzg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctza(fdpm fdpmVar, ctzg ctzgVar) {
        this.a = fdpmVar;
        this.b = ctzgVar;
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
        ctyz ctyzVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof ctyz) {
            ctyzVar = (ctyz) fcxyVar;
            int i = ctyzVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctyzVar.b = i - Integer.MIN_VALUE;
            } else {
                ctyzVar = new ctyz(this, fcxyVar);
            }
        }
        Object obj2 = ctyzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctyzVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            cubm cubmVar = (cubm) obj;
            ctzg ctzgVar = this.b;
            String str = cubmVar.a;
            Pattern pattern = cubmVar.b;
            ctyzVar.c = fdpmVar2;
            ctyzVar.b = 1;
            Object objE = ctzgVar.e(str, pattern, ctyzVar);
            if (objE != fcylVar) {
                obj2 = objE;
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
        Object obj3 = ctyzVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        ctyzVar.c = null;
        ctyzVar.b = 2;
    }
}
