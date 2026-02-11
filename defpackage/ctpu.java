package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctpu implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctqd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctpu(fdpm fdpmVar, ctqd ctqdVar) {
        this.a = fdpmVar;
        this.b = ctqdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctpt ctptVar;
        if (fcxyVar instanceof ctpt) {
            ctptVar = (ctpt) fcxyVar;
            int i = ctptVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctptVar.b = i - Integer.MIN_VALUE;
            } else {
                ctptVar = new ctpt(this, fcxyVar);
            }
        }
        Object obj2 = ctptVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctptVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            alqm alqmVarP = ((alrj) this.b.a.b()).p((String) obj);
            if (true != alqmVarP.b().isPresent()) {
                alqmVarP = null;
            }
            ctptVar.b = 1;
            if (fdpmVar.fO(alqmVarP, ctptVar) == fcylVar) {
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
