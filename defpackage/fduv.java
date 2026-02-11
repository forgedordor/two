package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fduv implements fdpm {
    final /* synthetic */ fdce a;
    final /* synthetic */ fdpm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fduv(fdce fdceVar, fdpm fdpmVar) {
        this.a = fdceVar;
        this.b = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        fduu fduuVar;
        if (fcxyVar instanceof fduu) {
            fduuVar = (fduu) fcxyVar;
            int i2 = fduuVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fduuVar.c = i2 - Integer.MIN_VALUE;
            } else {
                fduuVar = new fduu(this, fcxyVar);
            }
        }
        Object obj = fduuVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = fduuVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            if (i > 0) {
                fdce fdceVar = this.a;
                if (!fdceVar.a) {
                    fdceVar.a = true;
                    fdpm fdpmVar = this.b;
                    fdup fdupVar = fdup.a;
                    fduuVar.c = 1;
                    if (fdpmVar.fO(fdupVar, fduuVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        return b(((Number) obj).intValue(), fcxyVar);
    }
}
