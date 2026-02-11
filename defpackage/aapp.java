package defpackage;

import android.text.TextUtils;
import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.lang.Iterable$EL;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aapp implements aiyu {
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private static final eksp c = eksp.c("MixedUpConvInspector");
    public static final cczv a = cdag.e(cdag.b, "maximum_number_of_conversation_collected", 5);
    public static final cczv b = cdag.e(cdag.b, "number_of_conversations_retrieved_limit", Alert.DURATION_SHOW_INDEFINITELY);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aapp(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        this.j = fcsuVar2;
        this.d = fcsuVar;
        this.g = fcsuVar3;
        this.f = fcsuVar5;
        this.e = fcsuVar6;
        this.h = fcsuVar4;
        this.i = fcsuVar7;
        this.k = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ekgb c(Collection collection, final awfh awfhVar, final awch awchVar) {
        if (collection == null || collection.isEmpty()) {
            int i = ekgb.d;
            return ekoe.a;
        }
        Stream map = Collection.EL.stream(collection).map(new Function() { // from class: aapk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                emuh emuhVar = ((awev) awfhVar.a(((bojh) obj).C())).a;
                cnqj cnqjVar = new cnqj(emuhVar.d);
                final emvp emvpVar = (emvp) emvq.a.createBuilder();
                Stream stream = Collection.EL.stream(this.a.a(cnqjVar));
                final awch awchVar2 = awchVar;
                Stream map2 = stream.map(new Function() { // from class: aapb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        cczv cczvVar = aapp.a;
                        return awfh.c(awchVar2.a((String) obj2));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                emvpVar.getClass();
                map2.forEach(new Consumer() { // from class: aapc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        emvp emvpVar2 = emvpVar;
                        emub emubVar = (emub) obj2;
                        emvpVar2.copyOnWrite();
                        emvq emvqVar = (emvq) emvpVar2.instance;
                        emvq emvqVar2 = emvq.a;
                        emubVar.getClass();
                        evtg evtgVar = emvqVar.d;
                        if (!evtgVar.c()) {
                            emvqVar.d = evsn.mutableCopy(evtgVar);
                        }
                        emvqVar.d.add(emubVar);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                emvpVar.copyOnWrite();
                emvq emvqVar = (emvq) emvpVar.instance;
                emvqVar.c = emuhVar;
                emvqVar.b |= 1;
                return emvpVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i2 = ekgb.d;
        return (ekgb) map.collect(ekcv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String d(String str) {
        String strTrim = aamg.a.matcher(str).replaceAll("").trim();
        int length = strTrim.length() - aamg.b;
        return length > 0 ? strTrim.substring(length) : "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(emvr emvrVar) {
        aapx aapxVar = (aapx) this.d.b();
        aaps aapsVar = new aaps();
        aapsVar.d(emvl.MIXED_UP_PARTICIPANT);
        aapsVar.c(new ConversationIdType(-1L));
        aapsVar.e = Optional.of((emvs) emvrVar.build());
        aapxVar.b(aapsVar.e());
        ((eksl) ((eksl) c.h()).h("com/google/android/apps/messaging/custodian/inspectors/mixedupparticipant/MixedUpParticipantInspector", "logReportError", 571, "MixedUpParticipantInspector.java")).q("logging Mixed Up Participant Info to clearcut completed successfully");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean f(String str, String str2) {
        boolean z;
        String strD = d(str);
        String strD2 = d(str2);
        if (strD.equals(strD2)) {
            return true;
        }
        int length = strD.length();
        int length2 = strD2 == null ? 0 : strD2.length();
        if (length == 0 || length2 == 0) {
            return false;
        }
        int i = length - 1;
        int i2 = length2 - 1;
        int i3 = 0;
        while (i >= 0 && i2 >= 0) {
            char cCharAt = strD.charAt(i);
            char cCharAt2 = strD2.charAt(i2);
            if (aamg.d(cCharAt)) {
                z = false;
            } else {
                i--;
                z = true;
            }
            if (!aamg.d(cCharAt2)) {
                i2--;
                z = true;
            }
            if (!z) {
                if (cCharAt2 != cCharAt) {
                    break;
                }
                i--;
                i2--;
                i3++;
            }
        }
        return i3 >= aamg.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int g(String str, String str2, awch awchVar) {
        fcsu fcsuVar = this.i;
        String strA = ((aamg) fcsuVar.b()).a(str, awchVar);
        String strA2 = ((aamg) fcsuVar.b()).a(str2, awchVar);
        if (strA == null && strA2 == null) {
            return 3;
        }
        return (strA == null || strA2 == null || !strA.equals(strA2)) ? 1 : 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb a(cnqj cnqjVar) {
        Optional optionalAj = ((cmqj) this.g.b()).aj(cnqjVar);
        int i = ekgb.d;
        return (ekgb) Collection.EL.stream((ekgb) optionalAj.orElse(ekoe.a)).map(new Function() { // from class: aapi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).n();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: aapj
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
            public final boolean test(Object obj) {
                cczv cczvVar = aapp.a;
                return !TextUtils.isEmpty((String) obj);
            }
        }).collect(ekcv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0141 A[PHI: r26 r27
      0x0141: PHI (r26v16 eieu) = (r26v15 eieu), (r26v20 eieu), (r26v20 eieu) binds: [B:67:0x01ef, B:47:0x013f, B:52:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r27v5 eksp) = (r27v4 eksp), (r27v10 eksp), (r27v10 eksp) binds: [B:67:0x01ef, B:47:0x013f, B:52:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025f A[Catch: all -> 0x03e4, TryCatch #1 {all -> 0x03e4, blocks: (B:27:0x00f6, B:29:0x0108, B:32:0x0115, B:34:0x011e, B:39:0x0128, B:41:0x0131, B:68:0x01f1, B:77:0x0201, B:79:0x0217, B:80:0x021b, B:82:0x0231, B:83:0x023d, B:85:0x0253, B:86:0x025f, B:49:0x0144, B:51:0x014a, B:56:0x0158, B:63:0x0178, B:64:0x017c, B:66:0x01eb, B:87:0x0262, B:90:0x028c), top: B:137:0x00f6 }] */
    @Override // defpackage.aiyu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() throws Throwable {
        eieu eieuVar;
        Throwable th;
        emuu emuuVar;
        ParticipantsTable.BindData bindDataB;
        eksp ekspVar;
        int i;
        int i2;
        eieu eieuVarK = eiiy.k("MixedUpParticipantInspector::log");
        try {
            eksp ekspVar2 = c;
            ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/custodian/inspectors/mixedupparticipant/MixedUpParticipantInspector", "log", 151, "MixedUpParticipantInspector.java")).q("Starting the daily Mixed Up participant inspector evaluation and logging");
            if (((crma) this.k.b()).p()) {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                ArrayList arrayList = new ArrayList();
                botb botbVarX = aweh.x(new Function() { // from class: aapd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        botl botlVar = (botl) obj;
                        cczv cczvVar = aapp.a;
                        botlVar.b(new Function() { // from class: aapl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                cczv cczvVar2 = aapp.a;
                                botlVar2.j(1);
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: aapm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                botl botlVar2 = (botl) obj2;
                                cczv cczvVar2 = aapp.a;
                                botlVar2.j(0);
                                return botlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: aape
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bopp boppVar = (bopp) obj;
                        cczv cczvVar = aapp.a;
                        return new bopq[]{boppVar.a, boppVar.O, boppVar.R, boppVar.b, boppVar.r};
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i3 = 0;
                botbVarX.e(new bosy(botm.c.r, false));
                botbVarX.y(((Integer) b.e()).intValue());
                bopr boprVar = (bopr) botbVarX.b().p();
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (boprVar.moveToNext()) {
                    try {
                        try {
                            awch awchVarA = ((awci) this.f.b()).a();
                            bojh bojhVar = (bojh) boprVar.cQ();
                            cnqj cnqjVarN = bojhVar.N();
                            if (cnqjVarN.d()) {
                                eieuVar = eieuVarK;
                                ekspVar = ekspVar2;
                            } else {
                                ParticipantsTable.BindData[] bindDataArr = (ParticipantsTable.BindData[]) bojhVar.aH("participants", new ParticipantsTable.BindData[i3]);
                                ekgb ekgbVarA = a(cnqjVarN);
                                int length = bindDataArr.length;
                                if (length == 0 || ekgbVarA.isEmpty()) {
                                    eieuVar = eieuVarK;
                                    ekspVar = ekspVar2;
                                    ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/custodian/inspectors/mixedupparticipant/MixedUpParticipantInspector", "calculateMixedUpParticipant", 403, "MixedUpParticipantInspector.java")).x("Illegal value for MixedUpParticipants: number of participants = %d, isEmptyRecipient =%b", length, ekgbVarA.isEmpty());
                                } else {
                                    int i8 = i3;
                                    if (bojhVar.k() == 0) {
                                        ParticipantsTable.BindData bindData = bindDataArr[i8];
                                        String str = (String) ekgbVarA.get(i8);
                                        String strT = bindData.T();
                                        String strV = bindData.V();
                                        if (strT == null || strV == null) {
                                            eieuVar = eieuVarK;
                                            ekspVar = ekspVar2;
                                            ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/custodian/inspectors/mixedupparticipant/MixedUpParticipantInspector", "checkMixedUpParticipantForOneOnOneConversation", 255, "MixedUpParticipantInspector.java")).H("Illegal destinations for participants: isNormalizedDestinationNull = %b, isSendDestinationNull=%b", strT == null, strV == null);
                                        } else {
                                            eieuVar = eieuVarK;
                                            try {
                                                fcsu fcsuVar = this.i;
                                                if (!((aamg) fcsuVar.b()).c(strT, bojhVar) && !((aamg) fcsuVar.b()).c(strV, bojhVar)) {
                                                    ekspVar = ekspVar2;
                                                    i = g(strT, str, awchVarA) == 1 || g(strV, str, awchVarA) == 1 ? 3 : ((g(strT, str, awchVarA) == 2 && g(strV, str, awchVarA) == 2) || (f(strT, str) && f(strV, str))) ? 2 : 4;
                                                    i2 = i - 1;
                                                    if (i2 == 1) {
                                                        i4++;
                                                    } else if (i2 == 2) {
                                                        i4++;
                                                        i6++;
                                                        if (map2.size() < ((Integer) a.e()).intValue()) {
                                                            Map.EL.putIfAbsent(map2, bindDataArr[0].R(), bojhVar);
                                                        }
                                                    } else if (i2 == 3) {
                                                        i4++;
                                                        i5++;
                                                        if (map.size() < ((Integer) a.e()).intValue()) {
                                                            Map.EL.putIfAbsent(map, bindDataArr[0].R(), bojhVar);
                                                        }
                                                    } else if (i2 == 4) {
                                                        i4++;
                                                        i7++;
                                                        if (arrayList.size() < ((Integer) a.e()).intValue()) {
                                                            arrayList.add(bojhVar);
                                                        }
                                                    }
                                                }
                                                ekspVar = ekspVar2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                Throwable th3 = th;
                                                try {
                                                    boprVar.close();
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    th3.addSuppressed(th4);
                                                    throw th3;
                                                }
                                            }
                                        }
                                        i = 1;
                                        i2 = i - 1;
                                        if (i2 == 1) {
                                        }
                                    } else {
                                        eieuVar = eieuVarK;
                                        ekspVar = ekspVar2;
                                        List listAsList = Arrays.asList(bindDataArr);
                                        fcsu fcsuVar2 = this.i;
                                        HashMap mapB = ((aamg) fcsuVar2.b()).b(bojhVar, ekgbVarA, awchVarA);
                                        Stream map3 = Collection.EL.stream(listAsList).filter(new Predicate() { // from class: aaoy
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
                                            public final boolean test(Object obj) {
                                                cczv cczvVar = aapp.a;
                                                return ((ParticipantsTable.BindData) obj).T() != null;
                                            }
                                        }).map(new Function() { // from class: aapf
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                cczv cczvVar = aapp.a;
                                                String strT2 = ((ParticipantsTable.BindData) obj).T();
                                                ejyb.e(strT2);
                                                return strT2;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        Collector collector = ekcv.a;
                                        HashMap mapB2 = ((aamg) fcsuVar2.b()).b(bojhVar, (ekgb) map3.collect(collector), awchVarA);
                                        HashMap mapB3 = ((aamg) fcsuVar2.b()).b(bojhVar, (ekgb) Collection.EL.stream(listAsList).filter(new Predicate() { // from class: aapg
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
                                            public final boolean test(Object obj) {
                                                cczv cczvVar = aapp.a;
                                                return ((ParticipantsTable.BindData) obj).V() != null;
                                            }
                                        }).map(new Function() { // from class: aaph
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                cczv cczvVar = aapp.a;
                                                String strV2 = ((ParticipantsTable.BindData) obj).V();
                                                ejyb.e(strV2);
                                                return strV2;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(collector), awchVarA);
                                        i = 5;
                                        if (mapB.equals(mapB2) && mapB.equals(mapB3)) {
                                        }
                                        i2 = i - 1;
                                        if (i2 == 1) {
                                        }
                                    }
                                }
                            }
                            eieuVarK = eieuVar;
                            ekspVar2 = ekspVar;
                            i3 = 0;
                        } catch (Throwable th5) {
                            th = th5;
                            th = th;
                            eieuVar.close();
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        eieuVar = eieuVarK;
                    }
                }
                eieuVar = eieuVarK;
                eksp ekspVar3 = ekspVar2;
                aaox aaoxVar = new aaox(i4, i5, i6, i7, ekgp.j(map), ekgp.j(map2), ekgb.n(arrayList));
                boprVar.close();
                final emvr emvrVar = (emvr) emvs.a.createBuilder();
                int i9 = aaoxVar.a;
                emvrVar.copyOnWrite();
                emvs emvsVar = (emvs) emvrVar.instance;
                emvsVar.b |= 1;
                emvsVar.c = i9;
                ekgp ekgpVar = aaoxVar.e;
                if (ekgpVar.isEmpty() && aaoxVar.g.isEmpty() && aaoxVar.f.isEmpty()) {
                    e(emvrVar);
                } else {
                    int i10 = aaoxVar.b;
                    emvrVar.copyOnWrite();
                    emvs emvsVar2 = (emvs) emvrVar.instance;
                    emvsVar2.b |= 2;
                    emvsVar2.d = i10;
                    int i11 = aaoxVar.c;
                    emvrVar.copyOnWrite();
                    emvs emvsVar3 = (emvs) emvrVar.instance;
                    emvsVar3.b |= 4;
                    emvsVar3.e = i11;
                    int i12 = aaoxVar.d;
                    emvrVar.copyOnWrite();
                    emvs emvsVar4 = (emvs) emvrVar.instance;
                    emvsVar4.b |= 8;
                    emvsVar4.f = i12;
                    awch awchVarA2 = ((awci) this.f.b()).a();
                    awfh awfhVarA = ((awfi) this.e.b()).a(awchVarA2);
                    Iterable$EL.forEach(c(ekgpVar.values(), awfhVarA, awchVarA2), new Consumer() { // from class: aapn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            emvr emvrVar2 = emvrVar;
                            emvrVar2.copyOnWrite();
                            emvs emvsVar5 = (emvs) emvrVar2.instance;
                            emvq emvqVar = (emvq) ((emvp) obj).build();
                            emvs emvsVar6 = emvs.a;
                            emvqVar.getClass();
                            evtg evtgVar = emvsVar5.g;
                            if (!evtgVar.c()) {
                                emvsVar5.g = evsn.mutableCopy(evtgVar);
                            }
                            emvsVar5.g.add(emvqVar);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    Iterable$EL.forEach(c(aaoxVar.f.values(), awfhVarA, awchVarA2), new Consumer() { // from class: aaoz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            emvr emvrVar2 = emvrVar;
                            emvrVar2.copyOnWrite();
                            emvs emvsVar5 = (emvs) emvrVar2.instance;
                            emvq emvqVar = (emvq) ((emvp) obj).build();
                            emvs emvsVar6 = emvs.a;
                            emvqVar.getClass();
                            evtg evtgVar = emvsVar5.h;
                            if (!evtgVar.c()) {
                                emvsVar5.h = evsn.mutableCopy(evtgVar);
                            }
                            emvsVar5.h.add(emvqVar);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    ekgb ekgbVar = aaoxVar.g;
                    Iterable$EL.forEach(c(ekgbVar, awfhVarA, awchVarA2), new Consumer() { // from class: aapa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            emvr emvrVar2 = emvrVar;
                            emvrVar2.copyOnWrite();
                            emvs emvsVar5 = (emvs) emvrVar2.instance;
                            emvq emvqVar = (emvq) ((emvp) obj).build();
                            emvs emvsVar6 = emvs.a;
                            emvqVar.getClass();
                            evtg evtgVar = emvsVar5.i;
                            if (!evtgVar.c()) {
                                emvsVar5.i = evsn.mutableCopy(evtgVar);
                            }
                            emvsVar5.i.add(emvqVar);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    if (!ekgbVar.isEmpty()) {
                        ConversationIdType conversationIdTypeC = ((bojh) ekgbVar.get(0)).C();
                        emut emutVarD = (emut) emuu.a.createBuilder();
                        bojh bojhVarR = ((bakt) this.j.b()).r(conversationIdTypeC);
                        if (bojhVarR == null) {
                            ((eksl) ((eksl) ekspVar3.j()).h("com/google/android/apps/messaging/custodian/inspectors/mixedupparticipant/MixedUpParticipantInspector", "logSelfParticipantInfoForXmsGroup", 580, "MixedUpParticipantInspector.java")).q("conversation cannot be null");
                            emuuVar = (emuu) emutVarD.build();
                        } else {
                            String strT2 = bojhVarR.T();
                            if (!TextUtils.isEmpty(strT2) && (bindDataB = ((bbca) this.h.b()).b(strT2)) != null) {
                                emutVarD = awfhVarA.d(bindDataB);
                            }
                            emuuVar = (emuu) emutVarD.build();
                        }
                        emvrVar.copyOnWrite();
                        emvs emvsVar5 = (emvs) emvrVar.instance;
                        emuuVar.getClass();
                        evtg evtgVar = emvsVar5.j;
                        if (!evtgVar.c()) {
                            emvsVar5.j = evsn.mutableCopy(evtgVar);
                        }
                        emvsVar5.j.add(emuuVar);
                    }
                    e(emvrVar);
                }
            } else {
                try {
                    ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/custodian/inspectors/mixedupparticipant/MixedUpParticipantInspector", "log", 154, "MixedUpParticipantInspector.java")).q("Returning early from Mixed Up participant inspector as we don't have SMS_READ permission.");
                    eieuVar = eieuVarK;
                } catch (Throwable th7) {
                    th = th7;
                    eieuVar = eieuVarK;
                    try {
                        eieuVar.close();
                        throw th;
                    } catch (Throwable th8) {
                        th.addSuppressed(th8);
                        throw th;
                    }
                }
            }
            eieuVar.close();
        } catch (Throwable th9) {
            th = th9;
            eieuVar = eieuVarK;
        }
    }
}
