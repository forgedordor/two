package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vya implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vzk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vya(fdpm fdpmVar, vzk vzkVar) {
        this.a = fdpmVar;
        this.b = vzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vxz vxzVar;
        if (fcxyVar instanceof vxz) {
            vxzVar = (vxz) fcxyVar;
            int i = vxzVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vxzVar.b = i - Integer.MIN_VALUE;
            } else {
                vxzVar = new vxz(this, fcxyVar);
            }
        }
        Object obj2 = vxzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vxzVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlh ajlhVar = (ajlh) obj;
            vwu vwuVar = new vwu(ajlhVar.n(), ajlhVar.l(), ajlhVar.a(), ajlhVar.e(), ajlhVar.c(), ajlhVar.j(), this.b.i.a() && ajlhVar.m(), ajlhVar.k());
            vxzVar.b = 1;
            if (fdpmVar.fO(vwuVar, vxzVar) == fcylVar) {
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
