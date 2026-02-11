package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vxm implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdci b;
    final /* synthetic */ vzv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vxm(fdpm fdpmVar, fdci fdciVar, vzv vzvVar) {
        this.a = fdpmVar;
        this.b = fdciVar;
        this.c = vzvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vxl vxlVar;
        Object vztVar;
        if (fcxyVar instanceof vxl) {
            vxlVar = (vxl) fcxyVar;
            int i = vxlVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vxlVar.b = i - Integer.MIN_VALUE;
            } else {
                vxlVar = new vxl(this, fcxyVar);
            }
        }
        Object obj2 = vxlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vxlVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vzo vzoVar = (vzo) obj;
            fdci fdciVar = this.b;
            if (vzoVar == null || !vzoVar.a) {
                if (this.c instanceof vzs) {
                    if (!(fdciVar.a instanceof vzs)) {
                        ekrw ekrwVarG = vzk.a.g();
                        ekrwVarG.X(eksq.a, "BugleComposeRow2");
                        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/api/transportcapability/MapiTransportCapabilityResolver$calculateTransportWithSimpleMessageProperties$$inlined$map$2$2", "emit", 250, "MapiTransportCapabilityResolver.kt")).q("Using mass SMS.");
                    }
                    vztVar = new vzs(vzoVar != null ? vzoVar.b : null);
                } else {
                    if (!(fdciVar.a instanceof vzt)) {
                        ekrw ekrwVarG2 = vzk.a.g();
                        ekrwVarG2.X(eksq.a, "BugleComposeRow2");
                        ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/api/transportcapability/MapiTransportCapabilityResolver$calculateTransportWithSimpleMessageProperties$$inlined$map$2$2", "emit", 257, "MapiTransportCapabilityResolver.kt")).q("Using SMS.");
                    }
                    vztVar = new vzt(vzoVar != null ? vzoVar.b : null);
                }
            } else {
                Object obj3 = fdciVar.a;
                vztVar = vzp.a;
                if (!fdbq.f(obj3, vztVar)) {
                    ekrw ekrwVarG3 = vzk.a.g();
                    ekrwVarG3.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarG3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/api/transportcapability/MapiTransportCapabilityResolver$calculateTransportWithSimpleMessageProperties$$inlined$map$2$2", "emit", 245, "MapiTransportCapabilityResolver.kt")).q("Upgrading to MMS due to length of draft text.");
                }
            }
            fdciVar.a = vztVar;
            Object obj4 = fdciVar.a;
            obj4.getClass();
            vxlVar.b = 1;
            if (fdpmVar.fO(obj4, vxlVar) == fcylVar) {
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
