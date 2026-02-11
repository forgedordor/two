package defpackage;

import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cngv implements cnfu {
    public final cnlh a;
    public final fcsu b;
    public final eosc c;
    public final cnhu d;
    public final fcsu e;
    public final ahjx f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cngv(cnlh cnlhVar, fcsu fcsuVar, fcsu fcsuVar2, eosc eoscVar, cnhu cnhuVar, fcsu fcsuVar3, fcsu fcsuVar4, ahjx ahjxVar) {
        this.a = cnlhVar;
        this.b = fcsuVar;
        this.g = fcsuVar2;
        this.c = eoscVar;
        this.d = cnhuVar;
        this.h = fcsuVar3;
        this.e = fcsuVar4;
        this.f = ahjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String f(aubx aubxVar) {
        return ((ContentType) new atal().fM(aubxVar)).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final /* synthetic */ aubq a(Object obj) {
        aubq aubqVar = ((augw) obj).d;
        return aubqVar == null ? aubq.a : aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final /* bridge */ /* synthetic */ aubq b(Object obj) {
        augw augwVar = (augw) obj;
        ejwl.b(1 == (augwVar.b & 1), "Self identity is missing in SendChatMessageRequest");
        aubq aubqVar = augwVar.c;
        return aubqVar == null ? aubq.a : aubqVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final /* synthetic */ eiju c(Object obj) {
        int i;
        eqep eqepVar;
        eiju eijuVarH;
        augw augwVar = (augw) obj;
        if ((augwVar.b & 2048) != 0) {
            auib auibVar = augwVar.n;
            if (auibVar == null) {
                auibVar = auib.a;
            }
            this.d.d(auibVar, basd.a(augwVar.h), 10);
        }
        eieu eieuVarK = eiiy.k("TachyramSendMessage::convert");
        try {
            cnaf cnafVar = new cnaf();
            aubt aubtVar = augwVar.k;
            if (aubtVar == null) {
                aubtVar = aubt.a;
            }
            final eqdb eqdbVar = (eqdb) cnafVar.fM(aubtVar);
            eieuVarK.close();
            ejwl.a(1 == (augwVar.b & 1));
            ejwl.a((augwVar.b & 2) != 0);
            final aubq aubqVar = augwVar.c;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            final aubq aubqVar2 = augwVar.d;
            if (aubqVar2 == null) {
                aubqVar2 = aubq.a;
            }
            eksl ekslVar = (eksl) cngw.a.h();
            ekslVar.X(cqnc.a, augwVar.h);
            ekslVar.X(cqnc.r, augwVar.i);
            ekrz ekrzVar = cqnc.B;
            aubt aubtVar2 = augwVar.k;
            if (aubtVar2 == null) {
                aubtVar2 = aubt.a;
            }
            aubx aubxVar = aubtVar2.c;
            if (aubxVar == null) {
                aubxVar = aubx.a;
            }
            ekslVar.X(ekrzVar, f(aubxVar));
            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramSendMessageWorkHandler$TachygramSendMessageOperation", "executeRequest", 190, "TachygramSendMessageWorkHandler.java")).q("Sending message.");
            eieuVarK = eiiy.k("TachygramSendMessage::createMessageMetadata_v2");
            try {
                final eqen eqenVarA = eqeo.a();
                aufx aufxVar = augwVar.m;
                if (aufxVar == null) {
                    aufxVar = aufx.a;
                }
                aufu aufuVarB = aufu.b(aufxVar.d);
                if (aufuVarB == null) {
                    aufuVarB = aufu.UNKNOWN_MESSAGE_PRIORITY;
                }
                int iOrdinal = aufuVarB.ordinal();
                if (iOrdinal != 1) {
                    i = 3;
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(String.valueOf(aufuVarB))));
                        }
                        i = 1;
                    }
                } else {
                    i = 2;
                }
                eqenVarA.h(i);
                aufx aufxVar2 = augwVar.m;
                if (aufxVar2 == null) {
                    aufxVar2 = aufx.a;
                }
                aufu aufuVarB2 = aufu.b(aufxVar2.d);
                if (aufuVarB2 == null) {
                    aufuVarB2 = aufu.UNKNOWN_MESSAGE_PRIORITY;
                }
                if (aufuVarB2.equals(aufu.LOW)) {
                    eqepVar = eqep.d;
                } else {
                    aufu aufuVarB3 = aufu.b(aufxVar2.d);
                    if (aufuVarB3 == null) {
                        aufuVarB3 = aufu.UNKNOWN_MESSAGE_PRIORITY;
                    }
                    if (aufuVarB3.equals(aufu.NORMAL)) {
                        eqepVar = eqep.c;
                    } else {
                        aufw aufwVarB = aufw.b(aufxVar2.c);
                        if (aufwVarB == null) {
                            aufwVarB = aufw.UNKNOWN_MESSAGE_SOURCE;
                        }
                        int iOrdinal2 = aufwVarB.ordinal();
                        if (iOrdinal2 == 1) {
                            eqepVar = eqep.b;
                        } else {
                            if (iOrdinal2 != 2) {
                                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(String.valueOf(aufwVarB))));
                            }
                            eqepVar = eqep.c;
                        }
                    }
                }
                eqenVarA.e(eqepVar);
                eyga eygaVar = augwVar.j;
                if (eygaVar == null) {
                    eygaVar = eyga.a;
                }
                int i2 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(eygaVar.b).entrySet()) {
                    String str = (String) entry.getKey();
                    for (Map.Entry entry2 : DesugarCollections.unmodifiableMap(((eyge) entry.getValue()).b).entrySet()) {
                        String str2 = (String) entry2.getKey();
                        String str3 = (String) entry2.getValue();
                        str.getClass();
                        str2.getClass();
                        str3.getClass();
                        ekfwVar.h(new eqem(str, str2, str3));
                    }
                }
                eqenVarA.i(ekfwVar.g());
                cnbb cnbbVar = new cnbb();
                aubq aubqVar3 = augwVar.c;
                if (aubqVar3 == null) {
                    aubqVar3 = aubq.a;
                }
                eqenVarA.g((ezol) cnbbVar.fM(aubqVar3));
                eqenVarA.d(augwVar.h);
                if ((augwVar.b & 2048) != 0) {
                    auib auibVar2 = augwVar.n;
                    if (auibVar2 == null) {
                        auibVar2 = auib.a;
                    }
                    ((eqel) eqenVarA).a = new eqcz(auibVar2.c);
                    ((eqel) eqenVarA).b = (byte) (((eqel) eqenVarA).b | (-128));
                }
                if ((augwVar.b & 4) != 0) {
                    cnbb cnbbVar2 = new cnbb();
                    aubq aubqVar4 = augwVar.e;
                    if (aubqVar4 == null) {
                        aubqVar4 = aubq.a;
                    }
                    eqenVarA.f((ezol) cnbbVar2.fM(aubqVar4));
                    eijuVarH = ((cnhz) this.g.b()).b(augwVar.i).h(new ejvr() { // from class: cngq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            eqen eqenVar = eqenVarA;
                            eqenVar.c((ezol) obj2);
                            return eqenVar;
                        }
                    }, this.c);
                } else {
                    cnhz cnhzVar = (cnhz) this.g.b();
                    aubq aubqVar5 = augwVar.d;
                    if (aubqVar5 == null) {
                        aubqVar5 = aubq.a;
                    }
                    eijuVarH = cnhzVar.a(aubqVar5, augwVar.i).h(new ejvr() { // from class: cngr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            eqen eqenVar = eqenVarA;
                            eqenVar.f((ezol) obj2);
                            return eqenVar;
                        }
                    }, this.c);
                }
                ejvr ejvrVar = new ejvr() { // from class: cngt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        return ((eqen) obj2).b();
                    }
                };
                eosc eoscVar = this.c;
                eiju eijuVarH2 = eijuVarH.h(ejvrVar, eoscVar);
                eieuVarK.b(eijuVarH2);
                eieuVarK.close();
                return eijuVarH2.i(new eooz() { // from class: cngo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        eiju eijuVarJ;
                        final eqeq eqeqVar = (eqeq) obj2;
                        boolean zBooleanValue = ((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue();
                        aubq aubqVar6 = aubqVar;
                        aubq aubqVar7 = aubqVar2;
                        final eqdb eqdbVar2 = eqdbVar;
                        cngv cngvVar = this.a;
                        cmzw cmzwVarA = null;
                        if (zBooleanValue) {
                            fcsu fcsuVar = cngvVar.e;
                            if (((Optional) fcsuVar.b()).isPresent()) {
                                cmzwVarA = ((cmzx) ((Optional) fcsuVar.b()).get()).a(aubqVar6, aubqVar7, eqdbVar2, eqeqVar);
                            }
                        }
                        cmzw cmzwVar = cmzwVarA;
                        eieu eieuVarK2 = eiiy.k("TachygramSendMessage::getTransport_v2");
                        try {
                            if (crtr.a()) {
                                cnlh cnlhVar = cngvVar.a;
                                ahkn ahknVar = cngvVar.f.a.a;
                                eijuVarJ = cnlhVar.h(aubqVar6, cmzwVar, new csbh((csbb) ahknVar.kv.b(), ahknVar.cD, aubqVar6, aubqVar7, eqdbVar2, eqeqVar));
                            } else {
                                cnlh cnlhVar2 = cngvVar.a;
                                aubqVar6.getClass();
                                eijuVarJ = cnlh.j(cnlhVar2, aubqVar6, cmzwVar, 8);
                            }
                            eieuVarK2.b(eijuVarJ);
                            eieuVarK2.close();
                            return eijuVarJ.i(new eooz() { // from class: cngl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    cnkx cnkxVar = (cnkx) obj3;
                                    eqdb eqdbVar3 = eqdbVar2;
                                    eqdbVar3.getClass();
                                    eqeq eqeqVar2 = eqeqVar;
                                    eqeqVar2.getClass();
                                    return auvw.c(cnkxVar.b, fcyi.a, fdjz.a, new cnkw(cnkxVar, eqdbVar3, eqeqVar2, null));
                                }
                            }, cngvVar.c);
                        } finally {
                        }
                    }
                }, eoscVar);
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final /* bridge */ /* synthetic */ eiju d(Object obj, aubl aublVar) {
        final augw augwVar = (augw) obj;
        eksl ekslVar = (eksl) cngw.a.j();
        ekslVar.X(cqnc.a, augwVar.h);
        ekslVar.X(cqnc.r, augwVar.i);
        ekrz ekrzVar = atnw.b;
        aubk aubkVarB = aubk.b(aublVar.c);
        if (aubkVarB == null) {
            aubkVarB = aubk.UNKNOWN_STATUS;
        }
        ekslVar.X(ekrzVar, aubkVarB);
        ekrz ekrzVar2 = cqnc.B;
        aubt aubtVar = augwVar.k;
        if (aubtVar == null) {
            aubtVar = aubt.a;
        }
        aubx aubxVar = aubtVar.c;
        if (aubxVar == null) {
            aubxVar = aubx.a;
        }
        ekslVar.X(ekrzVar2, f(aubxVar));
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramSendMessageWorkHandler$TachygramSendMessageOperation", "onFailure", 234, "TachygramSendMessageWorkHandler.java")).q("TachygramTransport has failed to send the message.");
        this.d.a(augwVar);
        asrc asrcVar = (asrc) this.b.b();
        evqs evqsVar = augwVar.l;
        augy augyVar = (augy) augz.a.createBuilder();
        augyVar.copyOnWrite();
        augz augzVar = (augz) augyVar.instance;
        evqsVar.getClass();
        augzVar.b |= 2;
        augzVar.d = evqsVar;
        augyVar.copyOnWrite();
        augz augzVar2 = (augz) augyVar.instance;
        aublVar.getClass();
        augzVar2.c = aublVar;
        augzVar2.b |= 1;
        elpg elpgVarA = cnbk.a();
        augyVar.copyOnWrite();
        augz augzVar3 = (augz) augyVar.instance;
        elpgVarA.getClass();
        augzVar3.h = elpgVarA;
        augzVar3.b |= 32;
        return asrcVar.i((augz) augyVar.build()).h(new ejvr() { // from class: cngu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                aubl aublVar2 = (aubl) obj2;
                this.a.d.b(augwVar);
                return aublVar2;
            }
        }, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    @Override // defpackage.cnfu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ eiju e(Object obj, Object obj2) {
        eiju eijuVarH;
        final augw augwVar = (augw) obj;
        final eqfx eqfxVar = (eqfx) obj2;
        eksp ekspVar = cngw.a;
        eksl ekslVar = (eksl) ekspVar.h();
        ekslVar.X(cqnc.a, augwVar.h);
        ekslVar.X(cqnc.r, augwVar.i);
        ekrz ekrzVar = cqnc.B;
        aubt aubtVar = augwVar.k;
        if (aubtVar == null) {
            aubtVar = aubt.a;
        }
        aubx aubxVar = aubtVar.c;
        if (aubxVar == null) {
            aubxVar = aubx.a;
        }
        ekslVar.X(ekrzVar, f(aubxVar));
        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramSendMessageWorkHandler$TachygramSendMessageOperation", "onSuccess", 208, "TachygramSendMessageWorkHandler.java")).q("TachygramTransport has successfully processed message sending.");
        this.d.a(augwVar);
        aubq aubqVar = augwVar.d;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubp aubpVarB = aubp.b(aubqVar.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        if (aubpVarB.equals(aubp.PHONE)) {
            aufx aufxVar = augwVar.m;
            if (aufxVar == null) {
                aufxVar = aufx.a;
            }
            aufw aufwVarB = aufw.b(aufxVar.c);
            if (aufwVarB == null) {
                aufwVarB = aufw.UNKNOWN_MESSAGE_SOURCE;
            }
            if (aufwVarB.equals(aufw.USER)) {
                aufu aufuVarB = aufu.b(aufxVar.d);
                if (aufuVarB == null) {
                    aufuVarB = aufu.UNKNOWN_MESSAGE_PRIORITY;
                }
                if (aufuVarB.equals(aufu.HIGH) && !aufxVar.e) {
                    eijuVarH = eijx.e(true);
                }
            } else {
                awhr awhrVar = (awhr) this.h.b();
                aubq aubqVar2 = augwVar.d;
                if (aubqVar2 == null) {
                    aubqVar2 = aubq.a;
                }
                eijuVarH = awhrVar.d(aubqVar2).h(new ejvr() { // from class: cngs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj3) {
                        assi assiVar = (assi) obj3;
                        if (assiVar.f()) {
                            ((eksl) ((eksl) cngw.a.j()).h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramSendMessageWorkHandler$TachygramSendMessageOperation", "revocationSupported", 419, "TachygramSendMessageWorkHandler.java")).q("Unable to determine whether message revocation is supported because there is no cached capabilities for the remote party.");
                            return false;
                        }
                        boolean zE = assiVar.e("+g.gsma.rcs.msgrevoke");
                        eksl ekslVar2 = (eksl) ((eksl) cngw.a.h()).h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramSendMessageWorkHandler$TachygramSendMessageOperation", "revocationSupported", 425, "TachygramSendMessageWorkHandler.java");
                        Boolean boolValueOf = Boolean.valueOf(zE);
                        ekslVar2.t("Is message revocation supported based on remote party's capabilities: %b", boolValueOf);
                        return boolValueOf;
                    }
                }, this.c);
            }
        } else {
            eksl ekslVar2 = (eksl) ekspVar.h();
            ekslVar2.X(atnw.c, aubpVarB);
            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramSendMessageWorkHandler$TachygramSendMessageOperation", "revocationSupported", 405, "TachygramSendMessageWorkHandler.java")).q("Message revocation not supported. We are not talking to a one to one recipient.");
            eijuVarH = eijx.e(false);
        }
        ejvr ejvrVar = new ejvr() { // from class: cngp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj3) {
                augy augyVar = (augy) augz.a.createBuilder();
                evqs evqsVar = augwVar.l;
                augyVar.copyOnWrite();
                augz augzVar = (augz) augyVar.instance;
                evqsVar.getClass();
                augzVar.b |= 2;
                augzVar.d = evqsVar;
                aubg aubgVar = (aubg) aubl.a.createBuilder();
                aubk aubkVar = aubk.OK;
                aubgVar.copyOnWrite();
                aubl aublVar = (aubl) aubgVar.instance;
                aublVar.c = aubkVar.f;
                aublVar.b |= 1;
                aubl aublVar2 = (aubl) aubgVar.build();
                augyVar.copyOnWrite();
                augz augzVar2 = (augz) augyVar.instance;
                aublVar2.getClass();
                augzVar2.c = aublVar2;
                augzVar2.b |= 1;
                evvp evvpVarB = evwz.b(eqfxVar.a);
                augyVar.copyOnWrite();
                augz augzVar3 = (augz) augyVar.instance;
                evvpVarB.getClass();
                augzVar3.e = evvpVarB;
                augzVar3.b |= 4;
                elpg elpgVarA = cnbk.a();
                augyVar.copyOnWrite();
                augz augzVar4 = (augz) augyVar.instance;
                elpgVarA.getClass();
                augzVar4.h = elpgVarA;
                augzVar4.b |= 32;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                augyVar.copyOnWrite();
                augz augzVar5 = (augz) augyVar.instance;
                augzVar5.b |= 8;
                augzVar5.f = zBooleanValue;
                return (augz) augyVar.build();
            }
        };
        eosc eoscVar = this.c;
        return eijuVarH.h(ejvrVar, eoscVar).i(new eooz() { // from class: cngm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj3) {
                return ((asrc) this.a.b.b()).i((augz) obj3);
            }
        }, eoscVar).h(new ejvr() { // from class: cngn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj3) {
                aubl aublVar = (aubl) obj3;
                this.a.d.b(augwVar);
                return aublVar;
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final /* bridge */ /* synthetic */ String g(Object obj) {
        augw augwVar = (augw) obj;
        aubq aubqVar = augwVar.d;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubp aubpVarB = aubp.b(aubqVar.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        ejwl.m(aubpVarB.equals(aubp.GROUP), "getRcsGroupId called on a non-group operation.");
        return augwVar.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final String h() {
        return "TachygramSendMessageOperation";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnfu
    public final boolean i() {
        return true;
    }
}
