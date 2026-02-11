package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zdc implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ zdm b;
    final /* synthetic */ zcl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zdc(fdpm fdpmVar, zdm zdmVar, zcl zclVar) {
        this.a = fdpmVar;
        this.b = zdmVar;
        this.c = zclVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zdb zdbVar;
        if (fcxyVar instanceof zdb) {
            zdbVar = (zdb) fcxyVar;
            int i = zdbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zdbVar.b = i - Integer.MIN_VALUE;
            } else {
                zdbVar = new zdb(this, fcxyVar);
            }
        }
        Object obj2 = zdbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zdbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Optional optional = (Optional) obj;
            zdm zdmVar = this.b;
            zcl zclVar = this.c;
            optional.getClass();
            dkxv dkxvVarB = zdmVar.b(zclVar, (amxz) fdct.b(optional));
            zdbVar.b = 1;
            if (fdpmVar.fO(dkxvVarB, zdbVar) == fcylVar) {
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
