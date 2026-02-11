package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yxx implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ yya b;
    final /* synthetic */ yxg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yxx(fdpm fdpmVar, yya yyaVar, yxg yxgVar) {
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
        yxw yxwVar;
        dknh dknhVarI;
        if (fcxyVar instanceof yxw) {
            yxwVar = (yxw) fcxyVar;
            int i = yxwVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yxwVar.b = i - Integer.MIN_VALUE;
            } else {
                yxwVar = new yxw(this, fcxyVar);
            }
        }
        Object obj2 = yxwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yxwVar.b;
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
                        dknhVarI = yyaVar.i(yxgVar, amxzVar.e() ? amxzVar.a() / amxzVar.b() : Float.POSITIVE_INFINITY, false);
                    }
                }
            }
            yxwVar.b = 1;
            if (fdpmVar.fO(dknhVarI, yxwVar) == fcylVar) {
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
