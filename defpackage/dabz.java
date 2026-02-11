package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.UrlSearchQuery;
import com.google.android.apps.messaging.shared.datamodel.databasegen.queries.UrlSearchResult;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dabz extends lxd implements dacq {
    public final cogw a;
    public final bbgw b;
    public final eosc c;
    public final bxxd d;
    public final daig e;
    public final crqx f;
    public final lvy g;
    public final lvy h;
    public final lvy i;
    public final lvy j;
    public UrlSearchResult l;
    private final afhk m;
    private ListenableFuture n = null;
    public volatile Long k = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dabz(cogw cogwVar, bbgw bbgwVar, eosc eoscVar, bxxd bxxdVar, daig daigVar, crqx crqxVar, afhk afhkVar, UrlSearchResult urlSearchResult) {
        this.a = cogwVar;
        this.b = bbgwVar;
        this.c = eoscVar;
        this.d = bxxdVar;
        this.e = daigVar;
        this.f = crqxVar;
        this.m = afhkVar;
        this.l = urlSearchResult;
        lvy lvyVar = new lvy();
        this.g = lvyVar;
        lvy lvyVar2 = new lvy();
        this.h = lvyVar2;
        lvy lvyVar3 = new lvy();
        this.i = lvyVar3;
        lvy lvyVar4 = new lvy();
        this.j = lvyVar4;
        lvyVar.m(n(urlSearchResult));
        lvyVar2.m(l(urlSearchResult));
        lvyVar3.m(daigVar.c(urlSearchResult));
        lvyVar4.m(a(crqxVar, cogwVar, urlSearchResult));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Uri a(crqx crqxVar, cogw cogwVar, UrlSearchResult urlSearchResult) {
        if (!crqxVar.f()) {
            return null;
        }
        ezds ezdsVarL = urlSearchResult.l();
        ezdk ezdkVar = ezdsVarL.c == 8 ? (ezdk) ezdsVarL.d : ezdk.a;
        if ((ezdkVar.b & 2) != 0) {
            ezdm ezdmVar = ezdkVar.e;
            if (ezdmVar == null) {
                ezdmVar = ezdm.a;
            }
            if (!ezdmVar.d.isEmpty()) {
                ezdm ezdmVar2 = ezdkVar.e;
                if (ezdmVar2 == null) {
                    ezdmVar2 = ezdm.a;
                }
                if (ezdmVar2.e > cogwVar.f().toEpochMilli()) {
                    ezdm ezdmVar3 = ezdkVar.e;
                    if (ezdmVar3 == null) {
                        ezdmVar3 = ezdm.a;
                    }
                    return Uri.parse(ezdmVar3.d);
                }
            }
        }
        if (TextUtils.isEmpty(urlSearchResult.p()) || urlSearchResult.g() <= cogwVar.f().toEpochMilli()) {
            return null;
        }
        return Uri.parse(urlSearchResult.p());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String l(UrlSearchResult urlSearchResult) {
        String str;
        ezds ezdsVarL = urlSearchResult.l();
        ezdk ezdkVar = ezdsVarL.c == 8 ? (ezdk) ezdsVarL.d : ezdk.a;
        if ((ezdkVar.b & 2) != 0) {
            ezdm ezdmVar = ezdkVar.e;
            if (ezdmVar == null) {
                ezdmVar = ezdm.a;
            }
            str = ezdmVar.f;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            urlSearchResult.aA(14, "link_domain");
            str = urlSearchResult.o;
        }
        if (TextUtils.isEmpty(str)) {
            String host = Uri.parse(r(urlSearchResult)).getHost();
            if (!TextUtils.isEmpty(host)) {
                String[] strArrSplit = host.split("\\.", -1);
                int length = strArrSplit.length;
                ejwl.a(length > 0);
                return length == 1 ? strArrSplit[0] : String.format("%s.%s", strArrSplit[length - 2], strArrSplit[length - 1]);
            }
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String n(UrlSearchResult urlSearchResult) {
        String strR;
        ezds ezdsVarL = urlSearchResult.l();
        ezdk ezdkVar = ezdsVarL.c == 8 ? (ezdk) ezdsVarL.d : ezdk.a;
        if ((ezdkVar.b & 2) != 0) {
            ezdm ezdmVar = ezdkVar.e;
            if (ezdmVar == null) {
                ezdmVar = ezdm.a;
            }
            strR = ezdmVar.b;
        } else {
            strR = null;
        }
        if (TextUtils.isEmpty(strR)) {
            strR = urlSearchResult.q();
        }
        if (TextUtils.isEmpty(strR)) {
            strR = r(urlSearchResult);
        }
        ejwl.a(!TextUtils.isEmpty(strR));
        return strR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String r(UrlSearchResult urlSearchResult) {
        String strConcat;
        ezds ezdsVarL = urlSearchResult.l();
        ezdk ezdkVar = ezdsVarL.c == 8 ? (ezdk) ezdsVarL.d : ezdk.a;
        if ((ezdkVar.b & 2) != 0) {
            ezdm ezdmVar = ezdkVar.e;
            if (ezdmVar == null) {
                ezdmVar = ezdm.a;
            }
            strConcat = ezdmVar.c;
        } else {
            strConcat = null;
        }
        if (TextUtils.isEmpty(strConcat)) {
            strConcat = urlSearchResult.o();
        }
        if (TextUtils.isEmpty(strConcat)) {
            strConcat = ezdkVar.c;
            if (Uri.parse(strConcat).getScheme() == null) {
                strConcat = "http://".concat(String.valueOf(strConcat));
            }
        }
        ejwl.a(!TextUtils.isEmpty(strConcat));
        return strConcat;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final lvv b() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final lvv c() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final lvv e() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final lvv f() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final UrlSearchResult k() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final String m() {
        return this.l.n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final String o() {
        return r(this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final void p() {
        ecem.c();
        afhk afhkVar = this.m;
        if (afhkVar.a.f() && afhkVar.g() && afhkVar.f()) {
            ListenableFuture listenableFuture = this.n;
            if (listenableFuture == null || listenableFuture.isCancelled() || this.n.isDone()) {
                ezds ezdsVarL = this.l.l();
                ezdk ezdkVar = ezdsVarL.c == 8 ? (ezdk) ezdsVarL.d : ezdk.a;
                if ((ezdkVar.b & 2) != 0) {
                    ezdm ezdmVar = ezdkVar.e;
                    if (ezdmVar == null) {
                        ezdmVar = ezdm.a;
                    }
                    if (ezdmVar.e >= this.a.f().toEpochMilli()) {
                        return;
                    }
                }
                this.n = eijx.h(new eooy() { // from class: daby
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooy
                    public final ListenableFuture a() {
                        final dabz dabzVar = this.a;
                        if (dabzVar.k != null && dabzVar.k.longValue() > dabzVar.a.f().toEpochMilli() - 60000) {
                            return eijx.e(null);
                        }
                        final bbgw bbgwVar = dabzVar.b;
                        ezds ezdsVarL2 = dabzVar.l.l();
                        final ezdk ezdkVar2 = ezdsVarL2.c == 8 ? (ezdk) ezdsVarL2.d : ezdk.a;
                        final MessageIdType messageIdTypeK = dabzVar.l.k();
                        return eijx.h(new eooy() { // from class: bbgo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Code restructure failed: missing block: B:23:0x009f, code lost:
                            
                                if (defpackage.bbbd.o(r5) != false) goto L27;
                             */
                            @Override // defpackage.eooy
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final ListenableFuture a() {
                                ParticipantsTable.BindData bindDataB;
                                ejxr ejxrVar = cswn.b;
                                boolean zBooleanValue = ((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue();
                                final bbgw bbgwVar2 = bbgwVar;
                                ezdk ezdkVar3 = ezdkVar2;
                                if (!zBooleanValue) {
                                    bbgwVar2.i();
                                    return eijx.e(ezdkVar3);
                                }
                                MessageIdType messageIdType = messageIdTypeK;
                                if (!messageIdType.c() && ezdkVar3 != null) {
                                    bbgwVar2.i();
                                    String str = ezdkVar3.c;
                                    int i = csss.a;
                                    if (!TextUtils.isEmpty(str) && Pattern.matches((String) cswn.a.e(), str)) {
                                        if (((Boolean) ((cczi) bbgw.a.get()).e()).booleanValue()) {
                                            MessageCoreData messageCoreDataW = ((baxe) bbgwVar2.h.b()).w(messageIdType);
                                            if (messageCoreDataW == null) {
                                                cqbd cqbdVarE = bbgw.b.e();
                                                cqbdVarE.v("message data is null while reading message by id");
                                                cqbdVarE.A("messageId", messageIdType);
                                                cqbdVarE.r();
                                            } else {
                                                String strAB = messageCoreDataW.aB();
                                                if (strAB != null) {
                                                    int i2 = bbbd.a;
                                                    bindDataB = ParticipantsTable.b(strAB);
                                                } else {
                                                    bindDataB = null;
                                                }
                                                if (bindDataB == null) {
                                                    cqbd cqbdVarE2 = bbgw.b.e();
                                                    cqbdVarE2.v("sender data is null while reading participant by id");
                                                    cqbdVarE2.A("senderParticipantId", messageCoreDataW.aB());
                                                    cqbdVarE2.r();
                                                }
                                            }
                                            return eijx.e(ezdkVar3);
                                        }
                                        final ezdj ezdjVar = (ezdj) ezdkVar3.toBuilder();
                                        if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                                            eiju eijuVarB = bbgwVar2.b(ezdkVar3, messageIdType, ezdjVar);
                                            eooz eoozVar = new eooz() { // from class: bbgp
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj) {
                                                    return bbgwVar2.c(ezdjVar);
                                                }
                                            };
                                            eosc eoscVar = bbgwVar2.r;
                                            return eijuVarB.i(eoozVar, eoscVar).i(new eooz() { // from class: bbgq
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj) {
                                                    return bbgwVar2.d(ezdjVar);
                                                }
                                            }, bbgwVar2.q).i(new eooz() { // from class: bbgr
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj) {
                                                    final ezdj ezdjVar2 = ezdjVar;
                                                    if ((((ezdk) ezdjVar2.instance).b & 4) != 0) {
                                                        return eijx.e(null);
                                                    }
                                                    final bbgw bbgwVar3 = bbgwVar2;
                                                    return cswo.a(((ezdk) ezdjVar2.instance).c).i(new eooz() { // from class: bbga
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj2) {
                                                            final ezdj ezdjVar3 = ezdjVar2;
                                                            ezhi ezhiVar = (ezhi) obj2;
                                                            if (ezhiVar != null) {
                                                                ezdjVar3.copyOnWrite();
                                                                ezdk ezdkVar4 = (ezdk) ezdjVar3.instance;
                                                                ezdk ezdkVar5 = ezdk.a;
                                                                ezdkVar4.f = ezhiVar;
                                                                ezdkVar4.b |= 4;
                                                            } else {
                                                                ezdk ezdkVar6 = (ezdk) ezdjVar3.instance;
                                                                if ((ezdkVar6.b & 2) != 0) {
                                                                    ezdm ezdmVar2 = ezdkVar6.e;
                                                                    if (ezdmVar2 == null) {
                                                                        ezdmVar2 = ezdm.a;
                                                                    }
                                                                    if (!ezdmVar2.c.isEmpty()) {
                                                                        ezdk ezdkVar7 = (ezdk) ezdjVar3.instance;
                                                                        ezdm ezdmVar3 = ezdkVar7.e;
                                                                        if (ezdmVar3 == null) {
                                                                            ezdmVar3 = ezdm.a;
                                                                        }
                                                                        if (!ezdmVar3.c.equals(ezdkVar7.c)) {
                                                                            bbgw bbgwVar4 = bbgwVar3;
                                                                            ezdm ezdmVar4 = ((ezdk) ezdjVar3.instance).e;
                                                                            if (ezdmVar4 == null) {
                                                                                ezdmVar4 = ezdm.a;
                                                                            }
                                                                            return cswo.a(ezdmVar4.c).h(new ejvr() { // from class: bbgn
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.ejvr
                                                                                public final Object apply(Object obj3) {
                                                                                    ezhi ezhiVar2 = (ezhi) obj3;
                                                                                    ejxr ejxrVar2 = bbgw.a;
                                                                                    if (ezhiVar2 == null) {
                                                                                        return null;
                                                                                    }
                                                                                    ezdj ezdjVar4 = ezdjVar3;
                                                                                    ezdjVar4.copyOnWrite();
                                                                                    ezdk ezdkVar8 = (ezdk) ezdjVar4.instance;
                                                                                    ezdk ezdkVar9 = ezdk.a;
                                                                                    ezdkVar8.f = ezhiVar2;
                                                                                    ezdkVar8.b |= 4;
                                                                                    return null;
                                                                                }
                                                                            }, bbgwVar4.r);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return eijx.e(null);
                                                        }
                                                    }, bbgwVar3.r);
                                                }
                                            }, eoscVar).h(new ejvr() { // from class: bbgs
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    ejxr ejxrVar2 = bbgw.a;
                                                    return (ezdk) ezdjVar.build();
                                                }
                                            }, eoscVar);
                                        }
                                        eiju eijuVarB2 = bbgwVar2.b(ezdkVar3, messageIdType, ezdjVar);
                                        eooz eoozVar2 = new eooz() { // from class: bbgt
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj) {
                                                return bbgwVar2.c(ezdjVar);
                                            }
                                        };
                                        eosc eoscVar2 = bbgwVar2.r;
                                        return eijuVarB2.i(eoozVar2, eoscVar2).i(new eooz() { // from class: bbgu
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj) {
                                                return bbgwVar2.d(ezdjVar);
                                            }
                                        }, bbgwVar2.q).h(new ejvr() { // from class: bbgv
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                ejxr ejxrVar2 = bbgw.a;
                                                return (ezdk) ezdjVar.build();
                                            }
                                        }, eoscVar2);
                                    }
                                }
                                return eijx.e(ezdkVar3);
                            }
                        }, bbgwVar.q).h(new ejvr() { // from class: dabx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                ezds ezdsVarL3;
                                ezdk ezdkVar3 = (ezdk) obj;
                                dabz dabzVar2 = dabzVar;
                                cogw cogwVar = dabzVar2.a;
                                dabzVar2.k = Long.valueOf(cogwVar.f().toEpochMilli());
                                ezdkVar3.getClass();
                                if ((ezdkVar3.b & 2) == 0 || (ezdsVarL3 = dabzVar2.l.l()) == null) {
                                    return null;
                                }
                                ezdr ezdrVar = (ezdr) ezdsVarL3.toBuilder();
                                ezdrVar.copyOnWrite();
                                ezds ezdsVar = (ezds) ezdrVar.instance;
                                ezdsVar.d = ezdkVar3;
                                ezdsVar.c = 8;
                                ezds ezdsVar2 = (ezds) ezdrVar.build();
                                dabzVar2.d.o(dabzVar2.l.n(), ezdsVar2);
                                String[] strArr = UrlSearchQuery.a;
                                dqpg dqpgVar = new dqpg(UrlSearchQuery.d());
                                ConversationIdType conversationIdType = barn.a;
                                MessageIdType messageIdTypeK2 = dabzVar2.l.k();
                                int i = dqpgVar.aB;
                                if (i < 20040) {
                                    dqru.x("message_id", i);
                                }
                                dqpgVar.aE(1);
                                ConversationIdType conversationIdTypeJ = dabzVar2.l.j();
                                dqpgVar.aE(3);
                                dqpgVar.aE(2);
                                String strM = dabzVar2.l.m();
                                dqpgVar.aE(7);
                                if (!dqpgVar.aC) {
                                    strM = cssq.a(strM);
                                }
                                long jI = dabzVar2.l.i();
                                dqpgVar.aE(4);
                                int iF = dabzVar2.l.f();
                                dqpgVar.aE(5);
                                String strR = dabzVar2.l.r();
                                dqpgVar.aE(6);
                                if (!dqpgVar.aC) {
                                    strR = cssb.a(strR);
                                }
                                String strN = dabzVar2.l.n();
                                dqpgVar.aE(0);
                                UrlSearchResult urlSearchResult = new UrlSearchResult();
                                urlSearchResult.aD(dqpgVar.aB());
                                urlSearchResult.a = strN;
                                urlSearchResult.b = messageIdTypeK2;
                                urlSearchResult.c = ezdsVar2;
                                urlSearchResult.d = conversationIdTypeJ;
                                urlSearchResult.e = jI;
                                urlSearchResult.f = iF;
                                urlSearchResult.g = strR;
                                urlSearchResult.h = strM;
                                urlSearchResult.i = 0L;
                                urlSearchResult.j = null;
                                urlSearchResult.k = 0L;
                                urlSearchResult.l = null;
                                urlSearchResult.m = null;
                                urlSearchResult.n = null;
                                urlSearchResult.o = null;
                                urlSearchResult.p = null;
                                urlSearchResult.q = false;
                                urlSearchResult.r = false;
                                urlSearchResult.s = 0L;
                                urlSearchResult.t = conversationIdType;
                                urlSearchResult.u = null;
                                urlSearchResult.v = false;
                                urlSearchResult.cM = dqpgVar.aC();
                                dabzVar2.l = urlSearchResult;
                                UrlSearchResult urlSearchResult2 = dabzVar2.l;
                                dabzVar2.g.j(dabz.n(urlSearchResult2));
                                dabzVar2.h.j(dabz.l(urlSearchResult2));
                                dabzVar2.i.j(dabzVar2.e.c(urlSearchResult2));
                                dabzVar2.j.j(dabz.a(dabzVar2.f, cogwVar, urlSearchResult2));
                                return null;
                            }
                        }, dabzVar.c);
                    }
                }, this.c);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dacq
    public final boolean q() {
        return this.l.h() > 0;
    }
}
