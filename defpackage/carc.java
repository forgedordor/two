package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class carc implements caqw {
    public final cogw a;
    public final carr b;
    public final Context c;
    public final cqpz d;
    public final fdjx e;
    public final fdjx f;
    public final fcyh g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public carc(cogw cogwVar, carr carrVar, Context context, cqpz cqpzVar, fdjx fdjxVar, fdjx fdjxVar2, fcyh fcyhVar) {
        cogwVar.getClass();
        carrVar.getClass();
        context.getClass();
        cqpzVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcyhVar.getClass();
        this.a = cogwVar;
        this.b = carrVar;
        this.c = context;
        this.d = cqpzVar;
        this.e = fdjxVar;
        this.f = fdjxVar2;
        this.g = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(String str, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.g), new caqx(null, this, str), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(carg cargVar, Exception exc, fcxy fcxyVar) throws Throwable {
        cara caraVar;
        String string;
        carr carrVar;
        cqby cqbyVar;
        if (fcxyVar instanceof cara) {
            caraVar = (cara) fcxyVar;
            int i = caraVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                caraVar.c = i - Integer.MIN_VALUE;
            } else {
                caraVar = new cara(this, fcxyVar);
            }
        }
        Object objA = caraVar.a;
        Object obj = fcyl.a;
        int i2 = caraVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if ((exc != null ? exc.getMessage() : null) != null) {
                String message = exc.getMessage();
                message.getClass();
                cargVar.f = message;
            }
            long jA = cargVar.a.a();
            cargVar.b = jA;
            carr carrVar2 = this.b;
            carrVar2.a.set(jA);
            string = cargVar.toString();
            if (carrVar2.b == null) {
                caraVar.d = string;
                caraVar.e = carrVar2;
                caraVar.c = 1;
                objA = a("BugleCmsBackupTiming", caraVar);
                if (objA == obj) {
                    return obj;
                }
                carrVar = carrVar2;
            }
            cqbyVar = this.b.b;
            if (cqbyVar != null) {
                cqbyVar.b(4, "BugleCmsBackupTiming", string);
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        carrVar = caraVar.e;
        string = caraVar.d;
        fctl.b(objA);
        carrVar.b = (cqby) objA;
        cqbyVar = this.b.b;
        if (cqbyVar != null) {
        }
        return fctx.a;
    }
}
