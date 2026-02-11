package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzpg implements bzox {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl");
    public final bzph b;
    public final bzpj c;
    public final bzpm d;
    public final bzpl e;
    public final bzpi f;
    public final bzpk g;
    public final cazj h;
    private final aurx i;
    private final fdjx j;
    private final fcyh k;
    private final aqef l;
    private final byeq m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzpg(bzph bzphVar, bzpj bzpjVar, bzpm bzpmVar, bzpl bzplVar, bzpi bzpiVar, bzpk bzpkVar, aurx aurxVar, byeq byeqVar, fdjx fdjxVar, fcyh fcyhVar, cazj cazjVar, aqef aqefVar) {
        aurxVar.getClass();
        byeqVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        cazjVar.getClass();
        this.b = bzphVar;
        this.c = bzpjVar;
        this.d = bzpmVar;
        this.e = bzplVar;
        this.f = bzpiVar;
        this.g = bzpkVar;
        this.i = aurxVar;
        this.m = byeqVar;
        this.j = fdjxVar;
        this.k = fcyhVar;
        this.h = cazjVar;
        this.l = aqefVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final cbcu i(cand candVar, boolean z, boolean z2, String str) {
        caxr caxrVar = new caxr();
        if (str != null) {
            caxrVar.b = str;
        }
        return (z && z2) ? cbcu.g("cms_local_media_restore_requiring_wifi_and_battery_not_low", candVar, caxrVar.a()) : z ? cbcu.g("cms_local_media_restore_requiring_wifi", candVar, caxrVar.a()) : z2 ? cbcu.g("cms_local_media_restore_requiring_battery_not_low", candVar, caxrVar.a()) : cbcu.g("cms_local_media_restore", candVar, caxrVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzox
    public final eiju a(String str, int i) {
        str.getClass();
        return auvw.c(this.j, fcyi.a, fdjz.a, new bzpe(this, str, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bzox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final boolean z, fcxy fcxyVar) throws Throwable {
        bzpf bzpfVar;
        if (fcxyVar instanceof bzpf) {
            bzpfVar = (bzpf) fcxyVar;
            int i = bzpfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzpfVar.d = i - Integer.MIN_VALUE;
            } else {
                bzpfVar = new bzpf(this, fcxyVar);
            }
        }
        Object objC = bzpfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bzpfVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.m.a("resetQueuesForWifiSettingChange", new ejxr() { // from class: bzoy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    boolean z2;
                    bzpg bzpgVar = this.a;
                    ekgb ekgbVarA = ekfv.a(fcva.ah(fcva.ah(fcva.ah(((cazj) bzpgVar.c.a.b()).c("cms_local_media_restore_requiring_charging"), ((cazj) bzpgVar.e.a.b()).c("cms_local_media_restore_requiring_wifi_and_charging")), ((cazj) bzpgVar.f.a.b()).c("cms_local_media_restore_requiring_battery_not_low")), ((cazj) bzpgVar.g.a.b()).c("cms_local_media_restore_requiring_wifi_and_battery_not_low")));
                    ekgb<caxt> ekgbVarA2 = ekfv.a(fcva.ah(((cazj) bzpgVar.b.a.b()).c("cms_local_media_restore"), ((cazj) bzpgVar.d.a.b()).c("cms_local_media_restore_requiring_wifi")));
                    ArrayList arrayList = new ArrayList(fcva.p(ekgbVarA, 10));
                    Iterator<E> it = ekgbVarA.iterator();
                    while (true) {
                        z2 = z;
                        if (!it.hasNext()) {
                            break;
                        }
                        caxt caxtVar = (caxt) it.next();
                        arrayList.add(bzpg.i((cand) caxtVar.a, z2, true, caxtVar.b));
                    }
                    cazj cazjVar = bzpgVar.h;
                    cazjVar.d(ekfv.a(arrayList));
                    ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVarA2, 10));
                    for (caxt caxtVar2 : ekgbVarA2) {
                        arrayList2.add(bzpg.i((cand) caxtVar2.a, z2, false, caxtVar2.b));
                    }
                    cazjVar.d(ekfv.a(arrayList2));
                    return Integer.valueOf(ekgbVarA.size() + ekgbVarA2.size());
                }
            });
            eijuVarA.getClass();
            bzpfVar.a = z;
            bzpfVar.d = 1;
            objC = fdxs.c(eijuVarA, bzpfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = bzpfVar.a;
            fctl.b(objC);
        }
        Integer num = (Integer) objC;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl", "resetQueuesForWifiSettingChange", 174, "CmsLocalMediaRestoreDelegateImpl.kt");
        num.getClass();
        ekrdVar.x("Re-enqueued media restore for %d parts. requireWifi=%s", num.intValue(), z);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzox
    public final void c() {
        ((cazj) this.b.a.b()).f("cms_local_media_restore");
        ((cazj) this.c.a.b()).f("cms_local_media_restore_requiring_charging");
        ((cazj) this.d.a.b()).f("cms_local_media_restore_requiring_wifi");
        ((cazj) this.e.a.b()).f("cms_local_media_restore_requiring_wifi_and_charging");
        ((cazj) this.f.a.b()).f("cms_local_media_restore_requiring_battery_not_low");
        ((cazj) this.g.a.b()).f("cms_local_media_restore_requiring_wifi_and_battery_not_low");
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl", "cancelAllPending", 193, "CmsLocalMediaRestoreDelegateImpl.kt")).q("Cancelled all queued media restores.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzox
    public final void d(String str, int i, boolean z, boolean z2) {
        str.getClass();
        camy camyVar = (camy) cand.a.createBuilder();
        camyVar.getClass();
        caiz.b(i, camyVar);
        caiz.c(str, camyVar);
        this.h.a(i(caiz.a(camyVar), z, z2, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzox
    public final eiju e(String str, int i) {
        str.getClass();
        return auvw.c(this.j, fcyi.a, fdjz.a, new bzpc(this, str, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzox
    public final void f(List list, int i, boolean z) {
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            camy camyVar = (camy) cand.a.createBuilder();
            camyVar.getClass();
            caiz.b(i, camyVar);
            caiz.c(str, camyVar);
            arrayList.add(i(caiz.a(camyVar), z, true, str));
        }
        this.h.d(ekfv.a(arrayList));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0186, code lost:
    
        if (defpackage.fdin.a(r12, r0, r7) != r8) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.bzox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i, evvp evvpVar, int i2, boolean z, int i3, fcxy fcxyVar) throws Throwable {
        bzpa bzpaVar;
        evvp evvpVar2;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        if (fcxyVar instanceof bzpa) {
            bzpaVar = (bzpa) fcxyVar;
            int i7 = bzpaVar.f;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                bzpaVar.f = i7 - Integer.MIN_VALUE;
            } else {
                bzpaVar = new bzpa(this, fcxyVar);
            }
        }
        bzpa bzpaVar2 = bzpaVar;
        Object objC = bzpaVar2.d;
        fcyl fcylVar = fcyl.a;
        int i8 = bzpaVar2.f;
        if (i8 == 0) {
            fctl.b(objC);
            if (!this.l.a()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl", "enqueueLogMediaDownloadStage", 280, "CmsLocalMediaRestoreDelegateImpl.kt");
                String strA = canc.a(i);
                if (i == 0) {
                    throw null;
                }
                ekrdVar.t("Not queueing %s event log for media download metrics because the flag is off.", strA);
                return fctx.a;
            }
            if (i != 2 && i != 3) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCmsMediaRestore");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl", "enqueueLogMediaDownloadStage", 289, "CmsLocalMediaRestoreDelegateImpl.kt");
                if (i == 0) {
                    throw null;
                }
                ekrdVar2.t("Not queueing %s event log for media download metrics because it is not a valid stage.", canc.a(i));
                throw new IllegalArgumentException(canc.a(i).concat(" is an invalid stage to log during media download."));
            }
            eiju eijuVarK = this.i.k();
            bzpaVar2.h = i;
            evvpVar2 = evvpVar;
            bzpaVar2.g = evvpVar2;
            i4 = i2;
            bzpaVar2.a = i4;
            bzpaVar2.c = z;
            i5 = i3;
            bzpaVar2.b = i5;
            bzpaVar2.f = 1;
            objC = fdxs.c(eijuVarK, bzpaVar2);
            if (objC != fcylVar) {
                i6 = i;
                z2 = z;
            }
            return fcylVar;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        int i9 = bzpaVar2.b;
        boolean z4 = bzpaVar2.c;
        i4 = bzpaVar2.a;
        evvp evvpVar3 = bzpaVar2.g;
        int i10 = bzpaVar2.h;
        fctl.b(objC);
        i5 = i9;
        z2 = z4;
        evvpVar2 = evvpVar3;
        i6 = i10;
        aumq aumqVar = (aumq) objC;
        boolean z5 = aumqVar.d;
        camy camyVar = (camy) cand.a.createBuilder();
        camyVar.getClass();
        caiz.b(i5, camyVar);
        evvpVar2.getClass();
        camyVar.copyOnWrite();
        cand candVar = (cand) camyVar.instance;
        candVar.e = evvpVar2;
        candVar.b |= 4;
        camz camzVar = (camz) cana.a.createBuilder();
        camzVar.getClass();
        if (i6 == 0) {
            throw null;
        }
        camzVar.copyOnWrite();
        cana canaVar = (cana) camzVar.instance;
        canaVar.d = i6 - 1;
        canaVar.b |= 2;
        camzVar.copyOnWrite();
        cana canaVar2 = (cana) camzVar.instance;
        canaVar2.b |= 1;
        canaVar2.c = i4;
        camzVar.copyOnWrite();
        cana canaVar3 = (cana) camzVar.instance;
        canaVar3.b |= 4;
        canaVar3.e = z2;
        evsn evsnVarBuild = camzVar.build();
        evsnVarBuild.getClass();
        camyVar.copyOnWrite();
        cand candVar2 = (cand) camyVar.instance;
        candVar2.f = (cana) evsnVarBuild;
        candVar2.b |= 8;
        cand candVarA = caiz.a(camyVar);
        if (cpyl.a()) {
            auml aumlVarB = auml.b(aumqVar.l);
            if (aumlVarB == null) {
                aumlVarB = auml.UNSPECIFIED_STATUS;
            }
            if (aumlVarB != auml.ENABLED) {
                z3 = true;
            }
            fcyh fcyhVarA = eicg.a(this.k);
            bzoz bzozVar = new bzoz(null, this, candVarA, z5, z3, i6);
            bzpaVar2.h = 0;
            bzpaVar2.g = null;
            bzpaVar2.f = 2;
        }
        z3 = false;
        fcyh fcyhVarA2 = eicg.a(this.k);
        bzoz bzozVar2 = new bzoz(null, this, candVarA, z5, z3, i6);
        bzpaVar2.h = 0;
        bzpaVar2.g = null;
        bzpaVar2.f = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, int i, boolean z, fcxy fcxyVar) throws Throwable {
        bzpb bzpbVar;
        boolean z2;
        String str2;
        int i2;
        ?? r6;
        Object objA;
        String str3;
        boolean z3;
        int i3;
        if (fcxyVar instanceof bzpb) {
            bzpbVar = (bzpb) fcxyVar;
            int i4 = bzpbVar.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bzpbVar.e = i4 - Integer.MIN_VALUE;
            } else {
                bzpbVar = new bzpb(this, fcxyVar);
            }
        }
        bzpb bzpbVar2 = bzpbVar;
        Object objC = bzpbVar2.c;
        fcyl fcylVar = fcyl.a;
        int i5 = bzpbVar2.e;
        if (i5 == 0) {
            fctl.b(objC);
            eiju eijuVarK = this.i.k();
            bzpbVar2.f = str;
            bzpbVar2.a = i;
            z2 = z;
            bzpbVar2.b = z2;
            bzpbVar2.e = 1;
            objC = fdxs.c(eijuVarK, bzpbVar2);
            if (objC != fcylVar) {
                str2 = str;
                i2 = i;
            }
            return fcylVar;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = bzpbVar2.a;
            z3 = bzpbVar2.b;
            str3 = bzpbVar2.f;
            fctl.b(objC);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl", "enqueuePartForMediaRestore", 109, "CmsLocalMediaRestoreDelegateImpl.kt")).I("Enqueued media restore for part %s requireWifi=%s requireBatteryNotLow=%s", str3, Boolean.valueOf(z3), Boolean.valueOf(i3 != 0));
            return fctx.a;
        }
        boolean z4 = bzpbVar2.b;
        i2 = bzpbVar2.a;
        String str4 = bzpbVar2.f;
        fctl.b(objC);
        z2 = z4;
        str2 = str4;
        aumq aumqVar = (aumq) objC;
        boolean z5 = z2;
        boolean z6 = aumqVar.d;
        if (cpyl.a()) {
            auml aumlVarB = auml.b(aumqVar.l);
            if (aumlVarB == null) {
                aumlVarB = auml.UNSPECIFIED_STATUS;
            }
            if (aumlVarB != auml.ENABLED && z5) {
                r6 = 1;
            }
            bzpbVar2.f = str2;
            bzpbVar2.b = z6;
            bzpbVar2.a = r6;
            bzpbVar2.e = 2;
            String str5 = str2;
            objA = fdin.a(eicg.a(this.k), new bzpd(null, this, str5, i2, z6, r6), bzpbVar2);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
            if (objA != fcylVar) {
                str3 = str5;
                z3 = z6;
                i3 = r6;
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleCmsMediaRestore");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreDelegateImpl", "enqueuePartForMediaRestore", 109, "CmsLocalMediaRestoreDelegateImpl.kt")).I("Enqueued media restore for part %s requireWifi=%s requireBatteryNotLow=%s", str3, Boolean.valueOf(z3), Boolean.valueOf(i3 != 0));
                return fctx.a;
            }
            return fcylVar;
        }
        r6 = 0;
        bzpbVar2.f = str2;
        bzpbVar2.b = z6;
        bzpbVar2.a = r6;
        bzpbVar2.e = 2;
        String str52 = str2;
        objA = fdin.a(eicg.a(this.k), new bzpd(null, this, str52, i2, z6, r6), bzpbVar2);
        if (objA != fcylVar) {
        }
        if (objA != fcylVar) {
        }
        return fcylVar;
    }
}
