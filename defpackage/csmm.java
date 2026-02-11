package defpackage;

import com.google.android.gms.spatula.settings.SpatulaSettingPreference;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csmm implements csmf {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl");
    public final dedz b;
    private final egej c;
    private final awgx d;
    private final fcyh e;
    private csmb f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csmm(egej egejVar, dedz dedzVar, awgx awgxVar, fcyh fcyhVar, fdjx fdjxVar) {
        egejVar.getClass();
        awgxVar.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        this.c = egejVar;
        this.b = dedzVar;
        this.d = awgxVar;
        this.e = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean g(SpatulaSettingPreference spatulaSettingPreference) {
        return spatulaSettingPreference.a == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csmf
    public final csmb a() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getLastUsedSpatulaSettings", 109, "SpatulaSettingsProxyImpl.kt")).t("Getting last used Spatula settings %s", this.f);
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e5, blocks: (B:42:0x00ab, B:29:0x0063, B:31:0x0069, B:32:0x006e), top: B:59:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csmf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fcxy fcxyVar) throws Throwable {
        csmg csmgVar;
        eieu eieuVarH;
        egdj e;
        eieu eieuVar;
        eieu eieuVar2;
        Throwable th;
        efwo efwoVar;
        fctx fctxVar;
        Object obj;
        if (fcxyVar instanceof csmg) {
            csmgVar = (csmg) fcxyVar;
            int i = csmgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                csmgVar.d = i - Integer.MIN_VALUE;
            } else {
                csmgVar = new csmg(this, fcxyVar);
            }
        }
        Object obj2 = csmgVar.b;
        Object obj3 = fcyl.a;
        int i2 = csmgVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            if (!eicg.b(csmgVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieuVarH = eiiy.h("SpatulaSettingsProxyImpl.forceUpdateSpatulaSettingsForAccount");
            try {
                if (crtr.c()) {
                    this.d.f();
                }
                try {
                    ListenableFuture listenableFutureC = this.c.c(str);
                    csmgVar.e = eieuVarH;
                    csmgVar.d = 1;
                    Object objC = fdxs.c(listenableFutureC, csmgVar);
                    if (objC != obj3) {
                        obj2 = objC;
                        eieuVar = eieuVarH;
                    }
                } catch (egdj e2) {
                    e = e2;
                    eieuVar = eieuVarH;
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "forceUpdateSpatulaSettingsForAccount", 89, "SpatulaSettingsProxyImpl.kt")).t("Forced update to Spatula settings with invalid account name: %s", e.getCause());
                    eieuVarH = eieuVar;
                    efwoVar = null;
                    if (efwoVar == null) {
                    }
                }
                return obj3;
            } catch (Throwable th2) {
                th = th2;
                eieuVar2 = eieuVarH;
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj4 = csmgVar.a;
            eieuVar2 = csmgVar.e;
            try {
                fctl.b(obj2);
                obj = obj4;
                csmb csmbVar = (csmb) obj2;
                this.d.d(obj, csmbVar);
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "forceUpdateSpatulaSettingsForAccount", 95, "SpatulaSettingsProxyImpl.kt")).t("Force updated Spatula settings %s.", csmbVar);
                this.f = csmbVar;
                fctxVar = fctx.a;
                eieuVarH = eieuVar2;
                fczl.a(eieuVarH, null);
                return fctxVar;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar2, th);
                    throw th4;
                }
            }
        }
        eieuVar = csmgVar.e;
        try {
            try {
                fctl.b(obj2);
            } catch (egdj e3) {
                e = e3;
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "forceUpdateSpatulaSettingsForAccount", 89, "SpatulaSettingsProxyImpl.kt")).t("Forced update to Spatula settings with invalid account name: %s", e.getCause());
                eieuVarH = eieuVar;
                efwoVar = null;
                if (efwoVar == null) {
                }
            }
        } catch (Throwable th5) {
            eieuVar2 = eieuVar;
            th = th5;
            throw th;
        }
        efwo efwoVar2 = (efwo) obj2;
        eieuVarH = eieuVar;
        efwoVar = efwoVar2;
        if (efwoVar == null) {
            fctxVar = null;
            fczl.a(eieuVarH, null);
            return fctxVar;
        }
        csmgVar.e = eieuVarH;
        csmgVar.a = efwoVar;
        csmgVar.d = 2;
        Object objE = e(efwoVar, csmgVar);
        if (objE != obj3) {
            eieuVar2 = eieuVarH;
            obj2 = objE;
            obj = efwoVar;
            csmb csmbVar2 = (csmb) obj2;
            this.d.d(obj, csmbVar2);
            ekrw ekrwVarH22 = a.h();
            ekrwVarH22.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "forceUpdateSpatulaSettingsForAccount", 95, "SpatulaSettingsProxyImpl.kt")).t("Force updated Spatula settings %s.", csmbVar2);
            this.f = csmbVar2;
            fctxVar = fctx.a;
            eieuVarH = eieuVar2;
            fczl.a(eieuVarH, null);
            return fctxVar;
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.csmf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        csmi csmiVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof csmi) {
            csmiVar = (csmi) fcxyVar;
            int i = csmiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csmiVar.c = i - Integer.MIN_VALUE;
            } else {
                csmiVar = new csmi(this, fcxyVar);
            }
        }
        Object obj = csmiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csmiVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(csmiVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("SpatulaSettingsProxyImpl.getSpatulaSettingsForAccount");
            try {
                awgx awgxVar = this.d;
                csmj csmjVar = new csmj(this, efwoVar, null);
                csmiVar.d = eieuVarH;
                csmiVar.c = 1;
                Object objB = awgxVar.b(efwoVar, csmjVar, csmiVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
                obj = objB;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csmiVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        csmb csmbVar = (csmb) obj;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getSpatulaSettingsForAccount", 67, "SpatulaSettingsProxyImpl.kt")).t("getSpatulaSettingsForAccount settings %s", csmbVar);
        this.f = csmbVar;
        fczl.a(eieuVar, null);
        return csmbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csmf
    public final Object d(fcxy fcxyVar) {
        return eicj.a(this.e, new csml(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0061 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:79:0x0078 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2 A[Catch: dcgc -> 0x0042, dcff -> 0x0045, all -> 0x0061, TryCatch #2 {all -> 0x0061, blocks: (B:14:0x003d, B:50:0x00b5, B:57:0x00c2, B:58:0x00cd, B:60:0x00d4, B:61:0x00f7, B:28:0x005d), top: B:73:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cd A[Catch: dcgc -> 0x0042, dcff -> 0x0045, all -> 0x0061, TRY_LEAVE, TryCatch #2 {all -> 0x0061, blocks: (B:14:0x003d, B:50:0x00b5, B:57:0x00c2, B:58:0x00cd, B:60:0x00d4, B:61:0x00f7, B:28:0x005d), top: B:73:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v0, types: [csmm] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v8, types: [eieu] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(efwo efwoVar, fcxy fcxyVar) {
        csmh csmhVar;
        ?? r3;
        Throwable th;
        ?? H;
        eieu eieuVar;
        Object obj;
        eieu eieuVar2;
        Object obj2;
        String str;
        eieu eieuVar3;
        SpatulaSettingPreference spatulaSettingPreference;
        csmb csmbVar;
        Object obj3;
        if (fcxyVar instanceof csmh) {
            csmh csmhVar2 = (csmh) fcxyVar;
            int i = csmhVar2.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csmhVar2.c = i - Integer.MIN_VALUE;
                csmhVar = csmhVar2;
            } else {
                csmhVar = new csmh(this, fcxyVar);
            }
        }
        Object obj4 = csmhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csmhVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj4);
                if (!eicg.b(csmhVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                H = eiiy.h("SpatulaSettingsProxyImpl.getSpatulaSettings");
                try {
                    if (crtr.c()) {
                        csmhVar.d = H;
                        csmhVar.c = 1;
                        Object objF = f(efwoVar, csmhVar);
                        H = H;
                        if (objF != fcylVar) {
                            eieuVar2 = H;
                            obj2 = objF;
                            fczl.a(eieuVar2, null);
                            return obj2;
                        }
                    } else {
                        ListenableFuture listenableFutureB = this.c.b(efwoVar);
                        csmhVar.d = H;
                        csmhVar.c = 2;
                        Object objC = fdxs.c(listenableFutureB, csmhVar);
                        H = H;
                        if (objC != fcylVar) {
                            eieuVar = H;
                            obj = objC;
                            str = (String) obj;
                            if (str == null) {
                            }
                        }
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    csmhVar = H;
                    th = th;
                    r3 = csmhVar;
                    throw th;
                }
            }
            if (i2 == 1) {
                eieuVar2 = csmhVar.d;
                fctl.b(obj4);
                obj2 = obj4;
                fczl.a(eieuVar2, null);
                return obj2;
            }
            if (i2 == 2) {
                eieuVar = csmhVar.d;
                try {
                    fctl.b(obj4);
                    obj = obj4;
                    str = (String) obj;
                    if (str == null) {
                        try {
                            defn defnVarA = this.b.a(str);
                            csmhVar.d = eieuVar;
                            csmhVar.c = 3;
                            Object objA = febo.a(defnVarA, csmhVar);
                            H = objA;
                            if (objA != fcylVar) {
                                eieuVar3 = eieuVar;
                                obj3 = objA;
                                spatulaSettingPreference = (SpatulaSettingPreference) obj3;
                                if (spatulaSettingPreference != null) {
                                }
                            }
                            return fcylVar;
                        } catch (dcff e) {
                            e = e;
                            eieuVar3 = eieuVar;
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleSpam");
                            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getSpatulaSettings", 148, "SpatulaSettingsProxyImpl.kt")).q("fail to get Spatula settings.");
                            csmbVar = new csmb(false, false, 7);
                            fczl.a(eieuVar3, null);
                            return csmbVar;
                        } catch (dcgc e2) {
                            e = e2;
                            eieuVar3 = eieuVar;
                            ekrw ekrwVarJ2 = a.j();
                            ekrwVarJ2.X(eksq.a, "BugleSpam");
                            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getSpatulaSettings", 154, "SpatulaSettingsProxyImpl.kt")).q("fail to get Spatula settings.");
                            csmbVar = new csmb(false, false, 7);
                            fczl.a(eieuVar3, null);
                            return csmbVar;
                        }
                    }
                    eieuVar3 = eieuVar;
                    spatulaSettingPreference = null;
                    if (spatulaSettingPreference != null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r3 = eieuVar;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        fczl.a(r3, th);
                        throw th4;
                    }
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar3 = csmhVar.d;
                try {
                    fctl.b(obj4);
                    obj3 = obj4;
                    spatulaSettingPreference = (SpatulaSettingPreference) obj3;
                    csmbVar = spatulaSettingPreference != null ? new csmb(g(spatulaSettingPreference), false, 6) : new csmb(false, false, 7);
                } catch (dcff e3) {
                    e = e3;
                    ekrw ekrwVarJ3 = a.j();
                    ekrwVarJ3.X(eksq.a, "BugleSpam");
                    ((ekrd) ((ekrd) ekrwVarJ3).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getSpatulaSettings", 148, "SpatulaSettingsProxyImpl.kt")).q("fail to get Spatula settings.");
                    csmbVar = new csmb(false, false, 7);
                    fczl.a(eieuVar3, null);
                    return csmbVar;
                } catch (dcgc e4) {
                    e = e4;
                    ekrw ekrwVarJ22 = a.j();
                    ekrwVarJ22.X(eksq.a, "BugleSpam");
                    ((ekrd) ((ekrd) ekrwVarJ22).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getSpatulaSettings", 154, "SpatulaSettingsProxyImpl.kt")).q("fail to get Spatula settings.");
                    csmbVar = new csmb(false, false, 7);
                    fczl.a(eieuVar3, null);
                    return csmbVar;
                }
            }
            fczl.a(eieuVar3, null);
            return csmbVar;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x003e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0022 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        if (r9 != r2) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r8v0, types: [efwo] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        csmk csmkVar;
        csmb csmbVar;
        Closeable closeable;
        eieu eieuVar;
        if (fcxyVar instanceof csmk) {
            csmkVar = (csmk) fcxyVar;
            int i = csmkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csmkVar.c = i - Integer.MIN_VALUE;
            } else {
                csmkVar = new csmk(this, fcxyVar);
            }
        }
        Object objA = csmkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csmkVar.c;
        try {
            try {
            } catch (Exception e) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/SpatulaSettingsProxyImpl", "getSpatulaSettingsForAccountId", 170, "SpatulaSettingsProxyImpl.kt")).q("failed to get Spatula settings.");
                csmbVar = new csmb(false, false, 7);
                closeable = efwoVar;
            }
            if (i2 == 0) {
                fctl.b(objA);
                if (!eicg.b(csmkVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieu eieuVarH = eiiy.h("SpatulaSettingsProxyImpl#getSpatulaSettingsForAccountId");
                try {
                    ListenableFuture listenableFutureB = this.c.b(efwoVar);
                    csmkVar.d = eieuVarH;
                    csmkVar.c = 1;
                    Object objC = fdxs.c(listenableFutureB, csmkVar);
                    if (objC != fcylVar) {
                        objA = objC;
                        eieuVar = eieuVarH;
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    efwoVar = eieuVarH;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(efwoVar, th);
                        throw th2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieu eieuVar2 = csmkVar.d;
                fctl.b(objA);
                efwoVar = eieuVar2;
                SpatulaSettingPreference spatulaSettingPreference = (SpatulaSettingPreference) objA;
                csmbVar = new csmb(g(spatulaSettingPreference), spatulaSettingPreference.b, 2);
                closeable = efwoVar;
                fczl.a(closeable, null);
                return csmbVar;
            }
            eieu eieuVar3 = csmkVar.d;
            fctl.b(objA);
            eieuVar = eieuVar3;
            String str = (String) objA;
            if (str == null) {
                str = "";
            }
            defn defnVarA = this.b.a(str);
            csmkVar.d = eieuVar;
            csmkVar.c = 2;
            objA = febo.a(defnVarA, csmkVar);
            efwoVar = eieuVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
