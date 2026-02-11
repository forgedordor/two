package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yxs implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ yya b;
    final /* synthetic */ yxg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yxs(fdpm fdpmVar, yya yyaVar, yxg yxgVar) {
        this.a = fdpmVar;
        this.b = yyaVar;
        this.c = yxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yxr yxrVar;
        dknh dknhVarI;
        if (fcxyVar instanceof yxr) {
            yxrVar = (yxr) fcxyVar;
            int i = yxrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yxrVar.b = i - Integer.MIN_VALUE;
            } else {
                yxrVar = new yxr(this, fcxyVar);
            }
        }
        Object obj2 = yxrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yxrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Optional optional = (Optional) obj;
            yya yyaVar = this.b;
            if (yyaVar.d.a() && optional.isEmpty()) {
                dknhVarI = yyaVar.i(this.c, 0.0f, true);
            } else {
                optional.getClass();
                amxz amxzVar = (amxz) fdct.b(optional);
                if (amxzVar == null) {
                    dknhVarI = null;
                } else {
                    yxg yxgVar = this.c;
                    yyaVar.e(yxgVar.a, amxzVar);
                    if (!amxzVar.c()) {
                        float fA = Float.POSITIVE_INFINITY;
                        if (amxzVar.e() && amxzVar.b() > 0) {
                            fA = amxzVar.a() / amxzVar.b();
                        }
                        dknhVarI = yyaVar.i(yxgVar, fA, false);
                    }
                }
            }
            yxrVar.b = 1;
            if (fdpmVar.fO(dknhVarI, yxrVar) == fcylVar) {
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
