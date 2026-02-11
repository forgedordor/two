package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class peg {
    public final fduf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public peg(int i) {
        this.a = fdvf.a(new int[i]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        pef pefVar;
        if (fcxyVar instanceof pef) {
            pefVar = (pef) fcxyVar;
            int i = pefVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pefVar.c = i - Integer.MIN_VALUE;
            } else {
                pefVar = new pef(this, fcxyVar);
            }
        }
        Object obj = pefVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = pefVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fduf fdufVar = this.a;
            pefVar.c = 1;
            if (fdufVar.a(fdpmVar, pefVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }
}
