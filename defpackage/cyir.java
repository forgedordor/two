package defpackage;

import android.content.Context;
import android.widget.Toast;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyir {
    public final dqsy a;
    private final Context b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyir(dqsy dqsyVar, Context context, fcyh fcyhVar) {
        dqsyVar.getClass();
        context.getClass();
        fcyhVar.getClass();
        this.a = dqsyVar;
        this.b = context;
        this.c = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List b(String str, fdap fdapVar) {
        cyio cyioVar = new cyio(str);
        fdapVar.invoke(cyioVar);
        return fcva.ao(cyioVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cyiq cyiqVar;
        if (fcxyVar instanceof cyiq) {
            cyiqVar = (cyiq) fcxyVar;
            int i = cyiqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyiqVar.c = i - Integer.MIN_VALUE;
            } else {
                cyiqVar = new cyiq(this, fcxyVar);
            }
        }
        Object obj = cyiqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyiqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fcyh fcyhVarA = eicg.a(this.c);
            cyip cyipVar = new cyip(null, this);
            cyiqVar.c = 1;
            if (fdin.a(fcyhVarA, cyipVar, cyiqVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        Toast.makeText(this.b, "Inserted successfully", 0).show();
        return fctx.a;
    }
}
