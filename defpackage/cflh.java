package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cflh implements cfmz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/LinkIdentityDelegate");
    private final fdjx b;
    private final fdjx c;
    private final Optional d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cflh(fdjx fdjxVar, fdjx fdjxVar2, Optional optional, fcsu fcsuVar) {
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
        ((eozv) evuhVar).getClass();
        if (((Boolean) cbpz.c.e()).booleanValue()) {
            return auvw.c(this.c, fcyi.a, fdjz.a, new cflf(this, null));
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleDittoRcs");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.S, getClass().getSimpleName());
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/LinkIdentityDelegate", "handleRequestInternal", 48, "LinkIdentityDelegate.kt")).q("Ditto RCS is not enabled.");
        return auvw.c(this.b, fcyi.a, fdjz.a, new cfle(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ evuh c(evqs evqsVar) {
        eozv eozvVar = (eozv) evsn.parseFrom(eozv.a, evqsVar, evrr.a());
        eozvVar.getClass();
        return eozvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        cflg cflgVar;
        eozw eozwVar;
        if (fcxyVar instanceof cflg) {
            cflgVar = (cflg) fcxyVar;
            int i = cflgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cflgVar.c = i - Integer.MIN_VALUE;
            } else {
                cflgVar = new cflg(this, fcxyVar);
            }
        }
        Object objC = cflgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cflgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eozz eozzVar = eozz.a;
            eozw eozwVar2 = (eozw) eozzVar.createBuilder();
            eozwVar2.getClass();
            Optional optional = this.d;
            if (!optional.isPresent()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleDittoRcs");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/handler/ditto/LinkIdentityDelegate", "linkRcsToGaiaAccount", 76, "LinkIdentityDelegate.kt")).q("AccountId is not present, cannot link account");
                eozw eozwVar3 = (eozw) eozzVar.createBuilder();
                eozwVar3.getClass();
                return epaa.a(eozwVar3);
            }
            cedc cedcVar = (cedc) this.e.b();
            efwo efwoVar = (efwo) optional.get();
            cflgVar.d = eozwVar2;
            cflgVar.c = 1;
            objC = cedcVar.c(efwoVar, cflgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            eozwVar = eozwVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eozwVar = cflgVar.d;
            fctl.b(objC);
        }
        for (String str : (List) objC) {
            eozx eozxVar = (eozx) eozy.a.createBuilder();
            eozxVar.copyOnWrite();
            eozy eozyVar = (eozy) eozxVar.instance;
            str.getClass();
            eozyVar.b = str;
            eozxVar.copyOnWrite();
            ((eozy) eozxVar.instance).c = true;
            eozy eozyVar2 = (eozy) eozxVar.build();
            eozwVar.copyOnWrite();
            eozz eozzVar2 = (eozz) eozwVar.instance;
            eozz eozzVar3 = eozz.a;
            eozyVar2.getClass();
            evtg evtgVar = eozzVar2.b;
            if (!evtgVar.c()) {
                eozzVar2.b = evsn.mutableCopy(evtgVar);
            }
            eozzVar2.b.add(eozyVar2);
        }
        evsn evsnVarBuild = eozwVar.build();
        evsnVarBuild.getClass();
        return evsnVarBuild;
    }
}
