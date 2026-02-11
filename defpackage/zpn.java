package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpn implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpn(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zpm zpmVar;
        if (fcxyVar instanceof zpm) {
            zpmVar = (zpm) fcxyVar;
            int i = zpmVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpmVar.b = i - Integer.MIN_VALUE;
            } else {
                zpmVar = new zpm(this, fcxyVar);
            }
        }
        Object obj2 = zpmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zpmVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            fcti fctiVar = (fcti) obj;
            ekgb ekgbVar = (ekgb) fctiVar.a;
            ajlt ajltVar = (ajlt) fctiVar.b;
            if (!ekgbVar.isEmpty() && ajltVar != null && fdbq.f(((zph) ekgbVar.get(0)).a.toString(), ajltVar.b().a())) {
                zpmVar.b = 1;
                if (fdpmVar.fO(obj, zpmVar) == fcylVar) {
                    return fcylVar;
                }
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
