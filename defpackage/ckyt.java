package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.time.Duration;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckyt {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/reactions/transport/xms/receiver/workhandler/XmsReactionClassificationProcessor");
    private final cdvn b;
    private final crcp c;
    private final ckyj d;
    private final bxlc e;
    private final ckmg f;
    private final fcsu g;
    private final dzuc h;
    private final cklg i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckyt(cdvn cdvnVar, crcp crcpVar, ckyj ckyjVar, bxlc bxlcVar, ckmg ckmgVar, fcsu fcsuVar, dzuc dzucVar, cklg cklgVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        cdvnVar.getClass();
        crcpVar.getClass();
        bxlcVar.getClass();
        ckmgVar.getClass();
        dzucVar.getClass();
        cklgVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = cdvnVar;
        this.c = crcpVar;
        this.d = ckyjVar;
        this.e = bxlcVar;
        this.f = ckmgVar;
        this.g = fcsuVar;
        this.h = dzucVar;
        this.i = cklgVar;
        this.j = fcsuVar2;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: dzuc */
    /* JADX DEBUG: Multi-variable search result rejected for r7v21, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Type inference failed for: r11v26, types: [feeg, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, String str, MessageIdType messageIdType, Duration duration, ezgd ezgdVar, int i, fcxy fcxyVar) throws Throwable {
        ckyr ckyrVar;
        eieu eieuVar;
        int i2;
        int i3;
        String str2;
        fcsu fcsuVar;
        fcyl fcylVar;
        ckyr ckyrVar2;
        engg enggVarD;
        int i4;
        dzub dzubVar;
        Throwable th;
        final MessageIdType messageIdType2;
        ezgd ezgdVar2;
        dzub dzubVar2;
        eieu eieuVar2;
        Throwable th2;
        ?? r11;
        int iB;
        ckmb ckmbVarA;
        ckml ckmlVarB;
        String str3;
        if (fcxyVar instanceof ckyr) {
            ckyrVar = (ckyr) fcxyVar;
            int i5 = ckyrVar.c;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                ckyrVar.c = i5 - Integer.MIN_VALUE;
            } else {
                ckyrVar = new ckyr(this, fcxyVar);
            }
        }
        ckyr ckyrVar3 = ckyrVar;
        Object obj = ckyrVar3.a;
        fcyl fcylVar2 = fcyl.a;
        int i6 = ckyrVar3.c;
        if (i6 != 0) {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar2 = ckyrVar3.f;
            dzubVar2 = ckyrVar3.e;
            ezgd ezgdVar3 = ckyrVar3.d;
            try {
                fctl.b(obj);
                ezgdVar2 = ezgdVar3;
                i4 = 1;
                str2 = "XmsReactionClassificationProcessor.persistReaction";
                i3 = 2;
                i2 = 4;
                r11 = 0;
                fczl.a(eieuVar2, r11);
                iB = ezez.b((ezgdVar2.b != i3 ? (ezfb) ezgdVar2.c : ezfb.a).e);
                if (iB != 0 && iB == i2) {
                    ezfb ezfbVar = ezgdVar2.b != 2 ? (ezfb) ezgdVar2.c : ezfb.a;
                    ezfbVar.getClass();
                    ckmbVarA = ckyi.a(ezfbVar, this.f, this.g);
                    if (ckmbVarA == null) {
                        ckmlVarB = ckml.b(ckmbVarA.e);
                        if (ckmlVarB == null) {
                            ckmlVarB = ckml.UNRECOGNIZED;
                        }
                    } else {
                        ckmlVarB = r11;
                    }
                    if (ckmlVarB != null) {
                        cklg cklgVar = this.i;
                        ezfb ezfbVar2 = ezgdVar2.b == 2 ? (ezfb) ezgdVar2.c : ezfb.a;
                        ezfbVar2.getClass();
                        ains ainsVar = cklgVar.a;
                        ckmc ckmcVarB = ckyi.b(ezfbVar2);
                        int iOrdinal = ckmcVarB.ordinal();
                        if (iOrdinal == i4) {
                            str3 = "Bugle.MessageReactions.Xms.Received.Add.Type";
                        } else {
                            if (iOrdinal != 2) {
                                throw new IllegalArgumentException("Invalid reaction action when logging: " + ckmcVarB.a());
                            }
                            str3 = "Bugle.MessageReactions.Xms.Received.Remove.Type";
                        }
                        ainsVar.e(str3, cklg.a(ckmlVarB));
                    }
                }
                this.h.f(dzubVar2, new dzfh(str2), r11, dzua.SUCCESS);
                return fctx.a;
            } catch (Throwable th3) {
                th = th3;
                eieuVar = eieuVar2;
                th2 = th;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th2);
                    throw th4;
                }
            }
        }
        fctl.b(obj);
        dzub dzubVarD = this.h.d();
        dzubVarD.getClass();
        eieu eieuVarH = eiiy.h("XmsReactionClassificationProcessor.persistReaction");
        try {
            ezfb ezfbVar3 = ezgdVar.b == 2 ? (ezfb) ezgdVar.c : ezfb.a;
            ezfbVar3.getClass();
            i2 = 4;
            i3 = 2;
            ckmb ckmbVarA2 = ckyi.a(ezfbVar3, this.f, this.g);
            if (ckmbVarA2 == null) {
                eieuVar = eieuVarH;
                ckyrVar2 = ckyrVar3;
                fcylVar = fcylVar2;
                str2 = "XmsReactionClassificationProcessor.persistReaction";
                messageIdType2 = null;
                th = null;
                dzubVar = dzubVarD;
                i4 = 1;
            } else {
                ckyj ckyjVar = this.d;
                String str4 = ezfbVar3.c;
                str4.getClass();
                ckmc ckmcVarB2 = ckyi.b(ezfbVar3);
                str.getClass();
                ckmh ckmhVar = (ckmh) ckmi.a.createBuilder();
                ckmhVar.getClass();
                ckly cklyVar = ckly.a;
                try {
                    cklx cklxVar = (cklx) cklyVar.createBuilder();
                    cklxVar.getClass();
                    str2 = "XmsReactionClassificationProcessor.persistReaction";
                    cklz.c(str, cklxVar);
                    ckmj.b(cklz.a(cklxVar), ckmhVar);
                    int iB2 = ezez.b(ezfbVar3.e);
                    boolean z = iB2 != 0 && iB2 == 3;
                    ckmhVar.copyOnWrite();
                    ckmi ckmiVar = (ckmi) ckmhVar.instance;
                    ckmiVar.b |= 2;
                    ckmiVar.d = z;
                    ckmi ckmiVarA = ckmj.a(ckmhVar);
                    conversationIdType.getClass();
                    messageIdType.getClass();
                    ckmcVarB2.getClass();
                    fcsu fcsuVar2 = ckyjVar.b;
                    ((ains) fcsuVar2.b()).c("Bugle.MessageReactions.Xms.Received.Count");
                    dzuc dzucVar = ckyjVar.g;
                    ckyjVar.h = dzucVar.d();
                    Object objE = ckmx.b.e();
                    objE.getClass();
                    ekgb ekgbVarA = ckxy.a(conversationIdType, str4, ((Number) objE).intValue());
                    Object objE2 = ckmx.c.e();
                    objE2.getClass();
                    ekgb ekgbVarA2 = ekfv.a(fcva.an(ekgbVarA, ((Number) objE2).intValue()));
                    dzub dzubVar3 = ckyjVar.h;
                    if (dzubVar3 != null) {
                        fcsuVar = fcsuVar2;
                        fcylVar = fcylVar2;
                        dzucVar.f(dzubVar3, new dzfh("ReactionsXmsReceiver#findReactedMessageId"), null, dzua.SUCCESS);
                    } else {
                        fcsuVar = fcsuVar2;
                        fcylVar = fcylVar2;
                    }
                    int size = ekgbVarA2.size();
                    int i7 = size != 0 ? size != 1 ? 4 : 3 : 2;
                    if (ckmiVarA.d) {
                        boolean z2 = i7 == 3;
                        ckml ckmlVarB2 = ckml.b(ckmbVarA2.e);
                        if (ckmlVarB2 == null) {
                            ckmlVarB2 = ckml.UNRECOGNIZED;
                        }
                        boolean z3 = ckmlVarB2 == ckml.CUSTOM;
                        engd engdVar = (engd) enge.a.createBuilder();
                        engdVar.copyOnWrite();
                        enge engeVar = (enge) engdVar.instance;
                        engeVar.c = i7 - 1;
                        engeVar.b |= 1;
                        enge engeVar2 = (enge) engdVar.build();
                        engf engfVar = (engf) engg.a.createBuilder();
                        int iH = cklf.h(ckmcVarB2);
                        engfVar.copyOnWrite();
                        engg enggVar = (engg) engfVar.instance;
                        ckyrVar2 = ckyrVar3;
                        enggVar.e = iH - 1;
                        enggVar.b |= 1;
                        engfVar.copyOnWrite();
                        engg enggVar2 = (engg) engfVar.instance;
                        engeVar2.getClass();
                        enggVar2.d = engeVar2;
                        enggVar2.c = 103;
                        engfVar.copyOnWrite();
                        engg enggVar3 = (engg) engfVar.instance;
                        enggVar3.b |= 2;
                        enggVar3.f = z2;
                        engfVar.copyOnWrite();
                        engg enggVar4 = (engg) engfVar.instance;
                        enggVar4.b |= 4;
                        enggVar4.g = z3;
                        enggVarD = (engg) engfVar.build();
                    } else {
                        ckyrVar2 = ckyrVar3;
                        boolean z4 = i7 == 3;
                        ckml ckmlVarB3 = ckml.b(ckmbVarA2.e);
                        if (ckmlVarB3 == null) {
                            ckmlVarB3 = ckml.UNRECOGNIZED;
                        }
                        boolean z5 = ckmlVarB3 == ckml.CUSTOM;
                        engn engnVar = (engn) engo.a.createBuilder();
                        engnVar.copyOnWrite();
                        engo engoVar = (engo) engnVar.instance;
                        engoVar.c = i7 - 1;
                        engoVar.b |= 1;
                        enggVarD = cklf.d(ckmcVarB2, z4, z5, (engo) engnVar.build());
                    }
                    emnc emncVarA = emnb.a((emoo) emop.a.createBuilder());
                    emqn emqnVar = (emqn) emqo.a.createBuilder();
                    emqnVar.getClass();
                    emqnVar.copyOnWrite();
                    emqo emqoVar = (emqo) emqnVar.instance;
                    emqoVar.b |= 1;
                    emqoVar.c = i;
                    evsn evsnVarBuild = emqnVar.build();
                    evsnVarBuild.getClass();
                    emoo emooVar = emncVarA.a;
                    emooVar.copyOnWrite();
                    emop emopVar = (emop) emooVar.instance;
                    emopVar.f = (emqo) evsnVarBuild;
                    emopVar.e = 209;
                    ekgb ekgbVarR = ekgb.r(emncVarA.a());
                    ekgbVarR.getClass();
                    ckyjVar.d.g(((baxe) ckyjVar.f.b()).A(messageIdType), ekgbVarR, enggVarD);
                    MessageIdType messageIdType3 = ekgbVarA2.size() != 1 ? null : (MessageIdType) ekgbVarA2.get(0);
                    if (messageIdType3 == null) {
                        ((ains) fcsuVar.b()).c("Bugle.MessageReactions.Xms.Received.NotMatching.Count");
                        eksl ekslVar = (eksl) ckyj.a.h();
                        ekslVar.X(cqnc.s, conversationIdType);
                        ekrz ekrzVar = cqnc.p;
                        ckly cklyVar2 = ckmiVarA.c;
                        if (cklyVar2 == null) {
                            cklyVar2 = cklyVar;
                        }
                        ekslVar.X(ekrzVar, cklyVar2.b);
                        ekslVar.X(ckmz.a, messageIdType);
                        ekslVar.X(ckmz.g, ckmcVarB2);
                        ekslVar.X(ckmz.i, Integer.valueOf(ekgbVarA2.size()));
                        ekslVar.q("Could not find matching reacted message in database.");
                        dzubVar = dzubVarD;
                        eieuVar = eieuVarH;
                        messageIdType2 = null;
                        th = null;
                        i4 = 1;
                    } else {
                        ckyjVar.e.b(ckmbVarA2, ckmcVarB2, true);
                        ((ains) fcsuVar.b()).c("Bugle.MessageReactions.Xms.Received.Matching.Count");
                        eksl ekslVar2 = (eksl) ckyj.a.h();
                        ekslVar2.X(cqnc.s, conversationIdType);
                        ekrz ekrzVar2 = cqnc.p;
                        ckly cklyVar3 = ckmiVarA.c;
                        if (cklyVar3 == null) {
                            cklyVar3 = cklyVar;
                        }
                        ekslVar2.X(ekrzVar2, cklyVar3.b);
                        ekslVar2.X(ckmz.a, messageIdType);
                        ekslVar2.X(ckmz.g, ckmcVarB2);
                        ekslVar2.X(ckmz.d, messageIdType3);
                        ekslVar2.q("Start handling incoming xMS reaction, found matching reacted message.");
                        MessageIdType messageIdType4 = messageIdType3;
                        i4 = 1;
                        dzubVar = dzubVarD;
                        eieuVar = eieuVarH;
                        th = null;
                        try {
                            ckyjVar.c.a(ckwk.a(conversationIdType, messageIdType4, ckmbVarA2, ckmiVarA, ckmcVarB2, null), messageIdType);
                            messageIdType2 = messageIdType4;
                        } catch (Throwable th5) {
                            th = th5;
                            th2 = th;
                            throw th2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    eieuVar = eieuVarH;
                    th2 = th;
                    throw th2;
                }
            }
            if (messageIdType2 == null) {
                eieu eieuVarH2 = eiiy.h("XmsReactionClassificationProcessor.resetMessage");
                try {
                    String[] strArr = MessagesTable.a;
                    brdu brduVar = new brdu();
                    brduVar.ap("persistAndLogReaction");
                    brduVar.q(false);
                    if (brduVar.e(messageIdType)) {
                        this.e.l(conversationIdType, messageIdType, new String[0]);
                    } else {
                        ((ekrd) a.j().h("com/google/android/apps/messaging/shared/reactions/transport/xms/receiver/workhandler/XmsReactionClassificationProcessor", "persistAndLogReaction", 131, "XmsReactionClassificationProcessor.kt")).q("Failed to un-hide reaction message after failing persist to reaction database.");
                    }
                    fczl.a(eieuVarH2, th);
                } finally {
                }
            }
            if (messageIdType2 == null) {
                ezgdVar2 = ezgdVar;
                ckyr ckyrVar4 = ckyrVar2;
                ckyrVar4.d = ezgdVar2;
                ckyrVar4.e = dzubVar;
                ckyrVar4.f = eieuVar;
                ckyrVar4.c = i4;
                ((cgpi) this.j.b()).b(conversationIdType, duration, false);
                fcyl fcylVar3 = fcylVar;
                if (fctx.a == fcylVar3) {
                    return fcylVar3;
                }
                dzubVar2 = dzubVar;
                eieuVar2 = eieuVar;
                r11 = th;
            } else {
                brdr brdrVarD = MessagesTable.d();
                brdrVarD.A("isVisibleOutgoingMessage");
                brao[] braoVarArr = new brao[i4];
                braoVarArr[0] = MessagesTable.c.k;
                brdrVarD.c(braoVarArr);
                brdrVarD.h(new Function() { // from class: ckyq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        brec brecVar = (brec) obj2;
                        brecVar.p(messageIdType2);
                        brecVar.A(false);
                        return brecVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                dqqj dqqjVarP = brdrVarD.b().p();
                try {
                    brap brapVar = (brap) dqqjVarP;
                    if (brapVar.moveToFirst()) {
                        int i8 = baui.p(brapVar.i()) ? i4 : 0;
                        fczl.a(dqqjVarP, th);
                        if (i8 == 0) {
                            ezgdVar2 = ezgdVar;
                        }
                        dzubVar2 = dzubVar;
                        eieuVar2 = eieuVar;
                        r11 = th;
                    }
                } finally {
                }
            }
            fczl.a(eieuVar2, r11);
            iB = ezez.b((ezgdVar2.b != i3 ? (ezfb) ezgdVar2.c : ezfb.a).e);
            if (iB != 0) {
                if (ezgdVar2.b != 2) {
                }
                ezfbVar.getClass();
                ckmbVarA = ckyi.a(ezfbVar, this.f, this.g);
                if (ckmbVarA == null) {
                }
                if (ckmlVarB != null) {
                }
            }
            this.h.f(dzubVar2, new dzfh(str2), r11, dzua.SUCCESS);
            return fctx.a;
        } catch (Throwable th7) {
            th = th7;
            eieuVar = eieuVarH;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, String str, MessageIdType messageIdType, Duration duration, ezgd ezgdVar, int i, fcxy fcxyVar) throws Throwable {
        ckys ckysVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof ckys) {
            ckysVar = (ckys) fcxyVar;
            int i2 = ckysVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ckysVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ckysVar = new ckys(this, fcxyVar);
            }
        }
        ckys ckysVar2 = ckysVar;
        Object obj = ckysVar2.a;
        Object obj2 = fcyl.a;
        int i3 = ckysVar2.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = ckysVar2.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("XmsReactionClassificationProcessor.persistAndLogReaction");
        try {
            dzub dzubVarD = this.h.d();
            dzubVarD.getClass();
            eieu eieuVarH2 = eiiy.h("XmsReactionClassificationProcessor.persistClassification");
            try {
                cdvn cdvnVar = this.b;
                ekgb ekgbVarR = ekgb.r(ezgdVar);
                ekgbVarR.getClass();
                cdvnVar.e(messageIdType, ekgbVarR);
                fczl.a(eieuVarH2, null);
                eieuVarH2 = eiiy.h("XmsReactionClassificationProcessor.logClassification");
                try {
                    crcp crcpVar = this.c;
                    messageIdType.b().getClass();
                    crcpVar.h(ezgdVar);
                    fczl.a(eieuVarH2, null);
                    this.h.f(dzubVarD, new dzfh("XmsReactionClassificationProcessor.persistAndLogClassification"), null, dzua.SUCCESS);
                    ckysVar2.d = eieuVarH;
                    ckysVar2.c = 1;
                    if (a(conversationIdType, str, messageIdType, duration, ezgdVar, i, ckysVar2) == obj2) {
                        return obj2;
                    }
                    eieuVar = eieuVarH;
                    fczl.a(eieuVar, null);
                    return fctx.a;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }
}
