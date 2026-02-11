package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auux {
    public final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auux(Collection collection) {
        this.a = fcva.aq(collection);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        auuu auuuVar;
        if (fcxyVar instanceof auuu) {
            auuuVar = (auuu) fcxyVar;
            int i = auuuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auuuVar.c = i - Integer.MIN_VALUE;
            } else {
                auuuVar = new auuu(this, fcxyVar);
            }
        }
        Object objA = auuuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = auuuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdpg fdpgVar = new fdpg(new auuw(this, null));
            auuuVar.c = 1;
            objA = fdtc.a(fdpgVar, auuuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Object obj = ((fctk) objA).a;
        fctl.b(obj);
        return obj;
    }
}
