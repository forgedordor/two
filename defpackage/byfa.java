package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byfa implements byfc {
    public static final eksp a = eksp.c("BugleNotifications");
    public static final cqce b = cqce.g("BugleAnnotation", "AnnotationWorker");
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final eosc h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byfa(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, eosc eoscVar, fcsu fcsuVar5) {
        this.f = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.g = fcsuVar4;
        this.h = eoscVar;
        this.e = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d1  */
    @Override // defpackage.byfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a(bppd bppdVar) {
        eiju eijuVarE;
        eiju eijuVarH;
        eiju eijuVarI;
        ejwl.a(d(bppdVar));
        final String strR = bppdVar.r();
        strR.getClass();
        cqce cqceVar = b;
        cqbd cqbdVarD = cqceVar.d();
        cqbdVarD.I("Processing workitem: ");
        cqbdVarD.I(bppdVar.q());
        cqbdVarD.r();
        fcsu fcsuVar = this.f;
        final MessageCoreData messageCoreDataW = ((baxe) this.g.b()).w(bary.b(strR));
        if (messageCoreDataW == null) {
            cqceVar.q("Message deleted, no action needed.");
            return eijx.e(true);
        }
        if (cpyi.x.contains(messageCoreDataW.X())) {
            cqceVar.q("Message is restored from CMS, no action needed.");
            return eijx.e(true);
        }
        final cpez cpezVar = (cpez) fcsuVar.b();
        final ArrayList arrayList = new ArrayList();
        final String strAs = messageCoreDataW.as();
        if (byed.g(messageCoreDataW.k())) {
            cqbd cqbdVarD2 = cpez.a.d();
            cqbdVarD2.d(messageCoreDataW.C());
            cqbdVarD2.I("is a tombstone, skipping.");
            cqbdVarD2.r();
            eijuVarI = eijx.e(arrayList);
        } else {
            if (cpezVar.h()) {
                cqbd cqbdVarD3 = cpez.a.d();
                cqbdVarD3.I("Running otp annotator on");
                cqbdVarD3.d(messageCoreDataW.C());
                cqbdVarD3.r();
                ezds ezdsVarA = ((cpfc) cpezVar.c.b()).a(messageCoreDataW);
                if (ezdsVarA != null) {
                    arrayList.add(ezdsVarA);
                }
            }
            cqce cqceVar2 = cpez.a;
            cqbd cqbdVarD4 = cqceVar2.d();
            cqbdVarD4.I("Running url annotator on");
            cqbdVarD4.d(messageCoreDataW.C());
            cqbdVarD4.r();
            cpfg cpfgVar = cpezVar.g;
            ArrayList arrayList2 = new ArrayList();
            String strAA = messageCoreDataW.aA();
            if (!TextUtils.isEmpty(strAA)) {
                List<cdsb> listC = cdsc.c(strAA);
                cqaz.l(listC);
                for (cdsb cdsbVar : listC) {
                    ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                    int i = cdsbVar.b;
                    ezdrVar.copyOnWrite();
                    ((ezds) ezdrVar.instance).h = i;
                    int i2 = cdsbVar.c;
                    ezdrVar.copyOnWrite();
                    ((ezds) ezdrVar.instance).i = i2;
                    eyzy eyzyVar = eyzy.LINK_ANNOTATION;
                    ezdrVar.copyOnWrite();
                    ((ezds) ezdrVar.instance).e = eyzyVar.a();
                    ezdj ezdjVar = (ezdj) ezdk.a.createBuilder();
                    String str = cdsbVar.a;
                    ezdjVar.copyOnWrite();
                    ezdk ezdkVar = (ezdk) ezdjVar.instance;
                    str.getClass();
                    ezdkVar.c = str;
                    ezdrVar.copyOnWrite();
                    ezds ezdsVar = (ezds) ezdrVar.instance;
                    ezdk ezdkVar2 = (ezdk) ezdjVar.build();
                    ezdkVar2.getClass();
                    ezdsVar.d = ezdkVar2;
                    ezdsVar.c = 8;
                    arrayList2.add((ezds) ezdrVar.build());
                }
            }
            arrayList.addAll(arrayList2);
            final ArrayList arrayList3 = new ArrayList();
            if (cpez.i() || cpez.j()) {
                final String strAA2 = messageCoreDataW.aA();
                if (TextUtils.isEmpty(strAA2)) {
                    eijuVarH = eijx.e(arrayList3);
                } else {
                    if (cpez.j()) {
                        cqbd cqbdVarD5 = cqceVar2.d();
                        cqbdVarD5.I("Running TextClassifierLib annotator on");
                        cqbdVarD5.d(messageCoreDataW.C());
                        cqbdVarD5.r();
                        eijuVarE = cpezVar.d.a(strAA2);
                    } else {
                        int i3 = ekgb.d;
                        eijuVarE = eijx.e(ekoe.a);
                    }
                    ejvr ejvrVar = new ejvr() { // from class: cpeu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return Boolean.valueOf(arrayList3.addAll((List) obj));
                        }
                    };
                    eosc eoscVar = cpezVar.i;
                    eijuVarH = eijuVarE.h(ejvrVar, eoscVar).i(new eooz() { // from class: cpev
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            if (!cpez.i()) {
                                int i4 = ekgb.d;
                                return eijx.e(ekoe.a);
                            }
                            String str2 = strAA2;
                            MessageCoreData messageCoreData = messageCoreDataW;
                            cpez cpezVar2 = cpezVar;
                            cqbd cqbdVarD6 = cpez.a.d();
                            cqbdVarD6.I("Running regex message annotator on");
                            cqbdVarD6.d(messageCoreData.C());
                            cqbdVarD6.r();
                            return cpezVar2.h.a(str2);
                        }
                    }, eoscVar).h(new ejvr() { // from class: cpeu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return Boolean.valueOf(arrayList3.addAll((List) obj));
                        }
                    }, eoscVar).h(new ejvr() { // from class: cpew
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            cqce cqceVar3 = cpez.a;
                            return arrayList3;
                        }
                    }, eoscVar);
                }
                eijuVarI = eijuVarH.i(new eooz() { // from class: cper
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        ekgb ekgbVarG;
                        ekgb ekgbVarG2;
                        ekgb ekgbVarG3;
                        ekgb ekgbVarG4;
                        final ArrayList arrayList4 = arrayList;
                        arrayList4.addAll((ArrayList) obj);
                        ArrayList arrayList5 = new ArrayList();
                        cczv cczvVar = cqyz.a;
                        boolean zBooleanValue = ((Boolean) cczvVar.e()).booleanValue();
                        String str2 = strAs;
                        cpez cpezVar2 = cpezVar;
                        MessageCoreData messageCoreData = messageCoreDataW;
                        int i4 = 1;
                        if (zBooleanValue && !TextUtils.isEmpty(str2)) {
                            cqbd cqbdVarD6 = cpez.a.d();
                            cqbdVarD6.I("Running money annotator on");
                            cqbdVarD6.d(messageCoreData.C());
                            cqbdVarD6.r();
                            eieu eieuVarK = eiiy.k("MessageAnnotationUtils#MoneyAnnotator");
                            try {
                                Pattern pattern = ejmc.a;
                                if (ejwk.c(str2)) {
                                    int i5 = ekgb.d;
                                    ekgbVarG4 = ekoe.a;
                                } else {
                                    int i6 = ekgb.d;
                                    ekfw ekfwVar = new ekfw();
                                    HashMap map = new HashMap();
                                    StringBuilder sb = new StringBuilder(str2);
                                    Matcher matcher = ejmc.a.matcher(str2);
                                    int i7 = 0;
                                    while (matcher.find()) {
                                        Locale locale = Locale.US;
                                        Object[] objArr = new Object[i4];
                                        objArr[0] = Integer.valueOf(map.size());
                                        String str3 = String.format(locale, "<MONEY_%d>", objArr);
                                        sb.replace(matcher.start() + i7, matcher.end() + i7, str3);
                                        int length = (str3.length() - matcher.end()) + matcher.start();
                                        map.put(str3, new ejmb(i7, length, matcher.group()));
                                        i7 += length;
                                        i4 = 1;
                                    }
                                    if (map.isEmpty()) {
                                        ekgbVarG4 = ekfwVar.g();
                                    } else {
                                        String string = sb.toString();
                                        ejmc.a(ekfwVar, ejmc.b.matcher(string), map, 2, 1);
                                        ejmc.a(ekfwVar, ejmc.c.matcher(string), map, 1, 2);
                                        ekgbVarG4 = ekfwVar.g();
                                    }
                                }
                                eieuVarK.close();
                                if (!ekgbVarG4.isEmpty()) {
                                    arrayList5.addAll(ekgbVarG4);
                                    ((ajhd) cpezVar2.k.b()).x(messageCoreData, cpezVar2.d(messageCoreData, "MONEY", eyzy.MONEY_ANNOTATION));
                                }
                            } finally {
                            }
                        }
                        if (((Boolean) cczvVar.e()).booleanValue() && !TextUtils.isEmpty(str2)) {
                            cqbd cqbdVarD7 = cpez.a.d();
                            cqbdVarD7.I("Running account number annotator on");
                            cqbdVarD7.d(messageCoreData.C());
                            cqbdVarD7.r();
                            Pattern pattern2 = ejlz.a;
                            if (ejwk.c(str2)) {
                                int i8 = ekgb.d;
                                ekgbVarG3 = ekoe.a;
                            } else {
                                int i9 = ekgb.d;
                                ekfw ekfwVar2 = new ekfw();
                                List listA = ejlz.a(ejlz.a, str2, 4);
                                ekfwVar2.j(listA);
                                if (listA.isEmpty()) {
                                    ekfwVar2.j(ejlz.a(ejlz.b, str2, 1));
                                }
                                ekgbVarG3 = ekfwVar2.g();
                            }
                            if (!ekgbVarG3.isEmpty()) {
                                arrayList5.addAll(ekgbVarG3);
                                ((ajhd) cpezVar2.k.b()).x(messageCoreData, cpezVar2.d(messageCoreData, "ACCOUNT_NUMBER", eyzy.SIMPLE_ANNOTATION));
                            }
                        }
                        if (((Boolean) cczvVar.e()).booleanValue() && !TextUtils.isEmpty(str2)) {
                            cqbd cqbdVarD8 = cpez.a.d();
                            cqbdVarD8.I("Running coupon annotator on");
                            cqbdVarD8.d(messageCoreData.C());
                            cqbdVarD8.r();
                            Pattern pattern3 = ejma.a;
                            if (ejwk.c(str2)) {
                                int i10 = ekgb.d;
                                ekgbVarG2 = ekoe.a;
                            } else {
                                Matcher matcher2 = ejma.a.matcher(str2);
                                int i11 = ekgb.d;
                                ekfw ekfwVar3 = new ekfw();
                                while (matcher2.find()) {
                                    if (matcher2.groupCount() >= 2) {
                                        ezdr ezdrVar2 = (ezdr) ezds.a.createBuilder();
                                        int iStart = matcher2.start(2);
                                        ezdrVar2.copyOnWrite();
                                        ((ezds) ezdrVar2.instance).h = iStart;
                                        int iEnd = matcher2.end(2);
                                        ezdrVar2.copyOnWrite();
                                        ((ezds) ezdrVar2.instance).i = iEnd;
                                        eyzy eyzyVar2 = eyzy.SIMPLE_ANNOTATION;
                                        ezdrVar2.copyOnWrite();
                                        ((ezds) ezdrVar2.instance).e = eyzyVar2.a();
                                        ezdrVar2.copyOnWrite();
                                        ((ezds) ezdrVar2.instance).f = "COUPON";
                                        ezga ezgaVar = (ezga) ezgb.a.createBuilder();
                                        String strGroup = matcher2.group(2);
                                        ezgaVar.copyOnWrite();
                                        ezgb ezgbVar = (ezgb) ezgaVar.instance;
                                        strGroup.getClass();
                                        ezgbVar.b = strGroup;
                                        ezgb ezgbVar2 = (ezgb) ezgaVar.build();
                                        ezdrVar2.copyOnWrite();
                                        ezds ezdsVar2 = (ezds) ezdrVar2.instance;
                                        ezgbVar2.getClass();
                                        ezdsVar2.d = ezgbVar2;
                                        ezdsVar2.c = 13;
                                        ekfwVar3.h((ezds) ezdrVar2.build());
                                    }
                                }
                                ekgbVarG2 = ekfwVar3.g();
                            }
                            if (!ekgbVarG2.isEmpty()) {
                                arrayList5.addAll(ekgbVarG2);
                                ((ajhd) cpezVar2.k.b()).x(messageCoreData, cpezVar2.d(messageCoreData, "COUPON", eyzy.SIMPLE_ANNOTATION));
                            }
                        }
                        if (((Boolean) cczvVar.e()).booleanValue() && !TextUtils.isEmpty(str2)) {
                            cqbd cqbdVarD9 = cpez.a.d();
                            cqbdVarD9.I("Running percentage annotator on");
                            cqbdVarD9.d(messageCoreData.C());
                            cqbdVarD9.r();
                            Pattern pattern4 = ejme.a;
                            if (ejwk.c(str2)) {
                                int i12 = ekgb.d;
                                ekgbVarG = ekoe.a;
                            } else {
                                Matcher matcher3 = ejme.a.matcher(str2);
                                int i13 = ekgb.d;
                                ekfw ekfwVar4 = new ekfw();
                                while (matcher3.find()) {
                                    ezdr ezdrVar3 = (ezdr) ezds.a.createBuilder();
                                    int iStart2 = matcher3.start();
                                    ezdrVar3.copyOnWrite();
                                    ((ezds) ezdrVar3.instance).h = iStart2;
                                    int iEnd2 = matcher3.end();
                                    ezdrVar3.copyOnWrite();
                                    ((ezds) ezdrVar3.instance).i = iEnd2;
                                    eyzy eyzyVar3 = eyzy.SIMPLE_ANNOTATION;
                                    ezdrVar3.copyOnWrite();
                                    ((ezds) ezdrVar3.instance).e = eyzyVar3.a();
                                    ezdrVar3.copyOnWrite();
                                    ((ezds) ezdrVar3.instance).f = "PERCENTAGE";
                                    ezga ezgaVar2 = (ezga) ezgb.a.createBuilder();
                                    String strGroup2 = matcher3.group();
                                    ezgaVar2.copyOnWrite();
                                    ezgb ezgbVar3 = (ezgb) ezgaVar2.instance;
                                    strGroup2.getClass();
                                    ezgbVar3.b = strGroup2;
                                    ezgb ezgbVar4 = (ezgb) ezgaVar2.build();
                                    ezdrVar3.copyOnWrite();
                                    ezds ezdsVar3 = (ezds) ezdrVar3.instance;
                                    ezgbVar4.getClass();
                                    ezdsVar3.d = ezgbVar4;
                                    ezdsVar3.c = 13;
                                    ekfwVar4.h((ezds) ezdrVar3.build());
                                }
                                ekgbVarG = ekfwVar4.g();
                            }
                            if (!ekgbVarG.isEmpty()) {
                                arrayList5.addAll(ekgbVarG);
                                ((ajhd) cpezVar2.k.b()).x(messageCoreData, cpezVar2.d(messageCoreData, "PERCENTAGE", eyzy.SIMPLE_ANNOTATION));
                            }
                        }
                        arrayList4.addAll(arrayList5);
                        if (!cpez.g(arrayList4)) {
                            return eijx.e(arrayList4);
                        }
                        String strAs2 = messageCoreData.as();
                        final List arrayList6 = strAs2 == null ? new ArrayList() : ejxk.b('\n').i(strAs2);
                        int size = arrayList6.size();
                        if (size != 3 && size != 4 && size != 5) {
                            return eijx.e(arrayList4);
                        }
                        final String str4 = (String) ekis.j(arrayList6);
                        final boolean zB = csss.b(str4);
                        if (!zB) {
                            if (!TextUtils.isEmpty(str4)) {
                                Iterator it = cssr.c((String) crbf.I.e()).iterator();
                                while (it.hasNext()) {
                                    if (str4.contains((String) it.next())) {
                                    }
                                }
                            }
                            return eijx.e(arrayList4);
                        }
                        return (!zB || ((String) arrayList6.get(arrayList6.size() + (-2))).trim().isEmpty()) ? cpezVar2.b((String) arrayList6.get(1)).h(new ejvr() { // from class: cpep
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                ezds ezdsVar4 = (ezds) obj2;
                                cqce cqceVar3 = cpez.a;
                                ArrayList arrayList7 = arrayList4;
                                boolean z = zB;
                                if (!z) {
                                    Iterator it2 = arrayList7.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            ezdsVar4 = null;
                                            break;
                                        }
                                        ezds ezdsVar5 = (ezds) it2.next();
                                        eyzy eyzyVarB = eyzy.b(ezdsVar5.e);
                                        if (eyzyVarB == null) {
                                            eyzyVarB = eyzy.UNRECOGNIZED;
                                        }
                                        if (eyzyVarB == eyzy.ADDRESS_ANNOTATION && ezdsVar5.c == 7) {
                                            ezdsVar4 = ezdsVar5;
                                            break;
                                        }
                                    }
                                }
                                if (ezdsVar4 == null) {
                                    return arrayList7;
                                }
                                List list = arrayList6;
                                ejwc ejwcVar = new ejwc(",");
                                ejvz ejvzVar = new ejvz(ejwcVar, ejwcVar);
                                String strG = ejvzVar.g(ejwk.a((String) list.get(0)), ejwk.a((String) list.get(1)), new Object[0]);
                                ezdr ezdrVar4 = (ezdr) ezdsVar4.toBuilder();
                                ezbd ezbdVar = ezdsVar4.c == 7 ? (ezbd) ezdsVar4.d : ezbd.a;
                                String str5 = str4;
                                ezbc ezbcVar = (ezbc) ezbdVar.toBuilder();
                                ezes ezesVar = (ezes) ezet.a.createBuilder();
                                ezesVar.copyOnWrite();
                                ((ezet) ezesVar.instance).c = strG;
                                if (true != z) {
                                    str5 = "";
                                }
                                ezesVar.copyOnWrite();
                                ezet ezetVar = (ezet) ezesVar.instance;
                                str5.getClass();
                                ezetVar.f = str5;
                                ezbcVar.copyOnWrite();
                                ezbd ezbdVar2 = (ezbd) ezbcVar.instance;
                                ezet ezetVar2 = (ezet) ezesVar.build();
                                ezetVar2.getClass();
                                ezbdVar2.e = ezetVar2;
                                ezbdVar2.b |= 4;
                                ezdrVar4.copyOnWrite();
                                ezds ezdsVar6 = (ezds) ezdrVar4.instance;
                                ezbd ezbdVar3 = (ezbd) ezbcVar.build();
                                ezbdVar3.getClass();
                                ezdsVar6.d = ezbdVar3;
                                ezdsVar6.c = 7;
                                ezds ezdsVar7 = (ezds) ezdrVar4.build();
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(ezdsVar7);
                                int size2 = arrayList7.size();
                                for (int i14 = 0; i14 < size2; i14++) {
                                    ezds ezdsVar8 = (ezds) arrayList7.get(i14);
                                    eyzy eyzyVarB2 = eyzy.b(ezdsVar8.e);
                                    if (eyzyVarB2 == null) {
                                        eyzyVarB2 = eyzy.UNRECOGNIZED;
                                    }
                                    if (eyzyVarB2 != eyzy.ADDRESS_ANNOTATION) {
                                        arrayList8.add(ezdsVar8);
                                    }
                                }
                                return arrayList8;
                            }
                        }, cpezVar2.j) : eijx.e(arrayList4);
                    }
                }, cpezVar.i);
            }
        }
        return eijuVarI.i(new eooz() { // from class: byey
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                String str2 = strR;
                ArrayList arrayList4 = (ArrayList) obj;
                if (arrayList4 == null || arrayList4.isEmpty()) {
                    cqbd cqbdVarD6 = byfa.b.d();
                    cqbdVarD6.I("No annotation generated for message: ");
                    cqbdVarD6.I(str2);
                    cqbdVarD6.r();
                    return eijx.e(true);
                }
                MessageCoreData messageCoreData = messageCoreDataW;
                byfa byfaVar = this.a;
                cqce cqceVar3 = byfa.b;
                cqbd cqbdVarD7 = cqceVar3.d();
                cqbdVarD7.I(arrayList4.size() + " annotations generated for message: ");
                cqbdVarD7.I(str2);
                cqbdVarD7.r();
                if (cqyx.a(messageCoreData.C()).b().isEmpty() && Collection.EL.stream(arrayList4).anyMatch(new Predicate() { // from class: byez
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    /* renamed from: negate */
                    public final /* synthetic */ Predicate mo538negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ((ezds) obj2).c == 2;
                    }
                })) {
                    ((eksl) ((eksl) byfa.a.h()).h("com/google/android/apps/messaging/shared/datamodel/worker/AnnotationWorker", "processInternal", 128, "AnnotationWorker.java")).q("Refreshing notifications for OTP");
                    ((cgpi) byfaVar.e.b()).c();
                }
                int i4 = 0;
                if (!(((Boolean) ((cczi) crbf.aB.get()).e()).booleanValue() ? ((cqyx) byfaVar.c.b()).b(messageCoreData.A(), messageCoreData.C(), arrayList4) : ((cqyx) byfaVar.c.b()).c(messageCoreData.A(), messageCoreData.C(), arrayList4))) {
                    cqbd cqbdVarC = cqceVar3.c();
                    cqbdVarC.I("Setting message annotations failed: ");
                    cqbdVarC.I(str2);
                    cqbdVarC.r();
                    return eijx.e(false);
                }
                dqsy dqsyVar = (dqsy) byfaVar.d.b();
                if (cpez.g(arrayList4)) {
                    dqsyVar.v(bbmj.g(4, messageCoreData.C().b()));
                }
                int size = arrayList4.size();
                while (true) {
                    if (i4 >= size) {
                        break;
                    }
                    ezds ezdsVar2 = (ezds) arrayList4.get(i4);
                    eyzy eyzyVarB = eyzy.b(ezdsVar2.e);
                    if (eyzyVarB == null) {
                        eyzyVarB = eyzy.UNRECOGNIZED;
                    }
                    if (eyzyVarB == eyzy.LINK_ANNOTATION && ezdsVar2.c == 8) {
                        dqsyVar.v(bbmj.g(8, messageCoreData.C().b()));
                        break;
                    }
                    i4++;
                }
                return eijx.e(true);
            }
        }, this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.byfc
    public final boolean d(bppd bppdVar) {
        return (bppdVar.o() & 2) != 0 && bppdVar.m() == 1;
    }
}
