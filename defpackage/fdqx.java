package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdqx implements fdpm {
    final /* synthetic */ fdce a;
    final /* synthetic */ fdpm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdqx(fdce fdceVar, fdpm fdpmVar) {
        this.a = fdceVar;
        this.b = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdqw fdqwVar;
        if (fcxyVar instanceof fdqw) {
            fdqwVar = (fdqw) fcxyVar;
            int i = fdqwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdqwVar.c = i - Integer.MIN_VALUE;
            } else {
                fdqwVar = new fdqw(this, fcxyVar);
            }
        }
        Object obj2 = fdqwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdqwVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            this.a.a = false;
            fdpm fdpmVar = this.b;
            fdqwVar.c = 1;
            if (fdpmVar.fO(obj, fdqwVar) == fcylVar) {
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
