package defpackage;

import android.content.Context;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxge implements dxga {
    public static final eksp a = eksp.c("GnpSdk");
    public final dxrk b;
    public final fcyh c;
    public final Context d;
    public final Set e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxge(dxrk dxrkVar, fcyh fcyhVar, Context context, Set set) {
        dxrkVar.getClass();
        fcyhVar.getClass();
        context.getClass();
        set.getClass();
        this.b = dxrkVar;
        this.c = fcyhVar;
        this.d = context;
        this.e = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dxhe dxheVar, fcxy fcxyVar) throws Throwable {
        dxgd dxgdVar;
        if (fcxyVar instanceof dxgd) {
            dxgdVar = (dxgd) fcxyVar;
            int i = dxgdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxgdVar.c = i - Integer.MIN_VALUE;
            } else {
                dxgdVar = new dxgd(this, fcxyVar);
            }
        }
        Object objA = dxgdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxgdVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            dxrk dxrkVar = this.b;
            dxvi dxviVarS = dxheVar.s();
            dxgdVar.c = 1;
            objA = dxrkVar.a(dxviVarS, dxgdVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        dxft dxftVar = (dxft) objA;
        if (dxftVar instanceof dxfx) {
            return ((Number) ((dxfx) dxftVar).a).intValue() != 1 ? new dxfp(new Exception("Failed deleting account")) : new dxfx(fctx.a);
        }
        if (!(dxftVar instanceof dxfo)) {
            throw new fctg();
        }
        return new dxfp("Failed deleting account from storage");
    }
}
