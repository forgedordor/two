package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class awnd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(awnf awnfVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        awne awneVar;
        if (fcxyVar instanceof awne) {
            awneVar = (awne) fcxyVar;
            int i = awneVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                awneVar.b = i - Integer.MIN_VALUE;
            } else {
                awneVar = new awne(awnfVar, fcxyVar);
            }
        }
        Object objB = awneVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awneVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            List listB = fcva.b(awpxVar);
            awneVar.b = 1;
            objB = b(awnfVar, listB, awneVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return fcva.X((List) objB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object b(awnf awnfVar, List list, fcxy fcxyVar) {
        return awnfVar.n(list, null, fcxyVar);
    }
}
