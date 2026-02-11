package defpackage;

import androidx.car.app.model.Alert;
import j$.util.Map;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpe {
    public final ascy b;
    public final fduf c;
    public final fduf d;
    private final fcsu g;
    private final fdjx h;
    private Map i;
    private final fdlr j;
    private static final Map e = fcwa.g(new fcti("Screen_Effects_Olympics", "olympics_effect.binarypb"), new fcti("Screen_Effects_Pride", "pride_effect.binarypb"), new fcti("Screen_Effects_Fireworks", "fireworks_effect.binarypb"), new fcti("Screen_Effects_Fall", "fall_effect.binarypb"), new fcti("Screen_Effects_Winter", "winter_effect.binarypb"), new fcti("Screen_Effects_Spring", "spring_effect.binarypb"), new fcti("Screen_Effects_Summer", "summer_effect.binarypb"), new fcti("Screen_Effects_Celebrate", "celebrate_effect.binarypb"), new fcti("Screen_Effects_Goodmorning", "good_morning_effect.binarypb"), new fcti("Screen_Effects_Poop", "poop_effect.binarypb"), new fcti("Screen_Effects_Anger", "anger_effect.binarypb"), new fcti("Screen_Effects_Laugh", "laugh_effect.binarypb"), new fcti("Screen_Effects_Love", "love_effect.binarypb"), new fcti("Screen_Effects_Surprise", "surprise_effect.binarypb"), new fcti("Screen_Effects_Thumbsup", "thumbs_up_effect.binarypb"), new fcti("Screen_Effects_Thumbsdown", "thumbs_down_effect.binarypb"), new fcti("Screen_Effects_Sad", "sad_effect.binarypb"), new fcti("Screen_Effects_Drumroll", "drumroll_effect.binarypb"), new fcti("Screen_Effects_Applause", "applause_effect.binarypb"), new fcti("Screen_Effects_Halloween", "halloween_effect.binarypb"), new fcti("Screen_Effects_Diwali", "diwali_effect.binarypb"), new fcti("Screen_Effects_Goodnight", "good_night_effect.binarypb"), new fcti("Screen_Effects_Thanksgiving", "thanksgiving_effect.binarypb"), new fcti("Screen_Effects_Hannukah", "hannukah_effect.binarypb"), new fcti("Screen_Effects_Christmas", "christmas_effect.binarypb"), new fcti("Screen_Effects_Easter", "easter_effect.binarypb"), new fcti("Screen_Effects_Lunarnewyear", "lunar_new_year_effect.binarypb"), new fcti("Screen_Effects_Placeholderone", "placeholder_one_effect.binarypb"), new fcti("Screen_Effects_Placeholdertwo", "placeholder_two_effect.binarypb"), new fcti("Screen_Effects_Placeholderthree", "placeholder_three_effect.binarypb"));
    public static final Map a = fcwa.g(new fcti("Screen_Effects_Olympics", 1), new fcti("Screen_Effects_Pride", 2), new fcti("Screen_Effects_Fireworks", 3), new fcti("Screen_Effects_Fall", 4), new fcti("Screen_Effects_Winter", 5), new fcti("Screen_Effects_Spring", 6), new fcti("Screen_Effects_Summer", 7), new fcti("Screen_Effects_Celebrate", 8), new fcti("Screen_Effects_Goodmorning", 9), new fcti("Screen_Effects_Poop", 10), new fcti("Screen_Effects_Anger", 11), new fcti("Screen_Effects_Laugh", 12), new fcti("Screen_Effects_Love", 13), new fcti("Screen_Effects_Surprise", 14), new fcti("Screen_Effects_Thumbsup", 15), new fcti("Screen_Effects_Thumbsdown", 16), new fcti("Screen_Effects_Sad", 17), new fcti("Screen_Effects_Drumroll", 18), new fcti("Screen_Effects_Applause", 19), new fcti("Screen_Effects_Halloween", 20), new fcti("Screen_Effects_Diwali", 21), new fcti("Screen_Effects_Goodnight", 22), new fcti("Screen_Effects_Thanksgiving", 23), new fcti("Screen_Effects_Hannukah", 24), new fcti("Screen_Effects_Christmas", 25), new fcti("Screen_Effects_Easter", 26), new fcti("Screen_Effects_Lunarnewyear", 27), new fcti("Screen_Effects_Placeholderone", 97), new fcti("Screen_Effects_Placeholdertwo", 98), new fcti("Screen_Effects_Placeholderthree", 99));
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/screeneffects/ScreenEffectAnimationsRepository");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpe(fcsu fcsuVar, fdjx fdjxVar, ascy ascyVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.g = fcsuVar;
        this.h = fdjxVar;
        this.b = ascyVar;
        this.c = fdvf.a(e);
        this.d = fdvf.a(a);
        this.j = auvw.k(fdjxVar, null, null, new zpb(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(String str) {
        return ((Number) Map.EL.getOrDefault((java.util.Map) this.d.c(), str, Integer.valueOf(Alert.DURATION_SHOW_INDEFINITELY))).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fcxy fcxyVar) throws Throwable {
        zpc zpcVar;
        fdlr fdlrVar;
        java.util.Map map;
        if (fcxyVar instanceof zpc) {
            zpcVar = (zpc) fcxyVar;
            int i = zpcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpcVar.c = i - Integer.MIN_VALUE;
            } else {
                zpcVar = new zpc(this, fcxyVar);
            }
        }
        Object obj = zpcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zpcVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdlr fdlrVar2 = this.j;
            if (fdlrVar2 == null) {
                fdbq.c("preloadJob");
                fdlrVar = null;
            } else {
                fdlrVar = fdlrVar2;
            }
            if (!fdlrVar.y()) {
                if (fdlrVar2 == null) {
                    fdbq.c("preloadJob");
                    fdlrVar2 = null;
                }
                zpcVar.d = str;
                zpcVar.c = 1;
                if (fdlrVar2.o(zpcVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zpcVar.d;
            fctl.b(obj);
        }
        if (!(this.b.a() ? (java.util.Map) this.c.c() : e).containsKey(str) || (map = this.i) == null) {
            return null;
        }
        return (evxw) map.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, fcxy fcxyVar) throws Throwable {
        zpd zpdVar;
        if (fcxyVar instanceof zpd) {
            zpdVar = (zpd) fcxyVar;
            int i = zpdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpdVar.c = i - Integer.MIN_VALUE;
            } else {
                zpdVar = new zpd(this, fcxyVar);
            }
        }
        Object objHJ = zpdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zpdVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objHJ);
                ejly ejlyVar = (ejly) this.g.b();
                str.getClass();
                ejgz ejgzVar = (ejgz) ejha.a.createBuilder();
                ejgzVar.getClass();
                ejhb ejhbVar = (ejhb) ejhc.a.createBuilder();
                ejhbVar.getClass();
                ejhd.c(str, ejhbVar);
                ejhd.b("screen_effect_suggestions", ejhbVar);
                ejgy.b(ejhd.a(ejhbVar), ejgzVar);
                fcyh fcyhVarB = auus.b(ejlyVar.c(ejgy.a(ejgzVar)), this.h);
                zpdVar.d = str;
                zpdVar.c = 1;
                objHJ = ((fdme) fcyhVarB).hJ(zpdVar);
                if (objHJ == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = zpdVar.d;
                fctl.b(objHJ);
            }
            evrr evrrVarA = evrr.a();
            return (evxw) evsn.parseFrom(evxw.a, (InputStream) objHJ, evrrVarA);
        } catch (Exception e2) {
            ekrd ekrdVarA = f.a(Level.WARNING);
            ekrdVarA.X(eksq.a, "BugleScreenEffects");
            ((ekrd) ekrdVarA.g(e2).h("com/google/android/apps/messaging/conversation2/messagelist/screeneffects/ScreenEffectAnimationsRepository", "loadEffectAssetAsync", 124, "ScreenEffectAnimationsRepository.kt")).t("Could not parse the screen effect %s from mdd", str);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, fcxy fcxyVar) throws Throwable {
        zpf zpfVar;
        if (fcxyVar instanceof zpf) {
            zpfVar = (zpf) fcxyVar;
            int i = zpfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpfVar.c = i - Integer.MIN_VALUE;
            } else {
                zpfVar = new zpf(this, fcxyVar);
            }
        }
        Object objHJ = zpfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zpfVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objHJ);
                ejgz ejgzVar = (ejgz) ejha.a.createBuilder();
                ejhb ejhbVar = (ejhb) ejhc.a.createBuilder();
                ejhbVar.copyOnWrite();
                ejhc ejhcVar = (ejhc) ejhbVar.instance;
                ejhcVar.b |= 2;
                ejhcVar.d = "screen_effect_suggestions";
                ejhbVar.copyOnWrite();
                ejhc ejhcVar2 = (ejhc) ejhbVar.instance;
                str.getClass();
                ejhcVar2.b |= 1;
                ejhcVar2.c = str;
                ejgzVar.copyOnWrite();
                ejha ejhaVar = (ejha) ejgzVar.instance;
                ejhc ejhcVar3 = (ejhc) ejhbVar.build();
                ejhcVar3.getClass();
                ejhaVar.c = ejhcVar3;
                ejhaVar.b |= 1;
                evsn evsnVarBuild = ejgzVar.build();
                evsnVarBuild.getClass();
                fcyh fcyhVarB = auus.b(((ejly) this.g.b()).c((ejha) evsnVarBuild), this.h);
                zpfVar.d = str;
                zpfVar.c = 1;
                objHJ = ((fdme) fcyhVarB).hJ(zpfVar);
                if (objHJ == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = zpfVar.d;
                fctl.b(objHJ);
            }
            String string = esyo.b(new InputStreamReader((InputStream) objHJ, fdfy.a)).toString();
            string.getClass();
            return (java.util.Map) new esyd().j(string, new etcz<java.util.Map<String, ? extends String>>() { // from class: zpe.1
            }.b);
        } catch (Exception e2) {
            ekrd ekrdVarA = f.a(Level.WARNING);
            ekrdVarA.X(eksq.a, "BugleScreenEffects");
            ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/conversation2/messagelist/screeneffects/ScreenEffectAnimationsRepository", "loadMappingFileAsync", 159, "ScreenEffectAnimationsRepository.kt")).D("Could not parse %s through mdd: %s", str, e2.toString());
            return fcvp.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009e -> B:24:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00e8 -> B:31:0x00e9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        zpg zpgVar;
        zpe zpeVar;
        Iterator it;
        LinkedHashMap linkedHashMap;
        Iterator it2;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        if (fcxyVar instanceof zpg) {
            zpgVar = (zpg) fcxyVar;
            int i = zpgVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpgVar.g = i - Integer.MIN_VALUE;
            } else {
                zpgVar = new zpg(this, fcxyVar);
            }
        }
        Object objC = zpgVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = zpgVar.g;
        if (i2 == 0) {
            fctl.b(objC);
            if (this.b.a()) {
                java.util.Map map = (java.util.Map) this.c.c();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(fcwa.a(map.size()));
                zpeVar = this;
                it2 = map.entrySet().iterator();
                linkedHashMap2 = linkedHashMap4;
                linkedHashMap3 = linkedHashMap2;
                if (it2.hasNext()) {
                }
                zpeVar.i = linkedHashMap3;
                return fctx.a;
            }
            java.util.Map map2 = e;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap(fcwa.a(map2.size()));
            zpeVar = this;
            it = map2.entrySet().iterator();
            linkedHashMap = linkedHashMap5;
            if (it.hasNext()) {
            }
        } else {
            if (i2 == 1) {
                Object key = zpgVar.d;
                ?? r3 = zpgVar.c;
                zpeVar = zpgVar.h;
                ?? r6 = zpgVar.b;
                ?? r7 = zpgVar.a;
                fctl.b(objC);
                LinkedHashMap linkedHashMap6 = r3;
                Iterator it3 = r6;
                linkedHashMap6.put(key, (evxw) objC);
                linkedHashMap2 = r7;
                it2 = it3;
                linkedHashMap3 = linkedHashMap2;
                if (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    key = entry.getKey();
                    String str = (String) entry.getValue();
                    zpgVar.a = linkedHashMap2;
                    zpgVar.b = it2;
                    zpgVar.h = zpeVar;
                    zpgVar.c = linkedHashMap2;
                    zpgVar.d = key;
                    zpgVar.g = 1;
                    objC = c(str, zpgVar);
                    if (objC != fcylVar) {
                        r7 = linkedHashMap2;
                        linkedHashMap6 = linkedHashMap2;
                        it3 = it2;
                        linkedHashMap6.put(key, (evxw) objC);
                        linkedHashMap2 = r7;
                        it2 = it3;
                        linkedHashMap3 = linkedHashMap2;
                        if (it2.hasNext()) {
                        }
                    }
                    return fcylVar;
                }
                zpeVar.i = linkedHashMap3;
                return fctx.a;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object key2 = zpgVar.d;
            ?? r4 = zpgVar.c;
            zpeVar = zpgVar.h;
            ?? r62 = zpgVar.b;
            ?? r72 = zpgVar.a;
            fctl.b(objC);
            LinkedHashMap linkedHashMap7 = r4;
            Iterator it4 = r62;
            linkedHashMap7.put(key2, (evxw) objC);
            linkedHashMap = r72;
            it = it4;
            if (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                key2 = entry2.getKey();
                String str2 = (String) entry2.getValue();
                zpgVar.a = linkedHashMap;
                zpgVar.b = it;
                zpgVar.h = zpeVar;
                zpgVar.c = linkedHashMap;
                zpgVar.d = key2;
                zpgVar.g = 2;
                objC = c(str2, zpgVar);
                if (objC != fcylVar) {
                    r72 = linkedHashMap;
                    linkedHashMap7 = linkedHashMap;
                    it4 = it;
                    linkedHashMap7.put(key2, (evxw) objC);
                    linkedHashMap = r72;
                    it = it4;
                    if (it.hasNext()) {
                        linkedHashMap3 = linkedHashMap;
                        zpeVar.i = linkedHashMap3;
                        return fctx.a;
                    }
                }
                return fcylVar;
            }
        }
    }
}
