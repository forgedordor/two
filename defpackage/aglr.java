package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.MonthDay;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aglr {
    public final cogw a;
    public final fcsu b;
    public final fcsu c;
    private final fcyh d;
    private final byeq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aglr(fcyh fcyhVar, fdjx fdjxVar, byeq byeqVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        byeqVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.d = fcyhVar;
        this.e = byeqVar;
        this.a = cogwVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MonthDay monthDay, fcxy fcxyVar) throws Throwable {
        aglm aglmVar;
        if (fcxyVar instanceof aglm) {
            aglmVar = (aglm) fcxyVar;
            int i = aglmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aglmVar.c = i - Integer.MIN_VALUE;
            } else {
                aglmVar = new aglm(this, fcxyVar);
            }
        }
        Object objA = aglmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aglmVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            agll agllVar = new agll(null, monthDay);
            aglmVar.c = 1;
            objA = fdin.a(fcyhVarA, agllVar, aglmVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final Map map, fcxy fcxyVar) throws Throwable {
        aglo agloVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof aglo) {
            agloVar = (aglo) fcxyVar;
            int i = agloVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agloVar.c = i - Integer.MIN_VALUE;
            } else {
                agloVar = new aglo(this, fcxyVar);
            }
        }
        Object objC = agloVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agloVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eieu eieuVarH = eiiy.h("BirthdaySyncDataStorage#insertBirthdays");
            try {
                eiju eijuVarA = this.e.a("BirthdaySyncDataStorage#insertBirthdays", new ejxr() { // from class: agld
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        ekhv ekhvVar = new ekhv();
                        ekhv ekhvVar2 = new ekhv();
                        for (Map.Entry entry : map.entrySet()) {
                            final aglr aglrVar = this;
                            final long jLongValue = ((Number) entry.getKey()).longValue();
                            final MonthDay monthDay = (MonthDay) entry.getValue();
                            final ekhv ekhvVar3 = new ekhv();
                            final ekhv ekhvVar4 = new ekhv();
                            botb botbVarE = botm.e();
                            botbVarE.A("insertBirthdaysInternal");
                            botbVarE.s();
                            botbVarE.i(new Function() { // from class: aglf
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
                                    botlVar.j(0);
                                    return botlVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bopq bopqVar = botm.c.a;
                            botbVarE.w(bopqVar);
                            String[] strArr = boiv.a;
                            boiq boiqVar = new boiq(boiv.a);
                            boiqVar.A("BirthdaySyncDataStorage#withContact");
                            bsbo bsboVarE = ParticipantsTable.e();
                            bsboVarE.h(new Function() { // from class: agle
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    bsbx bsbxVar = (bsbx) obj;
                                    bsbxVar.ap(new dqty("participants.contact_id", 1, Long.valueOf(jLongValue)));
                                    return bsbxVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bsbm bsbmVarB = bsboVarE.b();
                            brzi brziVar = ParticipantsTable.c.a;
                            boic boicVar = boiv.c;
                            dqtr dqtrVarI = dqts.i(bsbmVarB, brziVar, boicVar.b);
                            ((dqos) dqtrVarI).e = "participants";
                            dqtr dqtrVarI2 = dqts.i(((boiq) boiqVar.j(dqtrVarI)).b(), boicVar.a, bopqVar);
                            ((dqos) dqtrVarI2).e = "conversationParticipants";
                            botbVarE.E(dqtrVarI2.g());
                            Instant instantF = aglrVar.a.f();
                            Object objE = ((cczi) tet.d.get()).e();
                            objE.getClass();
                            final long epochMilli = instantF.minusSeconds(((Number) objE).longValue()).toEpochMilli();
                            brdr brdrVarD = MessagesTable.d();
                            brdrVarD.A("recentOutgoingMessageExistsExpression");
                            brdrVarD.h(new Function() { // from class: aglc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    brec brecVar = (brec) obj;
                                    brecVar.n(botm.c.a);
                                    brecVar.Y(epochMilli);
                                    brecVar.aj(1, 25);
                                    return brecVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            dqwh dqwhVar = new dqwh(brdrVarD.b());
                            botl botlVar = new botl();
                            botlVar.ar(dqwhVar);
                            botbVarE.h(botlVar);
                            Stream streamE = botbVarE.b().E();
                            final fdap fdapVar = new fdap() { // from class: aglg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    final ConversationIdType conversationIdTypeC = ((bojh) obj).C();
                                    ekhvVar4.c(conversationIdTypeC);
                                    aglr aglrVar2 = aglrVar;
                                    bakh bakhVar = (bakh) aglrVar2.b.b();
                                    conversationIdTypeC.getClass();
                                    aukf aukfVar = aukf.CONVERSATION_CLASSIFICATION_TYPE_BIRTHDAY;
                                    ekgb ekgbVarA = bakhVar.a(conversationIdTypeC, aukfVar);
                                    boolean zIsEmpty = ekgbVarA.isEmpty();
                                    MonthDay monthDay2 = monthDay;
                                    if (zIsEmpty || !fdbq.f(((bnfk) ekgbVarA.get(0)).o(), monthDay2.toString())) {
                                        ekhv ekhvVar5 = ekhvVar3;
                                        String[] strArr2 = bngz.a;
                                        bnfn bnfnVar = new bnfn();
                                        bnfnVar.d(conversationIdTypeC);
                                        bnfnVar.c(aukfVar);
                                        bnfnVar.b(aukd.CONVERSATION_CLASSIFICATION_STATE_GENERATED);
                                        bnfnVar.e(monthDay2.toString());
                                        bnfnVar.a().p(new bngx((bngy) new Function() { // from class: aglj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                bngy bngyVar = (bngy) obj2;
                                                bngyVar.d(conversationIdTypeC);
                                                bngyVar.c(aukf.CONVERSATION_CLASSIFICATION_TYPE_BIRTHDAY);
                                                return bngyVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }.apply(new bngy())));
                                        ekhvVar5.c(conversationIdTypeC);
                                        Instant instantPlus = tep.b(aglrVar2.a).plus(Duration.ofDays(1L));
                                        if (((Boolean) ((cczi) tet.b.get()).e()).booleanValue()) {
                                            instantPlus.getClass();
                                            if (fdbq.f(monthDay2, tep.d(instantPlus))) {
                                                MessageCoreData messageCoreDataS = ((baxe) aglrVar2.c.b()).s(conversationIdTypeC);
                                                MessageIdType messageIdTypeC = messageCoreDataS != null ? messageCoreDataS.C() : null;
                                                if (messageIdTypeC != null) {
                                                    ezgi ezgiVarA = agkl.a(instantPlus.toEpochMilli());
                                                    String[] strArr3 = brnk.a;
                                                    brlt brltVar = new brlt();
                                                    brltVar.e(ezgiVarA);
                                                    brltVar.g(messageIdTypeC);
                                                    final brlo brloVarB = brltVar.b(new Supplier() { // from class: brlr
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Supplier
                                                        public final Object get() {
                                                            return new brlp();
                                                        }
                                                    });
                                                    final dqsy dqsyVarB = brnk.b();
                                                    dqru.b(brnk.b(), "p2p_suggestions", brloVarB, new Function() { // from class: brll
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            return Long.valueOf(dqsyVarB.P("p2p_suggestions", (dqst) obj2));
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    }, new Consumer() { // from class: brlm
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Consumer
                                                        /* renamed from: accept */
                                                        public final void z(Object obj2) {
                                                            Long l = (Long) obj2;
                                                            if (l.longValue() >= 0) {
                                                                brlo brloVar = brloVarB;
                                                                brloVar.a = String.valueOf(l);
                                                                brloVar.fN(0);
                                                            }
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                    }
                                    return fctx.a;
                                }
                            };
                            streamE.forEach(new Consumer() { // from class: aglh
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj) {
                                    fdapVar.invoke(obj);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            ekhx ekhxVarG = ekhvVar3.g();
                            ekhxVarG.getClass();
                            ekhx ekhxVarG2 = ekhvVar4.g();
                            ekhxVarG2.getClass();
                            aglk aglkVar = new aglk(ekhxVarG, ekhxVarG2);
                            ekhvVar.j(aglkVar.a);
                            ekhvVar2.j(aglkVar.b);
                        }
                        final ekhx ekhxVarG3 = ekhvVar2.g();
                        ekhxVarG3.getClass();
                        String[] strArr2 = bngz.a;
                        bngp bngpVar = new bngp();
                        bngpVar.f("deleteBirthdaysNotIn");
                        bngpVar.c(new Function() { // from class: agli
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bngy bngyVar = (bngy) obj;
                                bngyVar.c(aukf.CONVERSATION_CLASSIFICATION_TYPE_BIRTHDAY);
                                ekfw ekfwVar = new ekfw();
                                Iterator<E> it = ekhxVarG3.iterator();
                                while (it.hasNext()) {
                                    ekfwVar.h(String.valueOf(barn.a((ConversationIdType) it.next())));
                                }
                                bngyVar.ap(new dqpm("conversation_classifications_table.conversation_id", 4, bngy.as(ekfwVar.g()), true));
                                return bngyVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bngpVar.d();
                        return ekhvVar.g();
                    }
                });
                eijuVarA.getClass();
                agloVar.d = eieuVarH;
                agloVar.c = 1;
                objC = fdxs.c(eijuVarA, agloVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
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
            eieuVar = agloVar.d;
            try {
                fctl.b(objC);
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
        objC.getClass();
        fczl.a(eieuVar, null);
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new aglp(null, aukf.CONVERSATION_CLASSIFICATION_TYPE_SAVE_BIRTHDAY, conversationIdType), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objA != fcylVar) {
            objA = fctx.a;
        }
        return objA == fcylVar ? objA : fctx.a;
    }
}
