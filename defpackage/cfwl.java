package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfwl implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfwl(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cfwk cfwkVar;
        if (fcxyVar instanceof cfwk) {
            cfwkVar = (cfwk) fcxyVar;
            int i = cfwkVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfwkVar.b = i - Integer.MIN_VALUE;
            } else {
                cfwkVar = new cfwk(this, fcxyVar);
            }
        }
        Object obj2 = cfwkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfwkVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            cfwd cfwdVar = ((Set) obj).isEmpty() ? cfwd.b : cfwd.a;
            cfwkVar.b = 1;
            if (fdpmVar.fO(cfwdVar, cfwkVar) == fcylVar) {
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
