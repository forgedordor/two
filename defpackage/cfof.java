package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfof implements cfmz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/UnlinkIdentityDelegate");
    private final fdjx b;
    private final fdjx c;
    private final Optional d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfof(fdjx fdjxVar, fdjx fdjxVar2, Optional optional, fcsu fcsuVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        optional.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.c = fdjxVar2;
        this.d = optional;
        this.e = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfmx.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ eiju b(cfmy cfmyVar, evuh evuhVar) {
        ((epfg) evuhVar).getClass();
        if (((Boolean) cbpz.c.e()).booleanValue()) {
            return auvw.c(this.c, fcyi.a, fdjz.a, new cfod(this, null));
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleDittoRcs");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/handler/ditto/UnlinkIdentityDelegate", "handleRequestInternal", 45, "UnlinkIdentityDelegate.kt")).q("Ditto RCS is not enabled.");
        return auvw.c(this.b, fcyi.a, fdjz.a, new cfoc(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ evuh c(evqs evqsVar) {
        epfg epfgVar = (epfg) evsn.parseFrom(epfg.a, evqsVar, evrr.a());
        epfgVar.getClass();
        return epfgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        cfoe cfoeVar;
        epfh epfhVar;
        if (fcxyVar instanceof cfoe) {
            cfoeVar = (cfoe) fcxyVar;
            int i = cfoeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfoeVar.c = i - Integer.MIN_VALUE;
            } else {
                cfoeVar = new cfoe(this, fcxyVar);
            }
        }
        Object objE = cfoeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfoeVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            epfk epfkVar = epfk.a;
            epfh epfhVar2 = (epfh) epfkVar.createBuilder();
            epfhVar2.getClass();
            Optional optional = this.d;
            if (!optional.isPresent()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleDittoRcs");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/handler/ditto/UnlinkIdentityDelegate", "unlinkRcsToGaiaAccount", 75, "UnlinkIdentityDelegate.kt")).q("AccountId is not present, cannot unlink account");
                epfh epfhVar3 = (epfh) epfkVar.createBuilder();
                epfhVar3.getClass();
                return epfl.a(epfhVar3);
            }
            cedc cedcVar = (cedc) this.e.b();
            efwo efwoVar = (efwo) optional.get();
            cfoeVar.d = epfhVar2;
            cfoeVar.c = 1;
            objE = cedcVar.e(efwoVar, cfoeVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
            epfhVar = epfhVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            epfhVar = cfoeVar.d;
            fctl.b(objE);
        }
        for (String str : (List) objE) {
            epfi epfiVar = (epfi) epfj.a.createBuilder();
            epfiVar.copyOnWrite();
            epfj epfjVar = (epfj) epfiVar.instance;
            str.getClass();
            epfjVar.b = str;
            epfiVar.copyOnWrite();
            ((epfj) epfiVar.instance).c = true;
            epfj epfjVar2 = (epfj) epfiVar.build();
            epfhVar.copyOnWrite();
            epfk epfkVar2 = (epfk) epfhVar.instance;
            epfk epfkVar3 = epfk.a;
            epfjVar2.getClass();
            evtg evtgVar = epfkVar2.b;
            if (!evtgVar.c()) {
                epfkVar2.b = evsn.mutableCopy(evtgVar);
            }
            epfkVar2.b.add(epfjVar2);
        }
        evsn evsnVarBuild = epfhVar.build();
        evsnVarBuild.getClass();
        return evsnVarBuild;
    }
}
