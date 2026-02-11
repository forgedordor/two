package defpackage;

import j$.time.Duration;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class casj implements caar {
    private static final cqce a = cqce.g("BugleCms", "CmsRestoreValidationWorkItemProcessor");
    private final fdjx b;
    private final ains c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public casj(fdjx fdjxVar, ains ainsVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        ainsVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fdjxVar;
        this.c = ainsVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((cani) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Ccase ccase, cani caniVar, fcxy fcxyVar) throws Throwable {
        casi casiVar;
        cpyo cpyoVar;
        if (fcxyVar instanceof casi) {
            casiVar = (casi) fcxyVar;
            int i = casiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                casiVar.c = i - Integer.MIN_VALUE;
            } else {
                casiVar = new casi(this, fcxyVar);
            }
        }
        Object objB = casiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = casiVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                fdjx fdjxVar = this.b;
                fcyi fcyiVar = fcyi.a;
                fdjz fdjzVar = fdjz.a;
                fdkf[] fdkfVarArr = {fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cash(null, this)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new casg(null, ccase))};
                casiVar.d = caniVar;
                casiVar.c = 1;
                objB = fdii.b(fdkfVarArr, casiVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                caniVar = casiVar.d;
                fctl.b(objB);
            }
            List list = (List) objB;
            cars carsVar = (cars) list.get(0);
            cars carsVar2 = (cars) list.get(1);
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("CMS Restore Metrics:");
            int i3 = carsVar2.c;
            cqbdVarC.y("Participants in CMS", i3);
            int i4 = carsVar.c;
            cqbdVarC.y("Participants Restored", i4);
            int i5 = carsVar2.b;
            cqbdVarC.y("Conversations in CMS", i5);
            int i6 = carsVar.b;
            cqbdVarC.y("Conversations Restored", i6);
            int i7 = carsVar2.a;
            cqbdVarC.y("Messages in CMS", i7);
            int i8 = carsVar.a;
            cqbdVarC.y("Messages Restored", i8);
            cqbdVarC.r();
            int iAbs = Math.abs(i7 - i8);
            ains ainsVar = this.c;
            ainsVar.e("Bugle.Cms.RestoreValidation.Messages", iAbs);
            ainsVar.e("Bugle.Cms.RestoreValidation.Participants", Math.abs(i3 - i4));
            ainsVar.e("Bugle.Cms.RestoreValidation.Conversations", Math.abs(i5 - i6));
        } catch (Exception e) {
            if (((apqc) this.d.b()).a()) {
                cpri.c("Unexpected error happened during CMS Restore metrics validation.", e);
            } else {
                a.s("Unexpected error happened during CMS Restore metrics validation.", e);
            }
            this.c.c("Bugle.Cms.RestoreValidation.Exceptions");
        }
        cqbd cqbdVarC2 = a.c();
        cqbdVarC2.I("Queuing icing indexing now that CMS Restore has completed.");
        cqbdVarC2.r();
        ((bybn) this.e.b()).a();
        bzzw bzzwVar = (bzzw) bzzx.a.createBuilder();
        bzzwVar.getClass();
        bzzv.b(caniVar.c, bzzwVar);
        evsf builder = bzzv.a(bzzwVar).toBuilder();
        builder.getClass();
        bzzw bzzwVar2 = (bzzw) builder;
        if (cpyl.a() && (cpyoVar = (cpyo) new tny().fM(cpyb.a(caniVar.e))) != null) {
            bzzwVar2.copyOnWrite();
            bzzx bzzxVar = (bzzx) bzzwVar2.instance;
            bzzxVar.d = cpyoVar.d;
            bzzxVar.b |= 2;
        }
        evsn evsnVarBuild = bzzwVar2.build();
        evsnVarBuild.getClass();
        bzzx bzzxVar2 = (bzzx) evsnVarBuild;
        bzzz bzzzVar = (bzzz) caaa.a.createBuilder();
        bzzzVar.getClass();
        int i9 = caniVar.c;
        bzzzVar.copyOnWrite();
        caaa caaaVar = (caaa) bzzzVar.instance;
        caaaVar.b |= 1;
        caaaVar.c = i9;
        cpyo cpyoVar2 = (cpyo) new tny().fM(cpyb.a(caniVar.e));
        if (cpyoVar2 != null) {
            bzzzVar.copyOnWrite();
            caaa caaaVar2 = (caaa) bzzzVar.instance;
            caaaVar2.d = cpyoVar2.d;
            caaaVar2.b |= 2;
        }
        cbcu cbcuVarA = byhe.a(bzzxVar2);
        cayo cayoVar = (cayo) cayp.a.createBuilder();
        caxo caxoVar = (caxo) cbcuVarA;
        String str = caxoVar.a;
        cayoVar.copyOnWrite();
        ((cayp) cayoVar.instance).c = str;
        evqs byteString = caxoVar.b.toByteString();
        cayoVar.copyOnWrite();
        cayp caypVar = (cayp) cayoVar.instance;
        byteString.getClass();
        caypVar.d = byteString;
        caxs caxsVar = (caxs) caxoVar.c;
        if (caxsVar.e != null || caxsVar.f != null) {
            throw new IllegalStateException("Cannot serialize the callback in WorkQueueRequestExtras");
        }
        cayq cayqVar = (cayq) cayr.a.createBuilder();
        String str2 = caxsVar.a;
        if (str2 != null) {
            cayqVar.copyOnWrite();
            ((cayr) cayqVar.instance).c = str2;
        }
        String str3 = caxsVar.b;
        if (str3 != null) {
            cayqVar.copyOnWrite();
            ((cayr) cayqVar.instance).d = str3;
        }
        Duration duration = caxsVar.c;
        if (duration != null) {
            evrj evrjVarA = evwz.a(duration);
            cayqVar.copyOnWrite();
            cayr cayrVar = (cayr) cayqVar.instance;
            evrjVarA.getClass();
            cayrVar.e = evrjVarA;
            cayrVar.b |= 1;
        }
        String str4 = caxsVar.d;
        if (str4 != null) {
            cayqVar.copyOnWrite();
            ((cayr) cayqVar.instance).f = str4;
        }
        cayr cayrVar2 = (cayr) cayqVar.build();
        cayoVar.copyOnWrite();
        cayp caypVar2 = (cayp) cayoVar.instance;
        cayrVar2.getClass();
        caypVar2.e = cayrVar2;
        caypVar2.b |= 1;
        cayp caypVar3 = (cayp) cayoVar.build();
        caypVar3.getClass();
        bzzzVar.copyOnWrite();
        caaa caaaVar3 = (caaa) bzzzVar.instance;
        caaaVar3.e = caypVar3;
        caaaVar3.b |= 4;
        evsn evsnVarBuild2 = bzzzVar.build();
        evsnVarBuild2.getClass();
        return cbcw.j(ekgb.r(cbcu.f("block_on_telephony_sync", (caaa) evsnVarBuild2)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b((Ccase) obj, (cani) obj2, fcxyVar);
    }
}
