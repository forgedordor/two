package defpackage;

import android.database.sqlite.SQLiteConstraintException;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crzb implements crzf {
    public final cogw a;
    private final ecjh c;
    private final dqsn d;
    private final fdjx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crzb(ecjh ecjhVar, cogw cogwVar, dqsn dqsnVar, fdjx fdjxVar) {
        ecjhVar.getClass();
        cogwVar.getClass();
        dqsnVar.getClass();
        fdjxVar.getClass();
        this.c = ecjhVar;
        this.a = cogwVar;
        this.d = dqsnVar;
        this.e = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final crzm c(final ConversationIdType conversationIdType, MessageIdType messageIdType, crzb crzbVar) {
        String strM;
        String[] strArr = csav.a;
        csau csauVar = new csau();
        csauVar.b(conversationIdType);
        csauVar.d();
        csauVar.c();
        if (messageIdType == null) {
            csauVar.ap(new dqpn("spam_logging_ids_table.message_id", 5));
            csauVar.ap(new dqpn("spam_logging_ids_table.message_logging_id", 5));
        } else {
            csauVar.ap(new dqpj("spam_logging_ids_table.message_id", 1, Long.valueOf(bary.a(messageIdType))));
            csauVar.ap(new dqpj("spam_logging_ids_table.message_logging_id", 2, ""));
            csauVar.ap(new dqpn("spam_logging_ids_table.message_logging_id", 6));
        }
        String[] strArr2 = csav.a;
        csas csasVar = new csas(strArr2);
        csasVar.A("SpamLoggingIds#getConversationAndMessageLoggingIds#both");
        csasVar.k(new csat(csauVar));
        ekgb ekgbVarZ = csasVar.b().z();
        ekgbVarZ.getClass();
        crzm crzmVar = (crzm) fcva.P(ekgbVarZ);
        if (crzmVar != null) {
            return crzmVar;
        }
        csas csasVar2 = new csas(strArr2);
        csasVar2.A("SpamLoggingIds#getConversationAndMessageLoggingIds#conversation");
        csasVar2.c(new Function() { // from class: cryp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                csau csauVar2 = (csau) obj;
                csauVar2.b(conversationIdType);
                csauVar2.d();
                csauVar2.c();
                return csauVar2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        ekgb ekgbVarZ2 = csasVar2.b().z();
        ekgbVarZ2.getClass();
        crzm crzmVar2 = (crzm) fcva.P(ekgbVarZ2);
        crzr crzrVar = new crzr();
        crzrVar.b(conversationIdType);
        crzrVar.d(crzbVar.a.f().toEpochMilli());
        if (crzmVar2 == null || (strM = crzmVar2.m()) == null || strM.length() == 0) {
            crzrVar.c(UUID.randomUUID().toString());
        } else {
            crzrVar.c(crzmVar2.m());
        }
        if (messageIdType != null) {
            crzrVar.e(messageIdType);
            crzrVar.f(UUID.randomUUID().toString());
        }
        try {
            crzm crzmVarA = crzrVar.a(new Supplier() { // from class: crzo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new crzn();
                }
            });
            final dqsy dqsyVarA = csav.a();
            dqru.b(csav.a(), "spam_logging_ids_table", crzmVarA, new Function() { // from class: crzi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(dqsyVarA.P("spam_logging_ids_table", (dqst) obj));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Consumer() { // from class: crzj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return crzmVarA;
        } catch (SQLiteConstraintException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long l() {
        long days = TimeUnit.MILLISECONDS.toDays(this.a.f().toEpochMilli());
        cczi ccziVar = crzd.c;
        Object objE = ccziVar.e();
        objE.getClass();
        long jLongValue = days / ((Number) objE).longValue();
        TimeUnit timeUnit = TimeUnit.DAYS;
        Object objE2 = ccziVar.e();
        objE2.getClass();
        return timeUnit.toMillis(jLongValue * ((Number) objE2).longValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m() {
        final long jL = l();
        String[] strArr = csav.a;
        csao csaoVar = new csao();
        csaoVar.f("SpamLoggingIds#deleteExpiredTableRows");
        csaoVar.b = new csat((csau) new Function() { // from class: crys
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                csau csauVar = (csau) obj;
                csauVar.ap(new dqty("spam_logging_ids_table.generation_timestamp", 8, Long.valueOf(jL)));
                return csauVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }.apply(new csau()));
        csaoVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crzf
    public final crze a(csnx csnxVar, csnz csnzVar) {
        crzm crzmVarB = b(((csog) csnxVar).a, csnzVar != null ? ((cspi) csnzVar).a : null);
        if (crzmVarB == null) {
            return null;
        }
        String strM = crzmVarB.m();
        strM.getClass();
        return new crze(csnxVar, strM, csnzVar, crzmVarB.n());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crzf
    public final crzm b(final ConversationIdType conversationIdType, final MessageIdType messageIdType) {
        conversationIdType.getClass();
        ecem.b();
        m();
        return (crzm) this.d.c("SpamLoggingIds#getConversationAndMessageLoggingIds", new ejxr() { // from class: cryr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return crzb.c(conversationIdType, messageIdType, this);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crzf
    public final eiju d() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new cryz(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.crzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cryw crywVar;
        if (fcxyVar instanceof cryw) {
            crywVar = (cryw) fcxyVar;
            int i = crywVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crywVar.c = i - Integer.MIN_VALUE;
            } else {
                crywVar = new cryw(this, fcxyVar);
            }
        }
        Object obj = crywVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crywVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                ecjh ecjhVar = this.c;
                fdap fdapVar = new fdap() { // from class: cryq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        crzg crzgVar = (crzg) obj2;
                        crzgVar.getClass();
                        if (this.a.k(crzgVar)) {
                            crzgVar.clear();
                        }
                        return fctx.a;
                    }
                };
                crywVar.c = 1;
                if (crrj.b(ecjhVar, fdapVar, crywVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (Exception unused) {
        }
        m();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.crzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        cryx cryxVar;
        if (fcxyVar instanceof cryx) {
            cryxVar = (cryx) fcxyVar;
            int i = cryxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cryxVar.c = i - Integer.MIN_VALUE;
            } else {
                cryxVar = new cryx(this, fcxyVar);
            }
        }
        Object objH = cryxVar.a;
        Object obj = fcyl.a;
        int i2 = cryxVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            cryxVar.c = 1;
            objH = h(cryxVar);
            if (objH == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objH);
        }
        return ((cryv) objH).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.crzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) {
        cryy cryyVar;
        if (fcxyVar instanceof cryy) {
            cryyVar = (cryy) fcxyVar;
            int i = cryyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cryyVar.c = i - Integer.MIN_VALUE;
            } else {
                cryyVar = new cryy(this, fcxyVar);
            }
        }
        Object objH = cryyVar.a;
        Object obj = fcyl.a;
        int i2 = cryyVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            cryyVar.c = 1;
            objH = h(cryyVar);
            if (objH == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objH);
        }
        return ((cryv) objH).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        crza crzaVar;
        fdci fdciVar;
        if (fcxyVar instanceof crza) {
            crzaVar = (crza) fcxyVar;
            int i = crzaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crzaVar.c = i - Integer.MIN_VALUE;
            } else {
                crzaVar = new crza(this, fcxyVar);
            }
        }
        Object obj = crzaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crzaVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                final fdci fdciVar2 = new fdci();
                ecjh ecjhVar = this.c;
                fdap fdapVar = new fdap() { // from class: cryu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
                    @Override // defpackage.fdap
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj2) {
                        crzg crzgVar = (crzg) obj2;
                        String str = ((crzh) crzgVar.instance).b;
                        str.getClass();
                        boolean zH = fdgn.H(str);
                        crzb crzbVar = this.a;
                        if (!zH) {
                            String str2 = ((crzh) crzgVar.instance).c;
                            str2.getClass();
                            if (!fdgn.H(str2)) {
                                crzgVar.getClass();
                                if (crzbVar.k(crzgVar)) {
                                    String string = UUID.randomUUID().toString();
                                    crzgVar.copyOnWrite();
                                    crzh crzhVar = (crzh) crzgVar.instance;
                                    string.getClass();
                                    crzhVar.b = string;
                                    String string2 = UUID.randomUUID().toString();
                                    crzgVar.copyOnWrite();
                                    crzh crzhVar2 = (crzh) crzgVar.instance;
                                    string2.getClass();
                                    crzhVar2.c = string2;
                                    long epochMilli = crzbVar.a.f().toEpochMilli();
                                    crzgVar.copyOnWrite();
                                    ((crzh) crzgVar.instance).d = epochMilli;
                                }
                            }
                        }
                        fdci fdciVar3 = fdciVar2;
                        crzh crzhVar3 = (crzh) crzgVar.instance;
                        String str3 = crzhVar3.b;
                        str3.getClass();
                        String str4 = crzhVar3.c;
                        str4.getClass();
                        fdciVar3.a = new cryv(str3, str4);
                        return fctx.a;
                    }
                };
                crzaVar.d = fdciVar2;
                crzaVar.c = 1;
                if (crrj.b(ecjhVar, fdapVar, crzaVar) == fcylVar) {
                    return fcylVar;
                }
                fdciVar = fdciVar2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdciVar = crzaVar.d;
                fctl.b(obj);
            }
            Object obj2 = fdciVar.a;
            if (obj2 != null) {
                return (cryv) obj2;
            }
            fdbq.c("userIds");
            return null;
        } catch (Exception unused) {
            String string = UUID.randomUUID().toString();
            string.getClass();
            String string2 = UUID.randomUUID().toString();
            string2.getClass();
            return new cryv(string, string2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crzf
    public final List i(final ConversationIdType conversationIdType) {
        ecem.b();
        final long jL = l();
        String[] strArr = csav.a;
        csas csasVar = new csas(csav.a);
        csasVar.A("SpamLoggingIds#getValidConversationLoggingIdsWithoutExpiringOldIds");
        csasVar.c(new Function() { // from class: cryt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                csau csauVar = (csau) obj;
                csauVar.b(conversationIdType);
                csauVar.ap(new dqty("spam_logging_ids_table.generation_timestamp", 9, Long.valueOf(jL)));
                return csauVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        ekgb ekgbVarZ = csasVar.b().z();
        ekgbVarZ.getClass();
        return ekgbVarZ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crzf
    public final List j(csnx csnxVar) {
        List<crzm> listI = i(((csog) csnxVar).a);
        ArrayList arrayList = new ArrayList(fcva.p(listI, 10));
        for (crzm crzmVar : listI) {
            String strM = crzmVar.m();
            strM.getClass();
            cspi cspiVar = null;
            if (crzmVar.k() != null && !crzmVar.k().c()) {
                MessageIdType messageIdTypeK = crzmVar.k();
                messageIdTypeK.getClass();
                cspiVar = new cspi(messageIdTypeK);
            }
            arrayList.add(new crze(csnxVar, strM, cspiVar, crzmVar.n()));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(crzg crzgVar) {
        long days = TimeUnit.MILLISECONDS.toDays(((crzh) crzgVar.instance).d);
        cczi ccziVar = crzd.b;
        Object objE = ccziVar.e();
        objE.getClass();
        long jLongValue = days / ((Number) objE).longValue();
        long days2 = TimeUnit.MILLISECONDS.toDays(this.a.f().toEpochMilli());
        Object objE2 = ccziVar.e();
        objE2.getClass();
        return jLongValue != days2 / ((Number) objE2).longValue();
    }
}
