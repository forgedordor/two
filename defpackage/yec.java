package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yec implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yec(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yeb yebVar;
        if (fcxyVar instanceof yeb) {
            yebVar = (yeb) fcxyVar;
            int i = yebVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yebVar.b = i - Integer.MIN_VALUE;
            } else {
                yebVar = new yeb(this, fcxyVar);
            }
        }
        Object obj2 = yebVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yebVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlt ajltVar = (ajlt) obj;
            Instant instantO = ajltVar != null ? ajltVar.o() : null;
            yebVar.b = 1;
            if (fdpmVar.fO(instantO, yebVar) == fcylVar) {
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
