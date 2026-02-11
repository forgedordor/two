package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfmb implements cfmz {
    public static final cqce a = cqce.g("BugleNetwork", "ListConversationsDelegate");
    private static final ekgp g;
    public final cehg b;
    public final fcsu c;
    public final Executor d;
    public final fcsu e;
    public final fcsu f;
    private final fcsu h;
    private final cexq i;
    private final eosc j;
    private final eosc k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i(eowr.ACTIVE, cdpg.HOME);
        ekgiVar.i(eowr.ARCHIVED, cdpg.ARCHIVED);
        ekgiVar.i(eowr.KEEP_ARCHIVED, cdpg.ARCHIVED);
        ekgiVar.i(eowr.SPAM_FOLDER, cdpg.SPAM_FOLDER);
        ekgiVar.i(eowr.BLOCKED_FOLDER, cdpg.SPAM_FOLDER);
        g = ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfmb(fcsu fcsuVar, cehg cehgVar, cexq cexqVar, fcsu fcsuVar2, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7) {
        this.h = fcsuVar;
        this.b = cehgVar;
        this.i = cexqVar;
        this.c = fcsuVar2;
        this.j = eoscVar;
        this.k = eoscVar2;
        this.e = fcsuVar6;
        this.d = new eoss(eoscVar);
        this.l = fcsuVar3;
        this.m = fcsuVar4;
        this.n = fcsuVar5;
        this.f = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfmx.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0156  */
    @Override // defpackage.cfmz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ eiju b(cfmy cfmyVar, evuh evuhVar) throws NumberFormatException {
        final ConversationIdType conversationIdType;
        final long j;
        ConversationIdType conversationIdTypeB;
        long j2;
        eowr eowrVarB;
        bcvf bcvfVarA;
        eowr eowrVarB2;
        eijs eijsVarC;
        final epai epaiVar = (epai) evuhVar;
        if (((aqcb) this.l.b()).a() || ((aqca) this.m.b()).a()) {
            ((bvpy) this.n.b()).a();
        }
        if ((epaiVar.b & 1) != 0) {
            epag epagVar = epaiVar.f;
            if (epagVar == null) {
                epagVar = epag.a;
            }
            conversationIdTypeB = barn.b(epagVar.b);
            j2 = epagVar.c;
        } else {
            if (epaiVar.d.isEmpty()) {
                conversationIdType = barn.a;
                j = Long.MAX_VALUE;
                ekgp ekgpVar = g;
                eowrVarB = eowr.b(epaiVar.e);
                if (eowrVarB == null) {
                    eowrVarB = eowr.UNRECOGNIZED;
                }
                cdpg cdpgVar = (cdpg) ekgpVar.getOrDefault(eowrVarB, cdpg.HOME);
                eijs eijsVarC2 = eijs.c(this.i.d());
                bcvfVarA = cdpgVar.a();
                if (((Boolean) ((cczi) bvfd.p.get()).e()).booleanValue() && epaiVar.c > ((Integer) agzg.a.e()).intValue()) {
                    bbmq bbmqVar = (bbmq) bcvfVarA;
                    bbmqVar.h = Integer.valueOf(epaiVar.c + 1);
                    if (j != Long.MAX_VALUE) {
                        bbmqVar.g = new Function() { // from class: cflr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bcvd bcvdVar = (bcvd) obj;
                                cqce cqceVar = cfmb.a;
                                final long j3 = j;
                                final ConversationIdType conversationIdType2 = conversationIdType;
                                bcvdVar.b(new Function() { // from class: cflt
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bcvd bcvdVar2 = (bcvd) obj2;
                                        cqce cqceVar2 = cfmb.a;
                                        bcvdVar2.ap(new dqty("conversations.sort_timestamp", 8, Long.valueOf(j3)));
                                        return bcvdVar2;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, new Function() { // from class: cflu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bcvd bcvdVar2 = (bcvd) obj2;
                                        cqce cqceVar2 = cfmb.a;
                                        bcvdVar2.ap(new dqty("conversations.sort_timestamp", 1, Long.valueOf(j3)));
                                        bcvdVar2.ap(new dqty("conversations._id", 7, Long.valueOf(conversationIdType2.a)));
                                        return bcvdVar2;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                return bcvdVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        };
                    }
                }
                final eijs eijsVarW = bcvfVarA.a().l().w();
                eowrVarB2 = eowr.b(epaiVar.e);
                if (eowrVarB2 == null) {
                    eowrVarB2 = eowr.UNRECOGNIZED;
                }
                if (eowrVarB2.equals(eowr.ACTIVE)) {
                    final long j3 = j;
                    final ConversationIdType conversationIdType2 = conversationIdType;
                    return eijs.a(eijsVarW, eijsVarC2).a(new eijp() { // from class: cfly
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eijp
                        public final eopy a(eijr eijrVar) {
                            bcut bcutVar = (bcut) eijrVar.a(eijsVarW);
                            bcutVar.getClass();
                            int i = ekgb.d;
                            return this.a.e(bcutVar, ekoe.a, epaiVar, j3, conversationIdType2);
                        }
                    }, this.j).h().i(new eooz() { // from class: cflz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            epak epakVar = (epak) obj;
                            return ((Boolean) ((cczi) bvfd.o.get()).e()).booleanValue() ? ((cezf) this.a.e.b()).b(epakVar) : eijx.e(epakVar);
                        }
                    }, this.k);
                }
                if ((epaiVar.b & 1) == 0 && epaiVar.d.isEmpty()) {
                    eijsVarC = eijs.c(eijx.g(new Callable() { // from class: cflv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String[] strArr = bodn.a;
                            bodk bodkVar = new bodk(bodn.a);
                            bodkVar.A("getPinnedConversationIds");
                            bocz boczVar = (bocz) bodkVar.b().q(bodn.c.b);
                            try {
                                ekgb ekgbVarC = boczVar.c();
                                boczVar.close();
                                int i = ekgb.d;
                                ekfw ekfwVar = new ekfw();
                                int i2 = ((ekoe) ekgbVarC).c;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    cfmb cfmbVar = this.a;
                                    ConversationIdType conversationIdType3 = (ConversationIdType) ekgbVarC.get(i3);
                                    bajf bajfVarA = ((axgh) cfmbVar.c.b()).a(conversationIdType3);
                                    if (bajfVarA != null) {
                                        ekfwVar.h(bajfVarA);
                                    } else {
                                        cqbd cqbdVarE = cfmb.a.e();
                                        cqbdVarE.A("conversation is null", conversationIdType3);
                                        cqbdVarE.r();
                                    }
                                }
                                return ekfwVar.g();
                            } catch (Throwable th) {
                                try {
                                    boczVar.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    }, this.j));
                } else {
                    int i = ekgb.d;
                    eijsVarC = eijs.c(eijx.e(ekoe.a));
                }
                final eijs eijsVar = eijsVarC;
                final long j4 = j;
                final ConversationIdType conversationIdType3 = conversationIdType;
                return eijs.a(eijsVarW, eijsVarC2, eijsVarC).a(new eijp() { // from class: cflw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eijp
                    public final eopy a(eijr eijrVar) {
                        bcut bcutVar = (bcut) eijrVar.a(eijsVarW);
                        bcutVar.getClass();
                        ekgb ekgbVar = (ekgb) eijrVar.a(eijsVar);
                        ekgbVar.getClass();
                        return this.a.e(bcutVar, ekgbVar, epaiVar, j4, conversationIdType3);
                    }
                }, this.j).h().i(new eooz() { // from class: cflx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        epak epakVar = (epak) obj;
                        return ((Boolean) ((cczi) bvfd.o.get()).e()).booleanValue() ? ((cezf) this.a.e.b()).b(epakVar) : eijx.e(epakVar);
                    }
                }, this.k);
            }
            List listI = ejxk.b((char) 8291).i(epaiVar.d);
            if (listI.size() != 2) {
                conversationIdTypeB = barn.a;
                j2 = Long.MAX_VALUE;
            } else {
                conversationIdTypeB = barn.b((String) listI.get(0));
                j2 = Long.parseLong((String) listI.get(1));
            }
        }
        j = j2;
        conversationIdType = conversationIdTypeB;
        ekgp ekgpVar2 = g;
        eowrVarB = eowr.b(epaiVar.e);
        if (eowrVarB == null) {
        }
        cdpg cdpgVar2 = (cdpg) ekgpVar2.getOrDefault(eowrVarB, cdpg.HOME);
        eijs eijsVarC22 = eijs.c(this.i.d());
        bcvfVarA = cdpgVar2.a();
        if (((Boolean) ((cczi) bvfd.p.get()).e()).booleanValue()) {
            bbmq bbmqVar2 = (bbmq) bcvfVarA;
            bbmqVar2.h = Integer.valueOf(epaiVar.c + 1);
            if (j != Long.MAX_VALUE) {
            }
        }
        final eijs eijsVarW2 = bcvfVarA.a().l().w();
        eowrVarB2 = eowr.b(epaiVar.e);
        if (eowrVarB2 == null) {
        }
        if (eowrVarB2.equals(eowr.ACTIVE)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ evuh c(evqs evqsVar) {
        return (epai) evsn.parseFrom(epai.a, evqsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju d(final bajf bajfVar) {
        return this.i.b(bajfVar.J()).i(new eooz() { // from class: cfli
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.b.f(bajfVar, (ekgb) obj);
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eopy e(final bcut bcutVar, ekgb ekgbVar, final epai epaiVar, final long j, final ConversationIdType conversationIdType) {
        final int iA = cfkq.a();
        final badt badtVar = (badt) this.h.b();
        eiju eijuVarE = ekgbVar.isEmpty() ? eijx.e((epaj) epak.a.createBuilder()) : eijx.a((ekgb) Collection.EL.stream(ekgbVar).map(new Function() { // from class: cflp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.d((bajf) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.a)).h(new ejvr() { // from class: cflq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqce cqceVar = cfmb.a;
                epaj epajVar = (epaj) epak.a.createBuilder();
                int i = 0;
                for (eowm eowmVar : (List) obj) {
                    int i2 = iA;
                    int serializedSize = eowmVar.getSerializedSize() + i;
                    if (serializedSize < i2) {
                        epajVar.a(eowmVar);
                        i = serializedSize;
                    }
                }
                return epajVar;
            }
        }, this.k);
        eooz eoozVar = new eooz() { // from class: cfln
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final bcut bcutVar2 = bcutVar;
                final epaj epajVar = (epaj) obj;
                bcutVar2.di();
                boolean zBooleanValue = ((Boolean) ((cczi) bvfd.p.get()).e()).booleanValue();
                epai epaiVar2 = epaiVar;
                final badt badtVar2 = badtVar;
                if (!zBooleanValue || epaiVar2.c <= ((Integer) agzg.a.e()).intValue()) {
                    bcutVar2.moveToFirst();
                    while (true) {
                        if (bcutVar2.isAfterLast()) {
                            break;
                        }
                        long j2 = j;
                        ConversationIdType conversationIdType2 = conversationIdType;
                        badtVar2.M(bcutVar2);
                        if (conversationIdType2.equals(badtVar2.J())) {
                            if (badtVar2.G() <= j2) {
                                break;
                            }
                            bcutVar2.moveToNext();
                        } else if (badtVar2.G() < j2) {
                            while (badtVar2.G() <= j2 && bcutVar2.moveToPrevious()) {
                                badtVar2.M(bcutVar2);
                            }
                        } else {
                            bcutVar2.moveToNext();
                        }
                    }
                }
                final cfmb cfmbVar = this.a;
                int iSum = Collection.EL.stream(DesugarCollections.unmodifiableList(((epak) epajVar.instance).c)).mapToInt(new ToIntFunction() { // from class: cflj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj2) {
                        return ((eowm) obj2).getSerializedSize();
                    }
                }).sum();
                int iIntValue = epaiVar2.c;
                if (iIntValue == 0) {
                    iIntValue = ((Integer) bvfd.g.e()).intValue();
                }
                int i = iIntValue;
                final cfma cfmaVar = new cfma(bcutVar2, iSum);
                eiju eijuVarE2 = eijx.e(null);
                for (int i2 = 0; i2 < i; i2++) {
                    final int i3 = iA;
                    eooz eoozVar2 = new eooz() { // from class: cflk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            bcutVar2.di();
                            cfma cfmaVar2 = cfmaVar;
                            if (!cfmaVar2.c) {
                                bcut bcutVar3 = cfmaVar2.a;
                                if (bcutVar3.moveToNext()) {
                                    badt badtVar3 = badtVar2;
                                    cfmb cfmbVar2 = cfmbVar;
                                    badtVar3.M(bcutVar3);
                                    return cfmbVar2.d(badtVar3).h(new ejvr() { // from class: cfls
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj3) {
                                            return Optional.of((eowm) obj3);
                                        }
                                    }, cfmbVar2.d);
                                }
                            }
                            cfmaVar2.c = true;
                            return eijx.e(Optional.empty());
                        }
                    };
                    Executor executor = cfmbVar.d;
                    eijuVarE2 = eijuVarE2.i(eoozVar2, executor).h(new ejvr() { // from class: cfll
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            Optional optional = (Optional) obj2;
                            cqce cqceVar = cfmb.a;
                            cfma cfmaVar2 = cfmaVar;
                            if (cfmaVar2.c || optional.isEmpty()) {
                                return null;
                            }
                            int i4 = i3;
                            bcutVar2.di();
                            eowm eowmVar = (eowm) optional.get();
                            int serializedSize = eowmVar.getSerializedSize();
                            if (cfmaVar2.b + serializedSize < i4) {
                                epajVar.a(eowmVar);
                                cfmaVar2.b += serializedSize;
                                return null;
                            }
                            bcut bcutVar3 = cfmaVar2.a;
                            bcutVar3.moveToPrevious();
                            if (!bcutVar3.isBeforeFirst()) {
                                badtVar2.M(bcutVar3);
                            }
                            cfmaVar2.c = true;
                            return null;
                        }
                    }, executor);
                }
                return eijuVarE2.h(new ejvr() { // from class: cflm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cqce cqceVar = cfmb.a;
                        return epajVar;
                    }
                }, cfmbVar.d);
            }
        };
        Executor executor = this.d;
        return eijs.c(eijuVarE.i(eoozVar, executor).h(new ejvr() { // from class: cflo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bcut bcutVar2 = bcutVar;
                epaj epajVar = (epaj) obj;
                bcutVar2.di();
                if (bcutVar2.moveToNext() && ((epak) epajVar.instance).c.size() > 0) {
                    if (bcutVar2.isFirst()) {
                        epaf epafVar = (epaf) epag.a.createBuilder();
                        epafVar.copyOnWrite();
                        ((epag) epafVar.instance).b = "EMPTY";
                        epafVar.copyOnWrite();
                        ((epag) epafVar.instance).c = Long.MAX_VALUE;
                        epajVar.copyOnWrite();
                        epak epakVar = (epak) epajVar.instance;
                        epag epagVar = (epag) epafVar.build();
                        epagVar.getClass();
                        epakVar.e = epagVar;
                        epakVar.b |= 1;
                    } else {
                        badt badtVar2 = badtVar;
                        epaf epafVar2 = (epaf) epag.a.createBuilder();
                        String strA = badtVar2.J().a();
                        epafVar2.copyOnWrite();
                        epag epagVar2 = (epag) epafVar2.instance;
                        strA.getClass();
                        epagVar2.b = strA;
                        long jG = badtVar2.G();
                        epafVar2.copyOnWrite();
                        ((epag) epafVar2.instance).c = jG;
                        epajVar.copyOnWrite();
                        epak epakVar2 = (epak) epajVar.instance;
                        epag epagVar3 = (epag) epafVar2.build();
                        epagVar3.getClass();
                        epakVar2.e = epagVar3;
                        epakVar2.b |= 1;
                        String str = String.valueOf(badtVar2.J()) + "\u2063" + badtVar2.G();
                        epajVar.copyOnWrite();
                        ((epak) epajVar.instance).d = str;
                    }
                }
                return (epak) epajVar.build();
            }
        }, executor)).a;
    }
}
