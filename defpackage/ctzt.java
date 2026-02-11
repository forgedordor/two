package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctzt implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctye b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctzt(fdpm fdpmVar, ctye ctyeVar) {
        this.a = fdpmVar;
        this.b = ctyeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctzs ctzsVar;
        if (fcxyVar instanceof ctzs) {
            ctzsVar = (ctzs) fcxyVar;
            int i = ctzsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctzsVar.b = i - Integer.MIN_VALUE;
            } else {
                ctzsVar = new ctzs(this, fcxyVar);
            }
        }
        Object obj2 = ctzsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctzsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            ctye ctyeVar = this.b;
            boolean z = ctyeVar.f.c;
            String str = ctyeVar.a;
            Boolean boolValueOf = Boolean.valueOf(z ? cuak.b(list, str) || cuak.b(list, "emergency") : cuak.b(list, str));
            ctzsVar.b = 1;
            if (fdpmVar.fO(boolValueOf, ctzsVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
