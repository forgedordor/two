package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vxw implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vxw(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vxv vxvVar;
        if (fcxyVar instanceof vxv) {
            vxvVar = (vxv) fcxyVar;
            int i = vxvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vxvVar.b = i - Integer.MIN_VALUE;
            } else {
                vxvVar = new vxv(this, fcxyVar);
            }
        }
        Object obj2 = vxvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vxvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vzm vzmVar = (vzm) obj;
            vzz vzzVar = vzmVar.a;
            djrr djrrVar = vzmVar.b ? djrr.dC : vzmVar.c ? djrr.af : vzzVar.a;
            vzy vzyVar = vzmVar.d ? vzy.a : (!vzmVar.c || vzmVar.e) ? !vzmVar.f ? vzy.c : vzmVar.g ? vzy.d : null : vzy.b;
            int i3 = vzzVar.b;
            Integer num = vzzVar.c;
            Integer num2 = vzzVar.e;
            djrrVar.getClass();
            vzz vzzVar2 = new vzz(djrrVar, i3, num, vzyVar, num2);
            vxvVar.b = 1;
            if (fdpmVar.fO(vzzVar2, vxvVar) == fcylVar) {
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
