package defpackage;

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cshf implements csgy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/hades/BugleMoiraiApiV2Impl");
    public final fcsu b;
    public final fcyh c;
    private final eygg d;
    private final fcyh e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cshf(fcsu fcsuVar, eygg eyggVar, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar2) {
        fcsuVar.getClass();
        eyggVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.d = eyggVar;
        this.c = fcyhVar;
        this.e = fcyhVar2;
        this.f = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csgy
    public final Object a(String str, fcxy fcxyVar) {
        if (!TextUtils.isEmpty(str)) {
            return c(cshx.b, dhut.b(str), fcxyVar);
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/hades/BugleMoiraiApiV2Impl", "classifyDestination", 80, "BugleMoiraiApiV2Impl.kt")).q("BugleMoiraiApiV2Impl#classify: empty phone number");
        return new dhvp((String) null, (dhun) null, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csgy
    public final Object b(cspj cspjVar, String str, scg scgVar, sck sckVar, fcxy fcxyVar) {
        return e(cspjVar, str, scgVar, sckVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cshx cshxVar, dhuu dhuuVar, fcxy fcxyVar) throws Throwable {
        cshb cshbVar;
        if (fcxyVar instanceof cshb) {
            cshbVar = (cshb) fcxyVar;
            int i = cshbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshbVar.c = i - Integer.MIN_VALUE;
            } else {
                cshbVar = new cshb(this, fcxyVar);
            }
        }
        Object objA = cshbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cshbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cshbVar.d = dhuuVar;
            cshbVar.c = 1;
            objA = fdin.a(eicg.a(this.e), new cshe(null, this, cshxVar), cshbVar);
            if (objA != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        dhuuVar = cshbVar.d;
        fctl.b(objA);
        cshw cshwVar = (cshw) objA;
        if (cshwVar == null) {
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/util/spam/hades/BugleMoiraiApiV2Impl", "callHadesClassify", 169, "BugleMoiraiApiV2Impl.kt")).q("moiraiApi is null");
            return new dhvp((String) null, (dhun) null, 7);
        }
        fcyh fcyhVar = this.c;
        cshc cshcVar = new cshc(cshwVar, dhuuVar, null);
        cshbVar.d = null;
        cshbVar.c = 2;
        Object objA2 = eicj.a(fcyhVar, cshcVar, cshbVar);
        return objA2 == fcylVar ? fcylVar : objA2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, fcxy fcxyVar) throws Throwable {
        cshd cshdVar;
        if (fcxyVar instanceof cshd) {
            cshdVar = (cshd) fcxyVar;
            int i = cshdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshdVar.c = i - Integer.MIN_VALUE;
            } else {
                cshdVar = new cshd(this, fcxyVar);
            }
        }
        Object objC = cshdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cshdVar.c;
        Locale locale = null;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                crav cravVar = (crav) this.d.b();
                ezdw ezdwVar = (ezdw) ezdx.a.createBuilder();
                ezdwVar.getClass();
                DesugarCollections.unmodifiableList(((ezdx) ezdwVar.instance).b).getClass();
                ezdu ezduVar = (ezdu) ezdv.a.createBuilder();
                ezduVar.getClass();
                eyvw.b(str, ezduVar);
                ezdwVar.b(eyvw.a(ezduVar));
                eiju eijuVarA = cravVar.a(eyvx.a(ezdwVar));
                cshdVar.c = 1;
                objC = fdxs.c(eijuVarA, cshdVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            locale = (Locale) objC;
        } catch (IllegalArgumentException e) {
            csgz.a(e);
        } catch (IllegalStateException e2) {
            csgz.a(e2);
        }
        if (locale == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/hades/BugleMoiraiApiV2Impl", "getLanguage", 244, "BugleMoiraiApiV2Impl.kt")).q("Unable to detect language.");
            return "";
        }
        ekrw ekrwVarG = a.g();
        ekrwVarG.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/util/spam/hades/BugleMoiraiApiV2Impl", "getLanguage", 241, "BugleMoiraiApiV2Impl.kt")).q("Detected language.");
        String language = locale.getLanguage();
        language.getClass();
        return language;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cspj cspjVar, String str, scg scgVar, sck sckVar, fcxy fcxyVar) throws Throwable {
        csha cshaVar;
        String str2;
        if (fcxyVar instanceof csha) {
            cshaVar = (csha) fcxyVar;
            int i = cshaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshaVar.c = i - Integer.MIN_VALUE;
            } else {
                cshaVar = new csha(this, fcxyVar);
            }
        }
        Object objD = cshaVar.a;
        Object obj = fcyl.a;
        int i2 = cshaVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            str2 = cspjVar.b;
            if (str2 == null || fdgn.H(str2)) {
                return new dhvp((String) null, (dhun) null, 7);
            }
            cshaVar.d = str;
            cshaVar.e = scgVar;
            cshaVar.f = sckVar;
            cshaVar.g = str2;
            cshaVar.c = 1;
            objD = d(str2, cshaVar);
            if (objD != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objD);
                return objD;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return objD;
        }
        str2 = cshaVar.g;
        sckVar = cshaVar.f;
        scgVar = cshaVar.e;
        str = cshaVar.d;
        fctl.b(objD);
        String str3 = (String) objD;
        if (((Boolean) ((cczi) crbf.bw.get()).e()).booleanValue()) {
            ((csiv) this.f.b()).a(str3);
        }
        sbs sbsVar = (sbs) sbt.a.createBuilder();
        sbsVar.getClass();
        sbu.c(str2, sbsVar);
        sbu.b(str3, sbsVar);
        sbt sbtVarA = sbu.a(sbsVar);
        sbm sbmVar = (sbm) sbn.a.createBuilder();
        sdh sdhVar = (sdh) sdi.a.createBuilder();
        sdhVar.copyOnWrite();
        sdi sdiVar = (sdi) sdhVar.instance;
        sdiVar.d = sbtVarA;
        sdiVar.b |= 2;
        sdi sdiVar2 = (sdi) sdhVar.build();
        sbmVar.copyOnWrite();
        sbn sbnVar = (sbn) sbmVar.instance;
        sdiVar2.getClass();
        sbnVar.c = sdiVar2;
        sbnVar.b |= 1;
        if (str != null) {
            sdn sdnVar = (sdn) sdo.a.createBuilder();
            sdnVar.getClass();
            scv scvVar = (scv) sdc.a.createBuilder();
            scvVar.getClass();
            sdd.b(str, scvVar);
            sdp.b(sdd.a(scvVar), sdnVar);
            sdo sdoVarA = sdp.a(sdnVar);
            sbmVar.copyOnWrite();
            sbn sbnVar2 = (sbn) sbmVar.instance;
            sbnVar2.e = sdoVarA;
            sbnVar2.b |= 4;
        }
        sde sdeVar = (sde) sdf.a.createBuilder();
        sdeVar.getClass();
        if (scgVar != null) {
            sdeVar.copyOnWrite();
            sdf sdfVar = (sdf) sdeVar.instance;
            sdfVar.d = scgVar;
            sdfVar.b |= 2;
        }
        if (((Boolean) ((cczi) crtr.e.get()).e()).booleanValue() && sckVar != null) {
            sdeVar.copyOnWrite();
            sdf sdfVar2 = (sdf) sdeVar.instance;
            sdfVar2.c = sckVar;
            sdfVar2.b |= 1;
        }
        sdf sdfVar3 = (sdf) sdeVar.build();
        sbmVar.copyOnWrite();
        sbn sbnVar3 = (sbn) sbmVar.instance;
        sdfVar3.getClass();
        sbnVar3.f = sdfVar3;
        sbnVar3.b |= 8;
        evsn evsnVarBuild = sbmVar.build();
        evsnVarBuild.getClass();
        dhuu dhuuVarA = dhut.a((sbn) evsnVarBuild);
        cshx cshxVar = cshx.a;
        cshaVar.d = null;
        cshaVar.e = null;
        cshaVar.f = null;
        cshaVar.g = null;
        cshaVar.c = 3;
        Object objC = c(cshxVar, dhuuVarA, cshaVar);
        return objC == obj ? obj : objC;
    }
}
