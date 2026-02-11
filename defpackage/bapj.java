package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantCoreColor;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.lang.Iterable$EL;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bapj implements bakt {
    public static final cqce a = cqce.g("BugleDataModel", "ConversationDatabaseOperationsImpl");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl");
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    public final fcsu c;
    public final Optional d;
    public final fcsu e;
    public final fcsu f;
    public final dqsn g;
    public final fcsu h;
    public final cogw i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public final fcsu r;
    public final fcsu s;
    public final aqhc t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bapj(fcsu fcsuVar, Optional optional, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, dqsn dqsnVar, fcsu fcsuVar8, fcsu fcsuVar9, cogw cogwVar, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, aqhc aqhcVar) {
        this.c = fcsuVar;
        this.d = optional;
        this.u = fcsuVar2;
        this.v = fcsuVar3;
        this.e = fcsuVar4;
        this.w = fcsuVar5;
        this.f = fcsuVar6;
        this.x = fcsuVar7;
        this.g = dqsnVar;
        this.h = fcsuVar8;
        this.y = fcsuVar9;
        this.i = cogwVar;
        this.z = fcsuVar10;
        this.j = fcsuVar11;
        this.A = fcsuVar12;
        this.k = fcsuVar13;
        this.l = fcsuVar14;
        this.m = fcsuVar15;
        this.n = fcsuVar16;
        this.o = fcsuVar17;
        this.p = fcsuVar18;
        this.B = fcsuVar19;
        this.q = fcsuVar20;
        this.r = fcsuVar21;
        this.C = fcsuVar22;
        this.s = fcsuVar23;
        this.D = fcsuVar25;
        this.t = aqhcVar;
        this.E = fcsuVar24;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void aC(bote boteVar, List list, int i) {
        long j;
        boolean z;
        String str;
        String str2;
        int i2;
        String strO;
        String strA = null;
        if (list == null || list.isEmpty()) {
            j = 0;
            z = false;
            str = null;
            str2 = null;
            i2 = i;
            strO = null;
        } else {
            boolean zB = bbbe.b(list);
            if (i == 0) {
                cqaz.a(1, list.size());
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) list.get(0);
                long jU = bindData.u();
                String strS = bindData.S();
                String strT = bindData.T();
                strO = bindData.O();
                str2 = strT;
                str = strS;
                i2 = 0;
                z = zB;
                j = jU;
            } else {
                z = zB;
                j = 0;
                i2 = i;
                strO = null;
                str = null;
                str2 = null;
            }
        }
        boteVar.F(j);
        boteVar.J(str);
        boteVar.K(str2);
        boteVar.H(strO);
        int iIntValue = botm.g().intValue();
        int iIntValue2 = botm.g().intValue();
        if (iIntValue2 < 12001) {
            dqru.x("has_ea2p_bot_recipient", iIntValue2);
        }
        if (iIntValue >= 12001) {
            boteVar.a.put("has_ea2p_bot_recipient", Boolean.valueOf(z));
        }
        if (i2 == 0 && list.size() == 1) {
            ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) list.get(0);
            if (!TextUtils.isEmpty(bindData2.R())) {
                final String strR = bindData2.R();
                bsun bsunVarA = ProfilesTable.a();
                bsunVarA.A("getProfileForParticipant");
                bsunVarA.d(new Function() { // from class: bamr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bstj) obj).i;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsunVarA.e(new Function() { // from class: bams
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsur bsurVar = (bsur) obj;
                        bsurVar.b(Long.parseLong(strR));
                        return bsurVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                ProfilesTable.BindData bindData3 = (ProfilesTable.BindData) bsunVarA.b().l();
                if (bindData3 != null && !TextUtils.isEmpty(bindData3.v()) && TextUtils.isEmpty(bindData2.P()) && TextUtils.isEmpty(bindData2.Q())) {
                    strA = chsk.a(bindData3.v());
                }
            }
        }
        boteVar.ab(strA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void aD(bote boteVar) {
        boteVar.W(false);
        boteVar.u("");
        boteVar.v("");
        boteVar.r("");
        boteVar.s(Uri.EMPTY);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean aF(int i) {
        return i == 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean aG(boolean z, int i) {
        return z || i == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekgb aH(ConversationIdType conversationIdType, boolean z) {
        cqaz.h();
        return aK(conversationIdType, z).z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekgb aJ(ConversationIdType conversationIdType) {
        return aH(conversationIdType, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static bsbm aK(final ConversationIdType conversationIdType, boolean z) {
        cqaz.h();
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("getParticipantsForConversationQuery");
        bsboVarE.h(new Function() { // from class: bann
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
                String[] strArr = boiv.a;
                boiq boiqVar = new boiq(boiv.a);
                boiqVar.e(new Function() { // from class: balb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return ((boic) obj2).b;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                final ConversationIdType conversationIdType2 = conversationIdType;
                boiqVar.f(new Function() { // from class: balc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        boiu boiuVar = (boiu) obj2;
                        boiuVar.b(conversationIdType2);
                        return boiuVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsbxVar.l(boiqVar.b());
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (z) {
            bsun bsunVarA = ProfilesTable.a();
            bsunVarA.c(new Function() { // from class: bano
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bstj bstjVar = (bstj) obj;
                    return new bstk[]{bstjVar.i, bstjVar.g, bstjVar.h};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            dqtr dqtrVarI = dqts.i(bsunVarA.b(), ProfilesTable.c.b, ParticipantsTable.c.a);
            ((dqos) dqtrVarI).e = "profiles_table_join_tag";
            bsboVarE.H(dqtrVarI.g());
        }
        return bsboVarE.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgp aL(List list) {
        return (ekgp) Collection.EL.stream(list).distinct().collect(ekcv.a(new Function() { // from class: balj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (ParticipantsTable.BindData) obj;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Function() { // from class: balk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new barf(auej.JOINED);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int av(List list, int i) {
        if (i != 2) {
            return list.size();
        }
        final ekhv ekhvVar = new ekhv();
        Iterable$EL.forEach(list, new Consumer() { // from class: banu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                if (bindData.T() != null) {
                    ekhvVar.c(bindData.T());
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        final ekhx ekhxVarG = ekhvVar.g();
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("getParticipantCount");
        bsboVarE.h(new Function() { // from class: banv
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
                bsbxVar.w(-2);
                bsbxVar.s(ekhxVarG);
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return list.size() - (bsboVarE.b().U() ? 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static brdp ax(ConversationIdType conversationIdType) {
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("+ConversationDatabaseOperationsImpl#getLastTwoMessages");
        brec brecVar = new brec();
        brecVar.m(conversationIdType);
        brecVar.A(false);
        brdrVarD.g(brecVar);
        brdrVarD.d(new brdo(MessagesTable.c.i, false));
        brdrVarD.y(2);
        brdrVarD.e(new Function() { // from class: banh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bran branVar = (bran) obj;
                return new brao[]{branVar.i, branVar.k};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return brdrVarD.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb A() {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#queryAllUnreadConversations.1");
        try {
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("queryAllUnreadConversations#2");
            brdrVarD.h(new Function() { // from class: bals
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
                    brecVar.O(false);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brao braoVar = MessagesTable.c.b;
            brdrVarD.w(braoVar);
            brdrVarD.c(braoVar);
            botb botbVarE = botm.e();
            botbVarE.c(botm.c.a);
            botbVarE.i(new Function() { // from class: balt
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
                    botlVar.z();
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.p(botbVarE.b());
            ekgb ekgbVarF = brdrVarD.b().f();
            eieuVarK.close();
            return ekgbVarF;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb B(ekgb ekgbVar) {
        ekgb ekgbVar2;
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#sanitizeConversationParticipants");
        try {
            cqaz.h();
            if (ekgbVar.isEmpty()) {
                ekgbVar2 = ekoe.a;
            } else {
                Stream stream = Collection.EL.stream(ekgbVar);
                final Function function = new Function() { // from class: bame
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function2) {
                        return Function$CC.$default$andThen(this, function2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((ParticipantsTable.BindData) obj).T();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function2) {
                        return Function$CC.$default$compose(this, function2);
                    }
                };
                final Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                Stream streamFilter = stream.filter(new Predicate() { // from class: bamb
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
                        return setNewSetFromMap.add(function.apply(obj));
                    }
                });
                Collector collector = ekcv.a;
                ekgbVar2 = (ekgb) streamFilter.collect(collector);
                fcsu fcsuVar = this.A;
                final HashSet hashSetC = ((crmx) fcsuVar.b()).C();
                final ekhx ekhxVarD = ((crmx) fcsuVar.b()).d();
                ekgb ekgbVar3 = (ekgb) Collection.EL.stream(ekgbVar2).filter(new Predicate() { // from class: balh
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
                        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                        cczv cczvVar = alvx.a;
                        return ((Boolean) new alvg().get()).booleanValue() ? !ekhxVarD.contains(((alrj) this.a.j.b()).q(bindData)) : !hashSetC.contains(bindData.T());
                    }
                }).collect(collector);
                if (!ekgbVar3.isEmpty()) {
                    ekgbVar2 = ekgbVar3;
                }
            }
            eieuVarK.close();
            return ekgbVar2;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgp C(final ekgb ekgbVar) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getExistingConversations");
        try {
            ecem.b();
            botb botbVarE = botm.e();
            botbVarE.A("+getExistingConversations");
            botbVarE.i(new Function() { // from class: balm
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
                    botlVar.u(ekgbVar);
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgp ekgpVar = (ekgp) Collection.EL.stream(botbVarE.b().z()).collect(ekcv.a(new Function() { // from class: baln
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bojh) obj).C();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Function() { // from class: balo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return (bojh) obj;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }));
            eieuVarK.close();
            return ekgpVar;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekhx D(String str) {
        final String strM = ((bbca) this.h.b()).m(str);
        if (TextUtils.isEmpty(strM)) {
            return ekon.a;
        }
        String[] strArr = boiv.a;
        boiq boiqVar = new boiq(boiv.a);
        boiqVar.A("getConversationsForParticipant");
        boiqVar.f(new Function() { // from class: balq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                boiu boiuVar = (boiu) obj;
                boiuVar.e(Long.parseLong(strM));
                return boiuVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        boiqVar.c(boiv.c.a);
        return (ekhx) boiqVar.b().E().map(new Function() { // from class: balr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bohm) obj).n();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekhx E(List list) {
        ekhv ekhvVar = new ekhv();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            String[] strArr = boiv.a;
            boiq boiqVar = new boiq(boiv.a);
            boiqVar.A("getConversationsForParticipants");
            boiqVar.f(new Function() { // from class: banf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    boiu boiuVar = (boiu) obj;
                    boiuVar.e(Long.parseLong(str));
                    return boiuVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            boie boieVar = (boie) boiqVar.b().p();
            while (boieVar.moveToNext()) {
                try {
                    ekhvVar.c(boieVar.e());
                } catch (Throwable th) {
                    try {
                        boieVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            boieVar.close();
        }
        return ekhvVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final Optional F(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationTypeInfo");
        try {
            Optional map = Optional.ofNullable(r(conversationIdType)).map(new Function() { // from class: bans
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bojh bojhVar = (bojh) obj;
                    return new bakb(bojhVar.k(), bojhVar.an());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            eieuVarK.close();
            return map;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final Optional G(ConversationIdType conversationIdType) {
        Optional optionalEmpty = Optional.empty();
        brap brapVar = (brap) ax(conversationIdType).p();
        try {
            if (brapVar.moveToFirst()) {
                optionalEmpty = Optional.of(Long.valueOf(brapVar.l()));
            }
            if (brapVar.getCount() > 1) {
                if (brapVar.i() == 3) {
                    brapVar.moveToNext();
                }
                optionalEmpty = Optional.of(Long.valueOf(brapVar.l()));
            }
            brapVar.close();
            return optionalEmpty;
        } catch (Throwable th) {
            try {
                brapVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final Optional H(ConversationIdType conversationIdType) {
        return Optional.ofNullable((cidt) botm.j(conversationIdType, new Function() { // from class: baou
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bojh) obj).K();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        })).map(new Function() { // from class: baov
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((cidt) obj).c);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final String I(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationName");
        try {
            cqaz.h();
            bojh bojhVarR = r(conversationIdType);
            String strY = bojhVarR != null ? bojhVarR.Y() : null;
            eieuVarK.close();
            return strY;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    @Deprecated
    public final ArrayList J(final cmtz cmtzVar, final int i) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationParticipants");
        try {
            final ArrayList arrayList = new ArrayList();
            if (cmtzVar == null) {
                a.r("Failed to get conversation participants: thread data null.");
                eieuVarK.close();
                return arrayList;
            }
            cmtu cmtuVar = cmtzVar.h;
            if (cmtuVar == null) {
                this.g.d("ConversationDatabaseOperationsImpl#getConversationParticipants", new Runnable() { // from class: bamx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        for (alqm alqmVar : cmtzVar.b) {
                            cczv cczvVar = alvx.a;
                            String strK = alqmVar.k(((Boolean) new alvr().get()).booleanValue());
                            if (TextUtils.isEmpty(strK)) {
                                bapj.a.r("empty recipient, skipping.");
                            } else {
                                int i2 = i;
                                brvp brvpVarG = ((Boolean) new alvc().get()).booleanValue() ? bbbd.g(i2, alqmVar) : bbbd.i(i2, strK);
                                if (TextUtils.isEmpty(brvpVarG.g)) {
                                    bapj.a.r("empty send destination after building participant, skipping.");
                                } else {
                                    ArrayList arrayList2 = arrayList;
                                    ((bbca) this.a.h.b()).j(brvpVarG);
                                    arrayList2.add(brvpVarG.a());
                                }
                            }
                        }
                    }
                });
                eieuVarK.close();
                return arrayList;
            }
            ArrayList arrayList2 = cmtzVar.b;
            int size = arrayList2.size();
            if (size != 1) {
                cqbd cqbdVarE = a.e();
                cqbdVarE.I("ThreadData has RBM bot info but number of recipients is");
                cqbdVarE.G(size);
                cqbdVarE.r();
            }
            String strB = ejwk.b(cmtuVar.a);
            alrj alrjVar = (alrj) this.j.b();
            aubn aubnVar = (aubn) aubq.a.createBuilder();
            aubp aubpVar = aubp.BOT;
            aubnVar.copyOnWrite();
            aubq aubqVar = (aubq) aubnVar.instance;
            aubqVar.c = aubpVar.f;
            aubqVar.b = 1 | aubqVar.b;
            aubnVar.copyOnWrite();
            aubq aubqVar2 = (aubq) aubnVar.instance;
            aubqVar2.b |= 2;
            aubqVar2.d = strB;
            if (!arrayList2.contains(alrjVar.b((aubq) aubnVar.build()))) {
                cqbd cqbdVarB = a.b();
                cqbdVarB.I("RBM bot recipient not found in thread data.");
                cqbdVarB.D("rbmBotId", strB);
                cqbdVarB.r();
            }
            brvp brvpVarE = bbbd.e(strB, cmtuVar.b, cmtuVar.c);
            ((bbca) this.h.b()).j(brvpVarE);
            arrayList.add(brvpVarE.a());
            eieuVarK.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final /* bridge */ /* synthetic */ List K(ConversationIdType conversationIdType) {
        return aJ(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final /* bridge */ /* synthetic */ List L(ConversationIdType conversationIdType, boolean z) {
        return aH(conversationIdType, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    @Deprecated
    public final List M(final cnqj cnqjVar) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getParticipantsForThread");
        try {
            cqaz.h();
            botb botbVarE = botm.e();
            botbVarE.A("getParticipantsForThread-conversations");
            botbVarE.g(new Function() { // from class: baoo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bopp) obj).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.i(new Function() { // from class: baop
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
                    botlVar.L(cnqjVar);
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            final bosz boszVarB = botbVarE.b();
            String[] strArr = boiv.a;
            boiq boiqVar = new boiq(boiv.a);
            boiqVar.A("getParticipantsForThread-conversationParticipants");
            boiqVar.e(new Function() { // from class: baoq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((boic) obj).b;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            boiqVar.f(new Function() { // from class: baor
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    boiu boiuVar = (boiu) obj;
                    boiuVar.d(boszVarB);
                    return boiuVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            final boip boipVarB = boiqVar.b();
            bsbo bsboVarE = ParticipantsTable.e();
            bsboVarE.A("getParticipantsForThread-participants");
            bsboVarE.h(new Function() { // from class: baos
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
                    bsbxVar.l(boipVarB);
                    return bsbxVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarZ = bsboVarE.b().z();
            eieuVarK.close();
            return ekgbVarZ;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void N(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#orphanConversation");
        try {
            cqaz.h();
            String[] strArr = botm.a;
            bote boteVar = new bote();
            boteVar.ap("orphanConversation");
            boteVar.A(2);
            aj(conversationIdType, boteVar);
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void O() {
        this.g.d("ConversationDatabaseOperationsImpl#rebuildConversationAvatars", new Runnable() { // from class: banp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                botb botbVarE = botm.e();
                botbVarE.A("rebuildConversationAvatars");
                botbVarE.s();
                botbVarE.f(new Function() { // from class: bane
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
                        return new bopq[]{boppVar.a, boppVar.O};
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bopr boprVar = (bopr) botbVarE.b().p();
                bapj bapjVar = this.a;
                while (boprVar.moveToNext()) {
                    try {
                        bapjVar.V(boprVar.h(), null, boprVar.c(), false);
                    } catch (Throwable th) {
                        try {
                            boprVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                boprVar.close();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void P(final ConversationIdType conversationIdType) {
        this.g.d("ConversationDatabaseOperationsImpl#refreshConversation", new Runnable() { // from class: banw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bapj bapjVar = this.a;
                ConversationIdType conversationIdType2 = conversationIdType;
                bapjVar.V(conversationIdType2, null, bapjVar.c(conversationIdType2), true);
            }
        });
        fcsu fcsuVar = this.w;
        ((bxlc) fcsuVar.b()).n(conversationIdType);
        ((bxlc) fcsuVar.b()).d(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void Q(Set set) {
        dzub dzubVarA = ((ajfo) this.z.b()).a();
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#refreshConversations");
        try {
            if (!set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    P((ConversationIdType) it.next());
                }
                ((bxlc) this.w.b()).c();
                cqbd cqbdVarC = a.c();
                cqbdVarC.I("Number of conversations refreshed.");
                cqbdVarC.L("conversationIds", set);
                cqbdVarC.r();
                ((ains) this.u.b()).e("Bugle.RefreshConversations.UpdatedConversations.Count", set.size());
            }
            eieuVarK.close();
            ((ajfo) this.z.b()).g(dzubVarA, new dzfh("ConversationDatabaseOperationsImpl#refreshConversations"));
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void R(String str) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#refreshConversationsForParticipant");
        try {
            cqaz.h();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            S(arrayList);
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void S(ArrayList arrayList) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#refreshConversationsForParticipants");
        try {
            cqaz.h();
            Q(E(arrayList));
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void T(final ConversationIdType conversationIdType) {
        bojh bojhVarR = r(conversationIdType);
        if (bojhVarR == null || bojhVarR.k() == 2) {
            this.g.d("ConversationDatabaseOperationsImpl#refreshParticipantCountForRcsGroup", new Runnable() { // from class: baot
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    final ConversationIdType conversationIdType2 = conversationIdType;
                    conversationIdType2.getClass();
                    String[] strArr = botm.a;
                    bote boteVar = new bote();
                    boteVar.al();
                    boteVar.ap("refreshParticipantCountForRcsGroup#setCount");
                    botl botlVar = new botl();
                    botlVar.r(conversationIdType2);
                    boteVar.ac(botlVar);
                    String[] strArr2 = bgzx.a;
                    bgzs bgzsVar = new bgzs(bgzx.a);
                    bgzsVar.A("refreshParticipantCountForRcsGroup#setCount#inner");
                    bgzsVar.c(new Function() { // from class: bank
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bgzw bgzwVar = (bgzw) obj;
                            bgzwVar.b(conversationIdType2);
                            bgzwVar.ap(new dqpm("conversation_to_participants.rcs_group_join_status", 3, bgzw.as((Iterable) DesugarArrays.stream(new auej[]{auej.JOINED, auej.UNKNOWN_STATE}).map(new Function() { // from class: bgzv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    return Integer.valueOf(((auej) obj2).e);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).collect(Collectors.toCollection(new Supplier() { // from class: bgzu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    return new ArrayList();
                                }
                            }))), true));
                            return bgzwVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    ekgb ekgbVarZ = bgzsVar.b().z();
                    final ekhv ekhvVar = new ekhv();
                    Iterable$EL.forEach(ekgbVarZ, new Consumer() { // from class: banl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            bgvm bgvmVar = (bgvm) obj;
                            if (bgvmVar.g() != null) {
                                ekhvVar.c(bgvmVar.g());
                            }
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    final ekhx ekhxVarG = ekhvVar.g();
                    bsbo bsboVarE = ParticipantsTable.e();
                    bsboVarE.A("refreshParticipantCountForRcsGroup#setCount#outer");
                    bsboVarE.h(new Function() { // from class: banm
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
                            bsbxVar.w(-2);
                            bsbxVar.s(ekhxVarG);
                            return bsbxVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    boteVar.G(ekgbVarZ.size() - (bsboVarE.b().U() ? 1 : 0));
                    boteVar.b().e();
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void U(final ConversationIdType conversationIdType, final MessageCoreData messageCoreData, final boolean z) {
        this.g.d("ConversationDatabaseOperationsImpl#updateConversationDraftSnippetAndPreview", new Runnable() { // from class: bamf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // java.lang.Runnable
            public final void run() {
                long j;
                Uri uriT;
                String strR;
                ConversationIdType conversationIdType2 = conversationIdType;
                boolean z2 = z;
                long jMax = 0;
                if (z2) {
                    brap brapVar = (brap) bapj.ax(conversationIdType2).p();
                    try {
                        long jL = brapVar.moveToFirst() ? brapVar.l() : 0L;
                        if (brapVar.getCount() > 1) {
                            if (brapVar.i() == 3) {
                                brapVar.moveToNext();
                            }
                            jMax = brapVar.l();
                        }
                        brapVar.close();
                        j = jMax;
                        jMax = jL;
                    } finally {
                    }
                } else {
                    j = 0;
                }
                MessageCoreData messageCoreData2 = messageCoreData;
                String[] strArr = botm.a;
                bote boteVar = new bote();
                boteVar.al();
                boteVar.ap("updateConversationDraftSnippetAndPreview");
                if (messageCoreData2 == null || !messageCoreData2.cn()) {
                    bapj.aD(boteVar);
                } else {
                    String strAs = messageCoreData2.as();
                    String strAv = messageCoreData2.av();
                    Iterator it = messageCoreData2.M().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            uriT = null;
                            strR = null;
                            break;
                        }
                        MessagePartCoreData messagePartCoreData = (MessagePartCoreData) it.next();
                        if (messagePartCoreData.aX() && le.p(messagePartCoreData.R())) {
                            uriT = messagePartCoreData.t();
                            strR = messagePartCoreData.R();
                            break;
                        }
                    }
                    if (messageCoreData2.W() != null && ejwk.c(strAs) && ejwk.c(strAv) && uriT == null) {
                        bapj.aD(boteVar);
                        jMax = j;
                    } else {
                        jMax = Math.max(jMax, messageCoreData2.o());
                        boteVar.W(true);
                        boteVar.u(strAs);
                        boteVar.v(strAv);
                        boteVar.r(strR);
                        boteVar.s(uriT);
                    }
                }
                if (z2) {
                    boteVar.Z(jMax);
                }
                this.a.W(conversationIdType2, boteVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void V(final ConversationIdType conversationIdType, final String str, final int i, final boolean z) {
        cqaz.h();
        this.g.d("ConversationDatabaseOperationsImpl#updateConversationNameAndAvatar", new Runnable() { // from class: baky
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
            /* JADX WARN: Type inference failed for: r0v2, types: [fcsu, java.lang.Object] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                Optional optionalOf;
                Uri uri;
                ConversationIdType conversationIdType2 = conversationIdType;
                ekgb ekgbVarAJ = bapj.aJ(conversationIdType2);
                String[] strArr = botm.a;
                final bote boteVar = new bote();
                boteVar.am();
                boteVar.ap("updateConversationNameAndAvatar#ConversationRefreshV2");
                bapj bapjVar = this.a;
                String str2 = str;
                boolean z2 = false;
                if (TextUtils.isEmpty(str2)) {
                    eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationNameIsAutomatic");
                    try {
                        cqaz.h();
                        bojh bojhVarR = bapjVar.r(conversationIdType2);
                        if (bojhVarR != null) {
                            boolean z3 = bojhVarR.H() == bvdp.NAME_IS_AUTOMATIC;
                            eieuVarK.close();
                            if (z3) {
                                boteVar.C(((bafa) bapjVar.e.b()).a(((bbfq) bapjVar.n.b()).a(ekgb.n(ekgbVarAJ))));
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            eieuVarK.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    boteVar.C(str2);
                    boteVar.D(bvdp.NAME_IS_MANUAL);
                }
                ekgb ekgbVar = ((bbfq) bapjVar.n.b()).a(ekgb.n(ekgbVarAJ)).b;
                int size = ekgbVar.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    long jU = ((ParticipantsTable.BindData) ekgbVar.get(i2)).u();
                    ekrg ekrgVar = cqiz.a;
                    i2++;
                    if (ContactsContract.Contacts.isEnterpriseContactId(jU)) {
                        z2 = true;
                        break;
                    }
                }
                int iIntValue = botm.g().intValue();
                int iIntValue2 = botm.g().intValue();
                if (iIntValue2 < 10018) {
                    dqru.x("IS_ENTERPRISE", iIntValue2);
                }
                if (iIntValue >= 10018) {
                    boteVar.a.put("IS_ENTERPRISE", Boolean.valueOf(z2));
                }
                int i3 = i;
                bapj.aC(boteVar, ekgbVarAJ, i3);
                if (((area) bapjVar.q.b()).a()) {
                    if (ekgbVarAJ.isEmpty()) {
                        optionalOf = Optional.empty();
                    } else {
                        bvdk bvdkVarS = bapjVar.s(conversationIdType2);
                        Uri uriAw = bapjVar.aw(ekgbVarAJ);
                        optionalOf = (i3 != 2 || bvdkVarS == null || bvdkVarS.e() || (uri = (Uri) botm.j(conversationIdType2, new Function() { // from class: bamn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((bojh) obj).z();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        })) == null || uri.toString().isEmpty()) ? Optional.of(uriAw) : Optional.of(((cpbn) bapjVar.f.b()).b(uri, uriAw));
                    }
                    optionalOf.map(new Function() { // from class: baol
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((Uri) obj).toString();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).ifPresent(new Consumer() { // from class: baom
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            boteVar.z((String) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } else {
                    bapjVar.aA(boteVar, ekgbVarAJ);
                }
                boolean z4 = z;
                bapjVar.aj(conversationIdType2, boteVar);
                if (z4) {
                    Optional optional = bapjVar.d;
                    optional.isPresent();
                    ((cqdn) optional.get().b()).g();
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void W(ConversationIdType conversationIdType, bote boteVar) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#updateConversationRow");
        try {
            cqaz.h();
            aj(conversationIdType, boteVar);
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void X(String str, ParticipantCoreColor participantCoreColor) {
        ((bbca) this.h.b()).q(str, participantCoreColor);
        if (participantCoreColor.a() != 0) {
            R(str);
            fcsu fcsuVar = this.w;
            ((bxlc) fcsuVar.b()).b();
            ((bxlc) fcsuVar.b()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void Y(Set set, final String str, final String str2) {
        ejwl.a(!set.isEmpty());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            final ConversationIdType conversationIdType = (ConversationIdType) it.next();
            this.g.d("ConversationDatabaseOperationsImpl#updateParticipantIdList", new Runnable() { // from class: bakv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String strAa;
                    botb botbVarE = botm.e();
                    botbVarE.A("updateParticipantIdList1");
                    final ConversationIdType conversationIdType2 = conversationIdType;
                    botbVarE.i(new Function() { // from class: bamj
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
                            botlVar.r(conversationIdType2);
                            return botlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    botbVarE.g(new Function() { // from class: bamk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((bopp) obj).J;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bojh bojhVar = (bojh) botbVarE.b().l();
                    if (bojhVar == null || (strAa = bojhVar.aa()) == null) {
                        return;
                    }
                    String str3 = str;
                    String str4 = str2;
                    TreeSet treeSet = new TreeSet(Arrays.asList(strAa.split(",")));
                    ejyb.a(treeSet.remove(str4));
                    treeSet.add(str3);
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = treeSet.iterator();
                    if (it2.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it2.next());
                            if (!it2.hasNext()) {
                                break;
                            } else {
                                sb.append((CharSequence) ",");
                            }
                        }
                    }
                    String string = sb.toString();
                    bote boteVar = new bote();
                    boteVar.ap("updateParticipantIdList2");
                    boteVar.ad(new Function() { // from class: baml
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
                            botlVar.r(conversationIdType2);
                            return botlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    boteVar.I(string);
                    if (boteVar.b().e() == 0) {
                        ekrw ekrwVarI = bapj.b.i();
                        ekrwVarI.X(eksq.a, "BugleDataModel");
                        ekrd ekrdVar = (ekrd) ekrwVarI;
                        ekrdVar.Z(eksk.LARGE);
                        ekrdVar.X(cqnc.r, conversationIdType2.toString());
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "updateParticipantIdList", 2011, "ConversationDatabaseOperationsImpl.java")).q("Failed to update PARTICIPANT_ID_LIST in conversation table.");
                    }
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final void Z(Set set, ParticipantsTable.BindData bindData) {
        ejwl.a(!set.isEmpty());
        String[] strArr = botm.a;
        bote boteVar = new bote();
        boteVar.ap("updateParticipantRelatedConversationDataForOneOnOneConversations");
        botl botlVar = new botl();
        botlVar.u(set);
        botlVar.j(0);
        boteVar.ac(botlVar);
        boteVar.J(bindData.S());
        boteVar.K(bindData.T());
        boteVar.H(bindData.O());
        boteVar.F(bindData.u());
        if (boteVar.b().e() == 0) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar = (ekrd) ekrwVarI;
            ekrdVar.Z(eksk.LARGE);
            ekrdVar.X(cqnc.p, bindData.R());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "updateParticipantRelatedConversationDataForOneOnOneConversations", 2052, "ConversationDatabaseOperationsImpl.java")).q("Failed to update conversation table with new participant data.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final int a(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationJoinState");
        try {
            cqaz.h();
            bojh bojhVarR = r(conversationIdType);
            int iN = bojhVarR != null ? bojhVarR.n() : 0;
            eieuVarK.close();
            return iN;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void aA(bote boteVar, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boteVar.z(aw(list).toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aB(bojl bojlVar, List list, int i) {
        String[] strArr = botm.a;
        bote boteVar = new bote();
        boteVar.ap("fillParticipantData");
        aC(boteVar, list, i);
        if (!((area) this.q.b()).a()) {
            aA(boteVar, list);
        }
        ContentValues contentValues = boteVar.a;
        bojlVar.X(contentValues.getAsLong("participant_contact_id").longValue());
        bojlVar.ab(boteVar.e());
        bojlVar.ac(boteVar.e());
        bojlVar.Z(contentValues.getAsString("participant_display_destination"));
        bojlVar.z(contentValues.getAsBoolean("has_ea2p_bot_recipient").booleanValue());
        if (boteVar.b().n(botm.c.t.toString())) {
            bojlVar.A(contentValues.getAsString("icon"));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aE(int i) {
        ((ains) this.v.b()).e("Bugle.DataModel.Data.CreateRcsGroupConversation.SelfParticipantInserted.Counts", i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aI(final ConversationIdType conversationIdType) {
        cqaz.h();
        this.g.d("ConversationDatabaseOperationsImpl#updateConversationAddContactBannerStatus", new Runnable() { // from class: baof
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                Optional optionalEmpty;
                cqaz.h();
                String[] strArr = bmjd.a;
                bmiy bmiyVar = new bmiy(bmjd.a);
                bmiyVar.A("getAddContactBannerDataByConversationId");
                final ConversationIdType conversationIdType2 = conversationIdType;
                bmiyVar.k(new bmjb((bmjc) new Function() { // from class: banj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bmjc bmjcVar = (bmjc) obj;
                        bmjcVar.b(conversationIdType2);
                        return bmjcVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }.apply(new bmjc())));
                bmio bmioVar = (bmio) bmiyVar.b().p();
                try {
                    if (bmioVar.moveToNext()) {
                        optionalEmpty = Optional.of((bmib) bmioVar.cQ());
                        bmioVar.close();
                    } else {
                        bmioVar.close();
                        optionalEmpty = Optional.empty();
                    }
                    if (optionalEmpty.isPresent()) {
                        bmja bmjaVar = new bmja();
                        bmjaVar.ap("updateConversationAddContactBannerStatus");
                        bmjaVar.a.put("banner_status", (Integer) 2);
                        bmjaVar.am();
                        bmjaVar.af(new bmjb((bmjc) new Function() { // from class: bapd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bmjc bmjcVar = (bmjc) obj;
                                bmjcVar.b(conversationIdType2);
                                return bmjcVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }.apply(new bmjc())));
                        bmjaVar.b().e();
                        return;
                    }
                    bmie bmieVar = new bmie();
                    bmieVar.c(conversationIdType2);
                    bmieVar.b(2);
                    final bmib bmibVarA = bmieVar.a();
                    final dqsy dqsyVarA = bmjd.a();
                    dqru.b(bmjd.a(), "add_contact_banner", bmibVarA, new Function() { // from class: bmhy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Long.valueOf(dqsyVarA.O("add_contact_banner", (dqst) obj));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: bmhz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            Long l = (Long) obj;
                            if (l.longValue() >= 0) {
                                bmib bmibVar = bmibVarA;
                                bmibVar.a = l.longValue();
                                bmibVar.fN(0);
                            }
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } catch (Throwable th) {
                    try {
                        bmioVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean aa(Optional optional, final ParticipantsTable.BindData bindData, final barg bargVar, final ConversationIdType conversationIdType, final boolean z, final boolean z2) {
        ejwl.b(bindData.r() == -2, "Is possible to persist just other participants (subId = -2)");
        final boolean zIsPresent = optional.filter(new Predicate() { // from class: bani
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
                final aubq aubqVar = (aubq) obj;
                Optional optionalE = ((alrj) this.a.j.b()).t(bindData).e();
                aubqVar.getClass();
                return optionalE.filter(new Predicate() { // from class: bamq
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
                        return aubqVar.equals((aubq) obj2);
                    }
                }).isPresent();
            }
        }).isPresent();
        return ((Boolean) this.g.c("ConversationDatabaseOperationsImpl#addParticipantToConversation", new ejxr() { // from class: bapb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:12:0x00c4  */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() throws NumberFormatException {
                boolean z3;
                boolean z4;
                bapj bapjVar = this.a;
                String strL = ((bbca) bapjVar.h.b()).l(bindData, z2);
                strL.getClass();
                long j = Long.parseLong(strL);
                ConversationIdType conversationIdType2 = conversationIdType;
                boolean z5 = zIsPresent;
                auej auejVarA = bargVar.a();
                if (!z5) {
                    String[] strArr = bocg.a;
                    boau boauVar = new boau();
                    boauVar.b(conversationIdType2);
                    boauVar.c(j);
                    boauVar.d(auejVarA);
                    final boar boarVarA = boauVar.a();
                    final dqsy dqsyVarC = bocg.c();
                    long jB = dqru.b(bocg.c(), "conversation_participants", boarVarA, new Function() { // from class: boap
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Long.valueOf(dqsyVarC.O("conversation_participants", (dqst) obj));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: boao
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            boarVarA.n((Long) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    Long.valueOf(jB).getClass();
                    if (jB == -1) {
                        z3 = false;
                    }
                    String[] strArr2 = boiv.a;
                    bohr bohrVar = new bohr();
                    bohrVar.c(conversationIdType2);
                    bohrVar.e(j);
                    bohrVar.f(auejVarA);
                    bohm bohmVarA = bohrVar.a();
                    final dqsy dqsyVarA = boiv.a();
                    long jB2 = dqru.b(boiv.a(), "conversation_to_participants", bohmVarA, new Function() { // from class: bohf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Long.valueOf(dqsyVarA.O("conversation_to_participants", (dqst) obj));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: bohg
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
                    Long.valueOf(jB2).getClass();
                    cqbd cqbdVarA = bapj.a.a();
                    cqbdVarA.c(conversationIdType2);
                    cqbdVarA.f(strL);
                    cqbdVarA.I(a.u(jB2, "ConversationToParticipantsTable convToPartRowId: "));
                    cqbdVarA.r();
                    z4 = z3 & (jB2 != -1);
                    if (z4 && z) {
                        bapjVar.P(conversationIdType2);
                        bapjVar.T(conversationIdType2);
                    }
                    return Boolean.valueOf(z4);
                }
                cqbd cqbdVarA2 = bapj.a.a();
                cqbdVarA2.I("Skipping insertion of self participant in ConversationParticipantsTable");
                cqbdVarA2.f(strL);
                cqbdVarA2.r();
                z3 = true;
                String[] strArr22 = boiv.a;
                bohr bohrVar2 = new bohr();
                bohrVar2.c(conversationIdType2);
                bohrVar2.e(j);
                bohrVar2.f(auejVarA);
                bohm bohmVarA2 = bohrVar2.a();
                final dqsy dqsyVarA2 = boiv.a();
                long jB22 = dqru.b(boiv.a(), "conversation_to_participants", bohmVarA2, new Function() { // from class: bohf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(dqsyVarA2.O("conversation_to_participants", (dqst) obj));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Consumer() { // from class: bohg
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
                Long.valueOf(jB22).getClass();
                cqbd cqbdVarA3 = bapj.a.a();
                cqbdVarA3.c(conversationIdType2);
                cqbdVarA3.f(strL);
                cqbdVarA3.I(a.u(jB22, "ConversationToParticipantsTable convToPartRowId: "));
                cqbdVarA3.r();
                z4 = z3 & (jB22 != -1);
                if (z4) {
                    bapjVar.P(conversationIdType2);
                    bapjVar.T(conversationIdType2);
                }
                return Boolean.valueOf(z4);
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ab(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#conversationHasEmail");
        try {
            cqaz.h();
            boolean zBooleanValue = ((Boolean) botm.i(conversationIdType, new Function() { // from class: banx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(((bojh) obj).ao());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Supplier() { // from class: bany
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    return false;
                }
            })).booleanValue();
            eieuVarK.close();
            return zBooleanValue;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ac(ConversationIdType conversationIdType) {
        if (!((aquo) this.C.b()).a()) {
            return false;
        }
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#hasEmergencyRcsRecipient");
        try {
            ecem.b();
            boolean zAnyMatch = Collection.EL.stream(aJ(conversationIdType)).anyMatch(new Predicate() { // from class: bamc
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
                    return ((alrj) this.a.j.b()).q((ParticipantsTable.BindData) obj).v();
                }
            });
            eieuVarK.close();
            return zAnyMatch;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ad(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#hasRbmBotRecipient");
        try {
            cqaz.h();
            bojh bojhVarR = r(conversationIdType);
            boolean z = false;
            if (bojhVarR != null) {
                if (bojhVarR.an()) {
                    z = true;
                }
            }
            eieuVarK.close();
            return z;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ae(final long j) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#isExistingMmsGroupConversation");
        try {
            eieu eieuVarK2 = eiiy.k("ConversationDatabaseOperationsImpl#isExistingConversation");
            try {
                cqaz.h();
                botb botbVarE = botm.e();
                botbVarE.A("isExistingConversation");
                botbVarE.i(new Function() { // from class: baoi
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
                        botlVar.j(1);
                        botlVar.L(cnqj.b(j));
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                botbVarE.g(new Function() { // from class: baoj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bopp) obj).a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bopr boprVar = (bopr) botbVarE.b().p();
                try {
                    boolean zMoveToFirst = boprVar.moveToFirst();
                    boprVar.close();
                    eieuVarK2.close();
                    eieuVarK.close();
                    return zMoveToFirst;
                } finally {
                }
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean af(final String str) {
        botb botbVarE = botm.e();
        botbVarE.A("rcsGroupConversationExists");
        botbVarE.g(new Function() { // from class: baob
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bopp) obj).a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.i(new Function() { // from class: baod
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
                botlVar.E(str);
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return !botbVarE.b().g().isEmpty();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ag(final ConversationIdType conversationIdType, final String str) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#isParticipantInConversation");
        try {
            cqaz.h();
            String[] strArr = boiv.a;
            boiq boiqVar = new boiq(boiv.a);
            boiqVar.A("isParticipantInConversation");
            boiqVar.f(new Function() { // from class: baoc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    boiu boiuVar = (boiu) obj;
                    boiuVar.b(conversationIdType);
                    boiuVar.e(Long.parseLong(str));
                    return boiuVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            boie boieVar = (boie) boiqVar.b().p();
            try {
                boolean z = boieVar.getCount() > 0;
                boieVar.close();
                eieuVarK.close();
                return z;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ah(ConversationIdType conversationIdType) {
        ecem.b();
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#isRevocationSupported");
        try {
            bojh bojhVarR = r(conversationIdType);
            boolean z = false;
            if (bojhVarR != null) {
                if (bojhVarR.as()) {
                    z = true;
                }
            }
            eieuVarK.close();
            return z;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ai(final ParticipantsTable.BindData bindData, final ConversationIdType conversationIdType, final boolean z) {
        return ((Boolean) this.g.c("ConversationDatabaseOperationsImpl#removeParticipantFromConversation", new ejxr() { // from class: baoe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                bapj bapjVar = this.a;
                final String strI = ((bbca) bapjVar.h.b()).i(bindData);
                strI.getClass();
                String[] strArr = bocg.a;
                bobu bobuVar = new bobu();
                bobuVar.f("removeParticipantFromConversation");
                final ConversationIdType conversationIdType2 = conversationIdType;
                bobuVar.a(new Function() { // from class: balf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bocf bocfVar = (bocf) obj;
                        bocfVar.c(Long.parseLong(strI));
                        bocfVar.b(conversationIdType2);
                        return bocfVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int iD = bobuVar.d();
                String[] strArr2 = boiv.a;
                boil boilVar = new boil();
                boilVar.f("removeParticipantFromConversationToParticipants");
                boilVar.c(new Function() { // from class: balg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        boiu boiuVar = (boiu) obj;
                        boiuVar.e(Long.parseLong(strI));
                        boiuVar.b(conversationIdType2);
                        return boiuVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                boolean z2 = (iD > 0) | (boilVar.d() > 0);
                if (z2 && z) {
                    bapjVar.P(conversationIdType2);
                    bapjVar.T(conversationIdType2);
                }
                return Boolean.valueOf(z2);
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean aj(ConversationIdType conversationIdType, bote boteVar) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#updateConversationRowIfExists");
        try {
            cqaz.h();
            boolean zF = boteVar.f(conversationIdType);
            eieuVarK.close();
            return zF;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ak(final ConversationIdType conversationIdType, final SelfIdentityId selfIdentityId) {
        cqaz.h();
        ekrg ekrgVar = b;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleDataModel");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.s, conversationIdType);
        ekrdVar.X(cqnc.y, selfIdentityId);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "updateConversationSelfId", 2396, "ConversationDatabaseOperationsImpl.java")).q("updateConversationSelfId with new selfId");
        botb botbVarE = botm.e();
        botbVarE.A("updateConversationSelfIdCheck");
        botbVarE.f(new Function() { // from class: bamg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new bopq[]{((bopp) obj).a};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.i(new Function() { // from class: bamh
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
                botlVar.k(aoet.b(selfIdentityId));
                botlVar.r(conversationIdType);
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (!botbVarE.b().U()) {
            return ((Boolean) this.g.c("ConversationDatabaseOperationsImpl#updateConversationSelfId", new ejxr() { // from class: bami
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    String[] strArr = botm.a;
                    bote boteVar = new bote();
                    boteVar.ap("updateConversationSelfId");
                    bapj bapjVar = this.a;
                    SelfIdentityId selfIdentityId2 = selfIdentityId;
                    if (!bapjVar.am(selfIdentityId2, boteVar)) {
                        return false;
                    }
                    ConversationIdType conversationIdType2 = conversationIdType;
                    boolean zAj = bapjVar.aj(conversationIdType2, boteVar);
                    if (zAj && bapjVar.t.a()) {
                        fcsu fcsuVar = bapjVar.s;
                        if (((Optional) fcsuVar.b()).isPresent()) {
                            return Boolean.valueOf(((bycv) ((Optional) fcsuVar.b()).get()).b(conversationIdType2, selfIdentityId2));
                        }
                    }
                    return Boolean.valueOf(zAj);
                }
            })).booleanValue();
        }
        ekrw ekrwVarH2 = ekrgVar.h();
        ekrwVarH2.X(ekrzVar, "BugleDataModel");
        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "updateConversationSelfId", 2407, "ConversationDatabaseOperationsImpl.java")).t("Skipping self-id update, conversationId=%s", conversationIdType);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean al(final ConversationIdType conversationIdType, final String str, final barg bargVar) {
        return ((Boolean) this.g.c("ConversationDatabaseOperationsImpl#updateParticipantJoinStatusInConversation", new ejxr() { // from class: bamv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() throws NumberFormatException {
                try {
                    long j = Long.parseLong(str);
                    barg bargVar2 = bargVar;
                    ConversationIdType conversationIdType2 = conversationIdType;
                    bocd bocdVarB = bocg.b();
                    bocdVarB.ap("updateParticipantRcsGroupJoinStatusInConversation");
                    bocf bocfVar = new bocf();
                    bocfVar.b(conversationIdType2);
                    bocfVar.c(j);
                    bocdVarB.af(new boce(bocfVar));
                    auej auejVar = ((barf) bargVar2).a;
                    bocdVarB.c(auejVar);
                    boolean z = bocdVarB.b().e() > 0;
                    String[] strArr = boiv.a;
                    bois boisVar = new bois();
                    ContentValues contentValues = boisVar.a;
                    contentValues.put("last_modified_by_key", bbam.c(bbam.b()));
                    boisVar.e.b().c("last_modified_by_key");
                    boisVar.ap("updateParticipantRcsGroupJoinStatusInConversation");
                    boiu boiuVar = new boiu();
                    boiuVar.b(conversationIdType2);
                    boiuVar.e(j);
                    boisVar.af(new boit(boiuVar));
                    contentValues.put("rcs_group_join_status", Integer.valueOf(auejVar.e));
                    boolean z2 = z | (boisVar.b().e() > 0);
                    if (z2) {
                        this.a.T(conversationIdType2);
                    }
                    return Boolean.valueOf(z2);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Unable to update RCS group join status due to invalid ID", e);
                }
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean am(final SelfIdentityId selfIdentityId, bote boteVar) {
        boolean z;
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("addConversationSelfIdToContentValues");
        bsboVarE.h(new Function() { // from class: bamo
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
                bsbxVar.k(selfIdentityId.b());
                int iIntValue = ParticipantsTable.i().intValue();
                if (iIntValue < 2000) {
                    dqru.x("sim_slot_id", iIntValue);
                }
                bsbxVar.ap(new dqty("participants.sim_slot_id", 2, -1));
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsboVarE.f(new Function() { // from class: bamp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((brzh) obj).a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brzj brzjVar = (brzj) bsboVarE.b().p();
        try {
            if (brzjVar.getCount() > 0) {
                boteVar.n(selfIdentityId.c());
                z = true;
            } else {
                z = false;
            }
            brzjVar.close();
            return z;
        } catch (Throwable th) {
            try {
                brzjVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean an(ParticipantsTable.BindData bindData, ConversationIdType conversationIdType) {
        return aa(Optional.empty(), bindData, new barf(auej.JOINED), conversationIdType, true, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ao(List list, final ConversationIdType conversationIdType) {
        final ekgp ekgpVarAL = aL(list);
        return ((Boolean) this.g.c("ConversationDatabaseOperationsImpl#addParticipantsToConversation", new ejxr() { // from class: bamd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Map map = ekgpVarAL;
                for (ParticipantsTable.BindData bindData : map.keySet()) {
                    ConversationIdType conversationIdType2 = conversationIdType;
                    bapj bapjVar = this.a;
                    if (!bapjVar.aa(Optional.empty(), bindData, (barg) map.get(bindData), conversationIdType2, false, false)) {
                        return false;
                    }
                }
                return true;
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean ap(final Optional optional, List list, final ConversationIdType conversationIdType, final boolean z) {
        final ekgp ekgpVarAL = aL(list);
        return ((Boolean) this.g.c("ConversationDatabaseOperationsImpl#addParticipantsToConversation", new ejxr() { // from class: bamm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                ekgp ekgpVar = ekgpVarAL;
                ekqg ekqgVarListIterator = ekgpVar.keySet().listIterator();
                while (ekqgVarListIterator.hasNext()) {
                    boolean z2 = z;
                    ConversationIdType conversationIdType2 = conversationIdType;
                    Optional optional2 = optional;
                    bapj bapjVar = this.a;
                    ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) ekqgVarListIterator.next();
                    if (!bapjVar.aa(optional2, bindData, (barg) Optional.ofNullable((barg) ekgpVar.get(bindData)).orElse(new barf(auej.JOINED)), conversationIdType2, false, z2)) {
                        return false;
                    }
                }
                return true;
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.bakt
    public final ConversationIdType aq(final long j, final bvdk bvdkVar, final List list, final int i, final String str, final long j2) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#createConversationId");
        try {
            final SelfIdentityId selfIdentityIdF = ((bbdl) this.c.b()).d().f();
            ConversationIdType conversationIdType = (ConversationIdType) this.g.c("ConversationDatabaseOperationsImpl#createConversationIdTransaction", new ejxr() { // from class: band
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Type inference failed for: r0v2, types: [fcsu, java.lang.Object] */
                @Override // defpackage.ejxr
                public final Object get() {
                    final bapj bapjVar = this.a;
                    final List list2 = list;
                    if (list2.isEmpty()) {
                        bapj.a.r("Creating conversation with empty list; using unknown sender.");
                        fcsu fcsuVar = bapjVar.h;
                        brvp brvpVarA = bbbe.a("ʼUNKNOWN_SENDER!ʼ");
                        ((bbca) fcsuVar.b()).j(brvpVarA);
                        list2.add(brvpVarA.a());
                    }
                    final long j3 = j2;
                    final String str2 = str;
                    final int i2 = i;
                    final bvdk bvdkVar2 = bvdkVar;
                    final SelfIdentityId selfIdentityId = selfIdentityIdF;
                    final long j4 = j;
                    Optional optional = bapjVar.d;
                    optional.isPresent();
                    ((cqdn) optional.get().b()).g();
                    return (ConversationIdType) bapjVar.g.c("ConversationDatabaseOperationsImpl#createConversation", new ejxr() { // from class: bamy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            bapj bapjVar2 = bapjVar;
                            List<ParticipantsTable.BindData> list3 = list2;
                            int iAu = bapjVar2.au(0, false, list3.size());
                            boolean zC = false;
                            for (ParticipantsTable.BindData bindData : list3) {
                                if (iAu != 2) {
                                    cqaz.k(true ^ bbdl.k(bindData));
                                }
                                zC |= bbbe.c(bindData);
                            }
                            long j5 = j3;
                            String str3 = str2;
                            bvdk bvdkVar3 = bvdkVar2;
                            int i3 = i2;
                            SelfIdentityId selfIdentityId2 = selfIdentityId;
                            long j6 = j4;
                            String[] strArr = botm.a;
                            bojm bojmVar = new bojm();
                            bojmVar.as(cnqj.b(j6));
                            bojmVar.au(0L);
                            bojmVar.k(((SelfIdentityIdImpl) selfIdentityId2).a);
                            bojmVar.Y(bapj.av(list3, iAu));
                            bojmVar.C(zC);
                            bojmVar.av(i3);
                            bojmVar.c(bvdkVar3);
                            bojmVar.S(true);
                            bojmVar.U(true);
                            bojmVar.T(null);
                            bojmVar.aa(str3);
                            bojmVar.i(iAu);
                            bojmVar.E(0);
                            bojmVar.aw(false);
                            if (j5 != -1) {
                                if (cqbe.c() || ((Boolean) ccze.Z.e()).booleanValue()) {
                                    ejwl.l(bapjVar2.q(j5).b());
                                }
                                bojmVar.am(j5);
                            }
                            bapjVar2.aB(bojmVar, list3, iAu);
                            final bojh bojhVarA = bojmVar.a();
                            final dqsy dqsyVarF = botm.f();
                            ConversationIdType conversationIdType2 = new ConversationIdType(dqru.b(botm.f(), "conversations", bojhVarA, new Function() { // from class: bojc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return Long.valueOf(dqsyVarF.O("conversations", (dqst) obj));
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }, new Consumer() { // from class: boja
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj) {
                                    bojhVarA.aj((Long) obj);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            }));
                            if (conversationIdType2.b()) {
                                bapj.a.n("failed to insert conversation into table.");
                                throw new IllegalStateException("unable to insert Conversation got -1 ".concat(String.valueOf(bojhVarA.toString())));
                            }
                            bapjVar2.ao(list3, conversationIdType2);
                            bapjVar2.V(conversationIdType2, null, iAu, true);
                            bapjVar2.aI(conversationIdType2);
                            final awch awchVarA = ((awci) bapjVar2.p.b()).a();
                            ekrw ekrwVarH = bapj.b.h();
                            ekrwVarH.X(eksq.a, "BugleDataModel");
                            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "createConversation", 850, "ConversationDatabaseOperationsImpl.java");
                            Stream map = Collection.EL.stream(list3).map(new Function() { // from class: bape
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return String.valueOf(((ParticipantsTable.BindData) obj).R());
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            int i4 = ekgb.d;
                            Collector collector = ekcv.a;
                            ekrdVar.I("ConversationDatabaseOperationsImp: created id=%s with participantIds=%s and destinations=%s", conversationIdType2, map.collect(collector), Collection.EL.stream(list3).map(new baoy()).map(new Function() { // from class: bapf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return ((avog) awchVarA.a((String) obj)).a;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).collect(collector));
                            ((bakq) bapjVar2.o.b()).a(conversationIdType2, ajsm.a);
                            return conversationIdType2;
                        }
                    });
                }
            });
            eieuVarK.close();
            return conversationIdType;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ConversationIdType ar(long j, bvdk bvdkVar, List list) {
        return as(cmol.a, j, bvdkVar, list, -1L).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final baqv as(final cmmp cmmpVar, final long j, final bvdk bvdkVar, final List list, final long j2) {
        cqaz.h();
        return (baqv) dqru.g(botm.f(), "getOrCreateConversationWithResult", new dqsh(new ejxr() { // from class: bana
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return baqv.c(this.a.o(cmmpVar, j));
            }
        }), new dqsf(new Function() { // from class: banb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(((baqv) obj).a().b());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }), new dqsg(new Function() { // from class: banc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return baqv.d(this.a.aq(j, bvdkVar, list, 0, null, j2));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final boolean at(List list, final ConversationIdType conversationIdType) {
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong(((bbca) this.h.b()).i((ParticipantsTable.BindData) it.next()))));
        }
        String[] strArr = bocg.a;
        bobu bobuVar = new bobu();
        bobuVar.f("removeParticipantsFromConversation");
        bobuVar.a(new Function() { // from class: bakz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bocf bocfVar = (bocf) obj;
                bocfVar.d(arrayList);
                bocfVar.b(conversationIdType);
                return bocfVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        boolean z = bobuVar.d() > 0;
        String[] strArr2 = boiv.a;
        boil boilVar = new boil();
        boilVar.f("removeParticipantsFromConversation");
        boilVar.c(new Function() { // from class: bala
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                boiu boiuVar = (boiu) obj;
                boiuVar.f(arrayList);
                boiuVar.b(conversationIdType);
                return boiuVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return z | (boilVar.d() > 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int au(int i, boolean z, int i2) {
        if (((aqbh) this.B.b()).a() && i == 9) {
            return 0;
        }
        if (i != 0 || z) {
            return 2;
        }
        return i2 > 1 ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v13, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final Uri aw(List list) {
        bbfo bbfoVarA = ((bbfq) this.n.b()).a(ekgb.n(list));
        final axjf axjfVar = (axjf) this.x.b();
        ekgb ekgbVar = bbfoVarA.b;
        if (ekgbVar.isEmpty()) {
            ekgbVar = bbfoVarA.a;
        }
        ejwl.b(!ekgbVar.isEmpty(), "Participants must be provided.");
        if (ekgbVar.size() == 1) {
            return axjfVar.a((ParticipantsTable.BindData) ekgbVar.get(0));
        }
        return cpbr.p(axjfVar.a, (ekgb) Collection.EL.stream(ekgbVar).limit(4L).map(new Function() { // from class: axje
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return axjfVar.a((ParticipantsTable.BindData) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final ekgb ay(cmmp cmmpVar, final long j) {
        int i;
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getAllExistingConversations");
        try {
            ((cmmq) this.y.b()).a(cmmpVar);
            botb botbVarE = botm.e();
            botbVarE.A("getAllExistingConversations");
            botbVarE.i(new Function() { // from class: baog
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
                    botlVar.L(new cnqj(j));
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.g(new Function() { // from class: baoh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bopp) obj).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarG = botbVarE.b().g();
            if (!ekgbVarG.isEmpty() && (i = ((ekoe) ekgbVarG).c) != 1) {
                cqbd cqbdVarE = a.e();
                cqbdVarE.I("Unexpected cursor size:");
                cqbdVarE.G(i);
                cqbdVarE.s(new Throwable());
            }
            eieuVarK.close();
            return ekgbVarG;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb az(Optional optional, final ConversationIdType conversationIdType, Optional optional2) {
        ekgb ekgbVarAJ = aJ(conversationIdType);
        if (((Integer) optional2.orElseGet(new Supplier() { // from class: bang
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return Integer.valueOf(this.a.c(conversationIdType));
            }
        })).intValue() != 2) {
            return ekgbVarAJ;
        }
        if (optional.isPresent()) {
            final aubq aubqVar = (aubq) optional.get();
            Stream streamFilter = Collection.EL.stream(ekgbVarAJ).filter(new Predicate() { // from class: banr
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
                    return !aubqVar.d.equals(((ParticipantsTable.BindData) obj).T());
                }
            });
            int i = ekgb.d;
            return (ekgb) streamFilter.collect(ekcv.a);
        }
        cqbd cqbdVarE = a.e();
        cqbdVarE.I("Failed to remove self from the list of message recipients as selfParticipant is empty.");
        cqbdVarE.r();
        return ekgbVarAJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final int b(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationSourceType");
        try {
            ecem.b();
            bojh bojhVarR = r(conversationIdType);
            int iS = bojhVarR != null ? bojhVarR.s() : 0;
            eieuVarK.close();
            return iS;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final int c(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationType");
        try {
            bojh bojhVarR = r(conversationIdType);
            int iK = bojhVarR != null ? bojhVarR.k() : -1;
            eieuVarK.close();
            return iK;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final int d(ConversationIdType conversationIdType) {
        return aK(conversationIdType, false).h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final int e(List list, boolean z) {
        ecem.b();
        String[] strArr = botm.a;
        botl botlVar = new botl();
        botlVar.u(list);
        if (!z) {
            botlVar.z();
        }
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#updateMarkAsUnread");
        try {
            bote boteVar = new bote();
            boteVar.ap("updateMarkedAsUnread");
            boteVar.af(new botf(botlVar));
            int iIntValue = botm.g().intValue();
            int iIntValue2 = botm.g().intValue();
            if (iIntValue2 < 59220) {
                dqru.x("marked_as_unread", iIntValue2);
            }
            if (iIntValue >= 59220) {
                boteVar.a.put("marked_as_unread", Boolean.valueOf(z));
            }
            int iE = boteVar.b().e();
            eieuVarK.close();
            return iE;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final long f(ConversationIdType conversationIdType) {
        ecem.b();
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getCmsMostRecentIncomingReadMessageTimestampMs");
        try {
            bojh bojhVarR = r(conversationIdType);
            long jT = bojhVarR == null ? 0L : bojhVarR.t();
            eieuVarK.close();
            return jT;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final long g(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationRcsSession");
        try {
            cqaz.h();
            bojh bojhVarR = r(conversationIdType);
            long jV = bojhVarR != null ? bojhVarR.v() : -1L;
            eieuVarK.close();
            return jV;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final long h(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationSortTimestamp");
        try {
            bojh bojhVarR = r(conversationIdType);
            long jX = bojhVarR != null ? bojhVarR.x() : 0L;
            eieuVarK.close();
            return jX;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final SelfIdentityId i(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationSelfId");
        try {
            cqaz.h();
            bojh bojhVarR = r(conversationIdType);
            SelfIdentityId selfIdentityIdC = aofa.c(bojhVarR != null ? bojhVarR.T() : null);
            eieuVarK.close();
            return selfIdentityIdC;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final /* synthetic */ baqv j(bara baraVar) {
        return k(baraVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final baqv k(final bara baraVar, final boolean z) {
        return (baqv) this.g.c("ConversationDatabaseOperationsImpl#getOrCreateConversation", new ejxr() { // from class: bapg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                ConversationIdType conversationIdTypeA;
                boolean zBooleanValue = ((Boolean) avos.a.e()).booleanValue();
                final bapj bapjVar = this.a;
                final bara baraVar2 = baraVar;
                boolean z2 = z;
                if (zBooleanValue) {
                    if (z2) {
                        conversationIdTypeA = bapjVar.p(cmmo.f, ((bakf) baraVar2).a);
                    } else {
                        bakf bakfVar = (bakf) baraVar2;
                        if (!bakfVar.n) {
                            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                            fcsu fcsuVar = new fcsu() { // from class: bamt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fcsu
                                public final Object b() {
                                    atomicBoolean.set(true);
                                    return baraVar2;
                                }
                            };
                            Stream map = Collection.EL.stream(bakfVar.e).filter(new Predicate() { // from class: bamu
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
                                    return ((ParticipantsTable.BindData) obj).V() != null;
                                }
                            }).map(new Function() { // from class: bamw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return ((alrj) bapjVar.j.b()).t((ParticipantsTable.BindData) obj);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            int i = ekgb.d;
                            ConversationIdType conversationIdTypeC = ((avpc) bapjVar.k.b()).c((ekgb) map.collect(ekcv.a), fcsuVar).C();
                            bakc bakcVar = new bakc();
                            bakcVar.b(conversationIdTypeC);
                            bakcVar.c(atomicBoolean.get());
                            return bakcVar.a();
                        }
                        final cicq cicqVarW = cicr.w();
                        cicqVarW.q(true);
                        cicqVarW.p(false);
                        cicqVarW.w(emaf.UNKNOWN_TRIGGER_SOURCE);
                        cicqVarW.j(false);
                        cicqVarW.r(bakfVar.e);
                        bakfVar.o.ifPresent(new Consumer() { // from class: baow
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                cicqVarW.u((String) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        bakfVar.q.ifPresent(new Consumer() { // from class: baox
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                cicqVarW.y((String) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        bakfVar.p.ifPresent(new Consumer() { // from class: baoz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                cicqVarW.s((String) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        bakfVar.l.ifPresent(new Consumer() { // from class: bapa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                cicqVarW.n((String) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        cicqVarW.z(bakfVar.k);
                        conversationIdTypeA = ((awco) bapjVar.l.b()).a(cicqVarW.D());
                    }
                } else if (!z2) {
                    conversationIdTypeA = bakr.a(bapjVar, ((bakf) baraVar2).a);
                }
                return !conversationIdTypeA.b() ? baqv.c(conversationIdTypeA) : baqv.d(bapjVar.l(baraVar2));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ConversationIdType l(final bara baraVar) {
        ConversationIdType conversationIdType = (ConversationIdType) this.g.c("ConversationDatabaseOperationsImpl#createConversation", new ejxr() { // from class: ball
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r17v0, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejxr
            public final Object get() {
                Optional optionalI;
                final bapj bapjVar = this.a;
                final bara baraVar2 = baraVar;
                SelfIdentityId selfIdentityId = (SelfIdentityId) baraVar2.q().orElseGet(new Supplier() { // from class: baon
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        ekrw ekrwVarJ = bapj.b.j();
                        ekrwVarJ.X(eksq.a, "BugleDataModel");
                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "createConversation", 904, "ConversationDatabaseOperationsImpl.java")).q("selfId is not provided, fallback on default.");
                        return ((bbdl) bapjVar.c.b()).d().f();
                    }
                });
                ekgb ekgbVarG = baraVar2.g();
                if (ekgbVarG.isEmpty()) {
                    bapj.a.r("Creating conversation with empty list; using unknown sender.");
                    fcsu fcsuVar = bapjVar.h;
                    brvp brvpVarA = bbbe.a("ʼUNKNOWN_SENDER!ʼ");
                    ((bbca) fcsuVar.b()).j(brvpVarA);
                    ekgbVarG = ekgb.r(brvpVarA.a());
                }
                int iAu = bapjVar.au(baraVar2.a(), baraVar2.t(), baraVar2.g().size());
                Optional.empty();
                if (bvdi.d(iAu)) {
                    optionalI = baraVar2.i().or(new Supplier() { // from class: bald
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            Optional optionalFilter = baraVar2.p().filter(new Predicate() { // from class: baph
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
                                    String str = (String) obj;
                                    if (!str.isEmpty()) {
                                        int length = str.length();
                                        int iCharCount = 0;
                                        while (iCharCount < length) {
                                            int iCodePointAt = str.codePointAt(iCharCount);
                                            if (!Character.isWhitespace(iCodePointAt)) {
                                                return true;
                                            }
                                            iCharCount += Character.charCount(iCodePointAt);
                                        }
                                    }
                                    return false;
                                }
                            });
                            final asqx asqxVar = (asqx) bapjVar.m.b();
                            asqxVar.getClass();
                            return optionalFilter.map(new Function() { // from class: baku
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return asqxVar.c((String) obj);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                        }
                    });
                    if (!baraVar2.s()) {
                        Optional map = optionalI.map(new Function() { // from class: bale
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((aubq) obj).d;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        boolean zS = baraVar2.s();
                        int iX = baraVar2.x();
                        if (!map.isEmpty()) {
                            if (bapj.aG(zS, iX)) {
                                bapjVar.aE(2);
                            } else if (bapj.aF(iX)) {
                                bapjVar.aE(6);
                            } else {
                                bapjVar.aE(1);
                            }
                            final String str = (String) map.get();
                            if (!Collection.EL.stream(ekgbVarG).anyMatch(new Predicate() { // from class: bali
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
                                    return str.equals(((ParticipantsTable.BindData) obj).T());
                                }
                            })) {
                                ekfw ekfwVar = new ekfw();
                                ekfwVar.j(ekgbVarG);
                                ekfwVar.h(bbbd.b((String) map.get()));
                                ekgbVarG = ekfwVar.g();
                            }
                        } else {
                            if (!bapj.aG(zS, iX) && !bapj.aF(iX)) {
                                bapjVar.aE(3);
                                throw new IllegalStateException("Self participant is not set.");
                            }
                            if (bapj.aG(zS, iX)) {
                                bapjVar.aE(4);
                                ekrw ekrwVarJ = bapj.b.j();
                                ekrwVarJ.X(eksq.a, "BugleDataModel");
                                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "addSelfParticipantToParticipantList", 1136, "ConversationDatabaseOperationsImpl.java")).q("Self participant is not being set when recovering from telephony.");
                            } else if (bapj.aF(iX)) {
                                bapjVar.aE(5);
                                ekrw ekrwVarJ2 = bapj.b.j();
                                ekrwVarJ2.X(eksq.a, "BugleDataModel");
                                ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "addSelfParticipantToParticipantList", 1140, "ConversationDatabaseOperationsImpl.java")).q("Self participant is not being set when recovering from CMS.");
                            }
                        }
                        ekgbVarG = ekgb.n(ekgbVarG);
                    }
                } else {
                    optionalI = baraVar2.i();
                }
                ekgb ekgbVarG2 = baraVar2.g();
                int size = ekgbVarG2.size();
                boolean zC = false;
                for (int i = 0; i < size; i++) {
                    ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) ekgbVarG2.get(i);
                    if (iAu != 2) {
                        ejwl.a(!bbdl.k(bindData));
                    }
                    zC = bbbe.c(bindData) | zC;
                }
                String[] strArr = botm.a;
                final bojm bojmVar = new bojm();
                bojmVar.as(baraVar2.f());
                bojmVar.au(0L);
                bojmVar.k(selfIdentityId.c());
                bojmVar.Y(bapj.av(ekgbVarG, iAu));
                bojmVar.C(zC);
                baraVar2.y();
                bojmVar.av(0);
                bojmVar.c(baraVar2.e());
                bojmVar.S(baraVar2.u());
                bojmVar.U(baraVar2.v());
                bojmVar.T((String) baraVar2.r().orElse(null));
                bojmVar.aa((String) baraVar2.k().orElse(null));
                bojmVar.i(iAu);
                bojmVar.am(baraVar2.b());
                bojmVar.E(baraVar2.a());
                bojmVar.aw(false);
                if (((aqnw) bapjVar.r.b()).a()) {
                    baraVar2.j().filter(new Predicate() { // from class: balp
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
                            return !((awjl) obj).equals(awjl.a);
                        }
                    }).ifPresent(new Consumer() { // from class: balu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            bojmVar.o((awjl) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                long jB = baraVar2.b();
                if (jB != -1) {
                    if (cqbe.c() || ((Boolean) ccze.Z.e()).booleanValue()) {
                        ejwl.l(bapjVar.q(jB).b());
                    }
                    bojmVar.am(jB);
                }
                if (baraVar2.t() && !baraVar2.s()) {
                    bojmVar.aj(Optional.of(bapjVar.i.f()));
                }
                if (baraVar2.t() || baraVar2.s()) {
                    baraVar2.o().ifPresent(new Consumer() { // from class: balv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            String str2 = (String) obj;
                            if (ejwk.c(str2)) {
                                return;
                            }
                            bojmVar.ai(str2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    baraVar2.l().ifPresent(new Consumer() { // from class: balw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            String str2 = (String) obj;
                            if (ejwk.c(str2)) {
                                return;
                            }
                            bojmVar.af(str2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    baraVar2.p().ifPresent(new Consumer() { // from class: balx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            String str2 = (String) obj;
                            if (ejwk.c(str2)) {
                                return;
                            }
                            bojmVar.ak(str2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                if (baraVar2.s()) {
                    bojmVar.g(cpyi.RESTORED_FROM_TELEPHONY);
                }
                if (((area) bapjVar.q.b()).a()) {
                    baraVar2.n().ifPresent(new Consumer() { // from class: baly
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            bojmVar.ah((Uri) obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                baraVar2.m().ifPresent(new Consumer() { // from class: balz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        bojmVar.ag((cigb) obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                bapjVar.aB(bojmVar, ekgbVarG, iAu);
                ConversationIdType conversationIdTypeD = bojmVar.a().D();
                bapjVar.ap(optionalI, ekgbVarG, conversationIdTypeD, baraVar2.s());
                bapjVar.V(conversationIdTypeD, (String) baraVar2.h().orElse(null), iAu, true);
                if (!baraVar2.s()) {
                    bapjVar.aI(conversationIdTypeD);
                }
                final awch awchVarA = ((awci) bapjVar.p.b()).a();
                ekrw ekrwVarH = bapj.b.h();
                ekrwVarH.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/data/conversation/ConversationDatabaseOperationsImpl", "createConversation", 1081, "ConversationDatabaseOperationsImpl.java");
                Stream map2 = Collection.EL.stream(ekgbVarG).map(new Function() { // from class: bama
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return String.valueOf(((ParticipantsTable.BindData) obj).R());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                Collector collector = ekcv.a;
                ekrdVar.I("ConversationDatabaseOperationsImpl: created id=%s with participantIds=%s and destinations=%s", conversationIdTypeD, map2.collect(collector), Collection.EL.stream(ekgbVarG).map(new baoy()).map(new Function() { // from class: bapi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((avog) awchVarA.a((String) obj)).a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(collector));
                return conversationIdTypeD;
            }
        });
        ((bakq) this.o.b()).a(conversationIdType, baraVar.c());
        return conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final /* synthetic */ ConversationIdType m(long j) {
        return o(cmol.a, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final /* synthetic */ ConversationIdType n(cnqj cnqjVar) {
        return bakr.a(this, cnqjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ConversationIdType o(cmmp cmmpVar, long j) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getExistingConversation");
        try {
            cqaz.h();
            ((cmmq) this.y.b()).a(cmmpVar);
            ConversationIdType conversationIdType = (ConversationIdType) Collection.EL.stream(ay(cmmpVar, j)).findFirst().orElse(barn.a);
            eieuVarK.close();
            return conversationIdType;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ConversationIdType p(cmmp cmmpVar, cnqj cnqjVar) {
        if (cnqjVar.d()) {
            return barn.a;
        }
        ((cmmq) this.y.b()).a(cmmpVar);
        return o(cmmpVar, cnqk.a(cnqjVar));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ConversationIdType q(final long j) {
        ConversationIdType conversationIdTypeH;
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getExistingRcsConversation");
        try {
            cqaz.h();
            cqaz.e(-1L, j);
            botb botbVarE = botm.e();
            botbVarE.A("getExistingRcsConversation");
            botbVarE.g(new Function() { // from class: bakw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bopp) obj).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.i(new Function() { // from class: bakx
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
                    botlVar.J(j);
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bopr boprVar = (bopr) botbVarE.b().p();
            try {
                if (boprVar.moveToFirst()) {
                    if (boprVar.getCount() != 1) {
                        cqbd cqbdVarE = a.e();
                        cqbdVarE.I("Unexpected cursor size:");
                        cqbdVarE.G(boprVar.getCount());
                        cqbdVarE.s(new Throwable());
                    }
                    conversationIdTypeH = boprVar.h();
                } else {
                    conversationIdTypeH = barn.a;
                }
                boprVar.close();
                eieuVarK.close();
                return conversationIdTypeH;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final bojh r(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getConversationDataFromConversationId");
        try {
            bojh bojhVar = (bojh) botm.j(conversationIdType, new Function() { // from class: baoa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return (bojh) obj;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            eieuVarK.close();
            return bojhVar;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final bvdk s(ConversationIdType conversationIdType) {
        return (bvdk) botm.j(conversationIdType, new Function() { // from class: banq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bojh) obj).G();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final cpyi t(ConversationIdType conversationIdType) {
        ecem.b();
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getCmsLifeCycleState");
        try {
            cpyi cpyiVar = (cpyi) botm.j(conversationIdType, new Function() { // from class: bant
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bojh) obj).O();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            eieuVarK.close();
            return cpyiVar;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb u() {
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getAllConversationIds");
        try {
            botb botbVarE = botm.e();
            botbVarE.A("getAllConversationIds");
            botbVarE.g(new Function() { // from class: baok
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bopp) obj).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarG = botbVarE.b().g();
            eieuVarK.close();
            return ekgbVarG;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final /* synthetic */ ekgb v(cnqj cnqjVar) {
        return w(cmol.a, cnqjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb w(cmmp cmmpVar, cnqj cnqjVar) {
        return ay(cmmpVar, cnqk.a(cnqjVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb x(final ConversationIdType conversationIdType) {
        String[] strArr = bgzx.a;
        bgzs bgzsVar = new bgzs(bgzx.a);
        bgzsVar.A("getRcsGroupJoinStatusOfParticipantsInConversation");
        bgzsVar.c(new Function() { // from class: bapc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bgzw bgzwVar = (bgzw) obj;
                bgzwVar.b(conversationIdType);
                return bgzwVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return bgzsVar.b().z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb y(final Optional optional, final ConversationIdType conversationIdType) {
        ecem.b();
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getRecipientsForConversation");
        try {
            ekgb ekgbVar = (ekgb) this.g.c("ConversationDatabaseOperationsImpl#getRecipientsForConversation", new ejxr() { // from class: banz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    return this.a.az(optional, conversationIdType, Optional.empty());
                }
            });
            eieuVarK.close();
            return ekgbVar;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakt
    public final ekgb z(final Optional optional, final ConversationIdType conversationIdType, final int i) {
        ecem.b();
        eieu eieuVarK = eiiy.k("ConversationDatabaseOperationsImpl#getRecipientsForConversationWithCachedType");
        try {
            ekgb ekgbVar = (ekgb) this.g.c("ConversationDatabaseOperationsImpl#getRecipientsForConversation", new ejxr() { // from class: bamz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    return this.a.az(optional, conversationIdType, Optional.of(Integer.valueOf(i)));
                }
            });
            eieuVarK.close();
            return ekgbVar;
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
