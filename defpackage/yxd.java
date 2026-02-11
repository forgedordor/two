package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yxd implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ywz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yxd(fdpm fdpmVar, ywz ywzVar) {
        this.a = fdpmVar;
        this.b = ywzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yxc yxcVar;
        dksx dksxVarA;
        if (fcxyVar instanceof yxc) {
            yxcVar = (yxc) fcxyVar;
            int i = yxcVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yxcVar.b = i - Integer.MIN_VALUE;
            } else {
                yxcVar = new yxc(this, fcxyVar);
            }
        }
        Object obj2 = yxcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yxcVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Optional optional = (Optional) obj;
            optional.getClass();
            amxz amxzVar = (amxz) fdct.b(optional);
            if (amxzVar == null || amxzVar.c()) {
                dksxVarA = yxf.a(this.b, null);
            } else {
                dksxVarA = yxf.a(this.b, amxzVar.e() ? new Float(amxzVar.a() / amxzVar.b()) : null);
            }
            yxcVar.b = 1;
            if (fdpmVar.fO(dksxVarA, yxcVar) == fcylVar) {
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
