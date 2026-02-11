package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wwl implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ www b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wwl(fdpm fdpmVar, www wwwVar) {
        this.a = fdpmVar;
        this.b = wwwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wwk wwkVar;
        djcs djcsVar;
        if (fcxyVar instanceof wwk) {
            wwkVar = (wwk) fcxyVar;
            int i = wwkVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wwkVar.b = i - Integer.MIN_VALUE;
            } else {
                wwkVar = new wwk(this, fcxyVar);
            }
        }
        Object obj2 = wwkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wwkVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlt ajltVar = (ajlt) obj;
            if (ajltVar != null) {
                www wwwVar = this.b;
                djcsVar = new djcs(zvy.a(ajltVar, wwwVar.b), new wwn(wwwVar), new wwo(wwwVar));
            } else {
                djcsVar = null;
            }
            wwkVar.b = 1;
            if (fdpmVar.fO(djcsVar, wwkVar) == fcylVar) {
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
