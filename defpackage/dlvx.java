package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dlvx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(dlvz dlvzVar, evuh evuhVar, fcxy fcxyVar) throws Throwable {
        dlvy dlvyVar;
        dlvw dlvwVar;
        if (fcxyVar instanceof dlvy) {
            dlvyVar = (dlvy) fcxyVar;
            int i = dlvyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlvyVar.d = i - Integer.MIN_VALUE;
            } else {
                dlvyVar = new dlvy(dlvzVar, fcxyVar);
            }
        }
        Object obj = dlvyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlvyVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            dlvw dlvwVarB = dlvzVar.b();
            dlvwVarB.g(dlvzVar.a(evuhVar));
            dlvyVar.a = dlvwVarB;
            dlvyVar.d = 1;
            if (dlvzVar.g(dlvwVarB, evuhVar) == fcylVar) {
                return fcylVar;
            }
            dlvwVar = dlvwVarB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dlvyVar.a;
            fctl.b(obj);
            dlvwVar = obj2;
        }
        return dlvwVar.b();
    }
}
