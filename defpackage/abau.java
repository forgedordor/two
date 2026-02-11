package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abau extends abai {
    private final fcsu g;
    private final cmot h;
    private final fcsu i;
    private final cmrp j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abau(abag abagVar, fcsu fcsuVar, cmot cmotVar, fcsu fcsuVar2, cmrp cmrpVar) {
        super(abagVar, "ThreadId and SessionId Sanity Check");
        this.g = fcsuVar;
        this.h = cmotVar;
        this.i = fcsuVar2;
        this.j = cmrpVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d5  */
    @Override // defpackage.abai
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final abaj a() {
        Optional optionalOf;
        bopr boprVar;
        Optional optionalOf2;
        Optional optionalOf3;
        long jD;
        abaf abafVar = this.a;
        abafVar.b("Checking Thread Ids");
        final ArrayList arrayList = new ArrayList();
        boolean zBooleanValue = ((Boolean) avos.a.e()).booleanValue();
        fcsu fcsuVar = this.i;
        fcsu fcsuVar2 = this.g;
        cmot cmotVar = this.h;
        if (zBooleanValue) {
            optionalOf = Optional.of("There are conversation threadId mismatches");
        } else {
            botb botbVarE = botm.e();
            botbVarE.A("ThreadIdVerifierTask#verify");
            botbVarE.f(new Function() { // from class: abav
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
                    return new bopq[]{boppVar.a, boppVar.b, boppVar.c, boppVar.O, boppVar.M};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            boprVar = (bopr) botbVarE.b().p();
            boolean z = true;
            while (boprVar.moveToNext()) {
                try {
                    cmotVar.j();
                    if (boprVar.c() == 2) {
                        long jF = boprVar.f();
                        if (jF == -1) {
                            abak abakVarA = abafVar.a();
                            abakVarA.A("GroupRCS conversation", boprVar.q());
                            abakVarA.z("has sessionId invalid", -1L);
                            abakVarA.r();
                        } else {
                            jD = ((chvp) fcsuVar.b()).a(jF);
                        }
                    } else {
                        jD = cmotVar.d(new HashSet(((bakt) fcsuVar2.b()).K(boprVar.h())));
                    }
                    cnqj cnqjVarK = boprVar.k();
                    if (!cnqj.b(jD).equals(cnqjVarK)) {
                        abak abakVarA2 = abafVar.a();
                        abakVarA2.z("Mismatch conversations table threadId, telephony", jD);
                        abakVarA2.A("vs conversations table", cnqjVarK);
                        abakVarA2.A("conversation name", boprVar.q());
                        abakVarA2.y("conversation type", boprVar.c());
                        abakVarA2.r();
                        z = false;
                    }
                } finally {
                }
            }
            boprVar.close();
            if (z) {
                abafVar.b("All threads match between Messages and Telephony");
                optionalOf = Optional.empty();
            }
        }
        optionalOf.ifPresent(new Consumer() { // from class: abat
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                arrayList.add((String) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        abaf abafVar2 = this.a;
        HashMap map = new HashMap();
        botb botbVarE2 = botm.e();
        botbVarE2.A("SessionIdVerifierTask#verify");
        botbVarE2.f(new Function() { // from class: abaq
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
                return new bopq[]{boppVar.a, boppVar.M, boppVar.c};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE2.i(new Function() { // from class: abar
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
                botlVar.K();
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        boprVar = (bopr) botbVarE2.b().p();
        while (boprVar.moveToNext()) {
            try {
                Long lValueOf = Long.valueOf(boprVar.f());
                List list = (List) map.get(lValueOf);
                String strQ = boprVar.q();
                if (strQ != null) {
                    if (list != null) {
                        list.add(new abas(boprVar.h(), strQ));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new abas(boprVar.h(), strQ));
                        map.put(lValueOf, arrayList2);
                    }
                }
            } finally {
            }
        }
        boolean z2 = true;
        for (Long l : map.keySet()) {
            List<abas> list2 = (List) map.get(l);
            if (list2.size() > 1) {
                abak abakVarA3 = abafVar2.a();
                abakVarA3.A("Duplicate session id", l);
                abakVarA3.v(" for conversations:");
                abakVarA3.r();
                for (abas abasVar : list2) {
                    abak abakVarA4 = abafVar2.a();
                    abakVarA4.A("conversation id", abasVar.a);
                    abakVarA4.A("name", abasVar.b);
                    abakVarA4.r();
                }
                z2 = false;
            }
        }
        boprVar.close();
        if (z2) {
            abafVar2.b("All session ids are unique across all conversations");
            optionalOf2 = Optional.empty();
        } else {
            optionalOf2 = Optional.of("There are session id duplicates");
        }
        optionalOf2.ifPresent(new Consumer() { // from class: abat
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                arrayList.add((String) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        int iAm = this.j.am();
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("telephonyDbVerifierTaskVerify");
        int iH = brdrVarD.b().h();
        if (iAm == iH) {
            abafVar2.b("The message counts are the same between Messages and Telephony");
            optionalOf3 = Optional.empty();
        } else {
            abak abakVarA5 = abafVar2.a();
            abakVarA5.y("telephonyMessageCount", iAm);
            abakVarA5.y("bugleMessageCount", iH);
            abakVarA5.r();
            optionalOf3 = Optional.of("The message counts are different between Messages and Telephony");
        }
        optionalOf3.ifPresent(new Consumer() { // from class: abat
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                arrayList.add((String) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return !arrayList.isEmpty() ? new abaj(4, arrayList) : abaj.a;
    }
}
