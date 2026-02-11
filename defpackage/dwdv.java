package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwdv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static eypd a(dwjr dwjrVar) {
        eypc eypcVar = (eypc) eypd.a.createBuilder();
        h(dwjrVar, eypcVar);
        switch (dwjrVar.d()) {
            case UNKNOWN:
                throw new IllegalArgumentException("Got unknown action type integer.");
            case SEND_MESSAGE:
                eyqk eyqkVar = (eyqk) eyql.a.createBuilder();
                String strD = dwjrVar.b().d().d();
                eyqkVar.copyOnWrite();
                ((eyql) eyqkVar.instance).b = strD;
                String strC = dwjrVar.b().d().c();
                eyqkVar.copyOnWrite();
                ((eyql) eyqkVar.instance).d = strC;
                eyqkVar.copyOnWrite();
                ((eyql) eyqkVar.instance).c = false;
                eyql eyqlVar = (eyql) eyqkVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar = (eypd) eypcVar.instance;
                eyqlVar.getClass();
                eypdVar.d = eyqlVar;
                eypdVar.c = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
                break;
            case PREFILL_MESSAGE:
                eyqk eyqkVar2 = (eyqk) eyql.a.createBuilder();
                String strD2 = dwjrVar.b().c().d();
                eyqkVar2.copyOnWrite();
                ((eyql) eyqkVar2.instance).b = strD2;
                String strC2 = dwjrVar.b().c().c();
                eyqkVar2.copyOnWrite();
                ((eyql) eyqkVar2.instance).d = strC2;
                eyqkVar2.copyOnWrite();
                ((eyql) eyqkVar2.instance).c = true;
                eyql eyqlVar2 = (eyql) eyqkVar2.build();
                eypcVar.copyOnWrite();
                eypd eypdVar2 = (eypd) eypcVar.instance;
                eyqlVar2.getClass();
                eypdVar2.d = eyqlVar2;
                eypdVar2.c = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
                break;
            case CUSTOM_ACTION:
                eyos eyosVar = (eyos) eyot.a.createBuilder();
                String strI = dwjrVar.b().i();
                eyosVar.copyOnWrite();
                ((eyot) eyosVar.instance).b = strI;
                eyot eyotVar = (eyot) eyosVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar3 = (eypd) eypcVar.instance;
                eyotVar.getClass();
                eypdVar3.d = eyotVar;
                eypdVar3.c = 102;
                break;
            case WEB_ACTION:
                eyqw eyqwVar = (eyqw) eyqx.a.createBuilder();
                String strK = dwjrVar.b().k();
                eyqwVar.copyOnWrite();
                ((eyqx) eyqwVar.instance).b = strK;
                eyqx eyqxVar = (eyqx) eyqwVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar4 = (eypd) eypcVar.instance;
                eyqxVar.getClass();
                eypdVar4.d = eyqxVar;
                eypdVar4.c = 103;
                break;
            case OVERLAY_ACTION:
                dwmh dwmhVar = new dwmh();
                dwmhVar.b(dwjrVar.b().f());
                eyqh eyqhVarE = e(dwmhVar.a());
                eypcVar.copyOnWrite();
                eypd eypdVar5 = (eypd) eypcVar.instance;
                eyqhVarE.getClass();
                eypdVar5.d = eyqhVarE;
                eypdVar5.c = 104;
                break;
            case CALL_ACTION:
                eyoo eyooVar = (eyoo) eyop.a.createBuilder();
                String strH = dwjrVar.b().h();
                eyooVar.copyOnWrite();
                ((eyop) eyooVar.instance).b = strH;
                eyop eyopVar = (eyop) eyooVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar6 = (eypd) eypcVar.instance;
                eyopVar.getClass();
                eypdVar6.d = eyopVar;
                eypdVar6.c = 105;
                break;
            case TOMBSTONE_ACTION:
                eyqo eyqoVar = (eyqo) eyqp.a.createBuilder();
                String strJ = dwjrVar.b().j();
                eyqoVar.copyOnWrite();
                ((eyqp) eyqoVar.instance).b = strJ;
                eyqp eyqpVar = (eyqp) eyqoVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar7 = (eypd) eypcVar.instance;
                eyqpVar.getClass();
                eypdVar7.d = eyqpVar;
                eypdVar7.c = 106;
                break;
            case COMPOSED_OVERLAY_ACTION:
                eyqh eyqhVarE2 = e(dwjrVar.b().b());
                eypcVar.copyOnWrite();
                eypd eypdVar8 = (eypd) eypcVar.instance;
                eyqhVarE2.getClass();
                eypdVar8.d = eyqhVarE2;
                eypdVar8.c = 104;
                break;
            case URL_ACTION:
                dwsk dwskVarG = dwjrVar.b().g();
                ArrayList arrayList = new ArrayList();
                ekgb ekgbVarA = dwskVarG.a();
                int i = ((ekoe) ekgbVarA).c;
                for (int i2 = 0; i2 < i; i2++) {
                    dwsj dwsjVar = (dwsj) ekgbVarA.get(i2);
                    eyqu eyquVar = (eyqu) eyqv.a.createBuilder();
                    String strB = dwsjVar.b();
                    eyquVar.copyOnWrite();
                    ((eyqv) eyquVar.instance).b = strB;
                    int iA = dwsjVar.a();
                    eyquVar.copyOnWrite();
                    ((eyqv) eyquVar.instance).c = iA;
                    arrayList.add((eyqv) eyquVar.build());
                }
                eyqs eyqsVar = (eyqs) eyqt.a.createBuilder();
                String strB2 = dwskVarG.b();
                eyqsVar.copyOnWrite();
                ((eyqt) eyqsVar.instance).b = strB2;
                eyqsVar.copyOnWrite();
                eyqt eyqtVar = (eyqt) eyqsVar.instance;
                evtg evtgVar = eyqtVar.c;
                if (!evtgVar.c()) {
                    eyqtVar.c = evsn.mutableCopy(evtgVar);
                }
                evpz.addAll(arrayList, eyqtVar.c);
                eyqt eyqtVar2 = (eyqt) eyqsVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar9 = (eypd) eypcVar.instance;
                eyqtVar2.getClass();
                eypdVar9.d = eyqtVar2;
                eypdVar9.c = 107;
                break;
            case DECORATION_TRANSITION_ACTION:
                eyoy eyoyVar = (eyoy) eyoz.a.createBuilder();
                eyow eyowVar = (eyow) eyox.a.createBuilder();
                ekgb ekgbVarA2 = dwjrVar.b().e().a();
                eyowVar.copyOnWrite();
                eyox eyoxVar = (eyox) eyowVar.instance;
                evtg evtgVar2 = eyoxVar.b;
                if (!evtgVar2.c()) {
                    eyoxVar.b = evsn.mutableCopy(evtgVar2);
                }
                evpz.addAll(ekgbVarA2, eyoxVar.b);
                ekgb ekgbVarB = dwjrVar.b().e().b();
                eyowVar.copyOnWrite();
                eyox eyoxVar2 = (eyox) eyowVar.instance;
                evtg evtgVar3 = eyoxVar2.c;
                if (!evtgVar3.c()) {
                    eyoxVar2.c = evsn.mutableCopy(evtgVar3);
                }
                evpz.addAll(ekgbVarB, eyoxVar2.c);
                eyoyVar.copyOnWrite();
                eyoz eyozVar = (eyoz) eyoyVar.instance;
                eyox eyoxVar3 = (eyox) eyowVar.build();
                eyoxVar3.getClass();
                eyozVar.c = eyoxVar3;
                eyozVar.b |= 1;
                eyoz eyozVar2 = (eyoz) eyoyVar.build();
                eypcVar.copyOnWrite();
                eypd eypdVar10 = (eypd) eypcVar.instance;
                eyozVar2.getClass();
                eypdVar10.d = eyozVar2;
                eypdVar10.c = 108;
                break;
        }
        int iOrdinal = dwjrVar.e().ordinal();
        if (iOrdinal != 6) {
            if (iOrdinal != 8) {
                throw new IllegalArgumentException("Got unknown callback failure action type integer: " + dwjrVar.e().m);
            }
            eyqo eyqoVar2 = (eyqo) eyqp.a.createBuilder();
            String strJ2 = dwjrVar.c().j();
            eyqoVar2.copyOnWrite();
            ((eyqp) eyqoVar2.instance).b = strJ2;
            eyqp eyqpVar2 = (eyqp) eyqoVar2.build();
            eypcVar.copyOnWrite();
            eypd eypdVar11 = (eypd) eypcVar.instance;
            eyqpVar2.getClass();
            eypdVar11.f = eyqpVar2;
            eypdVar11.e = BasePaymentResult.ERROR_REQUEST_TIMEOUT;
        }
        return (eypd) eypcVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ejwi b(eypd eypdVar, ejwi ejwiVar, ejwi ejwiVar2) {
        ejwi ejwiVarJ;
        dwjk dwjkVarF = dwjr.f();
        g(dwjkVarF, eypdVar, ejwiVar, ejwiVar2);
        int iB = eyra.b(eypdVar.j);
        if (iB == 0) {
            iB = 1;
        }
        switch (iB - 2) {
            case 1:
                dwmj dwmjVar = new dwmj();
                dwmjVar.c((eypdVar.c == 101 ? (eyql) eypdVar.d : eyql.a).b);
                dwmjVar.b((eypdVar.c == 101 ? (eyql) eypdVar.d : eyql.a).d);
                dwjq dwjqVarA = dwmjVar.a();
                if ((eypdVar.c == 101 ? (eyql) eypdVar.d : eyql.a).c) {
                    dwjkVarF.l(dwjqVarA);
                    break;
                } else {
                    dwjkVarF.m(dwjqVarA);
                    break;
                }
            case 2:
                dwjkVarF.e((eypdVar.c == 102 ? (eyot) eypdVar.d : eyot.a).b);
                break;
            case 3:
                dwjkVarF.q((eypdVar.c == 103 ? (eyqx) eypdVar.d : eyqx.a).b);
                break;
            case 4:
                eyqh eyqhVar = eypdVar.c == 104 ? (eyqh) eypdVar.d : eyqh.a;
                dwmh dwmhVar = new dwmh();
                if ((1 & eyqhVar.b) != 0) {
                    eyqj eyqjVar = eyqhVar.c;
                    if (eyqjVar == null) {
                        eyqjVar = eyqj.a;
                    }
                    ejwi ejwiVarD = d(eyqjVar);
                    if (ejwiVarD.g()) {
                        dwmhVar.b((dwqs) ejwiVarD.c());
                        if ((eyqhVar.b & 2) == 0) {
                        }
                    } else {
                        ejwiVarJ = ejud.a;
                    }
                } else if ((eyqhVar.b & 2) == 0) {
                    dwnf dwnfVar = new dwnf();
                    eyov eyovVar = eyqhVar.d;
                    if (eyovVar == null) {
                        eyovVar = eyov.a;
                    }
                    dwnfVar.b(eyovVar.d);
                    eyov eyovVar2 = eyqhVar.d;
                    if (eyovVar2 == null) {
                        eyovVar2 = eyov.a;
                    }
                    eyqj eyqjVar2 = eyovVar2.c;
                    if (eyqjVar2 == null) {
                        eyqjVar2 = eyqj.a;
                    }
                    ejwi ejwiVarD2 = d(eyqjVar2);
                    if (ejwiVarD2.g()) {
                        dwnfVar.a = (dwqs) ejwiVarD2.c();
                        dwmhVar.c(dwnfVar.a());
                        ejwiVarJ = ejwi.j(dwmhVar.a());
                    } else {
                        ejwiVarJ = ejud.a;
                    }
                } else {
                    ejwiVarJ = ejwi.j(dwmhVar.a());
                }
                if (!ejwiVarJ.g()) {
                    return ejud.a;
                }
                dwjkVarF.r((dwjo) ejwiVarJ.c());
                return ejwi.j(dwjkVarF.a());
            case 5:
                dwjkVarF.t();
                break;
            case 6:
                dwjkVarF.d((eypdVar.c == 105 ? (eyop) eypdVar.d : eyop.a).b);
                break;
            case 7:
                dwjkVarF.n((eypdVar.c == 106 ? (eyqp) eypdVar.d : eyqp.a).b);
                break;
            case 8:
                eyqt eyqtVar = eypdVar.c == 107 ? (eyqt) eypdVar.d : eyqt.a;
                dwoo dwooVar = new dwoo();
                dwooVar.c(eyqtVar.b);
                int i = ekgb.d;
                ekfw ekfwVar = new ekfw();
                for (eyqv eyqvVar : eyqtVar.c) {
                    dwoq dwoqVar = new dwoq();
                    dwoqVar.b(eyqvVar.b);
                    dwoqVar.c(eyqvVar.c);
                    ekfwVar.h(((ejwt) ejwi.j(dwoqVar.a())).a);
                }
                dwooVar.b(ekfwVar.g());
                dwjkVarF.p((dwsk) ((ejwt) ejwi.j(dwooVar.a())).a);
                break;
            case 9:
                dvhv.e("ActionProtoConverter", "Decoration transitions not enabled.");
                return ejud.a;
            default:
                dvhv.c("ActionProtoConverter", "Unknown or missing action proto type.");
                return ejud.a;
        }
        int i2 = eypdVar.k;
        char c = i2 != 0 ? i2 != 1 ? (char) 0 : (char) 3 : (char) 2;
        if (c != 0 && c == 3) {
            dwjkVarF.i((eypdVar.e == 201 ? (eyqp) eypdVar.f : eyqp.a).b);
        } else {
            dwjkVarF.s();
        }
        return ejwi.j(dwjkVarF.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(int i) {
        switch (dwjj.a(i).ordinal()) {
            case 1:
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
            case 9:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            default:
                return 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ejwi d(eyqj eyqjVar) {
        eypd eypdVar = eyqjVar.c;
        if (eypdVar == null) {
            eypdVar = eypd.a;
        }
        int iB = eyra.b(eypdVar.j);
        if (iB == 0 || iB != 7) {
            return ejud.a;
        }
        dwjk dwjkVarF = dwjr.f();
        eypd eypdVar2 = eyqjVar.c;
        if (eypdVar2 == null) {
            eypdVar2 = eypd.a;
        }
        ejud ejudVar = ejud.a;
        g(dwjkVarF, eypdVar2, ejudVar, ejudVar);
        dwjkVarF.t();
        dwqr dwqrVarK = dwqs.k();
        dwqrVarK.e(eyqjVar.e);
        dwqrVarK.d(eyqjVar.d);
        dwqrVarK.k(eyqjVar.f);
        dwqrVarK.b(dwjkVarF.a());
        eypr eyprVar = eyqjVar.g;
        if (eyprVar == null) {
            eyprVar = eypr.a;
        }
        dwqrVarK.i(dwef.a(eyprVar));
        dwqrVarK.j(eyqjVar.h);
        dwqrVarK.h(eyqjVar.i);
        dwqrVarK.c(eyqjVar.k);
        dwqrVarK.g(eyqjVar.j);
        return ejwi.j(dwqrVarK.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eyqh e(dwjo dwjoVar) {
        eyqg eyqgVar = (eyqg) eyqh.a.createBuilder();
        if (dwjoVar.a().g()) {
            eyqj eyqjVarF = f((dwqs) dwjoVar.a().c());
            eyqgVar.copyOnWrite();
            eyqh eyqhVar = (eyqh) eyqgVar.instance;
            eyqjVarF.getClass();
            eyqhVar.c = eyqjVarF;
            eyqhVar.b |= 1;
        }
        if (dwjoVar.b().g()) {
            Object objC = dwjoVar.b().c();
            eyou eyouVar = (eyou) eyov.a.createBuilder();
            dwqa dwqaVar = (dwqa) objC;
            String strB = dwqaVar.b();
            eyouVar.copyOnWrite();
            ((eyov) eyouVar.instance).d = strB;
            eyqj eyqjVarF2 = f(dwqaVar.a());
            eyouVar.copyOnWrite();
            eyov eyovVar = (eyov) eyouVar.instance;
            eyqjVarF2.getClass();
            eyovVar.c = eyqjVarF2;
            eyovVar.b |= 1;
            eyqgVar.copyOnWrite();
            eyqh eyqhVar2 = (eyqh) eyqgVar.instance;
            eyov eyovVar2 = (eyov) eyouVar.build();
            eyovVar2.getClass();
            eyqhVar2.d = eyovVar2;
            eyqhVar2.b |= 2;
        }
        return (eyqh) eyqgVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eyqj f(dwqs dwqsVar) {
        eypc eypcVar = (eypc) eypd.a.createBuilder();
        if (dwqsVar.c().g()) {
            h((dwjr) dwqsVar.c().c(), eypcVar);
        }
        eyqi eyqiVar = (eyqi) eyqj.a.createBuilder();
        int iA = dwqsVar.a();
        eyqiVar.copyOnWrite();
        ((eyqj) eyqiVar.instance).h = iA;
        if (dwqsVar.d().g()) {
            Object objC = dwqsVar.d().c();
            eyqiVar.copyOnWrite();
            ((eyqj) eyqiVar.instance).d = (evqs) objC;
        }
        if (dwqsVar.e().g()) {
            Object objC2 = dwqsVar.e().c();
            eyqiVar.copyOnWrite();
            ((eyqj) eyqiVar.instance).e = (String) objC2;
        }
        eypcVar.copyOnWrite();
        ((eypd) eypcVar.instance).j = eyra.a(7);
        eypd eypdVar = (eypd) eypcVar.build();
        eyqiVar.copyOnWrite();
        eyqj eyqjVar = (eyqj) eyqiVar.instance;
        eypdVar.getClass();
        eyqjVar.c = eypdVar;
        eyqjVar.b |= 1;
        int iB = dwqsVar.b();
        eyqiVar.copyOnWrite();
        ((eyqj) eyqiVar.instance).f = iB;
        int iA2 = dwqsVar.a();
        eyqiVar.copyOnWrite();
        ((eyqj) eyqiVar.instance).h = iA2;
        return (eyqj) eyqiVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void g(dwjk dwjkVar, eypd eypdVar, ejwi ejwiVar, ejwi ejwiVar2) {
        ejwi ejwiVarJ;
        dwjkVar.c(eypdVar.i);
        if (!eypdVar.g.isEmpty()) {
            dwjkVar.j(eypdVar.g);
        }
        eypt eyptVar = eypdVar.h;
        if (eyptVar == null) {
            eyptVar = eypt.a;
        }
        dwpj dwpjVar = dwpj.UNKNOWN;
        int iB = eyrf.b(eyptVar.b);
        if (iB == 0) {
            iB = 1;
        }
        int i = iB - 2;
        if (i == 1 || i == 2 || i == 3) {
            ejwiVarJ = ejwi.j(new dwkh(dweg.a(eyptVar)));
        } else if (i == 4) {
            dwit dwitVar = new dwit();
            dwitVar.c(eyptVar.c);
            dwitVar.b(eyptVar.e);
            ejwiVarJ = ejwi.j(new dwki(dwitVar.a()));
        } else if (i != 5) {
            ejwiVarJ = ejud.a;
        }
        if (ejwiVarJ.g()) {
            dwjkVar.g((dwjl) ejwiVarJ.c());
        }
        if (ejwiVar.g()) {
            dwjkVar.o((String) ejwiVar.c());
        }
        if (ejwiVar2.g()) {
            dwjkVar.k((String) ejwiVar2.c());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void h(dwjr dwjrVar, eypc eypcVar) {
        long jA = dwjrVar.a();
        eypcVar.copyOnWrite();
        eypd eypdVar = (eypd) eypcVar.instance;
        eypd eypdVar2 = eypd.a;
        eypdVar.i = jA;
        if (dwjrVar.h().g()) {
            Object objC = dwjrVar.h().c();
            eypcVar.copyOnWrite();
            ((eypd) eypcVar.instance).g = (String) objC;
        }
        if (dwjrVar.g().g()) {
            eypt eyptVarC = dweg.c((dwjl) dwjrVar.g().c());
            eypcVar.copyOnWrite();
            eypd eypdVar3 = (eypd) eypcVar.instance;
            eyptVarC.getClass();
            eypdVar3.h = eyptVarC;
            eypdVar3.b |= 1;
        }
        int iC = c(dwjrVar.d().m);
        eypcVar.copyOnWrite();
        ((eypd) eypcVar.instance).j = eyra.a(iC);
        int iOrdinal = dwjj.a(dwjrVar.e().m).ordinal();
        int i = iOrdinal != 6 ? iOrdinal != 8 ? 1 : 3 : 2;
        eypcVar.copyOnWrite();
        eypd eypdVar4 = (eypd) eypcVar.instance;
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        eypdVar4.k = i - 2;
    }
}
