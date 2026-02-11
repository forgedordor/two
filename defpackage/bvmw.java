package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvmw implements bvmv {
    public final efwo a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final cfdf e;
    public final fcsu f;
    public final fcsu g;
    public final fdjx h;
    public final egej i;
    public final Context j;
    public final fcsu k;
    public final ekrg l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;

    /* compiled from: PG */
    public interface a {
        bvmw aJ();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvmw(efwo efwoVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cfdf cfdfVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fdjx fdjxVar, egej egejVar, Context context, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15) {
        efwoVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fdjxVar.getClass();
        egejVar.getClass();
        context.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        this.a = efwoVar;
        this.b = fcsuVar;
        this.m = fcsuVar2;
        this.n = fcsuVar3;
        this.c = fcsuVar4;
        this.d = fcsuVar5;
        this.e = cfdfVar;
        this.o = fcsuVar6;
        this.p = fcsuVar9;
        this.f = fcsuVar10;
        this.g = fcsuVar11;
        this.h = fdjxVar;
        this.i = egejVar;
        this.j = context;
        this.k = fcsuVar12;
        this.q = fcsuVar13;
        this.r = fcsuVar14;
        this.s = fcsuVar15;
        this.l = ekrg.c("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void x(bvmw bvmwVar, Throwable th) {
        int i;
        ekrw ekrwVarJ = bvmwVar.l.j();
        ekrwVarJ.X(eksq.a, "BugleGDitto");
        ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "logGaiaPairingDisableFailure", 862, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Error when opting out Gaia device pairing");
        fcsu fcsuVar = bvmwVar.k;
        ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 2);
        if (th instanceof bvpp) {
            int i2 = ((bvpp) th).b;
            if (i2 == 0) {
                throw null;
            }
            i = i2 - 1;
        } else {
            i = 0;
        }
        ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.When.Switching.Account.Failure.Count", i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String z(bvpe bvpeVar, boolean z) {
        int iOrdinal = bvpeVar.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return z ? "Bugle.Gaia.Pairing.Enabled.When.Switching.Account.Success.Count" : "Bugle.Gaia.Pairing.Enabled.When.Switching.Account.Failure.Count";
        }
        if (iOrdinal == 2) {
            return z ? "Bugle.Gaia.Pairing.Enabled.When.Opening.Settings.Success.Count" : "Bugle.Gaia.Pairing.Enabled.When.Opening.Settings.Failure.Count";
        }
        if (iOrdinal == 3) {
            return z ? "Bugle.Gaia.Pairing.Enabled.When.Resetting.Primary.Device.Success.Count" : "Bugle.Gaia.Pairing.Enabled.When.Resetting.Primary.Device.Failure.Count";
        }
        if (iOrdinal == 4) {
            return z ? "Bugle.Gaia.Pairing.Enabled.When.Turning.On.Bnr.Success.Count" : "Bugle.Gaia.Pairing.Enabled.When.Turning.On.Bnr.Failure.Count";
        }
        if (iOrdinal == 5) {
            return z ? "Bugle.Gaia.Pairing.Enabled.When.Disabling.Fi.Sync.Success.Count" : "Bugle.Gaia.Pairing.Enabled.When.Disabling.Fi.Sync.Failure.Count";
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.bvmv
    public final eiju a() throws IOException {
        eiju eijuVarD;
        eieu eieuVarH = eiiy.h("GaiaDevicePairingManagerImpl#bindTachyon");
        try {
            if (!((apro) this.r.b()).a() || ((cqhz) this.q.b()).a()) {
                ekrw ekrwVarH = this.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "bindTachyon", 564, "GaiaDevicePairingManagerDelegateImpl.kt")).q("tachyonReceiver startBind");
                eijuVarD = ((cfze) this.f.b()).d();
            } else {
                ekrw ekrwVarH2 = this.l.h();
                ekrwVarH2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "bindTachyon", 561, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Device data over satellite, skipping start bind");
                eijuVarD = eijx.e(null);
            }
            fczl.a(eieuVarH, null);
            eijuVarD.getClass();
            return eijuVarD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eieuVarH, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmv
    public final eiju b(String str) {
        str.getClass();
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvmz(str, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmv
    public final eiju c() {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvod(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d0, code lost:
    
        if (r1 != r3) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x026b, code lost:
    
        if (defpackage.fdxs.c(r1, r2) != r3) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [bvmw] */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    @Override // defpackage.bvmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        bvnc bvncVar;
        egbe egbeVar;
        String str;
        boolean zBooleanValue;
        egbe egbeVar2;
        Object obj;
        String str2;
        boolean z;
        egbe egbeVar3;
        String str3;
        Object obj2;
        ?? r11;
        int i;
        int i2;
        Object obj3;
        String str4;
        int i3;
        int iBooleanValue;
        int i4;
        int i5;
        int i6;
        Object obj4;
        int i7;
        int i8;
        bvmt bvmtVar;
        bvmt bvmtVar2;
        if (fcxyVar instanceof bvnc) {
            bvncVar = (bvnc) fcxyVar;
            int i9 = bvncVar.h;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                bvncVar.h = i9 - Integer.MIN_VALUE;
            } else {
                bvncVar = new bvnc(this, fcxyVar);
            }
        }
        Object objC = bvncVar.f;
        fcyl fcylVar = fcyl.a;
        switch (bvncVar.h) {
            case 0:
                fctl.b(objC);
                ListenableFuture listenableFutureC = ((egbf) this.b.b()).c(this.a);
                bvncVar.h = 1;
                objC = fdxs.c(listenableFutureC, bvncVar);
                if (objC != fcylVar) {
                    egbeVar = (egbe) objC;
                    str = egbeVar.b().g;
                    str.getClass();
                    if (fdbq.f(egbeVar.b().k, "pseudonymous")) {
                        bvncVar.a = egbeVar;
                        bvncVar.b = str;
                        bvncVar.h = 2;
                        objC = p(bvncVar);
                        egbeVar3 = egbeVar;
                        break;
                    } else {
                        zBooleanValue = false;
                        egbeVar2 = egbeVar;
                        obj = egbeVar2;
                        str2 = str;
                        if (((aqpb) this.s.b()).a()) {
                            eiju eijuVarB = ((bvll) this.c.b()).b();
                            bvncVar.a = obj;
                            bvncVar.b = str2;
                            bvncVar.c = zBooleanValue ? 1 : 0;
                            bvncVar.h = 3;
                            Object objC2 = fdxs.c(eijuVarB, bvncVar);
                            if (objC2 != fcylVar) {
                                z = zBooleanValue ? 1 : 0;
                                objC = objC2;
                                if (((Boolean) objC).booleanValue()) {
                                    str3 = str2;
                                    obj2 = obj;
                                    i = 1;
                                    r11 = z;
                                    if (fdbq.f(((egbe) obj2).b().k, "pseudonymous")) {
                                        int i10 = r11;
                                        obj3 = obj2;
                                        str4 = str3;
                                        i3 = i10;
                                        i2 = i;
                                        iBooleanValue = 0;
                                        if (fdbq.f(((egbe) obj3).b().k, "pseudonymous")) {
                                            bvncVar.a = obj3;
                                            bvncVar.b = null;
                                            bvncVar.c = i3;
                                            bvncVar.d = i2;
                                            bvncVar.e = iBooleanValue;
                                            bvncVar.h = 5;
                                            Object objY = y(null);
                                            if (objY != fcylVar) {
                                                int i11 = i2;
                                                i5 = iBooleanValue;
                                                objC = objY;
                                                i6 = i11;
                                                int i12 = i3;
                                                obj4 = obj3;
                                                i7 = i12;
                                                bvmtVar = (bvmt) objC;
                                                bvmtVar2 = bvmtVar;
                                                if (!fdbq.f(((egbe) obj4).b().k, "google") && i7 != 0) {
                                                    return new bvlg(2, false, false);
                                                }
                                                if (i6 == 0) {
                                                    ekrw ekrwVarE = this.l.e();
                                                    ekrwVarE.X(eksq.a, "BugleGDitto");
                                                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "fetchDevicePairingInfo", 719, "GaiaDevicePairingManagerDelegateImpl.kt")).q("User cannot register for gaia pairing, use QR pairing screen");
                                                    return new bvlg(2, false, false);
                                                }
                                                eiju eijuVarH = ((bvll) this.c.b()).h();
                                                bvncVar.a = obj4;
                                                bvncVar.b = bvmtVar2;
                                                bvncVar.c = i5;
                                                bvncVar.h = 7;
                                                objC = fdxs.c(eijuVarH, bvncVar);
                                                if (objC != fcylVar) {
                                                    if (!((Boolean) objC).booleanValue()) {
                                                        ekrw ekrwVarE2 = this.l.e();
                                                        ekrwVarE2.X(eksq.a, "BugleGDitto");
                                                        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "fetchDevicePairingInfo", 727, "GaiaDevicePairingManagerDelegateImpl.kt")).q("User has recently used QR pairing, do not auto-enable Gaia Pairing");
                                                        return new bvlg(2, false, false);
                                                    }
                                                    egbe egbeVar4 = (egbe) obj4;
                                                    if (fdbq.f(egbeVar4.b().k, "google") && i5 != 0) {
                                                        return new bvlg(1, true, true);
                                                    }
                                                    if (bvmtVar2 != bvmt.b) {
                                                        return fdbq.f(egbeVar4.b().k, "google") ? new bvlg(1, true, false) : new bvlg(3, false, false);
                                                    }
                                                    ekrw ekrwVarE3 = this.l.e();
                                                    ekrwVarE3.X(eksq.a, "BugleGDitto");
                                                    ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "fetchDevicePairingInfo", 746, "GaiaDevicePairingManagerDelegateImpl.kt")).q("prevent auto-enable gaia pairing since there are QR pairings.");
                                                    eiju eijuVarK = ((bvll) this.c.b()).k(true);
                                                    bvncVar.a = null;
                                                    bvncVar.b = null;
                                                    bvncVar.h = 8;
                                                    break;
                                                }
                                            }
                                        } else {
                                            bvncVar.a = obj3;
                                            bvncVar.b = null;
                                            bvncVar.c = i3;
                                            bvncVar.d = i2;
                                            bvncVar.e = iBooleanValue;
                                            bvncVar.h = 6;
                                            Object objY2 = y(str4);
                                            if (objY2 != fcylVar) {
                                                i4 = i2;
                                                i5 = iBooleanValue;
                                                objC = objY2;
                                                bvmtVar = (bvmt) objC;
                                                int i13 = i3;
                                                obj4 = obj3;
                                                i7 = i13;
                                                i6 = i4;
                                                bvmtVar2 = bvmtVar;
                                                if (!fdbq.f(((egbe) obj4).b().k, "google")) {
                                                }
                                                if (i6 == 0) {
                                                }
                                            }
                                        }
                                    } else {
                                        bvncVar.a = obj2;
                                        bvncVar.b = str3;
                                        bvncVar.c = r11;
                                        bvncVar.d = i;
                                        bvncVar.h = 4;
                                        Object objF = f(str3, bvncVar);
                                        if (objF != fcylVar) {
                                            i2 = i;
                                            objC = objF;
                                            i8 = r11;
                                            int i14 = i8;
                                            obj3 = obj2;
                                            str4 = str3;
                                            i3 = i14;
                                            iBooleanValue = ((Boolean) objC).booleanValue();
                                            if (fdbq.f(((egbe) obj3).b().k, "pseudonymous")) {
                                            }
                                        }
                                    }
                                } else {
                                    zBooleanValue = z;
                                }
                            }
                        }
                        str3 = str2;
                        obj2 = obj;
                        r11 = zBooleanValue;
                        i = 0;
                        if (fdbq.f(((egbe) obj2).b().k, "pseudonymous")) {
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(objC);
                egbeVar = (egbe) objC;
                str = egbeVar.b().g;
                str.getClass();
                if (fdbq.f(egbeVar.b().k, "pseudonymous")) {
                }
                break;
            case 2:
                str = (String) bvncVar.b;
                ?? r5 = bvncVar.a;
                fctl.b(objC);
                egbeVar3 = r5;
                zBooleanValue = ((Boolean) objC).booleanValue();
                egbeVar2 = egbeVar3;
                obj = egbeVar2;
                str2 = str;
                if (((aqpb) this.s.b()).a()) {
                }
                str3 = str2;
                obj2 = obj;
                r11 = zBooleanValue;
                i = 0;
                if (fdbq.f(((egbe) obj2).b().k, "pseudonymous")) {
                }
                break;
            case 3:
                ?? r4 = bvncVar.c;
                str2 = (String) bvncVar.b;
                obj = bvncVar.a;
                fctl.b(objC);
                z = r4;
                if (((Boolean) objC).booleanValue()) {
                }
                break;
            case 4:
                i2 = bvncVar.d;
                int i15 = bvncVar.c;
                str3 = (String) bvncVar.b;
                obj2 = bvncVar.a;
                fctl.b(objC);
                i8 = i15;
                int i142 = i8;
                obj3 = obj2;
                str4 = str3;
                i3 = i142;
                iBooleanValue = ((Boolean) objC).booleanValue();
                if (fdbq.f(((egbe) obj3).b().k, "pseudonymous")) {
                }
                return fcylVar;
            case 5:
                i5 = bvncVar.e;
                int i16 = bvncVar.d;
                i7 = bvncVar.c;
                obj4 = bvncVar.a;
                fctl.b(objC);
                i6 = i16;
                bvmtVar = (bvmt) objC;
                bvmtVar2 = bvmtVar;
                if (!fdbq.f(((egbe) obj4).b().k, "google")) {
                }
                if (i6 == 0) {
                }
                break;
            case 6:
                i5 = bvncVar.e;
                i4 = bvncVar.d;
                i3 = bvncVar.c;
                obj3 = bvncVar.a;
                fctl.b(objC);
                bvmtVar = (bvmt) objC;
                int i132 = i3;
                obj4 = obj3;
                i7 = i132;
                i6 = i4;
                bvmtVar2 = bvmtVar;
                if (!fdbq.f(((egbe) obj4).b().k, "google")) {
                }
                if (i6 == 0) {
                }
                break;
            case 7:
                i5 = bvncVar.c;
                bvmtVar2 = (bvmt) bvncVar.b;
                obj4 = bvncVar.a;
                fctl.b(objC);
                if (!((Boolean) objC).booleanValue()) {
                }
                break;
            case 8:
                fctl.b(objC);
                return new bvlg(2, false, false);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v36, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.bvmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        bvne bvneVar;
        List list;
        ArrayList arrayList;
        if (fcxyVar instanceof bvne) {
            bvneVar = (bvne) fcxyVar;
            int i = bvneVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvneVar.d = i - Integer.MIN_VALUE;
            } else {
                bvneVar = new bvne(this, fcxyVar);
            }
        }
        Object objQ = bvneVar.b;
        Object obj = fcyl.a;
        int i2 = bvneVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objQ);
                bvneVar.d = 1;
                objQ = q(bvneVar);
                if (objQ == obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = bvneVar.a;
                fctl.b(objQ);
                list = obj2;
                ekrg ekrgVar = this.l;
                String str = (String) objQ;
                ekrw ekrwVarH = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH.X(ekrzVar, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 129, "GaiaDevicePairingManagerDelegateImpl.kt")).t("Tachyon registration id of the current device is: %s", str);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    int iB = felo.b(((ezpt) obj3).c);
                    if (iB != 0 && iB == 3) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (fdbq.f(((ezpt) obj4).b.E(), str)) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : arrayList2) {
                    if (!fdbq.f(((ezpt) obj5).b.E(), str)) {
                        arrayList3.add(obj5);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ekrw ekrwVarH2 = ekrgVar.h();
                    ekrwVarH2.X(ekrzVar, "BugleGDitto");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 141, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Self registration does not exist, current device is not the primary device");
                    return bvpr.c;
                }
                if (arrayList.size() > 1) {
                    ekrw ekrwVarJ = ekrgVar.j();
                    ekrwVarJ.X(ekrzVar, "BugleGDitto");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 145, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Error: There are more than one self registrations");
                    return bvpr.d;
                }
                try {
                    evqs evqsVar = ((ezpt) fcva.N(arrayList)).d;
                    evrr evrrVarA = evrr.a();
                    epnl epnlVar = epnl.a;
                    long j = ((epnl) evsn.parseFrom(epnlVar, evqsVar, evrrVarA)).c;
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        if (((epnl) evsn.parseFrom(epnlVar, ((ezpt) it.next()).d, evrr.a())).c > j) {
                            ekrw ekrwVarH3 = ekrgVar.h();
                            ekrwVarH3.X(ekrzVar, "BugleGDitto");
                            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 166, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Found another device has newer timestamp, current device is not the primary device");
                            return bvpr.c;
                        }
                    }
                    ekrw ekrwVarH4 = this.l.h();
                    ekrwVarH4.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 177, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Current device is the primary device for Gaia pairing");
                    return bvpr.b;
                } catch (evtj e) {
                    ekrw ekrwVarJ2 = this.l.j();
                    ekrwVarJ2.X(eksq.a, "BugleGDitto");
                    ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 173, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Cannot parse GaiaPairingTachyonRegistrationMetadata.");
                    return bvpr.d;
                }
            }
            fctl.b(objQ);
            List list2 = (List) objQ;
            eiju eijuVarH = ((cevm) this.o.b()).a.h().h(new ejvr() { // from class: ceut
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj6) {
                    return ((cesx) obj6).c;
                }
            }, eoqg.a);
            bvneVar.a = list2;
            bvneVar.d = 2;
            Object objC = fdxs.c(eijuVarH, bvneVar);
            if (objC != obj) {
                list = list2;
                objQ = objC;
                ekrg ekrgVar2 = this.l;
                String str2 = (String) objQ;
                ekrw ekrwVarH5 = ekrgVar2.h();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarH5.X(ekrzVar2, "BugleGDitto");
                ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 129, "GaiaDevicePairingManagerDelegateImpl.kt")).t("Tachyon registration id of the current device is: %s", str2);
                ArrayList arrayList22 = new ArrayList();
                while (r2.hasNext()) {
                }
                arrayList = new ArrayList();
                while (r11.hasNext()) {
                }
                ArrayList arrayList32 = new ArrayList();
                while (r4.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
            }
            return obj;
        } catch (Throwable th) {
            ekrw ekrwVarJ3 = this.l.j();
            ekrwVarJ3.X(eksq.a, "BugleGDitto");
            ((ekrd) ((ekrd) ekrwVarJ3).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "getPrimaryDeviceStatus", 125, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Unable to look up tachyon registration");
            return bvpr.d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if (r8 != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bvmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, fcxy fcxyVar) throws Throwable {
        bvnf bvnfVar;
        if (fcxyVar instanceof bvnf) {
            bvnfVar = (bvnf) fcxyVar;
            int i = bvnfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnfVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnfVar = new bvnf(this, fcxyVar);
            }
        }
        Object objC = bvnfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarG = ((bvll) this.c.b()).g();
            bvnfVar.d = str;
            bvnfVar.c = 1;
            objC = fdxs.c(eijuVarG, bvnfVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = bvnfVar.d;
            fctl.b(objC);
            String str2 = (String) objC;
            boolean z = str2 != null && str2.length() > 0 && fdbq.f(str2, str);
            return Boolean.valueOf(z);
        }
        str = bvnfVar.d;
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            eiju eijuVarE = ((bvll) this.c.b()).e();
            bvnfVar.d = str;
            bvnfVar.c = 2;
            objC = fdxs.c(eijuVarE, bvnfVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0082 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x0032 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v15, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: bvpe */
    /* JADX DEBUG: Multi-variable search result rejected for r9v13, resolved type: bvpe */
    /* JADX DEBUG: Multi-variable search result rejected for r9v15, resolved type: bvpe */
    /* JADX DEBUG: Multi-variable search result rejected for r9v2, resolved type: bvpe */
    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: bvpe */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (s(r2) == r3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        if (t(r0, r2) == r3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0173, code lost:
    
        if (v(r2) == r3) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb A[Catch: all -> 0x0082, PHI: r4 r9
      0x00bb: PHI (r4v10 boolean) = (r4v23 boolean), (r4v24 boolean) binds: [B:47:0x00b9, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r9v6 bvpe) = (r9v21 bvpe), (r9v22 bvpe) binds: [B:47:0x00b9, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0082, blocks: (B:55:0x00ea, B:57:0x00fc, B:58:0x0105, B:50:0x00d0, B:53:0x00da, B:29:0x0074, B:48:0x00bb, B:32:0x007e, B:46:0x00a5), top: B:76:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d0 A[Catch: all -> 0x0082, PHI: r0 r4 r9
      0x00d0: PHI (r0v10 java.lang.Object) = (r0v9 java.lang.Object), (r0v1 java.lang.Object) binds: [B:49:0x00ce, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r4v11 boolean) = (r4v21 boolean), (r4v22 boolean) binds: [B:49:0x00ce, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r9v7 bvpe) = (r9v20 bvpe), (r9v14 bvpe) binds: [B:49:0x00ce, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0082, blocks: (B:55:0x00ea, B:57:0x00fc, B:58:0x0105, B:50:0x00d0, B:53:0x00da, B:29:0x0074, B:48:0x00bb, B:32:0x007e, B:46:0x00a5), top: B:76:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:55:0x00ea, B:57:0x00fc, B:58:0x0105, B:50:0x00d0, B:53:0x00da, B:29:0x0074, B:48:0x00bb, B:32:0x007e, B:46:0x00a5), top: B:76:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v8, types: [bvpe] */
    @Override // defpackage.bvmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, bvpe bvpeVar, fcxy fcxyVar) throws Throwable {
        bvni bvniVar;
        bvpe bvpeVar2;
        bvpe bvpeVar3;
        boolean z2;
        bvpj bvpjVar;
        bvnj bvnjVar;
        bvpe bvpeVar4;
        boolean z3;
        bvpe bvpeVar5;
        boolean z4;
        String str;
        String strZ;
        if (fcxyVar instanceof bvni) {
            bvniVar = (bvni) fcxyVar;
            int i = bvniVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvniVar.e = i - Integer.MIN_VALUE;
            } else {
                bvniVar = new bvni(this, fcxyVar);
            }
        }
        Object objA = bvniVar.c;
        Object obj = fcyl.a;
        boolean z5 = bvniVar.e;
        bvpe bvpeVar6 = 5;
        int i2 = 0;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (z5 == 0) {
            fctl.b(objA);
            if (z) {
                bvpeVar2 = bvpeVar;
            } else {
                bvpeVar2 = bvpeVar;
                try {
                    bvniVar.b = bvpeVar2;
                    bvniVar.a = false;
                    bvniVar.e = 1;
                } catch (Throwable th2) {
                    th = th2;
                    bvpeVar6 = bvpeVar2;
                    z5 = z;
                }
            }
            bvpeVar3 = bvpeVar2;
            z2 = z;
            bvpjVar = bvpk.a;
            bvnjVar = new bvnj(this, null);
            bvniVar.b = bvpeVar3;
            bvniVar.a = z2;
            bvniVar.e = 2;
            z3 = z2;
            bvpeVar4 = bvpeVar3;
            if (bvpjVar.c(8, bvnjVar, bvniVar) != obj) {
            }
            return obj;
        }
        if (z5 == 1) {
            boolean z6 = bvniVar.a;
            bvpe bvpeVar7 = (bvpe) bvniVar.b;
            fctl.b(objA);
            z2 = z6;
            bvpeVar3 = bvpeVar7;
            bvpjVar = bvpk.a;
            bvnjVar = new bvnj(this, null);
            bvniVar.b = bvpeVar3;
            bvniVar.a = z2;
            bvniVar.e = 2;
            z3 = z2;
            bvpeVar4 = bvpeVar3;
            if (bvpjVar.c(8, bvnjVar, bvniVar) != obj) {
                bvpj bvpjVar2 = bvpk.a;
                bvnk bvnkVar = new bvnk(this, null);
                bvniVar.b = bvpeVar4;
                bvniVar.a = z3;
                bvniVar.e = 3;
                objA = bvpjVar2.a(6, bvnkVar, bvniVar);
                z4 = z3;
                bvpeVar5 = bvpeVar4;
                if (objA != obj) {
                }
            }
            return obj;
        }
        if (z5 == 2) {
            boolean z7 = bvniVar.a;
            bvpe bvpeVar8 = (bvpe) bvniVar.b;
            fctl.b(objA);
            z3 = z7;
            bvpeVar4 = bvpeVar8;
            bvpj bvpjVar22 = bvpk.a;
            bvnk bvnkVar2 = new bvnk(this, null);
            bvniVar.b = bvpeVar4;
            bvniVar.a = z3;
            bvniVar.e = 3;
            objA = bvpjVar22.a(6, bvnkVar2, bvniVar);
            z4 = z3;
            bvpeVar5 = bvpeVar4;
            if (objA != obj) {
                str = (String) objA;
                z5 = z4;
                z5 = z4;
                bvpeVar6 = bvpeVar5;
                bvpeVar6 = bvpeVar5;
                if (!TextUtils.isEmpty(str)) {
                    str.getClass();
                    bvniVar.b = bvpeVar5;
                    bvniVar.a = false;
                    bvniVar.e = 4;
                    z5 = z4;
                    bvpeVar6 = bvpeVar5;
                }
                fcsu fcsuVar = this.k;
                ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Enabled.Count", 1);
                strZ = z(bvpeVar6, true);
                if (strZ != null) {
                }
                ekrw ekrwVarH = this.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "optInGaiaPairing", 619, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Successfully opted in Gaia device pairing.");
                return fctx.a;
            }
            return obj;
        }
        if (z5 == 3) {
            z5 = bvniVar.a;
            bvpe bvpeVar9 = (bvpe) bvniVar.b;
            try {
                fctl.b(objA);
                bvpeVar5 = bvpeVar9;
                z4 = z5;
                str = (String) objA;
                z5 = z4;
                z5 = z4;
                bvpeVar6 = bvpeVar5;
                bvpeVar6 = bvpeVar5;
                if (!TextUtils.isEmpty(str) && !z4) {
                    str.getClass();
                    bvniVar.b = bvpeVar5;
                    bvniVar.a = false;
                    bvniVar.e = 4;
                    z5 = z4;
                    bvpeVar6 = bvpeVar5;
                }
                fcsu fcsuVar2 = this.k;
                ((ains) fcsuVar2.b()).e("Bugle.Gaia.Pairing.Enabled.Count", 1);
                strZ = z(bvpeVar6, true);
                if (strZ != null) {
                }
                ekrw ekrwVarH2 = this.l.h();
                ekrwVarH2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "optInGaiaPairing", 619, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Successfully opted in Gaia device pairing.");
                return fctx.a;
            } catch (Throwable th3) {
                th = th3;
                bvpeVar6 = bvpeVar9;
            }
        } else {
            if (z5 != 4) {
                if (z5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th4 = (Throwable) bvniVar.b;
                fctl.b(objA);
                throw th4;
            }
            z5 = bvniVar.a;
            bvpe bvpeVar10 = (bvpe) bvniVar.b;
            try {
                fctl.b(objA);
                bvpeVar6 = bvpeVar10;
                z5 = z5;
                fcsu fcsuVar22 = this.k;
                ((ains) fcsuVar22.b()).e("Bugle.Gaia.Pairing.Enabled.Count", 1);
                strZ = z(bvpeVar6, true);
                if (strZ != null) {
                    ((ains) fcsuVar22.b()).c(strZ);
                }
                ekrw ekrwVarH22 = this.l.h();
                ekrwVarH22.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "optInGaiaPairing", 619, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Successfully opted in Gaia device pairing.");
                return fctx.a;
            } catch (Throwable th5) {
                th = th5;
                bvpeVar6 = bvpeVar10;
            }
        }
        ekrw ekrwVarJ = this.l.j();
        ekrwVarJ.X(eksq.a, "BugleGDitto");
        ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "optInGaiaPairing", 622, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Not able to opt in Gaia device pairing");
        fcsu fcsuVar3 = this.k;
        ((ains) fcsuVar3.b()).e("Bugle.Gaia.Pairing.Enabled.Count", 2);
        String strZ2 = z(bvpeVar6, false);
        if (th instanceof bvpk) {
            int i3 = th.b;
            if (i3 == 0) {
                throw null;
            }
            i2 = i3 - 1;
        }
        if (strZ2 != null) {
            ((ains) fcsuVar3.b()).e(strZ2, i2);
        }
        if (z5 == 0) {
            bvniVar.b = th;
            bvniVar.e = 5;
        }
        throw th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmv
    public final Object h(String str, fcxy fcxyVar) throws Throwable {
        Object objC = bvpp.a.c(str, 8, new bvoe(this, null), fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmv
    public final Object i(fcxy fcxyVar) throws Throwable {
        Object objB = bvpp.a.b(9, new bvof(this, null), fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmv
    public final eiju j(int i) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvnn(this, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (i(r0) != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        if (u(r9, r0) != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bvmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(int i, String str, boolean z, fcxy fcxyVar) throws Throwable {
        bvnl bvnlVar;
        boolean z2;
        String str2;
        if (fcxyVar instanceof bvnl) {
            bvnlVar = (bvnl) fcxyVar;
            int i2 = bvnlVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvnlVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bvnlVar = new bvnl(this, fcxyVar);
            }
        }
        Object objC = bvnlVar.b;
        Object obj = fcyl.a;
        int i3 = bvnlVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            ains ainsVar = (ains) this.k.b();
            int i4 = i - 1;
            if (i == 0) {
                throw null;
            }
            ainsVar.e("Bugle.Gaia.Pairing.Disabled.Count.By.Reasons", i4);
            eiju eijuVarB = b(str);
            bvnlVar.e = str;
            bvnlVar.a = z;
            bvnlVar.d = 1;
            objC = fdxs.c(eijuVarB, bvnlVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                z2 = bvnlVar.a;
                str = bvnlVar.e;
                fctl.b(objC);
                if (z2) {
                    bvnlVar.e = str;
                    bvnlVar.d = 3;
                }
                str2 = str;
                if (str2.length() > 0) {
                }
                ((ains) this.k.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 1);
                return fctx.a;
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                ((ains) this.k.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 1);
                return fctx.a;
            }
            str2 = bvnlVar.e;
            fctl.b(objC);
            if (str2.length() > 0) {
                bvnlVar.e = null;
                bvnlVar.d = 4;
            }
            ((ains) this.k.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 1);
            return fctx.a;
        }
        z = bvnlVar.a;
        str = bvnlVar.e;
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            bvnlVar.e = str;
            bvnlVar.a = z;
            bvnlVar.d = 2;
            if (h(str, bvnlVar) != obj) {
                z2 = z;
                if (z2) {
                }
                str2 = str;
                if (str2.length() > 0) {
                }
                ((ains) this.k.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 1);
            }
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmv
    public final eiju l(egbv egbvVar) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bvno(egbvVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(fcxy fcxyVar) throws Throwable {
        bvmx bvmxVar;
        if (fcxyVar instanceof bvmx) {
            bvmxVar = (bvmx) fcxyVar;
            int i = bvmxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvmxVar.c = i - Integer.MIN_VALUE;
            } else {
                bvmxVar = new bvmx(this, fcxyVar);
            }
        }
        Object obj = bvmxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvmxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            bvkr bvkrVar = (bvkr) this.d.b();
            ecem.b();
            bozw bozwVarA = bpab.a();
            bozwVarA.A("getQrDesktops");
            bozwVarA.f(new Function() { // from class: bvjf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bpaa bpaaVar = (bpaa) obj2;
                    cqce cqceVar = bvkr.a;
                    bpaaVar.d(bvdu.ANONYMOUS);
                    return bpaaVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarK = bvkrVar.k(bozwVarA.b().z());
            if (ekgbVarK.isEmpty()) {
                ekrw ekrwVarH = this.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "cleanupQrPairing", 390, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No QR paired devices to cleanup");
                return fctx.a;
            }
            ekrw ekrwVarH2 = this.l.h();
            ekrwVarH2.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "cleanupQrPairing", 393, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Start cleaning up existing QR paired devices");
            ekgbVarK.getClass();
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVarK, 10));
            ekqh it = ekgbVarK.iterator();
            while (it.hasNext()) {
                arrayList.add(auvw.e(this.e.b(((bvix) it.next()).c())));
            }
            bvmxVar.c = 1;
            if (fdii.a(arrayList, bvmxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        ekrw ekrwVarH3 = this.l.h();
        ekrwVarH3.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "cleanupQrPairing", 399, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Completed cleaning up existing QR paired devices");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, fcxy fcxyVar) throws Throwable {
        bvna bvnaVar;
        if (fcxyVar instanceof bvna) {
            bvnaVar = (bvna) fcxyVar;
            int i = bvnaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnaVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnaVar = new bvna(this, fcxyVar);
            }
        }
        Object objC = bvnaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnaVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarE = ((bvll) this.c.b()).e();
            bvnaVar.d = str;
            bvnaVar.c = 1;
            objC = fdxs.c(eijuVarE, bvnaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = bvnaVar.d;
            fctl.b(objC);
        }
        String str2 = (String) objC;
        if (str2 == null || str2.length() == 0) {
            ekrw ekrwVarJ = this.l.j();
            ekrwVarJ.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "disablePairingCore", 526, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No need to disable the Gaia pairing as it is already disabled on the device");
        } else {
            if (fdbq.f(str2, str)) {
                ((bvll) this.c.b()).m();
                ekrw ekrwVarH = this.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "disablePairingCore", 540, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Gaia device pairing has been disabled");
                return Boolean.valueOf(z);
            }
            ekrw ekrwVarJ2 = this.l.j();
            ekrwVarJ2.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "disablePairingCore", 532, "GaiaDevicePairingManagerDelegateImpl.kt")).t("Cannot disable the Gaia pairing as it is enabled for another account, accountId = %s", this.a.toString());
        }
        z = false;
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(fcxy fcxyVar) throws Throwable {
        bvnd bvndVar;
        if (fcxyVar instanceof bvnd) {
            bvndVar = (bvnd) fcxyVar;
            int i = bvndVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvndVar.c = i - Integer.MIN_VALUE;
            } else {
                bvndVar = new bvnd(this, fcxyVar);
            }
        }
        Object objC = bvndVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvndVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarR = ((aurx) this.n.b()).r();
            bvndVar.c = 1;
            objC = fdxs.c(eijuVarR, bvndVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(8:12|39|13|24|28|(1:34)|35|36)(2:15|16))(1:17))(3:18|(0)|37)|20|41|21|(6:23|24|28|(1:34)(0)|35|36)|37|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        r0 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(fcxy fcxyVar) throws Throwable {
        bvng bvngVar;
        auml aumlVar;
        efwo efwoVar;
        if (fcxyVar instanceof bvng) {
            bvngVar = (bvng) fcxyVar;
            int i = bvngVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvngVar.c = i - Integer.MIN_VALUE;
            } else {
                bvngVar = new bvng(this, fcxyVar);
            }
        }
        Object objO = bvngVar.a;
        Object obj = fcyl.a;
        int i2 = bvngVar.c;
        if (i2 == 0) {
            fctl.b(objO);
            bvngVar.c = 1;
            objO = o(bvngVar);
            if (objO != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aumlVar = bvngVar.d;
            try {
                fctl.b(objO);
                efwoVar = (efwo) objO;
            } catch (axlg unused) {
                efwoVar = null;
                aurw aurwVar = ((aurx) this.n.b()).m;
                return Boolean.valueOf((aurw.f(aumlVar) || efwoVar == null || !fdbq.f(efwoVar, this.a)) ? false : true);
            }
            aurw aurwVar2 = ((aurx) this.n.b()).m;
            return Boolean.valueOf((aurw.f(aumlVar) || efwoVar == null || !fdbq.f(efwoVar, this.a)) ? false : true);
        }
        fctl.b(objO);
        auml aumlVar2 = (auml) objO;
        eiju eijuVarA = ((axky) this.m.b()).a();
        bvngVar.d = aumlVar2;
        bvngVar.c = 2;
        Object objC = fdxs.c(eijuVarA, bvngVar);
        if (objC != obj) {
            aumlVar = aumlVar2;
            objO = objC;
            efwoVar = (efwo) objO;
            aurw aurwVar22 = ((aurx) this.n.b()).m;
            return Boolean.valueOf((aurw.f(aumlVar) || efwoVar == null || !fdbq.f(efwoVar, this.a)) ? false : true);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(fcxy fcxyVar) throws Throwable {
        bvnh bvnhVar;
        if (fcxyVar instanceof bvnh) {
            bvnhVar = (bvnh) fcxyVar;
            int i = bvnhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnhVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnhVar = new bvnh(this, fcxyVar);
            }
        }
        Object objC = bvnhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnhVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarP = ((ceff) this.g.b()).p();
            bvnhVar.c = 1;
            objC = fdxs.c(eijuVarP, bvnhVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ezhm ezhmVar = ((ezmt) objC).e;
        if (ezhmVar == null) {
            ezhmVar = ezhm.a;
        }
        evtg evtgVar = ezhmVar.b;
        evtgVar.getClass();
        return evtgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r11.k(2, r10, true, r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, fcxy fcxyVar) throws Throwable {
        bvnp bvnpVar;
        if (fcxyVar instanceof bvnp) {
            bvnpVar = (bvnp) fcxyVar;
            int i = bvnpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnpVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnpVar = new bvnp(this, fcxyVar);
            }
        }
        Object objA = bvnpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnpVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            bvpo bvpoVar = bvpp.a;
            bvnq bvnqVar = new bvnq(this, null);
            bvnpVar.d = str;
            bvnpVar.c = 1;
            objA = bvpoVar.a(str, 3, bvnqVar, bvnpVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            str = bvnpVar.d;
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            str = bvnpVar.d;
            fctl.b(objA);
            bvmw bvmwVarAJ = ((a) objA).aJ();
            bvnpVar.d = null;
            bvnpVar.c = 3;
        }
        bvpo bvpoVar2 = bvpp.a;
        bvnr bvnrVar = new bvnr(this, null);
        bvnpVar.d = str;
        bvnpVar.c = 2;
        objA = bvpoVar2.a((efwo) objA, 4, bvnrVar, bvnpVar);
        if (objA != fcylVar) {
            bvmw bvmwVarAJ2 = ((a) objA).aJ();
            bvnpVar.d = null;
            bvnpVar.c = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(fcxy fcxyVar) throws Throwable {
        bvns bvnsVar;
        bvpk bvpkVar;
        Throwable th;
        if (fcxyVar instanceof bvns) {
            bvnsVar = (bvns) fcxyVar;
            int i = bvnsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnsVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnsVar = new bvns(this, fcxyVar);
            }
        }
        Object obj = bvnsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnsVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            bvpk bvpkVar2 = new bvpk(7);
            try {
                eiju eijuVarQ = ((bvit) this.p.b()).q(2);
                eijuVarQ.getClass();
                bvnsVar.d = bvpkVar2;
                bvnsVar.c = 1;
                Object objC = fdxs.c(eijuVarQ, bvnsVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                bvpkVar = bvpkVar2;
                obj = objC;
            } catch (Throwable th2) {
                bvpkVar = bvpkVar2;
                th = th2;
                throw bvpkVar.initCause(th);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvpkVar = bvnsVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                throw bvpkVar.initCause(th);
            }
        }
        ekrw ekrwVarH = this.l.h();
        ekrwVarH.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "pauseQrPush", 647, "GaiaDevicePairingManagerDelegateImpl.kt")).t("PausePush before opting into Gaia pairing, result = %s", (Boolean) obj);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, fcxy fcxyVar) throws Throwable {
        bvnt bvntVar;
        Throwable th;
        bvpk bvpkVar;
        if (fcxyVar instanceof bvnt) {
            bvntVar = (bvnt) fcxyVar;
            int i = bvntVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvntVar.c = i - Integer.MIN_VALUE;
            } else {
                bvntVar = new bvnt(this, fcxyVar);
            }
        }
        Object obj = bvntVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvntVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            bvpk bvpkVar2 = new bvpk(9);
            try {
                ekrw ekrwVarH = this.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "pushGaiaOptIn", 659, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Push gaia opt in to all active desktops");
                eiju eijuVarF = ((bvit) this.p.b()).f(str, true);
                eijuVarF.getClass();
                bvntVar.d = bvpkVar2;
                bvntVar.c = 1;
                Object objC = fdxs.c(eijuVarF, bvntVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
                bvpkVar = bvpkVar2;
            } catch (Throwable th2) {
                th = th2;
                bvpkVar = bvpkVar2;
                throw bvpkVar.initCause(th);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvpkVar = bvntVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                throw bvpkVar.initCause(th);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0028 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: bvpp */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (r13 != r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(String str, fcxy fcxyVar) throws Throwable {
        bvnu bvnuVar;
        Throwable th;
        bvpp bvppVar;
        if (fcxyVar instanceof bvnu) {
            bvnuVar = (bvnu) fcxyVar;
            int i = bvnuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnuVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnuVar = new bvnu(this, fcxyVar);
            }
        }
        Object objC = bvnuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnuVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ekrw ekrwVarH = this.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "pushGaiaOptOutAndResumeQr", 288, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Pushing Gaia opt out to all active desktops");
                bvpp bvppVar2 = new bvpp(10);
                try {
                    eiju eijuVarF = ((bvit) this.p.b()).f(str, false);
                    eijuVarF.getClass();
                    bvnuVar.d = bvppVar2;
                    bvnuVar.c = 1;
                    Object objC2 = fdxs.c(eijuVarF, bvnuVar);
                    if (objC2 != fcylVar) {
                        objC = objC2;
                        bvppVar = bvppVar2;
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    bvppVar = bvppVar2;
                    throw bvppVar.initCause(th);
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bvpp bvppVar3 = bvnuVar.d;
                fctl.b(objC);
                str = bvppVar3;
                ekrw ekrwVarH2 = this.l.h();
                ekrwVarH2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "pushGaiaOptOutAndResumeQr", 311, "GaiaDevicePairingManagerDelegateImpl.kt")).t("ResumePush after opting out of Gaia pairing, result = %s", (Boolean) objC);
                return fctx.a;
            }
            bvppVar = bvnuVar.d;
            try {
                fctl.b(objC);
            } catch (Throwable th3) {
                th = th3;
                throw bvppVar.initCause(th);
            }
            bvpp bvppVar4 = new bvpp(11);
            eiju eijuVarR = ((bvit) this.p.b()).r(2);
            eijuVarR.getClass();
            bvnuVar.d = bvppVar4;
            bvnuVar.c = 2;
            objC = fdxs.c(eijuVarR, bvnuVar);
            str = bvppVar4;
        } catch (Throwable th4) {
            throw str.initCause(th4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(fcxy fcxyVar) throws Throwable {
        bvnw bvnwVar;
        if (fcxyVar instanceof bvnw) {
            bvnwVar = (bvnw) fcxyVar;
            int i = bvnwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnwVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnwVar = new bvnw(this, fcxyVar);
            }
        }
        Object objC = bvnwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnwVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarR = ((bvit) this.p.b()).r(2);
                eijuVarR.getClass();
                bvnwVar.c = 1;
                objC = fdxs.c(eijuVarR, bvnwVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            ekrw ekrwVarH = this.l.h();
            ekrwVarH.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "resumeQrPush", 676, "GaiaDevicePairingManagerDelegateImpl.kt")).t("ResumePush on Gaia pairing opt in error, result = %s", (Boolean) objC);
        } catch (Throwable th) {
            ekrw ekrwVarJ = this.l.j();
            ekrwVarJ.X(eksq.a, "BugleGDitto");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "resumeQrPush", 678, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Failed to resume QR push on Gaia pairing opt in");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(String str, String str2, fcxy fcxyVar) throws Throwable {
        bvnx bvnxVar;
        if (fcxyVar instanceof bvnx) {
            bvnxVar = (bvnx) fcxyVar;
            int i = bvnxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvnxVar.c = i - Integer.MIN_VALUE;
            } else {
                bvnxVar = new bvnx(this, fcxyVar);
            }
        }
        Object objA = bvnxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvnxVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (fdbq.f(str, "pseudonymous")) {
                ekrw ekrwVarJ = this.l.j();
                ekrwVarJ.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "skipDisablingGaiaPairing", 844, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No need to opt out Gaia pairing for pseudonymous account");
                return true;
            }
            bvpo bvpoVar = bvpp.a;
            bvny bvnyVar = new bvny(this, null);
            bvnxVar.c = 1;
            objA = bvpoVar.a(str2, 6, bvnyVar, bvnxVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            return false;
        }
        ekrw ekrwVarH = this.l.h();
        ekrwVarH.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "skipDisablingGaiaPairing", 855, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No need to opt out Gaia pairing as it is already off");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final Object y(String str) throws IOException {
        bvmt bvmtVar;
        eieu eieuVarH = eiiy.h("GaiaDevicePairingManagerImpl#findExistingPairingType");
        try {
            fcsu fcsuVar = this.d;
            if (((bvkr) fcsuVar.b()).a() == 0) {
                ekrw ekrwVarE = this.l.e();
                ekrwVarE.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "findExistingPairingType", 789, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No existing pairing.");
                bvmtVar = bvmt.a;
            } else if (str != null && ((bvkr) fcsuVar.b()).p(Optional.of(str))) {
                ekrw ekrwVarE2 = this.l.e();
                ekrwVarE2.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "findExistingPairingType", 794, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Existing pairings are Gaia pairings");
                bvmtVar = bvmt.c;
            } else if (((bvkr) fcsuVar.b()).q()) {
                ekrw ekrwVarE3 = this.l.e();
                ekrwVarE3.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "findExistingPairingType", 798, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Existing pairings are QR pairings");
                bvmtVar = bvmt.b;
            } else {
                ekrw ekrwVarE4 = this.l.e();
                ekrwVarE4.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl", "findExistingPairingType", 802, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No existing pairing for the current account.");
                bvmtVar = bvmt.a;
            }
            fczl.a(eieuVarH, null);
            return bvmtVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eieuVarH, th);
                throw th2;
            }
        }
    }
}
