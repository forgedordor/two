package defpackage;

import android.database.SQLException;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asqr {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/business/spam/RbmToolstoneDatabaseOperations");
    public final dqsn a;
    public final fdjx b;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final aqmq i;
    private final cqce j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asqr(egyt egytVar, fcsu fcsuVar, dqsn dqsnVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, aqmq aqmqVar, fdjx fdjxVar) {
        egytVar.getClass();
        dqsnVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        aqmqVar.getClass();
        fdjxVar.getClass();
        this.d = fcsuVar;
        this.a = dqsnVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = aqmqVar;
        this.b = fdjxVar;
        this.j = cqce.g("Bugle", "RbmToolstoneDatabaseOperations");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(final ConversationIdType conversationIdType, asqe asqeVar) {
        try {
            String[] strArr = bmmf.a;
            bmky bmkyVar = new bmky();
            bmkyVar.c(conversationIdType);
            bmkyVar.d(asqeVar);
            bmkyVar.a().m(new Function() { // from class: asqf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bmme bmmeVar = (bmme) obj;
                    bmmeVar.b(conversationIdType);
                    return bmmeVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        } catch (SQLException e) {
            ((ekrd) ((ekrd) c.j()).g(e).h("com/google/android/apps/messaging/shared/business/spam/RbmToolstoneDatabaseOperations", "persistAutomatedToolstoneStateChange", 121, "RbmToolstoneDatabaseOperations.kt")).t("Failed to update/insert BusinessConversationsMetadataTable on toolstone state change. New state: %s", asqeVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(long j, long j2, int i) {
        enft enftVar = (enft) enfv.a.createBuilder();
        enftVar.copyOnWrite();
        enfv enfvVar = (enfv) enftVar.instance;
        enfvVar.b |= 4;
        enfvVar.e = i;
        if (j <= 0 || j == Long.MAX_VALUE) {
            enftVar.copyOnWrite();
            enfv enfvVar2 = (enfv) enftVar.instance;
            enfvVar2.c = 2;
            enfvVar2.b |= 1;
        } else {
            enftVar.copyOnWrite();
            enfv enfvVar3 = (enfv) enftVar.instance;
            enfvVar3.c = 3;
            enfvVar3.b |= 1;
            long seconds = Duration.ofMillis(j2).toSeconds();
            enftVar.copyOnWrite();
            enfv enfvVar4 = (enfv) enftVar.instance;
            enfvVar4.b |= 2;
            enfvVar4.d = seconds;
        }
        ((aspz) this.g.b()).h((enfv) enftVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long j(ConversationIdType conversationIdType) {
        bmma bmmaVarA = bmmf.a();
        bmmaVarA.A("business_conversations_metadata.queryOnConversationId");
        bmmaVarA.q();
        bmme bmmeVar = new bmme();
        bmmeVar.b(conversationIdType);
        bmmaVarA.k(new bmmd(bmmeVar));
        bmkv bmkvVar = (bmkv) dqru.c(bmmaVarA.b());
        if (bmkvVar != null) {
            return bmkvVar.k();
        }
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final asqe k(int i, ConversationIdType conversationIdType, long j) throws IOException {
        asqe asqeVar;
        cczi ccziVar = asqt.a;
        int iD = asqt.d(i);
        if (iD <= 1) {
            return asqe.SHOW;
        }
        bgvg bgvgVarG = ((bael) this.e.b()).g(conversationIdType, iD);
        bgvgVarG.c(new bgvd(bgvl.c.d, true));
        dqqj dqqjVarP = bgvgVarG.b().p();
        try {
            bgvb bgvbVar = (bgvb) dqqjVarP;
            if (bgvbVar.getCount() < iD) {
                asqeVar = asqe.HIDE;
            } else {
                long j2 = j(conversationIdType);
                if (bgvbVar.moveToFirst() && baea.aa(bgvbVar.e())) {
                    long jF = bgvbVar.f();
                    long jF2 = jF;
                    while (true) {
                        if (!bgvbVar.moveToNext()) {
                            long j3 = jF2 - jF;
                            if (j3 > j) {
                                asqeVar = asqe.HIDE;
                            } else {
                                i(j, j3, bgvbVar.getCount());
                                asqeVar = asqe.SHOW;
                            }
                        } else {
                            if (!baea.aa(bgvbVar.e())) {
                                asqeVar = asqe.HIDE;
                                break;
                            }
                            if (bgvbVar.f() < j2) {
                                asqeVar = asqe.HIDE;
                                break;
                            }
                            jF2 = bgvbVar.f();
                        }
                    }
                } else {
                    asqeVar = asqe.HIDE;
                }
            }
            fczl.a(dqqjVarP, null);
            return asqeVar;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final asqe l(int i, final ConversationIdType conversationIdType, long j) throws IOException {
        asqe asqeVar;
        cczi ccziVar = asqt.a;
        int iD = asqt.d(i);
        if (iD <= 1) {
            return asqe.SHOW;
        }
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("calculateAppearanceViaUnrespondedMessagesWithinTimeframeOptimized");
        bran branVar = MessagesTable.c;
        brao braoVar = branVar.i;
        brdrVarD.c(branVar.a, branVar.k, braoVar);
        brdrVarD.h(new Function() { // from class: asqh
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
                brecVar.m(conversationIdType);
                brecVar.ao(3);
                brecVar.ao(16);
                brecVar.ak();
                String[] strArr = MessagesTable.a;
                brec brecVar2 = new brec();
                brecVar2.A(false);
                brec brecVar3 = new brec();
                bqkg bqkgVarA = bqkl.a();
                bqkgVarA.f(new Function() { // from class: asqi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bqkk bqkkVar = (bqkk) obj2;
                        bqkkVar.ap(new dqpk("message_reactions.message_id", 1, MessagesTable.c.a));
                        return bqkkVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                brecVar3.ar(new dqwh(bqkgVarA.b()));
                brecVar.aq(brecVar2, brecVar3);
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdrVarD.d(new brdo(braoVar, true));
        brdrVarD.y(iD);
        dqqj dqqjVarP = brdrVarD.b().p();
        try {
            brap brapVar = (brap) dqqjVarP;
            if (brapVar.getCount() < iD) {
                asqeVar = asqe.HIDE;
            } else {
                long j2 = j(conversationIdType);
                if (brapVar.moveToFirst() && baea.aa(brapVar.i())) {
                    long jL = brapVar.l();
                    long jL2 = jL;
                    while (true) {
                        if (!brapVar.moveToNext()) {
                            long j3 = jL2 - jL;
                            if (j3 > j) {
                                asqeVar = asqe.HIDE;
                            } else {
                                i(j, j3, brapVar.getCount());
                                asqeVar = asqe.SHOW;
                            }
                        } else {
                            if (!baea.aa(brapVar.i())) {
                                asqeVar = asqe.HIDE;
                                break;
                            }
                            if (brapVar.l() < j2) {
                                asqeVar = asqe.HIDE;
                                break;
                            }
                            jL2 = brapVar.l();
                        }
                    }
                } else {
                    asqeVar = asqe.HIDE;
                }
            }
            fczl.a(dqqjVarP, null);
            return asqeVar;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        asqo asqoVar;
        if (fcxyVar instanceof asqo) {
            asqoVar = (asqo) fcxyVar;
            int i = asqoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asqoVar.c = i - Integer.MIN_VALUE;
            } else {
                asqoVar = new asqo(this, fcxyVar);
            }
        }
        Object objC = asqoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = asqoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((anty) this.h.b()).e(new BugleConversationId(conversationIdType)).b();
            asqoVar.c = 1;
            objC = fdxs.c(eijuVarB, asqoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        if (ekgbVar.size() <= 0) {
            return false;
        }
        alqm alqmVarG = ((ResolvedRecipient) ekgbVar.get(0)).g();
        if (((ResolvedRecipient) ekgbVar.get(0)).z()) {
            return false;
        }
        String strN = alqmVarG.n();
        if (strN == null) {
            strN = "";
        }
        String strC = alwh.c(strN);
        strC.getClass();
        if (strC.length() == 0) {
            this.j.n("RBM toolstone is not shown as bot id is malformed.");
            return false;
        }
        if (asqt.a().contains(strC)) {
            return true;
        }
        this.j.r("RBM toolstone is not shown as it is not enabled on the bot domain.");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ConversationIdType conversationIdType) {
        if (((Boolean) asqt.f.e()).booleanValue()) {
            c(conversationIdType, asqe.SHOW, false);
        } else {
            g(3, conversationIdType);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ConversationIdType conversationIdType, asqe asqeVar, boolean z) {
        asqeVar.getClass();
        auvw.k(this.b, null, null, new asqq(this, z, asqeVar, conversationIdType, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(final ConversationIdType conversationIdType) {
        long epochMilli = ((cogw) this.d.b()).f().toEpochMilli();
        try {
            String[] strArr = bmmf.a;
            bmky bmkyVar = new bmky();
            bmkyVar.c(conversationIdType);
            bmkyVar.d(asqe.HIDE);
            bmkyVar.e(epochMilli);
            bmkyVar.a().m(new Function() { // from class: asqg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bmme bmmeVar = (bmme) obj;
                    bmmeVar.b(conversationIdType);
                    return bmmeVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        } catch (SQLException e) {
            ((ekrd) ((ekrd) c.j()).g(e).h("com/google/android/apps/messaging/shared/business/spam/RbmToolstoneDatabaseOperations", "persistUserInitiatedToolstoneDismissal", 94, "RbmToolstoneDatabaseOperations.kt")).q("Failed to update/insert BusinessConversationsMetadataTable on toolstone dismissal.");
        }
        aspz aspzVar = (aspz) this.g.b();
        enfx enfxVar = (enfx) enfy.a.createBuilder();
        enfxVar.copyOnWrite();
        enfy enfyVar = (enfy) enfxVar.instance;
        enfyVar.c = 1;
        enfyVar.b = 1 | enfyVar.b;
        aspzVar.i((enfy) enfxVar.build());
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final asqe f(int i, ConversationIdType conversationIdType) throws IOException {
        Instant instantOfEpochMilli;
        asqe asqeVarL;
        dqqj dqqjVarP;
        cczi ccziVar = asqt.a;
        Integer num = i == 3 ? (Integer) asqt.g.e() : (Integer) asqt.c.e();
        num.getClass();
        int iIntValue = num.intValue();
        int i2 = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? 0 : 6 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            i2 = 3;
        }
        int i3 = i2 - 2;
        if (i3 != 2) {
            asqeVarL = i3 != 3 ? i3 != 4 ? asqe.HIDE : this.i.a() ? l(i, conversationIdType, asqt.c(i)) : k(i, conversationIdType, asqt.c(i)) : this.i.a() ? l(i, conversationIdType, Long.MAX_VALUE) : k(i, conversationIdType, Long.MAX_VALUE);
        } else {
            long j = j(conversationIdType);
            long jC = asqt.c(i);
            if (j > 0) {
                instantOfEpochMilli = Instant.ofEpochMilli(j);
            } else if (this.i.a()) {
                baes baesVar = (baes) this.f.b();
                final bjjn bjjnVarA = bjdl.a(conversationIdType);
                bfsa bfsaVar = baesVar.a;
                brdr brdrVarD = MessagesTable.d();
                brdrVarD.c(MessagesTable.c.a);
                brdrVarD.h(new Function() { // from class: baem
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
                        brecVar.s(bjjnVarA);
                        return brecVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bfro bfroVarF = bfsaVar.f(brdrVarD);
                bfroVarF.A("ConversationMessageDataQueryHelperV2::getConversationMessagesByIdsQuerySql");
                bfroVarF.A("ConversationMessageDataQueryHelperV2::getFirstConversationMessageQuerySql");
                dqqjVarP = bfroVarF.b().p();
                try {
                    bfrj bfrjVar = (bfrj) dqqjVarP;
                    bfrjVar.moveToFirst();
                    instantOfEpochMilli = Instant.ofEpochMilli(bfrjVar.e());
                    fczl.a(dqqjVarP, null);
                } finally {
                }
            } else {
                dqqjVarP = ((bael) this.e.b()).a.d(false, barn.a, bjdl.a(conversationIdType)).b().p();
                try {
                    bgvb bgvbVar = (bgvb) dqqjVarP;
                    bgvbVar.moveToFirst();
                    instantOfEpochMilli = Instant.ofEpochMilli(bgvbVar.f());
                    fczl.a(dqqjVarP, null);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            Instant instantPlus = instantOfEpochMilli.plus(Duration.ofMillis(jC));
            Instant instantF = ((cogw) this.d.b()).f();
            if (instantPlus.isBefore(instantF)) {
                aspz aspzVar = (aspz) this.g.b();
                enft enftVar = (enft) enfv.a.createBuilder();
                enftVar.copyOnWrite();
                enfv enfvVar = (enfv) enftVar.instance;
                enfvVar.c = 1;
                enfvVar.b = 1 | enfvVar.b;
                long seconds = Duration.ofMillis(instantF.toEpochMilli() - instantOfEpochMilli.toEpochMilli()).toSeconds();
                enftVar.copyOnWrite();
                enfv enfvVar2 = (enfv) enftVar.instance;
                enfvVar2.b = 2 | enfvVar2.b;
                enfvVar2.d = seconds;
                aspzVar.h((enfv) enftVar.build());
                asqeVarL = asqe.SHOW;
            } else {
                asqeVarL = asqe.HIDE;
            }
        }
        if (asqeVarL == asqe.SHOW) {
            c(conversationIdType, asqeVarL, false);
        }
        return asqeVarL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(int i, ConversationIdType conversationIdType) {
        auvw.k(this.b, null, null, new asqk(this, i, conversationIdType, null), 3);
    }
}
