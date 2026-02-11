package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vln implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vlp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vln(fdpm fdpmVar, vlp vlpVar) {
        this.a = fdpmVar;
        this.b = vlpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vlm vlmVar;
        if (fcxyVar instanceof vlm) {
            vlmVar = (vlm) fcxyVar;
            int i = vlmVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vlmVar.b = i - Integer.MIN_VALUE;
            } else {
                vlmVar = new vlm(this, fcxyVar);
            }
        }
        Object obj2 = vlmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vlmVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dihq dihqVar = null;
            if (((Boolean) obj).booleanValue()) {
                vlp vlpVar = this.b;
                fcsu fcsuVar = vlpVar.a;
                if (!((Optional) fcsuVar.b()).isEmpty()) {
                    dihqVar = new dihq(((cgsa) ((Optional) fcsuVar.b()).get()).h(), null, false, true, true, false, null, false, null, new vll(vlpVar), 998);
                }
            }
            vlmVar.b = 1;
            if (fdpmVar.fO(dihqVar, vlmVar) == fcylVar) {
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
