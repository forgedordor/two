package defpackage;

import android.content.Context;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecsb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static exew a(exow exowVar) {
        exev exevVar = (exev) exew.a.createBuilder();
        int i = exowVar.b;
        exevVar.copyOnWrite();
        ((exew) exevVar.instance).b = i;
        int i2 = exowVar.c;
        exevVar.copyOnWrite();
        ((exew) exevVar.instance).c = i2;
        String str = exowVar.d;
        exevVar.copyOnWrite();
        exew exewVar = (exew) exevVar.instance;
        str.getClass();
        exewVar.d = str;
        return (exew) exevVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:208:0x064b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(exne exneVar, exng exngVar, ecsc ecscVar, Context context, String str) {
        int i;
        int i2;
        char c;
        int i3;
        ecsj ecsjVar = ecrz.c;
        if (ecrz.c(fbka.b(ecrz.b))) {
            exhj exhjVar = (exhj) exhk.a.createBuilder();
            if ((exneVar.b & 1) != 0) {
                exrg exrgVar = exneVar.c;
                if (exrgVar == null) {
                    exrgVar = exrg.a;
                }
                exhr exhrVar = (exhr) exhs.a.createBuilder();
                String str2 = exrgVar.b;
                exhrVar.copyOnWrite();
                exhs exhsVar = (exhs) exhrVar.instance;
                str2.getClass();
                exhsVar.b = str2;
                evtg evtgVar = exrgVar.c;
                exhrVar.copyOnWrite();
                exhs exhsVar2 = (exhs) exhrVar.instance;
                evtg evtgVar2 = exhsVar2.c;
                if (!evtgVar2.c()) {
                    exhsVar2.c = evsn.mutableCopy(evtgVar2);
                }
                evpz.addAll(evtgVar, exhsVar2.c);
                boolean z = exrgVar.d;
                exhrVar.copyOnWrite();
                ((exhs) exhrVar.instance).d = z;
                exhs exhsVar3 = (exhs) exhrVar.build();
                exhjVar.copyOnWrite();
                exhk exhkVar = (exhk) exhjVar.instance;
                exhsVar3.getClass();
                exhkVar.c = exhsVar3;
                exhkVar.b |= 1;
            }
            exhl exhlVar = (exhl) exhm.a.createBuilder();
            String str3 = exngVar.e;
            exhlVar.copyOnWrite();
            exhm exhmVar = (exhm) exhlVar.instance;
            str3.getClass();
            exhmVar.e = str3;
            String str4 = exngVar.g;
            exhlVar.copyOnWrite();
            exhm exhmVar2 = (exhm) exhlVar.instance;
            str4.getClass();
            exhmVar2.g = str4;
            if ((exngVar.b & 1) != 0) {
                exqw exqwVar = exngVar.c;
                if (exqwVar == null) {
                    exqwVar = exqw.a;
                }
                exhb exhbVar = (exhb) exhc.a.createBuilder();
                String str5 = exqwVar.b;
                exhbVar.copyOnWrite();
                exhc exhcVar = (exhc) exhbVar.instance;
                str5.getClass();
                exhcVar.b = str5;
                evqs evqsVar = exqwVar.c;
                exhbVar.copyOnWrite();
                exhc exhcVar2 = (exhc) exhbVar.instance;
                evqsVar.getClass();
                exhcVar2.c = evqsVar;
                exhlVar.copyOnWrite();
                exhm exhmVar3 = (exhm) exhlVar.instance;
                exhc exhcVar3 = (exhc) exhbVar.build();
                exhcVar3.getClass();
                exhmVar3.c = exhcVar3;
                exhmVar3.b |= 1;
            }
            if ((exngVar.b & 2) != 0) {
                expq expqVar = exngVar.d;
                if (expqVar == null) {
                    expqVar = expq.a;
                }
                exgd exgdVar = (exgd) exge.a.createBuilder();
                if ((expqVar.b & 1) != 0) {
                    expi expiVar = expqVar.c;
                    if (expiVar == null) {
                        expiVar = expi.a;
                    }
                    exfj exfjVar = (exfj) exfk.a.createBuilder();
                    boolean z2 = expiVar.b;
                    exfjVar.copyOnWrite();
                    ((exfk) exfjVar.instance).b = z2;
                    String str6 = expiVar.c;
                    exfjVar.copyOnWrite();
                    exfk exfkVar = (exfk) exfjVar.instance;
                    str6.getClass();
                    exfkVar.c = str6;
                    exgdVar.copyOnWrite();
                    exge exgeVar = (exge) exgdVar.instance;
                    exfk exfkVar2 = (exfk) exfjVar.build();
                    exfkVar2.getClass();
                    exgeVar.c = exfkVar2;
                    exgeVar.b |= 1;
                }
                if ((expqVar.b & 2) != 0) {
                    exoc exocVar = expqVar.d;
                    if (exocVar == null) {
                        exocVar = exoc.b;
                    }
                    exef exefVar = (exef) exeg.a.createBuilder();
                    String str7 = exocVar.c;
                    exefVar.copyOnWrite();
                    exeg exegVar = (exeg) exefVar.instance;
                    str7.getClass();
                    exegVar.b = str7;
                    String str8 = exocVar.d;
                    exefVar.copyOnWrite();
                    exeg exegVar2 = (exeg) exefVar.instance;
                    str8.getClass();
                    exegVar2.c = str8;
                    String str9 = exocVar.e;
                    exefVar.copyOnWrite();
                    exeg exegVar3 = (exeg) exefVar.instance;
                    str9.getClass();
                    exegVar3.d = str9;
                    ecsj ecsjVar2 = ecrz.c;
                    if (ecrz.c(fblk.b(ecrz.b)) && exocVar.f.size() > 0) {
                        evsx evsxVar = exocVar.f;
                        exefVar.copyOnWrite();
                        exeg exegVar4 = (exeg) exefVar.instance;
                        evsx evsxVar2 = exegVar4.e;
                        if (!evsxVar2.c()) {
                            exegVar4.e = evsn.mutableCopy(evsxVar2);
                        }
                        Iterator<E> it = evsxVar.iterator();
                        while (it.hasNext()) {
                            exegVar4.e.h(((Integer) it.next()).intValue());
                        }
                    }
                    exgdVar.copyOnWrite();
                    exge exgeVar2 = (exge) exgdVar.instance;
                    exeg exegVar5 = (exeg) exefVar.build();
                    exegVar5.getClass();
                    exgeVar2.d = exegVar5;
                    exgeVar2.b |= 2;
                }
                if ((expqVar.b & 4) != 0) {
                    exoi exoiVar = expqVar.e;
                    if (exoiVar == null) {
                        exoiVar = exoi.b;
                    }
                    exeh exehVar = (exeh) exek.a.createBuilder();
                    int i4 = exoiVar.e;
                    exehVar.copyOnWrite();
                    ((exek) exehVar.instance).d = i4;
                    if ((exoiVar.c & 1) != 0) {
                        exog exogVar = exoiVar.d;
                        if (exogVar == null) {
                            exogVar = exog.a;
                        }
                        exei exeiVar = (exei) exej.a.createBuilder();
                        evrj evrjVar = exogVar.b;
                        if (evrjVar == null) {
                            evrjVar = evrj.a;
                        }
                        exeiVar.copyOnWrite();
                        i3 = 1;
                        exej exejVar = (exej) exeiVar.instance;
                        evrjVar.getClass();
                        exejVar.c = evrjVar;
                        exejVar.b |= 1;
                        evrj evrjVar2 = exogVar.c;
                        if (evrjVar2 == null) {
                            evrjVar2 = evrj.a;
                        }
                        exeiVar.copyOnWrite();
                        exej exejVar2 = (exej) exeiVar.instance;
                        evrjVar2.getClass();
                        exejVar2.d = evrjVar2;
                        exejVar2.b |= 2;
                        exehVar.copyOnWrite();
                        exek exekVar = (exek) exehVar.instance;
                        exej exejVar3 = (exej) exeiVar.build();
                        exejVar3.getClass();
                        exekVar.c = exejVar3;
                        exekVar.b |= 1;
                    } else {
                        i3 = 1;
                    }
                    ecsj ecsjVar3 = ecrz.c;
                    if (ecrz.c(fblk.b(ecrz.b)) && exoiVar.f.size() > 0) {
                        evsx evsxVar3 = exoiVar.f;
                        exehVar.copyOnWrite();
                        exek exekVar2 = (exek) exehVar.instance;
                        evsx evsxVar4 = exekVar2.e;
                        if (!evsxVar4.c()) {
                            exekVar2.e = evsn.mutableCopy(evsxVar4);
                        }
                        Iterator<E> it2 = evsxVar3.iterator();
                        while (it2.hasNext()) {
                            exekVar2.e.h(((Integer) it2.next()).intValue());
                        }
                    }
                    exgdVar.copyOnWrite();
                    exge exgeVar3 = (exge) exgdVar.instance;
                    exek exekVar3 = (exek) exehVar.build();
                    exekVar3.getClass();
                    exgeVar3.e = exekVar3;
                    exgeVar3.b |= 4;
                } else {
                    i3 = 1;
                }
                if ((expqVar.b & 8) != 0) {
                    exps expsVar = expqVar.f;
                    if (expsVar == null) {
                        expsVar = exps.a;
                    }
                    exgf exgfVar = (exgf) exgg.a.createBuilder();
                    boolean z3 = expsVar.b;
                    exgfVar.copyOnWrite();
                    ((exgg) exgfVar.instance).b = z3;
                    boolean z4 = expsVar.c;
                    exgfVar.copyOnWrite();
                    ((exgg) exgfVar.instance).c = z4;
                    exgdVar.copyOnWrite();
                    exge exgeVar4 = (exge) exgdVar.instance;
                    exgg exggVar = (exgg) exgfVar.build();
                    exggVar.getClass();
                    exgeVar4.f = exggVar;
                    exgeVar4.b |= 8;
                }
                if (expqVar.g.size() > 0) {
                    for (exqd exqdVar : expqVar.g) {
                        exgl exglVar = (exgl) exgm.a.createBuilder();
                        int i5 = exqdVar.e;
                        exglVar.copyOnWrite();
                        ((exgm) exglVar.instance).d = i5;
                        String str10 = exqdVar.f;
                        exglVar.copyOnWrite();
                        exgm exgmVar = (exgm) exglVar.instance;
                        str10.getClass();
                        exgmVar.e = str10;
                        String str11 = exqdVar.g;
                        exglVar.copyOnWrite();
                        exgm exgmVar2 = (exgm) exglVar.instance;
                        str11.getClass();
                        exgmVar2.f = str11;
                        int i6 = exqdVar.i;
                        exglVar.copyOnWrite();
                        ((exgm) exglVar.instance).h = i6;
                        boolean z5 = exqdVar.j;
                        exglVar.copyOnWrite();
                        ((exgm) exglVar.instance).i = z5;
                        if (exqdVar.h.size() > 0) {
                            for (exre exreVar : exqdVar.h) {
                                exhp exhpVar = (exhp) exhq.a.createBuilder();
                                String str12 = exreVar.d;
                                exhpVar.copyOnWrite();
                                exhq exhqVar = (exhq) exhpVar.instance;
                                str12.getClass();
                                exhqVar.d = str12;
                                if (exreVar.b == 2) {
                                    exhn exhnVar = (exhn) exho.a.createBuilder();
                                    int i7 = (exreVar.b == 2 ? (exrb) exreVar.c : exrb.a).b;
                                    exhnVar.copyOnWrite();
                                    ((exho) exhnVar.instance).b = i7;
                                    exhpVar.copyOnWrite();
                                    exhq exhqVar2 = (exhq) exhpVar.instance;
                                    exho exhoVar = (exho) exhnVar.build();
                                    exhoVar.getClass();
                                    exhqVar2.c = exhoVar;
                                    exhqVar2.b = 2;
                                }
                                exglVar.copyOnWrite();
                                exgm exgmVar3 = (exgm) exglVar.instance;
                                exhq exhqVar3 = (exhq) exhpVar.build();
                                exhqVar3.getClass();
                                evtg evtgVar3 = exgmVar3.g;
                                if (!evtgVar3.c()) {
                                    exgmVar3.g = evsn.mutableCopy(evtgVar3);
                                }
                                exgmVar3.g.add(exhqVar3);
                            }
                        }
                        int i8 = exqdVar.c;
                        int i9 = i8 != 0 ? i8 != 4 ? i8 != 5 ? i8 != 6 ? i8 != 7 ? 0 : 4 : 3 : 2 : i3 : 5;
                        int i10 = i9 - 1;
                        if (i9 == 0) {
                            throw null;
                        }
                        if (i10 == 0) {
                            exqz exqzVar = i8 == 4 ? (exqz) exqdVar.d : exqz.a;
                            exhd exhdVar = (exhd) exhe.a.createBuilder();
                            int i11 = exqzVar.d;
                            exhdVar.copyOnWrite();
                            ((exhe) exhdVar.instance).d = i11;
                            if ((exqzVar.b & 1) != 0) {
                                exnl exnlVar = exqzVar.c;
                                if (exnlVar == null) {
                                    exnlVar = exnl.a;
                                }
                                exdu exduVarF = f(exnlVar);
                                exhdVar.copyOnWrite();
                                exhe exheVar = (exhe) exhdVar.instance;
                                exduVarF.getClass();
                                exheVar.c = exduVarF;
                                exheVar.b |= 1;
                            }
                            exglVar.copyOnWrite();
                            exgm exgmVar4 = (exgm) exglVar.instance;
                            exhe exheVar2 = (exhe) exhdVar.build();
                            exheVar2.getClass();
                            exgmVar4.c = exheVar2;
                            exgmVar4.b = 4;
                        } else if (i10 == i3) {
                            expm expmVar = i8 == 5 ? (expm) exqdVar.d : expm.a;
                            exfz exfzVar = (exfz) exga.a.createBuilder();
                            if ((expmVar.b & 1) != 0) {
                                exnl exnlVar2 = expmVar.c;
                                if (exnlVar2 == null) {
                                    exnlVar2 = exnl.a;
                                }
                                exdu exduVarF2 = f(exnlVar2);
                                exfzVar.copyOnWrite();
                                exga exgaVar = (exga) exfzVar.instance;
                                exduVarF2.getClass();
                                exgaVar.c = exduVarF2;
                                exgaVar.b |= 1;
                            }
                            exglVar.copyOnWrite();
                            exgm exgmVar5 = (exgm) exglVar.instance;
                            exga exgaVar2 = (exga) exfzVar.build();
                            exgaVar2.getClass();
                            exgmVar5.c = exgaVar2;
                            exgmVar5.b = 5;
                        } else if (i10 == 2) {
                            exqi exqiVar = i8 == 6 ? (exqi) exqdVar.d : exqi.a;
                            exgn exgnVar = (exgn) exgo.a.createBuilder();
                            int i12 = exqiVar.b;
                            exgnVar.copyOnWrite();
                            ((exgo) exgnVar.instance).b = i12;
                            int i13 = exqiVar.c;
                            exgnVar.copyOnWrite();
                            ((exgo) exgnVar.instance).c = i13;
                            String str13 = exqiVar.e;
                            exgnVar.copyOnWrite();
                            exgo exgoVar = (exgo) exgnVar.instance;
                            str13.getClass();
                            exgoVar.e = str13;
                            String str14 = exqiVar.f;
                            exgnVar.copyOnWrite();
                            exgo exgoVar2 = (exgo) exgnVar.instance;
                            str14.getClass();
                            exgoVar2.f = str14;
                            if (exqiVar.d.size() > 0) {
                                evsx evsxVar5 = exqiVar.d;
                                exgnVar.copyOnWrite();
                                exgo exgoVar3 = (exgo) exgnVar.instance;
                                evsx evsxVar6 = exgoVar3.d;
                                if (!evsxVar6.c()) {
                                    exgoVar3.d = evsn.mutableCopy(evsxVar6);
                                }
                                evpz.addAll(evsxVar5, exgoVar3.d);
                            }
                            exglVar.copyOnWrite();
                            exgm exgmVar6 = (exgm) exglVar.instance;
                            exgo exgoVar4 = (exgo) exgnVar.build();
                            exgoVar4.getClass();
                            exgmVar6.c = exgoVar4;
                            exgmVar6.b = 6;
                        } else if (i10 == 3) {
                            expo expoVar = i8 == 7 ? (expo) exqdVar.d : expo.a;
                            exgb exgbVar = (exgb) exgc.a.createBuilder();
                            String str15 = expoVar.b;
                            exgbVar.copyOnWrite();
                            exgc exgcVar = (exgc) exgbVar.instance;
                            str15.getClass();
                            exgcVar.b = str15;
                            String str16 = expoVar.c;
                            exgbVar.copyOnWrite();
                            exgc exgcVar2 = (exgc) exgbVar.instance;
                            str16.getClass();
                            exgcVar2.c = str16;
                            exglVar.copyOnWrite();
                            exgm exgmVar7 = (exgm) exglVar.instance;
                            exgc exgcVar3 = (exgc) exgbVar.build();
                            exgcVar3.getClass();
                            exgmVar7.c = exgcVar3;
                            exgmVar7.b = 7;
                        }
                        exgdVar.copyOnWrite();
                        exge exgeVar5 = (exge) exgdVar.instance;
                        exgm exgmVar8 = (exgm) exglVar.build();
                        exgmVar8.getClass();
                        evtg evtgVar4 = exgeVar5.g;
                        if (!evtgVar4.c()) {
                            exgeVar5.g = evsn.mutableCopy(evtgVar4);
                        }
                        exgeVar5.g.add(exgmVar8);
                        i3 = 1;
                    }
                }
                i = 7;
                i2 = 6;
                if (expqVar.h.size() > 0) {
                    Iterator<E> it3 = expqVar.h.iterator();
                    while (it3.hasNext()) {
                        int iIntValue = ((Integer) it3.next()).intValue();
                        exgdVar.copyOnWrite();
                        exge exgeVar6 = (exge) exgdVar.instance;
                        evsx evsxVar7 = exgeVar6.h;
                        if (!evsxVar7.c()) {
                            exgeVar6.h = evsn.mutableCopy(evsxVar7);
                        }
                        exgeVar6.h.h(iIntValue);
                    }
                }
                exhlVar.copyOnWrite();
                exhm exhmVar4 = (exhm) exhlVar.instance;
                exge exgeVar7 = (exge) exgdVar.build();
                exgeVar7.getClass();
                exhmVar4.d = exgeVar7;
                exhmVar4.b |= 2;
            } else {
                i = 7;
                i2 = 6;
            }
            if (exngVar.f.size() > 0) {
                for (String str17 : exngVar.f) {
                    switch (str17.hashCode()) {
                        case -2076636191:
                            if (str17.equals("FAILED_TO_FETCH_SURVEY")) {
                                c = 1;
                                break;
                            } else {
                                c = 65535;
                                break;
                            }
                        case -2056938406:
                            if (str17.equals("UNSUPPORTED_CRONET_ENGINE")) {
                                c = 4;
                                break;
                            }
                            break;
                        case -1938530698:
                            if (str17.equals("BACKEND_TIMEOUT")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 1577734254:
                            if (str17.equals("NO_AVAILABLE_SURVEY")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 2076341913:
                            if (str17.equals("TRIGGER_ID_NOT_SET")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    int i14 = c != 0 ? c != 1 ? c != 2 ? c != 3 ? c != 4 ? 2 : i : i2 : 5 : 4 : 3;
                    exhlVar.copyOnWrite();
                    exhm exhmVar5 = (exhm) exhlVar.instance;
                    evsx evsxVar8 = exhmVar5.f;
                    if (!evsxVar8.c()) {
                        exhmVar5.f = evsn.mutableCopy(evsxVar8);
                    }
                    exhmVar5.f.h(i14 - 2);
                }
            }
            ecsa ecsaVarA = ecsa.a();
            exfh exfhVar = (exfh) exfi.a.createBuilder();
            exfhVar.copyOnWrite();
            exfi exfiVar = (exfi) exfhVar.instance;
            exhk exhkVar2 = (exhk) exhjVar.build();
            exhkVar2.getClass();
            exfiVar.c = exhkVar2;
            exfiVar.b = 2;
            exfhVar.copyOnWrite();
            exfi exfiVar2 = (exfi) exfhVar.instance;
            exhm exhmVar6 = (exhm) exhlVar.build();
            exhmVar6.getClass();
            exfiVar2.e = exhmVar6;
            exfiVar2.d = 4;
            ecsaVarA.b((exfi) exfhVar.build(), ecscVar.b(), ecscVar.a(), context, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(ecsc ecscVar, Context context, String str) {
        ecsj ecsjVar = ecrz.c;
        if (ecrz.c(fbka.b(ecrz.b))) {
            ecsa ecsaVarA = ecsa.a();
            exhv exhvVar = (exhv) exhx.a.createBuilder();
            exhvVar.copyOnWrite();
            ((exhx) exhvVar.instance).b = 0;
            exhvVar.copyOnWrite();
            ((exhx) exhvVar.instance).c = exhw.a(6);
            ecsaVarA.d((exhx) exhvVar.build(), ecscVar.b(), ecscVar.a(), context, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(ecsc ecscVar, Context context, String str) {
        ecsj ecsjVar = ecrz.c;
        if (ecrz.c(fbka.b(ecrz.b))) {
            ecsa ecsaVarA = ecsa.a();
            exhv exhvVar = (exhv) exhx.a.createBuilder();
            exhvVar.copyOnWrite();
            ((exhx) exhvVar.instance).b = 0;
            exhvVar.copyOnWrite();
            ((exhx) exhvVar.instance).c = exhw.a(8);
            ecsaVarA.d((exhx) exhvVar.build(), ecscVar.b(), ecscVar.a(), context, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(ecsc ecscVar, Context context, String str) {
        ecsj ecsjVar = ecrz.c;
        if (ecrz.c(fbka.b(ecrz.b))) {
            ecsa ecsaVarA = ecsa.a();
            exhv exhvVar = (exhv) exhx.a.createBuilder();
            exhvVar.copyOnWrite();
            ((exhx) exhvVar.instance).b = 0;
            exhvVar.copyOnWrite();
            ((exhx) exhvVar.instance).c = exhw.a(7);
            ecsaVarA.d((exhx) exhvVar.build(), ecscVar.b(), ecscVar.a(), context, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static exdu f(exnl exnlVar) {
        exdt exdtVar = (exdt) exdu.a.createBuilder();
        for (exnj exnjVar : exnlVar.b) {
            exdr exdrVar = (exdr) exds.a.createBuilder();
            int i = exnjVar.c;
            exdrVar.copyOnWrite();
            ((exds) exdrVar.instance).b = i;
            int i2 = exnjVar.d;
            exdrVar.copyOnWrite();
            ((exds) exdrVar.instance).c = i2;
            String str = exnjVar.e;
            exdrVar.copyOnWrite();
            exds exdsVar = (exds) exdrVar.instance;
            str.getClass();
            exdsVar.d = str;
            boolean z = exnjVar.f;
            exdrVar.copyOnWrite();
            ((exds) exdrVar.instance).e = z;
            exdtVar.copyOnWrite();
            exdu exduVar = (exdu) exdtVar.instance;
            exds exdsVar2 = (exds) exdrVar.build();
            exdsVar2.getClass();
            evtg evtgVar = exduVar.b;
            if (!evtgVar.c()) {
                exduVar.b = evsn.mutableCopy(evtgVar);
            }
            exduVar.b.add(exdsVar2);
        }
        return (exdu) exdtVar.build();
    }
}
