package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vym implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vzk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vym(fdpm fdpmVar, vzk vzkVar) {
        this.a = fdpmVar;
        this.b = vzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cd, code lost:
    
        if (r2.fO(r6, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyl vylVar;
        ajna ajnaVar;
        fdpm fdpmVar;
        vzo vzoVar;
        waa waaVar;
        if (fcxyVar instanceof vyl) {
            vylVar = (vyl) fcxyVar;
            int i = vylVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vylVar.b = i - Integer.MIN_VALUE;
            } else {
                vylVar = new vyl(this, fcxyVar);
            }
        }
        Object obj2 = vylVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vylVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            vzn vznVar = (vzn) obj;
            aokl aoklVar = vznVar.a;
            ajna ajnaVar2 = vznVar.b;
            String str = vznVar.c;
            vzk vzkVar = this.b;
            vylVar.c = fdpmVar2;
            vylVar.e = ajnaVar2;
            vylVar.b = 1;
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    Object objA = fdin.a(eicg.a(vzkVar.d), new vxp(null, aoklVar, str), vylVar);
                    if (objA != fcylVar) {
                        objA = (aokk) objA;
                    }
                    obj2 = objA;
                }
                if (obj2 != fcylVar) {
                    ajnaVar = ajnaVar2;
                    fdpmVar = fdpmVar2;
                }
                return fcylVar;
            }
            obj2 = null;
            if (obj2 != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        ajnaVar = vylVar.e;
        Object obj3 = vylVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        aokk aokkVar = (aokk) obj2;
        if (aokkVar != null) {
            boolean zG = aokkVar.g();
            if (ajnaVar == ajna.SATELLITE && this.b.g.a()) {
                if (aokkVar.a() < 0) {
                    waaVar = new waa(aokkVar.a(), aokkVar.c(), true);
                }
                vzoVar = new vzo(zG, waaVar);
            } else {
                waaVar = (aokkVar.c() > 1 || aokkVar.a() <= 10) ? new waa(aokkVar.a(), aokkVar.c()) : null;
                vzoVar = new vzo(zG, waaVar);
            }
        } else {
            vzoVar = null;
        }
        vylVar.c = null;
        vylVar.e = null;
        vylVar.b = 2;
    }
}
