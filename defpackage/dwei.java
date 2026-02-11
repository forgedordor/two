package defpackage;

import android.content.Context;
import android.util.Base64;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwei {
    public static final /* synthetic */ int a = 0;
    private static final ekgp b = ekgp.m(eyrc.PHOTO, "photos", eyrc.RICH_CARD, "rich_card");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dvyz a(dwje dwjeVar, ezol ezolVar, List list) {
        dwpx dwpxVarB = dweb.b(ezolVar, dwjeVar);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ezol ezolVar2 = (ezol) it.next();
            dwpk dwpkVarA = dweb.a(ezolVar2);
            if (dwpkVarA != null) {
                arrayList.add(dwpkVarA);
            } else {
                dvhv.a("MsgProtoConverter", "Failed to convert Id: " + ezolVar2.c + " to ContactId");
            }
        }
        dvzy dvzyVar = new dvzy();
        dvzyVar.b(arrayList);
        return new dvzp(dwpxVarB, dvzyVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwpk b(eysq eysqVar) {
        eypt eyptVar = eysqVar.k;
        if (eyptVar == null) {
            eyptVar = eypt.a;
        }
        return eysqVar.c == 5 ? dweg.a((eypt) eysqVar.d) : dweg.a(eyptVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x018b, code lost:
    
        if ((r2.g == 151 ? (defpackage.eyqj) r2.h : defpackage.eyqj.a).h == 1) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ejwi c(ejwi ejwiVar, dwje dwjeVar, Context context, Map map, dwhr dwhrVar) {
        dwqt dwqtVar;
        eyrc eyrcVarB;
        boolean z;
        ejwi ejwiVarJ;
        ejwi ejwiVarJ2;
        ejwi ejwiVarJ3;
        eyta eytaVar;
        int i;
        int i2;
        if (ejwiVar.g()) {
            Object objC = ejwiVar.c();
            dvhv.a("MsgProtoConverter", "LighterMessage received: ".concat(objC.toString()));
            eysq eysqVar = (eysq) objC;
            eyph eyphVar = eysqVar.l;
            if (eyphVar == null) {
                eyphVar = eyph.a;
            }
            dwpx dwpxVarA = dwee.a(dwjeVar, eyphVar);
            dwpk dwpkVarB = b(eysqVar);
            dwqk dwqkVarT = dwqw.t();
            dwqkVarT.h(eysqVar.t);
            int i3 = eysqVar.t;
            int i4 = 4;
            int i5 = 2;
            int i6 = i3 != 0 ? i3 != 1 ? i3 != 2 ? 0 : 4 : 3 : 2;
            if (i6 == 0) {
                i6 = 1;
            }
            int i7 = i6 - 2;
            if (i7 == 0) {
                dwqtVar = dwld.a;
            } else if (i7 != 1) {
                if (i7 != 2) {
                    dwqkVarT.r();
                } else {
                    dwqr dwqrVarK = dwqs.k();
                    eypd eypdVar = (eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).c;
                    if (eypdVar == null) {
                        eypdVar = eypd.a;
                    }
                    ejwi ejwiVarB = dwdv.b(eypdVar, ejud.a, ejwi.j(eysqVar.i));
                    dwjk dwjkVarF = dwjr.f();
                    dwjkVarF.t();
                    dwqrVarK.b((dwjr) ejwiVarB.e(dwjkVarF.a()));
                    dwqrVarK.d((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).d);
                    dwqrVarK.k((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).f);
                    dwqrVarK.e((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).e);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    dvhn.a();
                    dwqrVarK.f((int) (timeUnit.toSeconds(System.currentTimeMillis()) + (eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).f));
                    eypr eyprVar = (eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).g;
                    if (eyprVar == null) {
                        eyprVar = eypr.a;
                    }
                    dwqrVarK.i(dwef.a(eyprVar));
                    dwqrVarK.j((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).h);
                    dwqrVarK.h((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).i);
                    dwqrVarK.c((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).k);
                    dwqrVarK.g((eysqVar.g == 151 ? (eyqj) eysqVar.h : eyqj.a).j);
                    ((dwnp) dwqkVarT).c = new dwlf(dwqrVarK.a());
                }
                if (!dvjj.c().a().contains(Integer.valueOf(eysqVar.s)) || eysqVar.s == 0) {
                    dwqkVarT.c(-1);
                    int i8 = eysqVar.n;
                    eyrcVarB = eyrc.b(i8);
                    if (eyrcVarB == null) {
                        eyrcVarB = eyrc.UNRECOGNIZED;
                    }
                    if (eyrcVarB != eyrc.EVENT) {
                        int iB = eyrg.b((eysqVar.e == 105 ? (eysn) eysqVar.f : eysn.a).c);
                        if (iB == 0) {
                            iB = 1;
                        }
                        int i9 = iB - 2;
                        if (i9 == 2) {
                            eyph eyphVar2 = eysqVar.l;
                            if (eyphVar2 == null) {
                                eyphVar2 = eyph.a;
                            }
                            dwpx dwpxVarA2 = dwee.a(dwjeVar, eyphVar2);
                            dwpk dwpkVarB2 = b(eysqVar);
                            if (((dwis) dwpxVarA2).a.equals(dwpkVarB2)) {
                                ejwiVarJ2 = ejud.a;
                            } else {
                                try {
                                    evqe evqeVar = (((eysq) objC).e == 105 ? (eysn) ((eysq) objC).f : eysn.a).d;
                                    if (evqeVar == null) {
                                        evqeVar = evqe.a;
                                    }
                                    eyte eyteVar = (eyte) evsn.parseFrom(eyte.a, evqeVar.c, evrr.a());
                                    int i10 = eyteVar.b;
                                    if (i10 == 0) {
                                        i4 = 2;
                                    } else if (i10 == 1) {
                                        i4 = 3;
                                    } else if (i10 != 2) {
                                        i4 = 0;
                                    }
                                    if (i4 == 0) {
                                        i4 = 1;
                                    }
                                    int i11 = i4 - 2;
                                    int i12 = i11 != 1 ? i11 != 2 ? 0 : 2 : 1;
                                    dwak dwakVar = new dwak();
                                    dwakVar.e(eysqVar.i);
                                    dwakVar.b(dwpxVarA2);
                                    dwakVar.a = dwpkVarB2;
                                    dwakVar.f(i12);
                                    dwakVar.c(eyteVar.c);
                                    dwakVar.d(eysqVar.j);
                                    ejwiVarJ2 = ejwi.j(dwakVar.a());
                                } catch (evtj e) {
                                    dvhv.d("TypingIndicatorProtos", "Failed to parse typing indicator", e);
                                    ejwiVarJ2 = ejud.a;
                                }
                            }
                            if (!ejwiVarJ2.g()) {
                                return ejud.a;
                            }
                            dwai dwaiVar = new dwai();
                            dwaiVar.b = new dvzn((dwbm) ejwiVarJ2.c());
                            dwaiVar.b(true);
                            return ejwi.j(dwaiVar.a());
                        }
                        if (i9 != 4) {
                            if (i9 != 9) {
                                if (i9 != 11) {
                                    dvhv.a("MsgProtoConverter", "UNKNOWN EVENT type LighterMessage received :".concat(Integer.toString((eyrg.b((eysqVar.e == 105 ? (eysn) eysqVar.f : eysn.a).c) != 0 ? r0 : 1) - 2)));
                                    return ejud.a;
                                }
                                try {
                                    evqe evqeVar2 = (((eysq) objC).e == 105 ? (eysn) ((eysq) objC).f : eysn.a).d;
                                    if (evqeVar2 == null) {
                                        evqeVar2 = evqe.a;
                                    }
                                    eypy eypyVar = ((eysw) evsn.parseFrom(eysw.a, evqeVar2.c, evrr.a())).b;
                                    if (eypyVar == null) {
                                        eypyVar = eypy.a;
                                    }
                                    eypy eypyVar2 = eypyVar;
                                    eyph eyphVar3 = eysqVar.l;
                                    if (eyphVar3 == null) {
                                        eyphVar3 = eyph.a;
                                    }
                                    dwah dwahVar = new dwah(dwee.a(dwjeVar, eyphVar3), dwej.a(dwjeVar, context, eypyVar2, dwhrVar, eysqVar.j));
                                    dwai dwaiVar2 = new dwai();
                                    dwaiVar2.b = new dvzk(dwahVar);
                                    dwaiVar2.b(eysqVar.q);
                                    return ejwi.j(dwaiVar2.a());
                                } catch (evtj e2) {
                                    dvhv.d("MsgProtoConverter", "Unable to parse profileUpdate proto.", e2);
                                    return ejud.a;
                                }
                            }
                            try {
                                evqe evqeVar3 = (((eysq) objC).e == 105 ? (eysn) ((eysq) objC).f : eysn.a).d;
                                if (evqeVar3 == null) {
                                    evqeVar3 = evqe.a;
                                }
                                eyoa eyoaVar = (eyoa) evsn.parseFrom(eyoa.a, evqeVar3.c, evrr.a());
                                eyph eyphVar4 = eysqVar.l;
                                if (eyphVar4 == null) {
                                    eyphVar4 = eyph.a;
                                }
                                dwpx dwpxVarA3 = dwee.a(dwjeVar, eyphVar4);
                                int i13 = eyoaVar.b;
                                int i14 = i13 != 0 ? i13 != 1 ? 0 : 3 : 2;
                                if (i14 == 0) {
                                    i14 = 1;
                                }
                                if (i14 - 2 != 1) {
                                    dvhv.c("MsgProtoConverter", a.g(i13, "Unsupported CloudUpdate eventType: "));
                                } else {
                                    try {
                                        evqe evqeVar4 = eyoaVar.c;
                                        if (evqeVar4 == null) {
                                            evqeVar4 = evqe.a;
                                        }
                                        dvzv dvzvVar = new dvzv(new dvza(new dvzx(dwpxVarA3, ((eynt) evsn.parseFrom(eynt.a, evqeVar4.c, evrr.a())).b)));
                                        dwai dwaiVar3 = new dwai();
                                        dwaiVar3.b = new dvzi(dvzvVar);
                                        dwaiVar3.b(true);
                                        return ejwi.j(dwaiVar3.a());
                                    } catch (evtj e3) {
                                        dvhv.d("MsgProtoConverter", "Error parsing DeleteConversationEventDetails: ", e3);
                                        dwhp dwhpVarR = dwhq.r();
                                        dwhpVarR.g(10034);
                                        dwhrVar.b(dwhpVarR.a());
                                    }
                                }
                                return ejud.a;
                            } catch (evtj e4) {
                                dvhv.d("MsgProtoConverter", "Error parsing CloudUpdate LighterMessage: ", e4);
                                dwhp dwhpVarR2 = dwhq.r();
                                dwhpVarR2.g(10033);
                                dwhrVar.b(dwhpVarR2.a());
                                return ejud.a;
                            }
                        }
                        try {
                            evqe evqeVar5 = (((eysq) objC).e == 105 ? (eysn) ((eysq) objC).f : eysn.a).d;
                            if (evqeVar5 == null) {
                                evqeVar5 = evqe.a;
                            }
                            eytaVar = (eyta) evsn.parseFrom(eyta.a, evqeVar5.c, evrr.a());
                            int i15 = eytaVar.c;
                            if (i15 == 0) {
                                i4 = 2;
                            } else if (i15 == 1) {
                                i4 = 3;
                            } else if (i15 != 2) {
                                i4 = i15 != 3 ? 0 : 5;
                            }
                            if (i4 == 0) {
                                i4 = 1;
                            }
                            i = i4 - 2;
                        } catch (evtj e5) {
                            dvhv.d("ReceiptProtos", "Failed to parse receipt", e5);
                            ejwiVarJ3 = ejud.a;
                        }
                        if (i == 1) {
                            i2 = 0;
                        } else if (i == 2) {
                            i2 = 2;
                        } else {
                            if (i != 3) {
                                dvhv.a("ReceiptProtos", "Unrecognized receipt type ".concat(String.valueOf(eysqVar.i)));
                                ejwiVarJ3 = ejud.a;
                                if (ejwiVarJ3.g()) {
                                    return ejud.a;
                                }
                                dwai dwaiVar4 = new dwai();
                                dwaiVar4.b = new dvzm((dwbf) ejwiVarJ3.c());
                                dwaiVar4.b(eysqVar.q);
                                return ejwi.j(dwaiVar4.a());
                            }
                            i2 = 1;
                        }
                        eypt eyptVar = eysqVar.k;
                        if (eyptVar == null) {
                            eyptVar = eypt.a;
                        }
                        dwpk dwpkVarA = dweg.a(eyptVar);
                        eyph eyphVar5 = eysqVar.l;
                        if (eyphVar5 == null) {
                            eyphVar5 = eyph.a;
                        }
                        dwpx dwpxVarA4 = dwee.a(dwjeVar, eyphVar5);
                        ArrayList arrayList = new ArrayList();
                        Iterator<E> it = eytaVar.b.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((eysz) it.next()).b);
                        }
                        dwaf dwafVar = new dwaf();
                        dwafVar.d(eysqVar.i);
                        dwafVar.c(arrayList);
                        dwafVar.b(dwpxVarA4);
                        dwafVar.e(i2);
                        dwafVar.a = dwpkVarA;
                        ejwiVarJ3 = ejwi.j(dwafVar.a());
                        if (ejwiVarJ3.g()) {
                        }
                    } else {
                        eyrc eyrcVarB2 = eyrc.b(i8);
                        if (eyrcVarB2 == null) {
                            eyrcVarB2 = eyrc.UNRECOGNIZED;
                        }
                        switch (eyrcVarB2) {
                            case UNKNOWN:
                                dvhv.c("MsgProtoConverter", "UNKNOWN type LighterMessage received");
                                break;
                            case CUSTOM_VALUE:
                            case AUDIO:
                            case VIDEO:
                            case UNRECOGNIZED:
                                dvhv.e("MsgProtoConverter", "UNSUPPORTED type LighterMessage received");
                                dwqkVarT.t(evqs.b);
                                dwai dwaiVar5 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                    eynl eynlVar = eysqVar.r;
                                    if (eynlVar == null) {
                                        eynlVar = eynl.a;
                                    }
                                    String str = eysqVar.i;
                                    evtg<eynj> evtgVar = eynlVar.d;
                                    String str2 = eynlVar.b;
                                    int i16 = ekgb.d;
                                    ekfw ekfwVar = new ekfw();
                                    for (eynj eynjVar : evtgVar) {
                                        eypd eypdVar2 = eynjVar.f;
                                        if (eypdVar2 == null) {
                                            eypdVar2 = eypd.a;
                                        }
                                        ejwi ejwiVarB2 = dwdv.b(eypdVar2, ejwi.j(str2), ejwi.j(str));
                                        if (ejwiVarB2.g()) {
                                            dwsd dwsdVarF = dwse.f();
                                            dwsdVarF.c(eynjVar.b);
                                            dwsdVarF.f(eynjVar.c);
                                            dwsdVarF.b((dwjr) ejwiVarB2.c());
                                            dwsdVarF.e(eynjVar.e);
                                            eypr eyprVar2 = eynjVar.d;
                                            if (eyprVar2 == null) {
                                                eyprVar2 = eypr.a;
                                            }
                                            if (!eyprVar2.c.H()) {
                                                dwqe dwqeVarF = dwqf.f();
                                                eypr eyprVar3 = eynjVar.d;
                                                if (eyprVar3 == null) {
                                                    eyprVar3 = eypr.a;
                                                }
                                                dwqeVarF.d(eyprVar3.c.I());
                                                eypr eyprVar4 = eynjVar.d;
                                                if (eyprVar4 == null) {
                                                    eyprVar4 = eypr.a;
                                                }
                                                dwqeVarF.f(eyprVar4.e);
                                                eypr eyprVar5 = eynjVar.d;
                                                if (eyprVar5 == null) {
                                                    eyprVar5 = eypr.a;
                                                }
                                                dwqeVarF.c(eyprVar5.d);
                                                eypr eyprVar6 = eynjVar.d;
                                                if (eyprVar6 == null) {
                                                    eyprVar6 = eypr.a;
                                                }
                                                dwqeVarF.e(eyprVar6.g);
                                                eypr eyprVar7 = eynjVar.d;
                                                if (((eyprVar7 == null ? eypr.a : eyprVar7).b & 1) != 0) {
                                                    if (eyprVar7 == null) {
                                                        eyprVar7 = eypr.a;
                                                    }
                                                    eyax eyaxVar = eyprVar7.f;
                                                    if (eyaxVar == null) {
                                                        eyaxVar = eyax.a;
                                                    }
                                                    dwqeVarF.b(dwdw.a(eyaxVar));
                                                }
                                                dwsdVarF.d(dwqeVarF.a());
                                            }
                                            ekfwVar.h(dwsdVarF.a());
                                        }
                                    }
                                    ekgb ekgbVarG = ekfwVar.g();
                                    if (ekgbVarG.isEmpty()) {
                                        ejwiVarJ = ejud.a;
                                    } else {
                                        int i17 = eynlVar.e;
                                        if (i17 == 0) {
                                            i4 = 2;
                                        } else if (i17 == 1) {
                                            i4 = 3;
                                        } else if (i17 != 2) {
                                            i4 = 0;
                                        }
                                        if (i4 == 0) {
                                            i4 = 1;
                                        }
                                        int i18 = i4 - 2;
                                        if (i18 == 1) {
                                            i5 = 1;
                                        } else if (i18 != 2) {
                                            ejwiVarJ = ejud.a;
                                        }
                                        dwsf dwsfVarF = dwsg.f();
                                        dwsfVarF.f(ekgbVarG);
                                        dwsfVarF.c(eynlVar.b);
                                        dwsfVarF.e(i5);
                                        if (!eynlVar.c.isEmpty()) {
                                            str = eynlVar.c;
                                        }
                                        dwsfVarF.d(str);
                                        dwsfVarF.b(eynlVar.f);
                                        ejwiVarJ = ejwi.j(dwsfVarF.a());
                                    }
                                    if (ejwiVarJ.g()) {
                                        Object objC2 = ejwiVarJ.c();
                                        dwhp dwhpVarR3 = dwhq.r();
                                        dwhpVarR3.g(10025);
                                        dwhpVarR3.n(dwjeVar.c().f());
                                        dwhpVarR3.o(dwjeVar.d().E());
                                        dwhpVarR3.p(eysqVar.i);
                                        dwhrVar.b(dwhpVarR3.a());
                                        dwaiVar5.a = (dwsg) objC2;
                                    }
                                }
                                return ejwi.j(dwaiVar5.a());
                            case TEXT:
                                dwqkVarT.u((eysqVar.e == 102 ? (eytc) eysqVar.f : eytc.a).b);
                                dwai dwaiVar52 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                }
                                return ejwi.j(dwaiVar52.a());
                            case PHOTO:
                                try {
                                    e(eyrc.PHOTO, dwqkVarT, map, (eysq) objC, dwjeVar);
                                } catch (dwdx unused) {
                                    dvhv.c("MsgProtoConverter", "Photos handler threw an exception it didn't need to");
                                    dwqkVarT.t(evqs.b);
                                    dwqkVarT.c(-1);
                                }
                                dwai dwaiVar522 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                }
                                return ejwi.j(dwaiVar522.a());
                            case EVENT:
                                break;
                            case RICH_TEXT:
                                if (eysqVar.e == 106) {
                                    dwsa dwsaVarA = dwey.a(dwjeVar, context, (eyuw) eysqVar.f, eysqVar.i, dwhrVar);
                                    dwqkVarT.p(dwsaVarA);
                                    dwhp dwhpVarR4 = dwhq.r();
                                    dwhpVarR4.g(23);
                                    dwhpVarR4.p(eysqVar.i);
                                    dwhpVarR4.n(dwjeVar.c().f());
                                    dwhpVarR4.o(dwjeVar.d().E());
                                    dwod dwodVar = (dwod) dwsaVarA;
                                    if (!dwodVar.c) {
                                        synchronized (dwsaVarA) {
                                            if (!((dwod) dwsaVarA).c) {
                                                ekgb ekgbVar = ((dwiw) dwsaVarA).a;
                                                int i19 = ((ekoe) ekgbVar).c;
                                                int i20 = 0;
                                                while (true) {
                                                    if (i20 < i19) {
                                                        boolean zF = ((dwrl) ekgbVar.get(i20)).f();
                                                        i20++;
                                                        if (zF) {
                                                            z = true;
                                                        }
                                                    } else {
                                                        z = false;
                                                    }
                                                }
                                                ((dwod) dwsaVarA).b = z;
                                                ((dwod) dwsaVarA).c = true;
                                            }
                                        }
                                    }
                                    dwhpVarR4.f(true != dwodVar.b ? 111 : 112);
                                    dwhrVar.b(dwhpVarR4.a());
                                } else {
                                    dwqkVarT.t(evqs.b);
                                }
                                dwai dwaiVar5222 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                }
                                return ejwi.j(dwaiVar5222.a());
                            case CHIPS_ONLY:
                                dwqkVarT.q();
                                dwqkVarT.c(-1);
                                dwai dwaiVar52222 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                }
                                return ejwi.j(dwaiVar52222.a());
                            case RICH_CARD:
                                try {
                                    if (e(eyrc.RICH_CARD, dwqkVarT, map, (eysq) objC, dwjeVar)) {
                                        dwhp dwhpVarR5 = dwhq.r();
                                        dwhpVarR5.g(10014);
                                        dwhpVarR5.p(eysqVar.i);
                                        dwhpVarR5.n(dwjeVar.c().f());
                                        dwhpVarR5.o(dwjeVar.d().E());
                                        dwhrVar.b(dwhpVarR5.a());
                                    }
                                } catch (dwdx e6) {
                                    dvhv.d("MsgProtoConverter", "Got unsupported rich card content.", e6);
                                    dwhp dwhpVarR6 = dwhq.r();
                                    dwhpVarR6.g(10015);
                                    dwhpVarR6.p(eysqVar.i);
                                    dwhpVarR6.n(dwjeVar.c().f());
                                    dwhpVarR6.o(dwjeVar.d().E());
                                    dwhpVarR6.f(e6.a);
                                    dwhrVar.b(dwhpVarR6.a());
                                    dwqkVarT.t(evqs.b);
                                    dwqkVarT.c(-1);
                                }
                                dwai dwaiVar522222 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                }
                                return ejwi.j(dwaiVar522222.a());
                            default:
                                dwai dwaiVar5222222 = new dwai(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                                if ((eysqVar.b & 16) != 0) {
                                }
                                return ejwi.j(dwaiVar5222222.a());
                        }
                    }
                } else {
                    eyrc eyrcVarB3 = eyrc.b(eysqVar.n);
                    if (eyrcVarB3 == null) {
                        eyrcVarB3 = eyrc.UNRECOGNIZED;
                    }
                    if (eyrcVarB3 != eyrc.CHIPS_ONLY) {
                        if (eysqVar.t == 2) {
                        }
                        eyss eyssVar = eysqVar.u;
                        if (eyssVar == null) {
                            eyssVar = eyss.a;
                        }
                        int i21 = eyssVar.b;
                        int i22 = i21 != 0 ? i21 != 1 ? 0 : 3 : 2;
                        if (i22 == 0) {
                            i22 = 1;
                        }
                        if (i22 - 2 != 1) {
                            eynu eynuVar = (eynu) eynv.a.createBuilder();
                            eynuVar.copyOnWrite();
                            eynv eynvVar = (eynv) eynuVar.instance;
                            eynvVar.c = eysqVar;
                            eynvVar.b |= 1;
                            dwqkVarT.t(evqs.x(Base64.encode(((eynv) eynuVar.build()).toByteArray(), 8)));
                            dwqkVarT.c(eysqVar.s);
                            return ejwi.j(d(dwqkVarT, eysqVar, dwpkVarB, dwpxVarA, dwjeVar, dwhrVar));
                        }
                        dvhv.a("MsgProtoConverter", "Message dropped due to unsupported capability: " + eysqVar.s);
                        dwhp dwhpVarR7 = dwhq.r();
                        dwhpVarR7.g(15);
                        dwhpVarR7.p(eysqVar.i);
                        dwhpVarR7.n(dwjeVar.c().f());
                        dwhpVarR7.o(dwjeVar.d().E());
                        dwhpVarR7.f(57);
                        dwhrVar.b(dwhpVarR7.a());
                        return ejud.a;
                    }
                }
            } else {
                dwqtVar = dwlg.a;
            }
            ((dwnp) dwqkVarT).c = dwqtVar;
            if (dvjj.c().a().contains(Integer.valueOf(eysqVar.s))) {
                dwqkVarT.c(-1);
                int i82 = eysqVar.n;
                eyrcVarB = eyrc.b(i82);
                if (eyrcVarB == null) {
                }
                if (eyrcVarB != eyrc.EVENT) {
                }
            }
        }
        return ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dwbk d(dwqk dwqkVar, eysq eysqVar, dwpk dwpkVar, dwpx dwpxVar, dwje dwjeVar, dwhr dwhrVar) {
        HashMap map = new HashMap();
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(eysqVar.o);
        for (String str : mapUnmodifiableMap.keySet()) {
            map.put(str, ((evqe) mapUnmodifiableMap.get(str)).toByteString());
        }
        dwqkVar.l(map);
        dwqkVar.f(eysqVar.m);
        eypt eyptVar = eysqVar.k;
        if (eyptVar == null) {
            eyptVar = eypt.a;
        }
        dwpk dwpkVar2 = ((dwis) dwpxVar).a;
        boolean z = dwpkVar.equals(dwpkVar2) || dweg.a(eyptVar).equals(dwpkVar2);
        dwqkVar.g((z || eysqVar.q) ? 1 : 0);
        dwqkVar.j(eysqVar.i);
        dwnp dwnpVar = (dwnp) dwqkVar;
        dwnpVar.e = true != z ? 1 : 2;
        dwqkVar.k(z ? dwqq.OUTGOING_SENT : dwqq.INCOMING_RECEIVED);
        dwqkVar.o(eysqVar.p);
        dwnpVar.a = dwpkVar;
        dwqkVar.e(dwpxVar);
        dwqkVar.n(eysqVar.j);
        dwqw dwqwVarA = dwqkVar.a();
        int i = ((dwnq) dwqwVarA).j;
        if (i != -1) {
            dwhp dwhpVarR = dwhq.r();
            dwhpVarR.g(10011);
            dwhpVarR.n(dwjeVar.c().f());
            dwhpVarR.o(dwjeVar.d().E());
            dwhpVarR.p(eysqVar.i);
            ((dwhn) dwhpVarR).a = ejwi.j(Integer.valueOf(i));
            dwhrVar.b(dwhpVarR.a());
        }
        dwai dwaiVar = new dwai();
        dwaiVar.b = new dvzj(dwqwVarA);
        dwaiVar.b(z || eysqVar.q);
        return dwaiVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean e(eyrc eyrcVar, dwqk dwqkVar, Map map, eysq eysqVar, dwje dwjeVar) {
        String str = (String) b.get(eyrcVar);
        if (map.containsKey(str)) {
            ((dwnp) dwqkVar).b = ((dwdz) map.get(str)).a().a(dwjeVar, eysqVar);
            return true;
        }
        eynu eynuVar = (eynu) eynv.a.createBuilder();
        eynuVar.copyOnWrite();
        eynv eynvVar = (eynv) eynuVar.instance;
        eynvVar.c = eysqVar;
        eynvVar.b |= 1;
        dwqkVar.t(evqs.x(Base64.encode(((eynv) eynuVar.build()).toByteArray(), 8)));
        dwqkVar.c(eysqVar.s);
        return false;
    }
}
