package defpackage;

import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atya {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor");
    public final atyq b;
    public final atak c;
    public final atwc d;
    public final eosc e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atya(eosc eoscVar, atyq atyqVar, atak atakVar, atwc atwcVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        this.b = atyqVar;
        this.c = atakVar;
        this.d = atwcVar;
        this.e = eoscVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.j = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static enxu b(int i) {
        enxt enxtVar = (enxt) enxu.a.createBuilder();
        enxv enxvVar = (enxv) enxw.a.createBuilder();
        enxk enxkVar = enxk.CHAT_API_FAILED_PERMANENTLY;
        enxvVar.copyOnWrite();
        enxw enxwVar = (enxw) enxvVar.instance;
        enxwVar.g = enxkVar.f;
        enxwVar.b |= 16;
        enxvVar.copyOnWrite();
        enxw enxwVar2 = (enxw) enxvVar.instance;
        enxwVar2.h = i - 1;
        enxwVar2.b |= 32;
        enxtVar.copyOnWrite();
        enxu enxuVar = (enxu) enxtVar.instance;
        enxw enxwVar3 = (enxw) enxvVar.build();
        enxwVar3.getClass();
        enxuVar.c = enxwVar3;
        enxuVar.b |= 1;
        return (enxu) enxtVar.build();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju a(final aufl auflVar) {
        eieu eieuVarK = eiiy.k("MultiPartIncomingChatMessageProcessor#process");
        try {
            eieu eieuVarK2 = eiiy.k("MultiPartIncomingChatMessageProcessor#ensureProvisioningEngineIsInitialized");
            try {
                eiju eijuVarG = eiju.g(((dggw) this.j.b()).g());
                eieuVarK2.b(eijuVarG);
                eieuVarK2.close();
                eiju eijuVarI = eijuVarG.i(new eooz() { // from class: atxz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x0263  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x0294  */
                    @Override // defpackage.eooz
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final ListenableFuture a(Object obj) {
                        int i;
                        int i2;
                        boolean z;
                        Optional optionalEmpty;
                        final aufl auflVar2 = auflVar;
                        final aufh aufhVar = auflVar2.c;
                        if (aufhVar == null) {
                            aufhVar = aufh.b;
                        }
                        final basd basdVarA = basd.a(aufhVar.j);
                        aubq aubqVar = aufhVar.f;
                        if (aubqVar == null) {
                            aubqVar = aubq.a;
                        }
                        aubp aubpVarB = aubp.b(aubqVar.c);
                        if (aubpVarB == null) {
                            aubpVarB = aubp.UNKNOWN_TYPE;
                        }
                        final atya atyaVar = this.a;
                        aubp aubpVar = aubp.GROUP;
                        if (aubpVarB.equals(aubpVar)) {
                            aubq aubqVar2 = aufhVar.d;
                            if (aubqVar2 == null) {
                                aubqVar2 = aubq.a;
                            }
                            aubp aubpVarB2 = aubp.b(aubqVar2.c);
                            if (aubpVarB2 == null) {
                                aubpVarB2 = aubp.UNKNOWN_TYPE;
                            }
                            i = 4;
                            if (aubpVarB2.equals(aubp.BOT)) {
                                ekrw ekrwVarJ = atya.a.j();
                                ekrwVarJ.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar = (ekrd) ekrwVarJ;
                                i2 = 3;
                                ekrdVar.X(cqnc.f, basd.a(aufhVar.j));
                                ekrz ekrzVar = cqnc.I;
                                aubq aubqVar3 = aufhVar.d;
                                if (aubqVar3 == null) {
                                    aubqVar3 = aubq.a;
                                }
                                ekrdVar.X(ekrzVar, aubqVar3.d);
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 223, "MultiPartIncomingChatMessageProcessor.java")).q("Ignoring group message sent by a bot.");
                                optionalEmpty = Optional.of(atya.b(3));
                            }
                            z = false;
                            if (optionalEmpty.isPresent()) {
                                assc asscVar = (assc) atyaVar.f.b();
                                auib auibVar = aufhVar.p;
                                if (auibVar == null) {
                                    auibVar = auib.a;
                                }
                                asscVar.e(auibVar, basdVarA, 22, 9, 8);
                                ((asrx) atyaVar.g.b()).b(aufhVar, (enxu) optionalEmpty.get());
                                return eijx.e(atav.FAIL_NO_RETRY);
                            }
                            dggl dgglVar = (dggl) atyaVar.i.b();
                            aubq aubqVar4 = aufhVar.h;
                            if (aubqVar4 == null) {
                                aubqVar4 = aubq.a;
                            }
                            if (!((dghj) atyaVar.h.b()).i(dgglVar.a(aubqVar4.d)).isEmpty()) {
                                atwc atwcVar = atyaVar.d;
                                aubq aubqVar5 = aufhVar.f;
                                if (aubqVar5 == null) {
                                    aubqVar5 = aubq.a;
                                }
                                aubp aubpVarB3 = aubp.b(aubqVar5.c);
                                if (aubpVarB3 == null) {
                                    aubpVarB3 = aubp.UNKNOWN_TYPE;
                                }
                                eiju eijuVarE = !aubpVar.equals(aubpVarB3) ? eijx.e(Boolean.valueOf(z)) : eijx.g(new Callable() { // from class: atvz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        botb botbVarE = botm.e();
                                        botbVarE.A("isMessageForMissingGroupConversation");
                                        botbVarE.g(new Function() { // from class: atwa
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                return ((bopp) obj2).a;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        final aufh aufhVar2 = aufhVar;
                                        botbVarE.i(new Function() { // from class: atwb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                botl botlVar = (botl) obj2;
                                                botlVar.E(aufhVar2.k);
                                                return botlVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        return Boolean.valueOf(botbVarE.b().g().isEmpty());
                                    }
                                }, atwcVar.a);
                                eooz eoozVar = new eooz() { // from class: atxu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                        final atya atyaVar2 = atyaVar;
                                        final aufh aufhVar2 = aufhVar;
                                        if (!zBooleanValue) {
                                            atyq atyqVar = atyaVar2.b;
                                            atyr atyrVarC = atys.c();
                                            atyrVarC.c(aufhVar2);
                                            atyrVarC.b(0);
                                            return atyqVar.a(atyrVarC.d()).i(new eooz() { // from class: atxt
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    atav atavVar = (atav) obj3;
                                                    if (atav.SUCCESS.equals(atavVar)) {
                                                        aufh aufhVar3 = aufhVar2;
                                                        if (aufhVar3.m.size() != 1) {
                                                            atya atyaVar3 = atyaVar2;
                                                            atyr atyrVarC2 = atys.c();
                                                            atyrVarC2.c(aufhVar3);
                                                            atyrVarC2.b(1);
                                                            return atyaVar3.b.a(atyrVarC2.d());
                                                        }
                                                    }
                                                    return eijx.e(atavVar);
                                                }
                                            }, atyaVar2.e);
                                        }
                                        aufl auflVar3 = auflVar2;
                                        basd basdVar = basdVarA;
                                        ekrw ekrwVarJ2 = atya.a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleDataModel");
                                        ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                                        ekrdVar2.X(cqnc.f, basdVar);
                                        ekrdVar2.X(cqnc.s, barn.b(aufhVar2.k));
                                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "validateAndProcess", 152, "MultiPartIncomingChatMessageProcessor.java")).q("Received group message but the group conversation is missing. Retrying.");
                                        if (auflVar3.d) {
                                            ((asrx) atyaVar2.g.b()).e(aufhVar2, enxk.CHAT_API_FAILED_TRANSIENTLY, 8);
                                        } else {
                                            ((asrx) atyaVar2.g.b()).e(aufhVar2, enxk.CHAT_API_FAILED_PERMANENTLY, 8);
                                        }
                                        return eijx.e(atav.FAIL_RETRY);
                                    }
                                };
                                eosc eoscVar = atyaVar.e;
                                return eijuVarE.i(eoozVar, eoscVar).h(new ejvr() { // from class: atxv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        atav atavVar = (atav) obj2;
                                        assc asscVar2 = (assc) atyaVar.f.b();
                                        auib auibVar2 = aufhVar.p;
                                        if (auibVar2 == null) {
                                            auibVar2 = auib.a;
                                        }
                                        asscVar2.e(auibVar2, basdVarA, 22, 9, 6);
                                        return atavVar;
                                    }
                                }, eoscVar);
                            }
                            ekrw ekrwVarJ2 = atya.a.j();
                            ekrwVarJ2.X(eksq.a, "BugleDataModel");
                            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "validateAndProcess", 128, "MultiPartIncomingChatMessageProcessor.java")).q("Missing SIM configuration.");
                            asrx asrxVar = (asrx) atyaVar.g.b();
                            String str = aufhVar.j;
                            aubq aubqVar6 = aufhVar.h;
                            if (aubqVar6 == null) {
                                aubqVar6 = aubq.a;
                            }
                            aubq aubqVar7 = aufhVar.f;
                            if (aubqVar7 == null) {
                                aubqVar7 = aubq.a;
                            }
                            elof elofVar = (elof) elpg.b.createBuilder();
                            elofVar.copyOnWrite();
                            elpg elpgVar = (elpg) elofVar.instance;
                            str.getClass();
                            elpgVar.c |= Integer.MIN_VALUE;
                            elpgVar.H = str;
                            enyw enywVarA = asrxVar.a.a();
                            elofVar.copyOnWrite();
                            elpg elpgVar2 = (elpg) elofVar.instance;
                            elpgVar2.Y = enywVarA.h;
                            elpgVar2.d |= 2097152;
                            elofVar.copyOnWrite();
                            elpg elpgVar3 = (elpg) elofVar.instance;
                            elpgVar3.h = i2;
                            elpgVar3.c |= 1;
                            elofVar.copyOnWrite();
                            elpg elpgVar4 = (elpg) elofVar.instance;
                            elpgVar4.i = 15;
                            elpgVar4.c |= 2;
                            enxt enxtVar = (enxt) enxu.a.createBuilder();
                            enxv enxvVar = (enxv) enxw.a.createBuilder();
                            enxk enxkVar = enxk.CHAT_API_FAILED_TRANSIENTLY;
                            enxvVar.copyOnWrite();
                            enxw enxwVar = (enxw) enxvVar.instance;
                            enxwVar.g = enxkVar.f;
                            enxwVar.b |= 16;
                            enxi enxiVar = enxi.CHAT_API_NO_RCS_SUBSCRIPTION;
                            enxvVar.copyOnWrite();
                            enxw enxwVar2 = (enxw) enxvVar.instance;
                            enxwVar2.f = enxiVar.D;
                            enxwVar2.b |= 8;
                            enxtVar.copyOnWrite();
                            enxu enxuVar = (enxu) enxtVar.instance;
                            enxw enxwVar3 = (enxw) enxvVar.build();
                            enxwVar3.getClass();
                            enxuVar.c = enxwVar3;
                            enxuVar.b |= 1;
                            elofVar.copyOnWrite();
                            elpg elpgVar5 = (elpg) elofVar.instance;
                            enxu enxuVar2 = (enxu) enxtVar.build();
                            enxuVar2.getClass();
                            elpgVar5.M = enxuVar2;
                            elpgVar5.d |= 1024;
                            elwm elwmVar = (elwm) elwq.a.createBuilder();
                            emfq emfqVar = (emfq) emfr.a.createBuilder();
                            dghj dghjVar = asrxVar.b;
                            boolean z2 = !dghjVar.o();
                            emfqVar.copyOnWrite();
                            emfr emfrVar = (emfr) emfqVar.instance;
                            emfrVar.b |= 8;
                            emfrVar.f = z2;
                            Stream map = Collection.EL.stream(dghjVar.m()).map(new asrv());
                            String str2 = aubqVar6.d;
                            str2.getClass();
                            boolean zAnyMatch = map.anyMatch(new asrw(str2));
                            emfqVar.copyOnWrite();
                            emfr emfrVar2 = (emfr) emfqVar.instance;
                            emfrVar2.b |= 1;
                            emfrVar2.c = zAnyMatch;
                            elwmVar.copyOnWrite();
                            elwq elwqVar = (elwq) elwmVar.instance;
                            emfr emfrVar3 = (emfr) emfqVar.build();
                            emfrVar3.getClass();
                            elwqVar.i = emfrVar3;
                            elwqVar.b |= 1024;
                            elofVar.copyOnWrite();
                            elpg elpgVar6 = (elpg) elofVar.instance;
                            elwq elwqVar2 = (elwq) elwmVar.build();
                            elwqVar2.getClass();
                            elpgVar6.N = elwqVar2;
                            elpgVar6.d |= 2048;
                            elyy elyyVar = elyy.a;
                            elyw elywVar = (elyw) elyyVar.createBuilder();
                            aubp aubpVarB4 = aubp.b(aubqVar7.c);
                            if (aubpVarB4 == null) {
                                aubpVarB4 = aubp.UNKNOWN_TYPE;
                            }
                            int iOrdinal = aubpVarB4.ordinal();
                            int i3 = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? 1 : i : 3 : 2;
                            elywVar.copyOnWrite();
                            elyy elyyVar2 = (elyy) elywVar.instance;
                            elyyVar2.d = i3 - 1;
                            elyyVar2.b |= 2;
                            elyy elyyVar3 = (elyy) elywVar.build();
                            elofVar.copyOnWrite();
                            elpg elpgVar7 = (elpg) elofVar.instance;
                            elyyVar3.getClass();
                            elpgVar7.U = elyyVar3;
                            elpgVar7.d |= 262144;
                            elyw elywVar2 = (elyw) elyyVar.createBuilder();
                            int i4 = true == ((crmx) asrxVar.c.b()).I(aubqVar6.d) ? 2 : 1;
                            elywVar2.copyOnWrite();
                            elyy elyyVar4 = (elyy) elywVar2.instance;
                            elyyVar4.d = i4 - 1;
                            elyyVar4.b |= 2;
                            elofVar.b(elywVar2);
                            asrxVar.d((elpg) elofVar.build());
                            return eijx.e(atav.FAIL_RETRY);
                        }
                        i = 4;
                        i2 = 3;
                        if (aufhVar.m.size() <= 0) {
                            ekrw ekrwVarJ3 = atya.a.j();
                            ekrwVarJ3.X(eksq.a, "BugleDataModel");
                            ekrd ekrdVar2 = (ekrd) ekrwVarJ3;
                            ekrdVar2.X(cqnc.f, basd.a(aufhVar.j));
                            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 233, "MultiPartIncomingChatMessageProcessor.java")).r("Unsupported content parts count. Expected at least one. contentCount: %d.", aufhVar.m.size());
                            optionalEmpty = Optional.of(atya.b(i));
                        } else if (aufhVar.m.size() > 2) {
                            ekrw ekrwVarJ4 = atya.a.j();
                            ekrwVarJ4.X(eksq.a, "BugleDataModel");
                            ekrd ekrdVar3 = (ekrd) ekrwVarJ4;
                            ekrdVar3.X(cqnc.f, basd.a(aufhVar.j));
                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 244, "MultiPartIncomingChatMessageProcessor.java")).r("Unsupported content parts count. Expected at most two parts. contentCount: %d.", aufhVar.m.size());
                            optionalEmpty = Optional.of(atya.b(5));
                        } else if (aufhVar.m.size() == 1) {
                            efnd efndVar = (efnd) atyaVar.c.fH().fM((aubt) aufhVar.m.get(0));
                            if (efndVar == null || efndVar.a().g(efne.g)) {
                                ekrw ekrwVarJ5 = atya.a.j();
                                ekrwVarJ5.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar4 = (ekrd) ekrwVarJ5;
                                ekrdVar4.X(cqnc.f, basd.a(aufhVar.j));
                                ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 261, "MultiPartIncomingChatMessageProcessor.java")).q("Single part cannot be suggestions only.");
                                optionalEmpty = Optional.of(atya.b(7));
                            } else {
                                optionalEmpty = Optional.empty();
                            }
                        } else {
                            aubq aubqVar8 = aufhVar.d;
                            if (aubqVar8 == null) {
                                aubqVar8 = aubq.a;
                            }
                            aubp aubpVarB5 = aubp.b(aubqVar8.c);
                            if (aubpVarB5 == null) {
                                aubpVarB5 = aubp.UNKNOWN_TYPE;
                            }
                            if (aubpVarB5 != aubp.BOT) {
                                ekrw ekrwVarJ6 = atya.a.j();
                                ekrwVarJ6.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar5 = (ekrd) ekrwVarJ6;
                                ekrdVar5.X(cqnc.f, basd.a(aufhVar.j));
                                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 274, "MultiPartIncomingChatMessageProcessor.java")).q("Multipart messages are only supported for RBM conversations.");
                                optionalEmpty = Optional.of(atya.b(5));
                            } else {
                                Stream map2 = Collection.EL.stream(aufhVar.m).map(new Function() { // from class: atxw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        return ((efnd) atyaVar.c.fH().fM((aubt) obj2)).a();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                int i5 = ekgb.d;
                                ekgb ekgbVar = (ekgb) map2.collect(ekcv.a);
                                if (Collection.EL.stream(ekgbVar).noneMatch(new Predicate() { // from class: atxx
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
                                        return ((ContentType) obj2).g(efne.g);
                                    }
                                })) {
                                    ekrw ekrwVarJ7 = atya.a.j();
                                    z = false;
                                    ekrwVarJ7.X(eksq.a, "BugleDataModel");
                                    ekrd ekrdVar6 = (ekrd) ekrwVarJ7;
                                    ekrdVar6.X(cqnc.f, basd.a(aufhVar.j));
                                    ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 289, "MultiPartIncomingChatMessageProcessor.java")).t("When two content parts are present one must be an RBM suggestion. contentTypes: %s.", ekgbVar.toArray());
                                    optionalEmpty = Optional.of(atya.b(6));
                                } else {
                                    z = false;
                                    if (Collection.EL.stream(ekgbVar).noneMatch(new Predicate() { // from class: atxy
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
                                            ContentType contentType = (ContentType) obj2;
                                            return contentType.g(efne.e) || contentType.g(efne.c) || contentType.g(efne.b) || contentType.g(efne.f);
                                        }
                                    })) {
                                        ekrw ekrwVarJ8 = atya.a.j();
                                        ekrwVarJ8.X(eksq.a, "BugleDataModel");
                                        ekrd ekrdVar7 = (ekrd) ekrwVarJ8;
                                        ekrdVar7.X(cqnc.f, basd.a(aufhVar.j));
                                        ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/chatapi/incoming/MultiPartIncomingChatMessageProcessor", "getDropRequestReason", 303, "MultiPartIncomingChatMessageProcessor.java")).t("RBM suggestion not supported in this combination. contentTypes: %s.", ekgbVar.toArray());
                                        optionalEmpty = Optional.of(atya.b(6));
                                    } else {
                                        optionalEmpty = Optional.empty();
                                    }
                                }
                                if (optionalEmpty.isPresent()) {
                                }
                            }
                        }
                        z = false;
                        if (optionalEmpty.isPresent()) {
                        }
                    }
                }, this.e);
                eieuVarK.b(eijuVarI);
                eieuVarK.close();
                return eijuVarI;
            } finally {
            }
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
