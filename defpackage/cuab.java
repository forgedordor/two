package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuab implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctye b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuab(fdpm fdpmVar, ctye ctyeVar) {
        this.a = fdpmVar;
        this.b = ctyeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cuaa cuaaVar;
        if (fcxyVar instanceof cuaa) {
            cuaaVar = (cuaa) fcxyVar;
            int i = cuaaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cuaaVar.b = i - Integer.MIN_VALUE;
            } else {
                cuaaVar = new cuaa(this, fcxyVar);
            }
        }
        Object obj2 = cuaaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cuaaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            ctye ctyeVar = this.b;
            boolean z = ctyeVar.f.c;
            String str = ctyeVar.a;
            Boolean boolValueOf = Boolean.valueOf(z ? cuak.b(list, str) || cuak.b(list, "emergency") : cuak.b(list, str));
            cuaaVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cuaaVar) == fcylVar) {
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
