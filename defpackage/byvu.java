package defpackage;

import android.content.Context;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.lang.Iterable$EL;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Map;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byvu {
    static final cczi a = cdag.e(cdag.b, "max_message_deletion_failure_retry_count", 10);
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate");
    private final appc A;
    public final cpsn c;
    public final bzwr d;
    public final eosc e;
    public final eosc f;
    public final dqsn g;
    public final aurx h;
    public final bxlc i;
    public final fcsu j;
    public final efwo k;
    public final cdys l;
    public final fcsu m;
    public final cogw n;
    public final cajh o;
    public final apom p;
    public final appk q;
    public final bzqk r;
    public final apoi s;
    public final apoy t;
    public final appt u;
    public final bzap v;
    public final appa w;
    public final aukz x;
    public final aqfm y;
    private final bywf z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byvu(cpsn cpsnVar, bzwr bzwrVar, eosc eoscVar, eosc eoscVar2, bywf bywfVar, aurx aurxVar, fcsu fcsuVar, bxlc bxlcVar, dqsn dqsnVar, cdys cdysVar, efwo efwoVar, fcsu fcsuVar2, cogw cogwVar, cajh cajhVar, apom apomVar, appk appkVar, bzqk bzqkVar, apoi apoiVar, apoy apoyVar, appt apptVar, appc appcVar, bzap bzapVar, appa appaVar, aukz aukzVar, aqfm aqfmVar) {
        this.c = cpsnVar;
        this.d = bzwrVar;
        this.e = eoscVar;
        this.f = eoscVar2;
        this.j = fcsuVar;
        this.i = bxlcVar;
        this.g = dqsnVar;
        this.z = bywfVar;
        this.h = aurxVar;
        this.l = cdysVar;
        this.k = efwoVar;
        this.m = fcsuVar2;
        this.n = cogwVar;
        this.o = cajhVar;
        this.p = apomVar;
        this.q = appkVar;
        this.r = bzqkVar;
        this.s = apoiVar;
        this.t = apoyVar;
        this.u = apptVar;
        this.A = appcVar;
        this.v = bzapVar;
        this.w = appaVar;
        this.x = aukzVar;
        this.y = aqfmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void k(Map map, Map map2, Map map3, int i, int i2, Map map4, long j) {
        for (Map.Entry entry : map3.entrySet()) {
            String str = (String) entry.getKey();
            map4.put(str, new byfw(Optional.ofNullable((MessagesTable.BindData) entry.getValue()), true, i2, i, j));
            map.remove(str);
            if (map2 != null) {
                map2.remove(str);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v12, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r14v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static final bypb l(final MessagesTable.BindData bindData, ekgb ekgbVar, long j) {
        Optional optionalOfNullable;
        ecem.b();
        Optional optionalE = bzzd.e(ekgbVar);
        if (bindData.m() == 2) {
            String strU = bindData.U();
            strU.getClass();
            ekgp ekgpVarD = bzzd.d(ekgp.l(strU, bindData));
            if (ekgpVarD.isEmpty()) {
                optionalOfNullable = Optional.empty();
            } else {
                String strU2 = bindData.U();
                strU2.getClass();
                optionalOfNullable = Optional.ofNullable((MessagesTable.BindData) ekgpVarD.get(strU2));
            }
        } else if (optionalE.isPresent()) {
            final String strL = ((PartsTable.BindData) optionalE.get()).L();
            if (strL == null) {
                throw new bzyz(String.format("XMS text part does not have a text for cms id = %s", bindData.U()));
            }
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("findDuplicationWithText");
            brdrVarD.h(new Function() { // from class: bzxb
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
                    cqce cqceVar = bzzd.a;
                    brecVar.m(bindData.D());
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.h(bzzd.i(bindData));
            brdrVarD.h(new Function() { // from class: bzxc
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
                    cqce cqceVar = bzzd.a;
                    brecVar.b(new Function() { // from class: bzyt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            brec brecVar2 = (brec) obj2;
                            cqce cqceVar2 = bzzd.a;
                            brecVar2.i(cpyi.UNKNOWN);
                            return brecVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: bzyu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            brec brecVar2 = (brec) obj2;
                            cqce cqceVar2 = bzzd.a;
                            brecVar2.i(cpyi.RESTORED_FROM_TELEPHONY);
                            return brecVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsje bsjeVarC = PartsTable.c();
            bsjeVarC.h(new Function() { // from class: bzxe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bsjl bsjlVar = (bsjl) obj;
                    cqce cqceVar = bzzd.a;
                    bsjlVar.ap(new dqpj("parts.text", 1, strL));
                    return bsjlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.E(dqts.i(bsjeVarC.b(), PartsTable.d.b, MessagesTable.c.a).g());
            ekgb ekgbVarZ = brdrVarD.b().z();
            if (ekgbVarZ.isEmpty()) {
                cqbd cqbdVarC = bzzd.a.c();
                cqbdVarC.I("Found no duplicate messages with matching text");
                cqbdVarC.r();
                optionalOfNullable = Optional.empty();
            } else {
                if (ekgbVarZ.size() > 1) {
                    cqbd cqbdVarC2 = bzzd.a.c();
                    cqbdVarC2.I("Found multiple duplicate messages with matching text");
                    cqbdVarC2.A("conversation id", bindData.D());
                    cqbdVarC2.z("timestamp", bindData.w());
                    cqbdVarC2.r();
                }
                MessagesTable.BindData bindData2 = (MessagesTable.BindData) ekgbVarZ.get(0);
                cqbd cqbdVarC3 = bzzd.a.c();
                cqbdVarC3.I("Found duplicate message in Bugle Db with matching text");
                cqbdVarC3.A("message id", bindData2.E());
                cqbdVarC3.A("conversation id", bindData2.D());
                cqbdVarC3.z("timestamp", bindData2.w());
                cqbdVarC3.r();
                optionalOfNullable = Optional.ofNullable(bindData2);
            }
        } else {
            long jCount = Collection.EL.stream(ekgbVar).filter(new Predicate() { // from class: bzyx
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
                    cqce cqceVar = bzzd.a;
                    return le.f.contains(((PartsTable.BindData) obj).I());
                }
            }).count();
            bsgr bsgrVar = PartsTable.d;
            bsgs bsgsVar = bsgrVar.b;
            Integer numValueOf = Integer.valueOf(ekgbVar.size());
            bsgs bsgsVar2 = bsgrVar.f;
            dqxl dqxlVar = new dqxl("COUNT($V{p})=$V AND SUM(CASE WHEN $V{p} IS NULL THEN 1 WHEN $V{p} IN ($R) THEN 1 ELSE 0 END) = $V", new Object[]{bsgsVar, numValueOf, bsgsVar2, bsgsVar2, Collection.EL.stream(le.f).map(new bzwt()).collect(Collectors.joining(",")), Long.valueOf(jCount)});
            brdr brdrVarD2 = MessagesTable.d();
            brdrVarD2.A("findDuplicationForMedia");
            brao braoVar = MessagesTable.c.a;
            brdrVarD2.w(braoVar);
            brdrVarD2.x(dqxlVar);
            bsje bsjeVarC2 = PartsTable.c();
            bsjeVarC2.c(bsgsVar);
            dqtr dqtrVarI = dqts.i(bsjeVarC2.b(), bsgsVar, braoVar);
            ((dqos) dqtrVarI).e = "p";
            brdrVarD2.H(dqtrVarI.g());
            brdrVarD2.h(new Function() { // from class: bzwu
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
                    cqce cqceVar = bzzd.a;
                    brecVar.m(bindData.D());
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD2.h(bzzd.i(bindData));
            brdrVarD2.h(new Function() { // from class: bzwv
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
                    cqce cqceVar = bzzd.a;
                    brecVar.b(new Function() { // from class: bzxv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            brec brecVar2 = (brec) obj2;
                            cqce cqceVar2 = bzzd.a;
                            brecVar2.i(cpyi.UNKNOWN);
                            return brecVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: bzxw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            brec brecVar2 = (brec) obj2;
                            cqce cqceVar2 = bzzd.a;
                            brecVar2.i(cpyi.RESTORED_FROM_TELEPHONY);
                            return brecVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb ekgbVarZ2 = brdrVarD2.b().z();
            if (ekgbVarZ2.isEmpty()) {
                optionalOfNullable = Optional.empty();
            } else {
                MessagesTable.BindData bindData3 = (MessagesTable.BindData) ekgbVarZ2.get(0);
                cqbd cqbdVarC4 = bzzd.a.c();
                cqbdVarC4.I("Found duplicate textless message in Bugle Db");
                cqbdVarC4.A("message id", bindData3.E());
                cqbdVarC4.A("conversation id", bindData3.D());
                cqbdVarC4.z("timestamp", bindData3.w());
                cqbdVarC4.y("parts count", ekgbVar.size());
                cqbdVarC4.z("media parts count", ekgbVar.size() - jCount);
                cqbdVarC4.r();
                optionalOfNullable = Optional.ofNullable(bindData3);
            }
        }
        Optional optional = optionalOfNullable;
        return optional.isPresent() ? new byfw(optional, true, 5, 6, j) : bypb.f(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final int i, final MessageIdType messageIdType) {
        return (eiju) MessagesTable.h(messageIdType, new Function() { // from class: byvg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int iIntValue = ((Integer) byvu.a.e()).intValue();
                final int i2 = i;
                if (i2 <= iIntValue) {
                    final MessageIdType messageIdType2 = messageIdType;
                    final byvu byvuVar = this.a;
                    return (byvuVar.q.a() ? byvuVar.l.b(messageIdType2, cdyt.DUPLICATE_MESSAGE_RESTORE_DELETION) : byvuVar.l.a(messageIdType2)).i(new eooz() { // from class: byth
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            cbcw cbcwVar = (cbcw) obj2;
                            Bundle bundleA = cbcwVar.a();
                            if ((bundleA == null || bundleA.getInt("delete_count") == 1) && !cbcwVar.equals(cbcw.k())) {
                                return eijx.e(true);
                            }
                            MessageIdType messageIdType3 = messageIdType2;
                            int i3 = i2;
                            byvu byvuVar2 = byvuVar;
                            ekrw ekrwVarJ = byvu.b.j();
                            ekrwVarJ.X(eksq.a, "BugleCms");
                            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteLocalMessage", 1427, "CmsMessageObjectConsumerDelegate.java")).q("Delete duplicate message failed, will try to retry again");
                            return byvuVar2.a(i3 + 1, messageIdType3);
                        }
                    }, byvuVar.e);
                }
                ekrw ekrwVarJ = byvu.b.j();
                ekrwVarJ.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteLocalMessage", 1406, "CmsMessageObjectConsumerDelegate.java")).r("Delete message failed after retried %d times", i2);
                return eijx.e(false);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Supplier() { // from class: byvh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                ekrg ekrgVar = byvu.b;
                return eijx.e(true);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final eiju b(final MessageIdType messageIdType, final MessagesTable.BindData bindData, final List list, final epjf epjfVar, final String str, final boolean z) {
        eiju eijuVarH;
        eieu eieuVarK = eiiy.k("CmsMessageObjectConsumerDelegate#deleteLocalMessageAndInsertCmsMessage");
        try {
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("deleteLocalMessageAndInsertCmsMessage");
            brdrVarD.h(new Function() { // from class: byvp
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
                    ekrg ekrgVar = byvu.b;
                    brecVar.m(bindData.D());
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            if (brdrVarD.b().h() == 1) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "reinsertThenDelete", 1382, "CmsMessageObjectConsumerDelegate.java")).q("This is the only message in Conversation, we do insert-then-delete");
                h(bindData, list, epjfVar, str, z);
                eijuVarH = a(0, messageIdType).h(new ejvr() { // from class: bytg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ekrg ekrgVar = byvu.b;
                        if (((Boolean) obj).booleanValue()) {
                            return null;
                        }
                        ekrw ekrwVarJ2 = byvu.b.j();
                        ekrwVarJ2.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "reinsertThenDelete", 1390, "CmsMessageObjectConsumerDelegate.java")).q("Delete duplicate message failed after insert, will not retry");
                        throw new byvx(cpyz.NO_RETRY);
                    }
                }, this.f);
                eieuVarK.b(eijuVarH);
            } else {
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteThenReinsert", 1357, "CmsMessageObjectConsumerDelegate.java")).t("Removing and re-adding message msgid=%s", messageIdType);
                eijuVarH = a(0, messageIdType).h(new ejvr() { // from class: bytv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        if (!((Boolean) obj).booleanValue()) {
                            ekrw ekrwVarJ2 = byvu.b.j();
                            ekrwVarJ2.X(eksq.a, "BugleCms");
                            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteThenReinsert", 1368, "CmsMessageObjectConsumerDelegate.java")).q("Delete duplicate message failed before insert, will not retry");
                            throw new byvy(cpyz.NO_RETRY);
                        }
                        boolean z2 = z;
                        String str2 = str;
                        epjf epjfVar2 = epjfVar;
                        List list2 = list;
                        MessagesTable.BindData bindData2 = bindData;
                        MessageIdType messageIdType2 = messageIdType;
                        byvu byvuVar = this.a;
                        ekrg ekrgVar = byvu.b;
                        ekrw ekrwVarH2 = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH2.X(ekrzVar, "BugleCms");
                        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteThenReinsert", 1362, "CmsMessageObjectConsumerDelegate.java")).t("Removed message, re-adding msgid=%s", messageIdType2);
                        byvuVar.h(bindData2, list2, epjfVar2, str2, z2);
                        ekrw ekrwVarH3 = ekrgVar.h();
                        ekrwVarH3.X(ekrzVar, "BugleCms");
                        ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteThenReinsert", 1365, "CmsMessageObjectConsumerDelegate.java")).t("Re-added message msgid=%s", messageIdType2);
                        return null;
                    }
                }, this.e);
                eieuVarK.b(eijuVarH);
            }
            eieuVarK.close();
            return eijuVarH;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c(final eqnd eqndVar, final boolean z, final boolean z2) throws Throwable {
        eiju eijuVarD;
        if (this.t.a() && z) {
            evvp evvpVar = eqndVar.o;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            if (!evvpVar.equals(evxc.c)) {
                MessagesTable.BindData bindDataA = MessagesTable.a(eqndVar.c);
                eijuVarD = (bindDataA != null ? this.l.a(bindDataA.E()).h(new ejvr() { // from class: byvm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ekrg ekrgVar = byvu.b;
                        return null;
                    }
                }, eoqg.a) : eijx.e(null)).f(RuntimeException.class, new eooz() { // from class: byuh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        RuntimeException runtimeException = (RuntimeException) obj;
                        ekrw ekrwVarJ = byvu.b.j();
                        ekrwVarJ.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(runtimeException)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "executeRestoreCmsItemDataWithoutZeroKeyResolution", 260, "CmsMessageObjectConsumerDelegate.java")).t("Failed to delete message when delete_time was present cms item %s", eqndVar.c);
                        return eijx.d(runtimeException);
                    }
                }, eoqg.a);
            }
        } else {
            try {
                eijuVarD = this.h.q().i(new eooz() { // from class: byus
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        final byvu byvuVar = this.a;
                        final eqnd eqndVar2 = eqndVar;
                        final boolean z3 = z;
                        final boolean z4 = z2;
                        Boolean bool = (Boolean) obj;
                        if (bool == null || !bool.booleanValue()) {
                            return byvuVar.d(byvuVar.c.a(eqndVar2), eqndVar2, z3, z4);
                        }
                        eieu eieuVarK = eiiy.k("CmsMessageObjectConsumerDelegate#SimCheck");
                        try {
                            cczv cczvVar = alvx.a;
                            eiju eijuVarH = ((Boolean) new alvn().get()).booleanValue() ? byvuVar.g().h(new ejvr() { // from class: bytd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    cpsn cpsnVar = byvuVar.c;
                                    Optional optional = (Optional) obj2;
                                    bbdl bbdlVar = (bbdl) cpsnVar.a.b();
                                    bbdlVar.getClass();
                                    cptv cptvVar = (cptv) cpsnVar.b.b();
                                    cptvVar.getClass();
                                    ains ainsVar = (ains) cpsnVar.c.b();
                                    ainsVar.getClass();
                                    apom apomVar = (apom) cpsnVar.d.b();
                                    apomVar.getClass();
                                    aqeg aqegVar = (aqeg) cpsnVar.e.b();
                                    aqegVar.getClass();
                                    aqfo aqfoVar = (aqfo) cpsnVar.f.b();
                                    aqfoVar.getClass();
                                    eqnd eqndVar3 = eqndVar2;
                                    eqndVar3.getClass();
                                    optional.getClass();
                                    return new cptg(bbdlVar, cptvVar, ainsVar, apomVar, aqegVar, aqfoVar, eqndVar3, "", optional);
                                }
                            }, eoqg.a) : byvuVar.f().h(new ejvr() { // from class: bytf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    cpsn cpsnVar = byvuVar.c;
                                    String str = (String) obj2;
                                    bbdl bbdlVar = (bbdl) cpsnVar.a.b();
                                    bbdlVar.getClass();
                                    cptv cptvVar = (cptv) cpsnVar.b.b();
                                    cptvVar.getClass();
                                    ains ainsVar = (ains) cpsnVar.c.b();
                                    ainsVar.getClass();
                                    apom apomVar = (apom) cpsnVar.d.b();
                                    apomVar.getClass();
                                    aqeg aqegVar = (aqeg) cpsnVar.e.b();
                                    aqegVar.getClass();
                                    aqfo aqfoVar = (aqfo) cpsnVar.f.b();
                                    aqfoVar.getClass();
                                    eqnd eqndVar3 = eqndVar2;
                                    eqndVar3.getClass();
                                    str.getClass();
                                    return new cptg(bbdlVar, cptvVar, ainsVar, apomVar, aqegVar, aqfoVar, eqndVar3, str, Optional.empty());
                                }
                            }, eoqg.a);
                            eieuVarK.close();
                            return eijuVarH.i(new eooz() { // from class: byuk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    return byvuVar.d((cpsm) obj2, eqndVar2, z3, z4);
                                }
                            }, byvuVar.e);
                        } catch (Throwable th) {
                            try {
                                eieuVarK.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                }, this.e);
            } catch (Exception unused) {
                eijuVarD = d(this.c.a(eqndVar), eqndVar, z, z2);
            }
        }
        if (!this.w.a()) {
            return eijuVarD;
        }
        eooz eoozVar = new eooz() { // from class: byut
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.v.b();
            }
        };
        eoqg eoqgVar = eoqg.a;
        return eijuVarD.i(eoozVar, eoqgVar).h(new ejvr() { // from class: byuu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekrg ekrgVar = byvu.b;
                return null;
            }
        }, eoqgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final eiju d(cpsm cpsmVar, final eqnd eqndVar, final boolean z, boolean z2) throws Throwable {
        apom apomVar = this.p;
        final MessagesTable.BindData bindDataA = cpsmVar.a();
        final List listC = cpsmVar.c();
        final epjf epjfVarB = (apomVar.a() && cpyl.a()) ? cpsmVar.b() : epjf.a;
        if (this.w.a() && cpsmVar.d()) {
            this.v.f(eqndVar.c);
        }
        final String str = eqndVar.c;
        final ekgb ekgbVarN = ekgb.n(listC);
        eieu eieuVarK = eiiy.k("CmsMessageObjectConsumerDelegate#deduplicateCmsMessageAsync");
        try {
            eiju eijuVarG = eijx.g(new Callable() { // from class: byto
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r2v55, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r7v16, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00e6 A[Catch: all -> 0x02e3, TryCatch #0 {all -> 0x02e3, blocks: (B:3:0x000a, B:6:0x0020, B:8:0x0034, B:10:0x0046, B:13:0x005c, B:15:0x0066, B:24:0x00d5, B:26:0x00dc, B:16:0x006b, B:18:0x008a, B:19:0x008f, B:21:0x0095, B:22:0x00aa, B:23:0x00d1, B:27:0x00e6, B:29:0x00f0, B:35:0x0125, B:37:0x012b, B:38:0x0135, B:31:0x00f6, B:33:0x0115, B:34:0x011a, B:39:0x013b, B:42:0x0147, B:47:0x0170, B:49:0x0176, B:51:0x018e, B:53:0x01a0, B:54:0x01a6, B:56:0x01b3, B:57:0x01b8, B:59:0x01d7, B:60:0x01dc, B:62:0x01e2, B:63:0x01f7, B:64:0x021d, B:66:0x0223, B:67:0x022e, B:71:0x023c, B:73:0x0242, B:75:0x0248, B:77:0x0251, B:80:0x0258, B:82:0x0277, B:89:0x02bc, B:91:0x02c3, B:92:0x02cc, B:83:0x027c, B:86:0x0284, B:87:0x0295, B:88:0x02b8, B:93:0x02d1, B:94:0x02d6, B:43:0x014c, B:45:0x0152, B:46:0x016c), top: B:104:0x000a }] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object call() {
                    Optional optionalOfNullable;
                    Object byfwVar;
                    basd basdVarI;
                    Optional optionalEmpty;
                    Optional optionalEmpty2;
                    Optional optionalEmpty3;
                    eieu eieuVarK2 = eiiy.k("CmsMessageObjectConsumerDelegate#deduplicateCmsMessageWithResult");
                    final MessagesTable.BindData bindData = bindDataA;
                    try {
                        long jA = this.a.n.a();
                        if (byed.g(bindData.s())) {
                            ejxr ejxrVar = cpyl.W;
                            if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                                if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue() && ((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue() && byed.g(bindData.s())) {
                                    brdr brdrVarD = MessagesTable.d();
                                    brdrVarD.A("findDuplicateTombstoneByMessagePersistenceId");
                                    brdrVarD.h(new Function() { // from class: bzxo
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
                                            cqce cqceVar = bzzd.a;
                                            brecVar.B(bindData.R());
                                            return brecVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    ekgb ekgbVarZ = brdrVarD.b().z();
                                    if (ekgbVarZ.isEmpty()) {
                                        optionalEmpty3 = Optional.empty();
                                    } else {
                                        if (ekgbVarZ.size() > 1) {
                                            cqbd cqbdVarB = bzzd.a.b();
                                            cqbdVarB.I("Found multiple duplicate tombstones with the same message persistence ID");
                                            cqbdVarB.A("message persistence ID", bindData.R());
                                            cqbdVarB.r();
                                        }
                                        cqbd cqbdVarC = bzzd.a.c();
                                        cqbdVarC.I("Found duplicate tombstone with the same message persistence ID");
                                        cqbdVarC.A("message ID", bindData.E());
                                        cqbdVarC.A("message persistence ID", bindData.R());
                                        cqbdVarC.r();
                                        optionalEmpty3 = Optional.ofNullable((MessagesTable.BindData) ekgbVarZ.get(0));
                                    }
                                } else {
                                    optionalEmpty3 = Optional.empty();
                                }
                                Optional optional = optionalEmpty3;
                                if (optional.isPresent()) {
                                    byfwVar = new byfw(optional, true, 7, 2, jA);
                                }
                            } else {
                                final int iS = bindData.s();
                                if (byed.g(iS)) {
                                    brdr brdrVarD2 = MessagesTable.d();
                                    brdrVarD2.A("findDuplicateTombstone");
                                    brdrVarD2.h(new Function() { // from class: bzws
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
                                            cqce cqceVar = bzzd.a;
                                            MessagesTable.BindData bindData2 = bindData;
                                            brecVar.P(bindData2.w());
                                            brecVar.m(bindData2.D());
                                            brecVar.ae(iS);
                                            return brecVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    ekgb ekgbVarZ2 = brdrVarD2.b().z();
                                    optionalEmpty2 = ekgbVarZ2.isEmpty() ? Optional.empty() : Optional.ofNullable((MessagesTable.BindData) ekgbVarZ2.get(0));
                                } else {
                                    optionalEmpty2 = Optional.empty();
                                }
                                Optional optional2 = optionalEmpty2;
                                byfwVar = optional2.isPresent() ? new byfw(optional2, true, 5, 2, jA) : bypb.f(jA);
                            }
                        } else {
                            String strU = bindData.U();
                            if (TextUtils.isEmpty(strU)) {
                                optionalOfNullable = Optional.empty();
                            } else {
                                MessagesTable.BindData bindDataA2 = MessagesTable.a(strU);
                                if (bindDataA2 != null) {
                                    cqbd cqbdVarC2 = bzzd.a.c();
                                    cqbdVarC2.I("Found duplicate message of same Cms_id");
                                    cqbdVarC2.A("message id", bindDataA2.E());
                                    cqbdVarC2.A("cms id", strU);
                                    cqbdVarC2.r();
                                }
                                optionalOfNullable = Optional.ofNullable(bindDataA2);
                            }
                            if (optionalOfNullable.isPresent()) {
                                byfwVar = new byfw(optionalOfNullable, true, 4, 3, jA);
                            } else {
                                Optional optionalEmpty4 = Optional.empty();
                                ejxr ejxrVar2 = cpyl.V;
                                if (((Boolean) ((cczi) ejxrVar2.get()).e()).booleanValue()) {
                                    if (((Boolean) ((cczi) ejxrVar2.get()).e()).booleanValue()) {
                                        ecem.b();
                                        final Optional optionalR = bindData.R();
                                        if (optionalR.isEmpty()) {
                                            optionalEmpty4 = Optional.empty();
                                        } else {
                                            brdr brdrVarD3 = MessagesTable.d();
                                            brdrVarD3.A("findDuplicateByMessagePersistenceId");
                                            brdrVarD3.h(new Function() { // from class: bzyg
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
                                                    cqce cqceVar = bzzd.a;
                                                    brecVar.B(optionalR);
                                                    return brecVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            ekgb ekgbVarZ3 = brdrVarD3.b().z();
                                            if (ekgbVarZ3.isEmpty()) {
                                                optionalEmpty4 = Optional.empty();
                                            } else {
                                                if (ekgbVarZ3.size() > 1) {
                                                    cqbd cqbdVarB2 = bzzd.a.b();
                                                    cqbdVarB2.I("Found multiple duplicate messages with the same message persistence ID");
                                                    cqbdVarB2.A("message persistence ID", optionalR.get());
                                                    cqbdVarB2.r();
                                                }
                                                MessagesTable.BindData bindData2 = (MessagesTable.BindData) ekgbVarZ3.get(0);
                                                cqbd cqbdVarC3 = bzzd.a.c();
                                                cqbdVarC3.I("Found duplicate message with the same message persistence ID");
                                                cqbdVarC3.A("message ID", bindData2.E());
                                                cqbdVarC3.A("message persistence ID", optionalR.get());
                                                cqbdVarC3.r();
                                                optionalEmpty4 = Optional.ofNullable(bindData2);
                                            }
                                        }
                                    } else {
                                        optionalEmpty4 = Optional.empty();
                                    }
                                }
                                if (optionalEmpty4.isPresent()) {
                                    byfwVar = new byfw(optionalEmpty4, true, 7, 4, jA);
                                } else {
                                    boolean zT = baui.t(bindData.m());
                                    ekgb ekgbVar = ekgbVarN;
                                    if (zT && (basdVarI = bindData.I()) != null && basdVarI.k()) {
                                        ecem.b();
                                        final basd basdVarI2 = bindData.I();
                                        if (basdVarI2 == null || basdVarI2.i()) {
                                            optionalEmpty = Optional.empty();
                                        } else {
                                            brdr brdrVarD4 = MessagesTable.d();
                                            brdrVarD4.A("findDuplicateByRcsId");
                                            brdrVarD4.h(new Function() { // from class: bzys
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
                                                    cqce cqceVar = bzzd.a;
                                                    brecVar.N(basdVarI2);
                                                    return brecVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            ekgb ekgbVarZ4 = brdrVarD4.b().z();
                                            if (ekgbVarZ4.isEmpty()) {
                                                optionalEmpty = Optional.empty();
                                            } else {
                                                if (ekgbVarZ4.size() > 1) {
                                                    cqbd cqbdVarC4 = bzzd.a.c();
                                                    cqbdVarC4.I("Found multiple duplicate messages of same rcs_id");
                                                    cqbdVarC4.A("rcs id", basdVarI2);
                                                    cqbdVarC4.r();
                                                }
                                                MessagesTable.BindData bindData3 = (MessagesTable.BindData) ekgbVarZ4.get(0);
                                                cqbd cqbdVarC5 = bzzd.a.c();
                                                cqbdVarC5.I("Found duplicate message of same rcs_id");
                                                cqbdVarC5.A("message id", bindData3.E());
                                                cqbdVarC5.A("rcs id", basdVarI2);
                                                cqbdVarC5.r();
                                                optionalEmpty = Optional.ofNullable(bindData3);
                                            }
                                        }
                                        Optional optional3 = optionalEmpty;
                                        byfwVar = optional3.isPresent() ? new byfw(optional3, true, 5, 5, jA) : byvu.l(bindData, ekgbVar, jA);
                                    } else {
                                        byfwVar = byvu.l(bindData, ekgbVar, jA);
                                    }
                                }
                            }
                        }
                        eieuVarK2.close();
                        return byfwVar;
                    } catch (Throwable th) {
                        try {
                            eieuVarK2.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
            }, this.e);
            eieuVarK.b(eijuVarG);
            eieuVarK.close();
            eieu eieuVarK2 = eiiy.k("CmsMessageObjectConsumerDelegate#resolveDuplication");
            try {
                eieuVarK2.b(eijuVarG);
                try {
                    eooz eoozVar = new eooz() { // from class: bytp
                        /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, INVOKE] complete} */
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            final bypb bypbVar = (bypb) obj;
                            boolean zC = bypbVar.c();
                            final MessagesTable.BindData bindData = bindDataA;
                            final String str2 = str;
                            final byvu byvuVar = this.a;
                            if (!zC) {
                                byvuVar.j(bypbVar, bindData, str2, Optional.empty());
                                return eijx.e(bypbVar);
                            }
                            epjf epjfVar = epjfVarB;
                            ekgb ekgbVar = ekgbVarN;
                            int iD = bypbVar.d() - 1;
                            if (iD == 1) {
                                return byvuVar.d.a((MessagesTable.BindData) bypbVar.b().get(), bindData, ekgbVar, epjfVar).i(new eooz() { // from class: byti
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        bypb bypbVar2 = bypbVar;
                                        Optional optionalOf = Optional.of(((MessagesTable.BindData) bypbVar2.b().get()).E());
                                        byvuVar.j(bypbVar2, bindData, str2, optionalOf);
                                        return eijx.e(bypbVar2);
                                    }
                                }, byvuVar.e);
                            }
                            if (iD == 2) {
                                MessagesTable.BindData bindData2 = (MessagesTable.BindData) bypbVar.b().get();
                                eieu eieuVarK3 = eiiy.k("CmsMessageObjectConsumerDelegate#deduplicateByCmsIdAsync");
                                try {
                                    final MessageIdType messageIdTypeE = bindData2.E();
                                    ekrw ekrwVarH = byvu.b.h();
                                    ekrwVarH.X(eksq.a, "BugleCms");
                                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deduplicateByCmsIdAsync", 1801, "CmsMessageObjectConsumerDelegate.java")).D("Deduplicating message with message id: %s, cmsId: %s", messageIdTypeE, bindData.U());
                                    eiju eijuVarA = byvuVar.d.a(bindData2, bindData, ekgbVar, epjfVar);
                                    eieuVarK3.b(eijuVarA);
                                    eiju eijuVarH = eijuVarA.h(new ejvr() { // from class: byur
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            ekrg ekrgVar = byvu.b;
                                            return messageIdTypeE;
                                        }
                                    }, byvuVar.f);
                                    eieuVarK3.close();
                                    return eijuVarH.h(new ejvr() { // from class: bytj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            Optional optionalOf = Optional.of((MessageIdType) obj2);
                                            byvu byvuVar2 = byvuVar;
                                            bypb bypbVar2 = bypbVar;
                                            byvuVar2.j(bypbVar2, bindData, str2, optionalOf);
                                            return bypbVar2;
                                        }
                                    }, byvuVar.e);
                                } catch (Throwable th) {
                                    try {
                                        eieuVarK3.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            }
                            if (iD == 3) {
                                MessagesTable.BindData bindData3 = (MessagesTable.BindData) bypbVar.b().get();
                                eieu eieuVarK4 = eiiy.k("CmsMessageObjectConsumerDelegate#deduplicateByMessagePersistenceIdAsync");
                                try {
                                    final MessageIdType messageIdTypeE2 = bindData3.E();
                                    ekrw ekrwVarH2 = byvu.b.h();
                                    ekrwVarH2.X(eksq.a, "BugleCms");
                                    ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deduplicateByMessagePersistenceIdAsync", 1842, "CmsMessageObjectConsumerDelegate.java")).I("Deduplicating message with message id: %s, cmsId: %s, persistence ID: %s", messageIdTypeE2, bindData.U(), bindData.R());
                                    eiju eijuVarA2 = byvuVar.d.a(bindData3, bindData, ekgbVar, epjfVar);
                                    eieuVarK4.b(eijuVarA2);
                                    eiju eijuVarH2 = eijuVarA2.h(new ejvr() { // from class: bytc
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            ekrg ekrgVar = byvu.b;
                                            return messageIdTypeE2;
                                        }
                                    }, byvuVar.e);
                                    eieuVarK4.close();
                                    return eijuVarH2.h(new ejvr() { // from class: bytk
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            Optional optionalOf = Optional.of((MessageIdType) obj2);
                                            byvu byvuVar2 = byvuVar;
                                            bypb bypbVar2 = bypbVar;
                                            byvuVar2.j(bypbVar2, bindData, str2, optionalOf);
                                            return bypbVar2;
                                        }
                                    }, byvuVar.e);
                                } catch (Throwable th3) {
                                    try {
                                        eieuVarK4.close();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                    throw th3;
                                }
                            }
                            if (iD == 4) {
                                MessagesTable.BindData bindData4 = (MessagesTable.BindData) bypbVar.b().get();
                                eieu eieuVarK5 = eiiy.k("CmsMessageObjectConsumerDelegate#deduplicateByRcsIdAsync");
                                try {
                                    final MessageIdType messageIdTypeE3 = bindData4.E();
                                    ekrw ekrwVarH3 = byvu.b.h();
                                    ekrwVarH3.X(eksq.a, "BugleCms");
                                    ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deduplicateByRcsIdAsync", 1821, "CmsMessageObjectConsumerDelegate.java")).I("Deduplicating RCS message with message id: %s, cmsId: %s, rcsId: %s", messageIdTypeE3, bindData.U(), bindData.I());
                                    eiju eijuVarA3 = byvuVar.d.a(bindData4, bindData, ekgbVar, epjfVar);
                                    eieuVarK5.b(eijuVarA3);
                                    eiju eijuVarH3 = eijuVarA3.h(new ejvr() { // from class: bytu
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            ekrg ekrgVar = byvu.b;
                                            return messageIdTypeE3;
                                        }
                                    }, byvuVar.e);
                                    eieuVarK5.close();
                                    return eijuVarH3.h(new ejvr() { // from class: bytm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            Optional optionalOf = Optional.of((MessageIdType) obj2);
                                            byvu byvuVar2 = byvuVar;
                                            bypb bypbVar2 = bypbVar;
                                            byvuVar2.j(bypbVar2, bindData, str2, optionalOf);
                                            return bypbVar2;
                                        }
                                    }, byvuVar.e);
                                } catch (Throwable th5) {
                                    try {
                                        eieuVarK5.close();
                                    } catch (Throwable th6) {
                                        th5.addSuppressed(th6);
                                    }
                                    throw th5;
                                }
                            }
                            if (iD != 5) {
                                byvuVar.j(bypbVar, bindData, str2, Optional.empty());
                                return eijx.e(bypbVar);
                            }
                            MessagesTable.BindData bindData5 = (MessagesTable.BindData) bypbVar.b().get();
                            eieu eieuVarK6 = eiiy.k("CmsMessageObjectConsumerDelegate#deduplicateForXmsAsync");
                            try {
                                final MessageIdType messageIdTypeE4 = bindData5.E();
                                ekrw ekrwVarH4 = byvu.b.h();
                                ekrwVarH4.X(eksq.a, "BugleCms");
                                ((ekrd) ((ekrd) ekrwVarH4).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deduplicateForXmsAsync", 1881, "CmsMessageObjectConsumerDelegate.java")).D("Deduplicating XMS message with message id: %s, cmsId: %s", messageIdTypeE4, bindData.U());
                                eiju eijuVarA4 = byvuVar.d.a(bindData5, bindData, ekgbVar, epjfVar);
                                eieuVarK6.b(eijuVarA4);
                                eiju eijuVarH4 = eijuVarA4.h(new ejvr() { // from class: byuv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        ekrg ekrgVar = byvu.b;
                                        return messageIdTypeE4;
                                    }
                                }, byvuVar.e);
                                eieuVarK6.close();
                                return eijuVarH4.h(new ejvr() { // from class: bytn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        Optional optionalOf = Optional.of((MessageIdType) obj2);
                                        byvu byvuVar2 = byvuVar;
                                        bypb bypbVar2 = bypbVar;
                                        byvuVar2.j(bypbVar2, bindData, str2, optionalOf);
                                        return bypbVar2;
                                    }
                                }, byvuVar.e);
                            } catch (Throwable th7) {
                                try {
                                    eieuVarK6.close();
                                } catch (Throwable th8) {
                                    th7.addSuppressed(th8);
                                }
                                throw th7;
                            }
                        }
                    };
                    eosc eoscVar = this.e;
                    eiju eijuVarF = eijuVarG.i(eoozVar, eoscVar).h(new ejvr() { // from class: bytq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return Boolean.valueOf(((bypb) obj).c());
                        }
                    }, this.f).f(bzyy.class, new eooz() { // from class: bytr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            MessageIdType messageIdType = ((bzyy) obj).a;
                            MessagesTable.BindData bindData = bindDataA;
                            ekgb ekgbVar = ekgbVarN;
                            epjf epjfVar = epjfVarB;
                            String str2 = str;
                            byvu byvuVar = this.a;
                            return byvuVar.b(messageIdType, bindData, ekgbVar, epjfVar, str2, z).h(new ejvr() { // from class: byug
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ekrg ekrgVar = byvu.b;
                                    return true;
                                }
                            }, byvuVar.f);
                        }
                    }, eoscVar);
                    eieuVarK2.close();
                    eiju eijuVarH = eijuVarF.h(new ejvr() { // from class: byvd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            if (((Boolean) obj).booleanValue()) {
                                return null;
                            }
                            boolean z3 = z;
                            eqnd eqndVar2 = eqndVar;
                            epjf epjfVar = epjfVarB;
                            List list = listC;
                            this.a.h(bindDataA, list, epjfVar, eqndVar2.c, z3);
                            return null;
                        }
                    }, this.e);
                    boolean z3 = true;
                    boolean z4 = cpyl.a() && ((Boolean) ((cczi) cpyl.o.get()).e()).booleanValue() && !z2 && !this.A.a();
                    if (!cpyl.a()) {
                        z3 = z4;
                    } else if (!z4 || !z) {
                        z3 = false;
                    }
                    if (!z3) {
                        return eijuVarH;
                    }
                    eooz eoozVar2 = new eooz() { // from class: byvn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            return this.a.h.s();
                        }
                    };
                    eosc eoscVar2 = this.f;
                    return eijuVarH.i(eoozVar2, eoscVar2).i(new eooz() { // from class: byvo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            return ((Boolean) obj).booleanValue() ? this.a.h.u(1L) : eijx.e(null);
                        }
                    }, eoscVar2);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        eieuVarK2.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e(final String str, final Optional optional, final ekgb ekgbVar, final Map map, final Map map2, final Map map3, final Map map4, final Map map5, final ekgi ekgiVar) {
        return eijx.h(new eooy() { // from class: byuf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                int i = ekgb.d;
                final ekfw ekfwVar = new ekfw();
                final byvu byvuVar = this.a;
                final ekgb ekgbVar2 = ekgbVar;
                final String str2 = str;
                final Optional optional2 = optional;
                final Map map6 = map;
                final Map map7 = map2;
                final Map map8 = map3;
                final Map map9 = map4;
                final Map map10 = map5;
                final ekgi ekgiVar2 = ekgiVar;
                ((Boolean) byvuVar.g.b(new ejxr() { // from class: bytb
                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:238:0x089c */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:329:0x0b85 */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:331:0x0b87 */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:352:0x0cbf */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:390:0x0dda */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:465:0x0ab0 */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:471:? */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:507:0x026b */
                    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:542:0x06ba */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    /* JADX DEBUG: Type inference failed for r0v26. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r0v75. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r13v34. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r17v16. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r17v23. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r5v18. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r9v40. Raw type applied. Possible types: E */
                    /* JADX DEBUG: Type inference failed for r9v53. Raw type applied. Possible types: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:363:0x0cfc A[Catch: all -> 0x0dda, TRY_LEAVE, TryCatch #25 {all -> 0x0dda, blocks: (B:383:0x0d90, B:384:0x0d98, B:386:0x0d9e, B:320:0x0b34, B:321:0x0b59, B:323:0x0b5f, B:325:0x0b65, B:327:0x0b6b, B:359:0x0ccc, B:360:0x0ce8, B:361:0x0cf6, B:363:0x0cfc, B:364:0x0d03, B:367:0x0d1c, B:369:0x0d2c, B:371:0x0d3a, B:373:0x0d7d, B:381:0x0d8b, B:380:0x0d88, B:382:0x0d8c, B:338:0x0b98, B:340:0x0bad, B:345:0x0be2, B:346:0x0c56, B:348:0x0c5c, B:349:0x0c75, B:372:0x0d40, B:377:0x0d83), top: B:465:0x0ab0, inners: #12, #16, #18 }] */
                    /* JADX WARN: Removed duplicated region for block: B:371:0x0d3a A[Catch: all -> 0x0dda, TRY_LEAVE, TryCatch #25 {all -> 0x0dda, blocks: (B:383:0x0d90, B:384:0x0d98, B:386:0x0d9e, B:320:0x0b34, B:321:0x0b59, B:323:0x0b5f, B:325:0x0b65, B:327:0x0b6b, B:359:0x0ccc, B:360:0x0ce8, B:361:0x0cf6, B:363:0x0cfc, B:364:0x0d03, B:367:0x0d1c, B:369:0x0d2c, B:371:0x0d3a, B:373:0x0d7d, B:381:0x0d8b, B:380:0x0d88, B:382:0x0d8c, B:338:0x0b98, B:340:0x0bad, B:345:0x0be2, B:346:0x0c56, B:348:0x0c5c, B:349:0x0c75, B:372:0x0d40, B:377:0x0d83), top: B:465:0x0ab0, inners: #12, #16, #18 }] */
                    /* JADX WARN: Removed duplicated region for block: B:386:0x0d9e A[Catch: all -> 0x0dda, LOOP:2: B:384:0x0d98->B:386:0x0d9e, LOOP_END, TRY_LEAVE, TryCatch #25 {all -> 0x0dda, blocks: (B:383:0x0d90, B:384:0x0d98, B:386:0x0d9e, B:320:0x0b34, B:321:0x0b59, B:323:0x0b5f, B:325:0x0b65, B:327:0x0b6b, B:359:0x0ccc, B:360:0x0ce8, B:361:0x0cf6, B:363:0x0cfc, B:364:0x0d03, B:367:0x0d1c, B:369:0x0d2c, B:371:0x0d3a, B:373:0x0d7d, B:381:0x0d8b, B:380:0x0d88, B:382:0x0d8c, B:338:0x0b98, B:340:0x0bad, B:345:0x0be2, B:346:0x0c56, B:348:0x0c5c, B:349:0x0c75, B:372:0x0d40, B:377:0x0d83), top: B:465:0x0ab0, inners: #12, #16, #18 }] */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x02a5  */
                    /* JADX WARN: Type inference failed for: r27v15, types: [eieu] */
                    /* JADX WARN: Type inference failed for: r27v26, types: [eieu] */
                    /* JADX WARN: Type inference failed for: r27v27 */
                    /* JADX WARN: Type inference failed for: r27v28 */
                    /* JADX WARN: Type inference failed for: r27v36 */
                    /* JADX WARN: Type inference failed for: r27v37 */
                    /* JADX WARN: Type inference failed for: r28v10 */
                    /* JADX WARN: Type inference failed for: r28v11 */
                    /* JADX WARN: Type inference failed for: r28v12 */
                    /* JADX WARN: Type inference failed for: r28v13 */
                    /* JADX WARN: Type inference failed for: r28v7 */
                    /* JADX WARN: Type inference failed for: r2v31, types: [bzwr] */
                    /* JADX WARN: Type inference failed for: r2v32 */
                    /* JADX WARN: Type inference failed for: r2v40 */
                    /* JADX WARN: Type inference failed for: r2v41 */
                    /* JADX WARN: Type inference failed for: r2v47 */
                    /* JADX WARN: Type inference failed for: r30v15 */
                    /* JADX WARN: Type inference failed for: r30v16 */
                    /* JADX WARN: Type inference failed for: r30v20 */
                    /* JADX WARN: Type inference failed for: r31v2 */
                    /* JADX WARN: Type inference failed for: r31v3, types: [boolean] */
                    /* JADX WARN: Type inference failed for: r31v7 */
                    /* JADX WARN: Type inference failed for: r32v0 */
                    /* JADX WARN: Type inference failed for: r32v10 */
                    /* JADX WARN: Type inference failed for: r32v12 */
                    /* JADX WARN: Type inference failed for: r32v13 */
                    /* JADX WARN: Type inference failed for: r32v2 */
                    /* JADX WARN: Type inference failed for: r32v4, types: [eieu] */
                    /* JADX WARN: Type inference failed for: r32v5 */
                    /* JADX WARN: Type inference failed for: r32v7 */
                    /* JADX WARN: Type inference failed for: r32v8 */
                    /* JADX WARN: Type inference failed for: r32v9 */
                    /* JADX WARN: Type inference failed for: r4v10 */
                    /* JADX WARN: Type inference failed for: r4v11 */
                    /* JADX WARN: Type inference failed for: r4v12 */
                    /* JADX WARN: Type inference failed for: r4v14 */
                    /* JADX WARN: Type inference failed for: r4v4, types: [ekfe, ekot] */
                    /* JADX WARN: Type inference failed for: r4v5, types: [ekot] */
                    /* JADX WARN: Type inference failed for: r4v6 */
                    @Override // defpackage.ejxr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object get() throws Throwable {
                        eieu eieuVar;
                        HashMap map11;
                        Map map12;
                        Map map13;
                        Map map14;
                        ejxr ejxrVar;
                        HashMap map15;
                        String str3;
                        ?? r32;
                        eieu eieuVar2;
                        Throwable th;
                        HashMap map16;
                        byvu byvuVar2;
                        HashMap map17;
                        HashMap map18;
                        String str4;
                        HashMap map19;
                        Object obj;
                        HashMap map20;
                        char c;
                        ekgp ekgpVarJ;
                        Integer numValueOf;
                        HashMap map21;
                        ekgp ekgpVarJ2;
                        ekgb ekgbVar3;
                        Object obj2;
                        bzzc bzzcVar;
                        Object obj3;
                        ekgp ekgpVarJ3;
                        int i2;
                        boolean z;
                        HashMap map22;
                        HashMap map23;
                        Object obj4;
                        HashMap map24;
                        final byvu byvuVar3;
                        HashMap map25;
                        int i3;
                        ?? r30;
                        ?? r31;
                        Throwable th2;
                        ?? r27;
                        Object obj5;
                        Exception exc;
                        Map map26;
                        HashMap map27;
                        boolean z2;
                        String str5;
                        ekhx ekhxVarG;
                        ekqh it;
                        ekgp ekgpVarB;
                        Map map28;
                        HashMap map29;
                        Object obj6;
                        Object obj7;
                        Map map30;
                        HashMap map31;
                        MatrixCursor matrixCursor;
                        ekhv ekhvVar;
                        final ArrayList arrayList;
                        HashMap map32;
                        ?? r28;
                        bzzn bzznVar;
                        Map map33;
                        ?? r272;
                        ekqg ekqgVarListIterator;
                        boolean z3;
                        boolean z4;
                        ekgp ekgpVarJ4;
                        ekgp ekgpVarB2;
                        ejxr ejxrVar2;
                        HashMap map34;
                        ekgp ekgpVarJ5;
                        Map map35;
                        final HashMap map36 = new HashMap();
                        final byvu byvuVar4 = byvuVar;
                        final Map map37 = map10;
                        eieu eieuVarK = eiiy.k("CmsMessageConsumer#populateCmsItemMaps");
                        final Map map38 = map7;
                        final ekgi ekgiVar3 = ekgiVar2;
                        final String str6 = str2;
                        final Optional optional3 = optional2;
                        final Map map39 = map6;
                        final Map map40 = map8;
                        final Map map41 = map9;
                        ekgb ekgbVar4 = ekgbVar2;
                        try {
                            Consumer consumer = new Consumer() { // from class: byvl
                                /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x0176, code lost:
                                
                                    if (r7.b != 3) goto L44;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:43:0x0178, code lost:
                                
                                    r5 = (defpackage.eplr) r7.c;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x017d, code lost:
                                
                                    r5 = defpackage.eplr.a;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x017f, code lost:
                                
                                    r5 = r5.d;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:46:0x0181, code lost:
                                
                                    if (r5 != null) goto L48;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x0184, code lost:
                                
                                    r10 = r5;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:49:0x0185, code lost:
                                
                                    r6 = defpackage.cptg.e(r10);
                                 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void z(Object obj8) {
                                    ekgi ekgiVar4 = ekgiVar3;
                                    Map map42 = map38;
                                    Map map43 = map36;
                                    Map map44 = map41;
                                    Map map45 = map40;
                                    Map map46 = map39;
                                    eqnd eqndVar = (eqnd) obj8;
                                    String str7 = str6;
                                    Optional optional4 = optional3;
                                    byvu byvuVar5 = byvuVar4;
                                    if (byvuVar5.t.a()) {
                                        evvp evvpVar = eqndVar.o;
                                        if (evvpVar == null) {
                                            evvpVar = evvp.a;
                                        }
                                        if (!evvpVar.equals(evxc.c)) {
                                            Map map47 = map37;
                                            ekhv ekhvVar2 = (ekhv) Map.EL.getOrDefault(map47, eqndVar.m, new ekhv());
                                            ekhvVar2.c(eqndVar.c);
                                            map47.put(eqndVar.m, ekhvVar2);
                                            return;
                                        }
                                    }
                                    eieu eieuVarK2 = eiiy.k("Populate map for item");
                                    try {
                                        cpsn cpsnVar = byvuVar5.c;
                                        bbdl bbdlVar = (bbdl) cpsnVar.a.b();
                                        bbdlVar.getClass();
                                        cptv cptvVar = (cptv) cpsnVar.b.b();
                                        cptvVar.getClass();
                                        ains ainsVar = (ains) cpsnVar.c.b();
                                        ainsVar.getClass();
                                        apom apomVar = (apom) cpsnVar.d.b();
                                        apomVar.getClass();
                                        aqeg aqegVar = (aqeg) cpsnVar.e.b();
                                        aqegVar.getClass();
                                        aqfo aqfoVar = (aqfo) cpsnVar.f.b();
                                        aqfoVar.getClass();
                                        eqndVar.getClass();
                                        str7.getClass();
                                        optional4.getClass();
                                        cptg cptgVar = new cptg(bbdlVar, cptvVar, ainsVar, apomVar, aqegVar, aqfoVar, eqndVar, str7, optional4);
                                        try {
                                            MessagesTable.BindData bindDataA = cptgVar.a();
                                            ekgb ekgbVarN = ekgb.n(cptgVar.c());
                                            epjf epjfVarB = (byvuVar5.p.a() && cpyl.a()) ? cptgVar.b() : epjf.a;
                                            if (byvuVar5.w.a() && cptgVar.f) {
                                                byvuVar5.v.f(eqndVar.c);
                                            }
                                            String strU = bindDataA.U();
                                            strU.getClass();
                                            map46.put(strU, bindDataA);
                                            map45.put(strU, ekgbVarN);
                                            map44.put(strU, epjfVarB);
                                            map43.put(strU, eqndVar);
                                            ejwl.l(!ecem.g());
                                            Optional optional5 = cptgVar.g;
                                            bpvd bpvdVarE = null;
                                            if (optional5 != null) {
                                                bpvdVarE = (bpvd) optional5.orElse(null);
                                            } else {
                                                ekrw ekrwVarJ = cptg.b.j();
                                                ekrwVarJ.X(eksq.a, "BugleCms");
                                                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/cloudstore/CmsMessagesFactoryImpl", "getLinkPreviewData", 426, "CmsMessagesFactoryImpl.java")).q("LinkPreview data is requested before parsing parts data. Consider calling getMessagePartsList first to avoid looping through parts model twice.");
                                                eieuVarK2 = eiiy.k("CmsMessagesFactoryImpl#getLinkPreviewData");
                                                try {
                                                    Iterator<E> it2 = ((cpte) cptgVar.d).get().p.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            break;
                                                        }
                                                        eplj epljVar = (eplj) it2.next();
                                                        epkz epkzVar = (epljVar.b == 3 ? (eplr) epljVar.c : eplr.a).d;
                                                        if (epkzVar == null) {
                                                            epkzVar = epkz.a;
                                                        }
                                                        epkz epkzVar2 = epkz.a;
                                                        if (!epkzVar.equals(epkzVar2)) {
                                                            break;
                                                        }
                                                    }
                                                    eieuVarK2.close();
                                                } finally {
                                                }
                                            }
                                            if (bpvdVarE != null) {
                                                map42.put(strU, bpvdVarE);
                                            }
                                        } catch (RuntimeException e) {
                                            ekrw ekrwVarJ2 = byvu.b.j();
                                            ekrwVarJ2.X(eksq.a, "BugleCms");
                                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "populateCmsItemMaps", 748, "CmsMessageObjectConsumerDelegate.java")).t("Failed to fill maps for cms item %s", eqndVar.c);
                                            ekgiVar4.i(eqndVar, e);
                                        }
                                        eieuVarK2.close();
                                    } finally {
                                    }
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                    return Consumer$CC.$default$andThen(this, consumer2);
                                }
                            };
                            java.util.Map map42 = map39;
                            java.util.Map map43 = map40;
                            java.util.Map map44 = map41;
                            Iterable$EL.forEach(ekgbVar4, consumer);
                            eieuVarK.close();
                            eieu eieuVarK2 = eiiy.k("deduplicateCmsMessagesWithResultInBatch");
                            try {
                                long jA = byvuVar4.n.a();
                                HashMap map45 = new HashMap();
                                HashMap map46 = new HashMap();
                                HashMap map47 = new HashMap();
                                HashMap map48 = new HashMap();
                                for (Map.Entry entry : map42.entrySet()) {
                                    String str7 = (String) entry.getKey();
                                    MessagesTable.BindData bindData = (MessagesTable.BindData) entry.getValue();
                                    if (byed.g(bindData.s())) {
                                        map46.put(str7, bindData);
                                    } else {
                                        map47.put(str7, bindData);
                                        ekgb ekgbVar5 = (ekgb) map43.get(str7);
                                        if (ekgbVar5 != null) {
                                            map48.put(str7, ekgbVar5);
                                        }
                                    }
                                    map45.put(str7, bypb.f(jA));
                                }
                                if (map47.isEmpty()) {
                                    map11 = map45;
                                } else {
                                    map11 = map45;
                                    byvu.k(map47, map48, byvuVar4.d.c(map47), 3, 4, map11, jA);
                                }
                                ejxr ejxrVar3 = cpyl.V;
                                if (((Boolean) ((cczi) ejxrVar3.get()).e()).booleanValue() && !map47.isEmpty()) {
                                    byvu.k(map47, map48, byvuVar4.d.b(map47), 4, 7, map11, jA);
                                }
                                try {
                                    if (map47.isEmpty()) {
                                        eieuVar = eieuVarK2;
                                        map12 = map42;
                                        map13 = map43;
                                        map14 = map44;
                                        ejxrVar = ejxrVar3;
                                        map15 = map36;
                                        str3 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl";
                                    } else {
                                        final ekfe ekfeVar = new ekfe();
                                        eieu eieuVarK3 = eiiy.k("CmsMessageMergeHandler#findDupByRcsIds");
                                        try {
                                            for (Map.Entry entry2 : map47.entrySet()) {
                                                if (baui.t(((MessagesTable.BindData) entry2.getValue()).m())) {
                                                    eieuVar = eieuVarK2;
                                                    try {
                                                        basd basdVarI = ((MessagesTable.BindData) entry2.getValue()).I();
                                                        if (basdVarI != null && !basdVarI.i()) {
                                                            ekfeVar.t(basdVarI, (String) entry2.getKey());
                                                            map42 = map42;
                                                        }
                                                        eieuVarK2 = eieuVar;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        Throwable th4 = th;
                                                        try {
                                                            eieuVarK3.close();
                                                            throw th4;
                                                        } catch (Throwable th5) {
                                                            th4.addSuppressed(th5);
                                                            throw th4;
                                                        }
                                                    }
                                                }
                                            }
                                            eieuVar = eieuVarK2;
                                            map12 = map42;
                                            if (ekfeVar.A()) {
                                                ekgpVarJ5 = ekoj.a;
                                                map13 = map43;
                                                map14 = map44;
                                                ejxrVar2 = ejxrVar3;
                                                map34 = map36;
                                            } else {
                                                brdr brdrVarD = MessagesTable.d();
                                                brdrVarD.A("findDuplicateByRcsIds");
                                                brdrVarD.h(new Function() { // from class: bzww
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj8) {
                                                        brec brecVar = (brec) obj8;
                                                        cqce cqceVar = bzzd.a;
                                                        Set setX = ekfeVar.x();
                                                        int iIntValue = MessagesTable.g().intValue();
                                                        if (iIntValue < 41040) {
                                                            dqru.x("rcs_message_id_with_text_type", iIntValue);
                                                        }
                                                        ekfw ekfwVar2 = new ekfw();
                                                        Iterator it2 = setX.iterator();
                                                        while (it2.hasNext()) {
                                                            ekfwVar2.h(String.valueOf(basd.d((basd) it2.next())));
                                                        }
                                                        brecVar.ap(new dqpm("messages.rcs_message_id_with_text_type", 3, brec.as(ekfwVar2.g()), false));
                                                        return brecVar;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                brdrVarD.c(bzzd.d);
                                                ekgb ekgbVarZ = brdrVarD.b().z();
                                                HashMap map49 = new HashMap();
                                                ekqh it2 = ekgbVarZ.iterator();
                                                while (it2.hasNext()) {
                                                    ekqh ekqhVar = it2;
                                                    MessagesTable.BindData bindData2 = (MessagesTable.BindData) it2.next();
                                                    java.util.Map map50 = map43;
                                                    Set<String> setH = ekfeVar.c(bindData2.I());
                                                    if (!setH.isEmpty()) {
                                                        map35 = map44;
                                                        for (String str8 : setH) {
                                                            if (!map49.containsKey(str8)) {
                                                                ekrw ekrwVarE = bzzd.b.e();
                                                                ekrwVarE.X(eksq.a, "BugleCms");
                                                                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "findDuplicateByRcsIds", 404, "CmsMessageBugleMergeHandlerImpl.java")).D("Found duplicate message of same rcs_id %s. Id=%s", bindData2.I(), bindData2.E());
                                                                map49.put(str8, bindData2);
                                                                ekfeVar = ekfeVar;
                                                                it2 = ekqhVar;
                                                                map43 = map50;
                                                                map44 = map35;
                                                                ejxrVar3 = ejxrVar3;
                                                                map36 = map36;
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        ekrw ekrwVarJ = bzzd.b.j();
                                                        map35 = map44;
                                                        ekrwVarJ.X(eksq.a, "BugleCms");
                                                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "findDuplicateByRcsIds", 395, "CmsMessageBugleMergeHandlerImpl.java")).t("Cannot find CMS Id for rcs message Id %s", bindData2.I());
                                                    }
                                                    it2 = ekqhVar;
                                                    map43 = map50;
                                                    map44 = map35;
                                                }
                                                map13 = map43;
                                                map14 = map44;
                                                ejxrVar2 = ejxrVar3;
                                                map34 = map36;
                                                ekgpVarJ5 = ekgp.j(map49);
                                            }
                                            eieuVarK3.close();
                                            str3 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl";
                                            byvu.k(map47, map48, ekgpVarJ5, 5, 5, map11, jA);
                                            ejxrVar = ejxrVar2;
                                            map15 = map34;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            eieuVar = eieuVarK2;
                                        }
                                    }
                                    int i4 = 2;
                                    if (map47.isEmpty()) {
                                        str4 = str3;
                                        byvuVar2 = byvuVar4;
                                        map16 = map46;
                                        c = 3;
                                        obj4 = ejxrVar;
                                    } else {
                                        try {
                                            eieu eieuVarK4 = eiiy.k("CmsMessageMergeHandler#findDupByXmsMessages");
                                            try {
                                                HashMap map51 = new HashMap();
                                                HashMap map52 = new HashMap();
                                                HashMap map53 = new HashMap();
                                                HashMap map54 = new HashMap();
                                                for (Map.Entry entry3 : map48.entrySet()) {
                                                    String str9 = (String) entry3.getKey();
                                                    Optional optionalE = bzzd.e((ekgb) entry3.getValue());
                                                    if (map47.get(str9) != null) {
                                                        try {
                                                            z = ((MessagesTable.BindData) map47.get(str9)).m() == i4;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            eieuVar2 = eieuVarK4;
                                                            try {
                                                                eieuVar2.close();
                                                                throw th;
                                                            } catch (Throwable th8) {
                                                                th.addSuppressed(th8);
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        if (!optionalE.isPresent()) {
                                                            if (!z) {
                                                                int i5 = ekgb.d;
                                                                ekgb ekgbVar6 = (ekgb) Map.EL.getOrDefault(map48, str9, ekoe.a);
                                                                r32 = eieuVarK4;
                                                                map22 = map48;
                                                                map23 = map46;
                                                                map53.put(str9, new bzzc(ekgbVar6.size(), (int) Collection.EL.stream(ekgbVar6).filter(new Predicate() { // from class: bzxd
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
                                                                    public final boolean test(Object obj8) {
                                                                        cqce cqceVar = bzzd.a;
                                                                        return le.f.contains(((PartsTable.BindData) obj8).I());
                                                                    }
                                                                }).count()));
                                                            }
                                                            map48 = map22;
                                                            eieuVarK4 = r32;
                                                            map46 = map23;
                                                            i4 = 2;
                                                        } else if (!z) {
                                                            String strL = ((PartsTable.BindData) optionalE.get()).L();
                                                            if (strL != null) {
                                                                map51.put(str9, strL);
                                                            }
                                                        }
                                                        map23 = map46;
                                                        r32 = eieuVarK4;
                                                        map22 = map48;
                                                        MessagesTable.BindData bindData3 = (MessagesTable.BindData) map47.get(str9);
                                                        bindData3.getClass();
                                                        map54.put(str9, bindData3);
                                                        map48 = map22;
                                                        eieuVarK4 = r32;
                                                        map46 = map23;
                                                        i4 = 2;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        th = th;
                                                        eieuVar2 = r32;
                                                        eieuVar2.close();
                                                        throw th;
                                                    }
                                                }
                                                map16 = map46;
                                                r32 = eieuVarK4;
                                                HashMap map55 = map48;
                                                ekgi ekgiVar4 = new ekgi();
                                                if (map51.isEmpty()) {
                                                    byvuVar2 = byvuVar4;
                                                    map17 = map54;
                                                    map18 = map52;
                                                } else {
                                                    HashMap map56 = new HashMap();
                                                    ekfe ekfeVar2 = new ekfe();
                                                    ekfe ekfeVar3 = new ekfe();
                                                    String[] strArr = MessagesTable.a;
                                                    brec brecVar = new brec();
                                                    map17 = map54;
                                                    brecVar.b(new Function() { // from class: bzye
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj8) {
                                                            brec brecVar2 = (brec) obj8;
                                                            cqce cqceVar = bzzd.a;
                                                            brecVar2.b(new Function() { // from class: bzyv
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj9) {
                                                                    brec brecVar3 = (brec) obj9;
                                                                    cqce cqceVar2 = bzzd.a;
                                                                    brecVar3.i(cpyi.UNKNOWN);
                                                                    return brecVar3;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }, new Function() { // from class: bzyw
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj9) {
                                                                    brec brecVar3 = (brec) obj9;
                                                                    cqce cqceVar2 = bzzd.a;
                                                                    brecVar3.i(cpyi.RESTORED_FROM_TELEPHONY);
                                                                    return brecVar3;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            });
                                                            return brecVar2;
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    Iterator it3 = map51.keySet().iterator();
                                                    while (it3.hasNext()) {
                                                        Iterator it4 = it3;
                                                        String str10 = (String) it3.next();
                                                        MessagesTable.BindData bindData4 = (MessagesTable.BindData) map47.get(str10);
                                                        if (bindData4 != null) {
                                                            brec brecVar2 = new brec();
                                                            brecVar2.m(bindData4.D());
                                                            brecVar2.b(bzzd.i(bindData4));
                                                            arrayList2.add(brecVar2);
                                                            ekfeVar2.t(bzzd.f(bindData4), str10);
                                                            ekfeVar3.t(bzzd.g(bindData4), str10);
                                                            it3 = it4;
                                                            byvuVar4 = byvuVar4;
                                                            map52 = map52;
                                                        } else {
                                                            it3 = it4;
                                                        }
                                                    }
                                                    byvuVar2 = byvuVar4;
                                                    map18 = map52;
                                                    if (arrayList2.isEmpty()) {
                                                        ekgpVarJ3 = ekoj.a;
                                                    } else {
                                                        brecVar.aq((brec[]) arrayList2.toArray(new brec[0]));
                                                        brdr brdrVarD2 = MessagesTable.d();
                                                        brdrVarD2.A("findDuplicationWithTexts");
                                                        brdrVarD2.c(((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue() ? bzzd.d : bzzd.c);
                                                        brdrVarD2.k(new brdv(brecVar));
                                                        bsje bsjeVarC = PartsTable.c();
                                                        bsgr bsgrVar = PartsTable.d;
                                                        bsjeVarC.c(bsgrVar.c);
                                                        brdrVarD2.E(dqts.i(bsjeVarC.b(), bsgrVar.b, MessagesTable.c.a).g());
                                                        ekgb ekgbVarZ2 = brdrVarD2.b().z();
                                                        int size = ekgbVarZ2.size();
                                                        int i6 = 0;
                                                        while (i6 < size) {
                                                            MessagesTable.BindData bindData5 = (MessagesTable.BindData) ekgbVarZ2.get(i6);
                                                            ekgb ekgbVar7 = ekgbVarZ2;
                                                            String strL2 = ((PartsTable.BindData[]) bindData5.aH("parts", new PartsTable.BindData[0]))[0].L();
                                                            if (strL2 == null) {
                                                                i2 = size;
                                                            } else {
                                                                Iterator it5 = ekfeVar2.c(bzzd.f(bindData5)).iterator();
                                                                while (true) {
                                                                    if (it5.hasNext()) {
                                                                        String str11 = (String) it5.next();
                                                                        if (!map56.containsKey(str11)) {
                                                                            i2 = size;
                                                                            if (Objects.equals(map51.get(str11), strL2)) {
                                                                                map56.put(str11, bindData5);
                                                                                break;
                                                                            }
                                                                            size = i2;
                                                                        }
                                                                    } else {
                                                                        i2 = size;
                                                                        Iterator it6 = ekfeVar3.c(bzzd.g(bindData5)).iterator();
                                                                        while (true) {
                                                                            if (it6.hasNext()) {
                                                                                String str12 = (String) it6.next();
                                                                                if (!map56.containsKey(str12) && Objects.equals(map51.get(str12), strL2)) {
                                                                                    map56.put(str12, bindData5);
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i6++;
                                                            ekgbVarZ2 = ekgbVar7;
                                                            size = i2;
                                                        }
                                                        ekgpVarJ3 = ekgp.j(map56);
                                                    }
                                                    ekgiVar4.g(ekgpVarJ3);
                                                }
                                                if (map53.isEmpty()) {
                                                    str4 = str3;
                                                    map19 = map47;
                                                    obj = ejxrVar;
                                                } else {
                                                    HashMap map57 = new HashMap();
                                                    ?? ekfeVar4 = new ekfe();
                                                    ekfe ekfeVar5 = new ekfe();
                                                    String[] strArr2 = MessagesTable.a;
                                                    brec brecVar3 = new brec();
                                                    brecVar3.b(new Function() { // from class: bzxq
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj8) {
                                                            brec brecVar4 = (brec) obj8;
                                                            cqce cqceVar = bzzd.a;
                                                            brecVar4.i(cpyi.UNKNOWN);
                                                            return brecVar4;
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    }, new Function() { // from class: bzxr
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj8) {
                                                            brec brecVar4 = (brec) obj8;
                                                            cqce cqceVar = bzzd.a;
                                                            brecVar4.i(cpyi.RESTORED_FROM_TELEPHONY);
                                                            return brecVar4;
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    });
                                                    ArrayList arrayList3 = new ArrayList();
                                                    Iterator it7 = map53.keySet().iterator();
                                                    while (it7.hasNext()) {
                                                        String str13 = (String) it7.next();
                                                        MessagesTable.BindData bindData6 = (MessagesTable.BindData) map47.get(str13);
                                                        if (bindData6 != null) {
                                                            Iterator it8 = it7;
                                                            brec brecVar4 = new brec();
                                                            brecVar4.m(bindData6.D());
                                                            brecVar4.b(bzzd.i(bindData6));
                                                            arrayList3.add(brecVar4);
                                                            ekfeVar4.t(bzzd.f(bindData6), str13);
                                                            ekfeVar5.t(bzzd.g(bindData6), str13);
                                                            it7 = it8;
                                                            map47 = map47;
                                                        }
                                                    }
                                                    map19 = map47;
                                                    if (arrayList3.isEmpty()) {
                                                        ekrw ekrwVarJ2 = bzzd.b.j();
                                                        ekrwVarJ2.X(eksq.a, "BugleCms");
                                                        ((ekrd) ((ekrd) ekrwVarJ2).h(str3, "findDuplicationWithoutTextV2", 1599, "CmsMessageBugleMergeHandlerImpl.java")).q("No \"WHERE\" terms generated in findDuplicationWithoutTextV2.");
                                                        ekgpVarJ2 = ekoj.a;
                                                        str4 = str3;
                                                        obj3 = ejxrVar;
                                                    } else {
                                                        brecVar3.aq((brec[]) arrayList3.toArray(new brec[0]));
                                                        brdr brdrVarD3 = MessagesTable.d();
                                                        brdrVarD3.A("findDuplicationWithoutTextV2");
                                                        brdrVarD3.c(((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue() ? bzzd.d : bzzd.c);
                                                        brdrVarD3.k(new brdv(brecVar3));
                                                        brao braoVar = MessagesTable.c.a;
                                                        brdrVarD3.w(braoVar);
                                                        bsgr bsgrVar2 = PartsTable.d;
                                                        brdrVarD3.n(new dqxl("count($V{p})", new Object[]{bsgrVar2.a}), "part_count");
                                                        bsgs bsgsVar = bsgrVar2.f;
                                                        str4 = str3;
                                                        brdrVarD3.n(new dqxl("SUM(CASE WHEN $V{p} IS NULL THEN 1 WHEN $V{p} IN ($R) THEN 1 ELSE 0 END)", new Object[]{bsgsVar, bsgsVar, Collection.EL.stream(le.f).map(new bzwt()).collect(Collectors.joining(","))}), "part_count_non_media");
                                                        bsje bsjeVarC2 = PartsTable.c();
                                                        bsgs bsgsVar2 = bsgrVar2.b;
                                                        bsjeVarC2.c(bsgsVar2);
                                                        dqtr dqtrVarI = dqts.i(bsjeVarC2.b(), bsgsVar2, braoVar);
                                                        ((dqos) dqtrVarI).e = "p";
                                                        brdrVarD3.H(dqtrVarI.g());
                                                        ekgb ekgbVarZ3 = brdrVarD3.b().z();
                                                        int size2 = ekgbVarZ3.size();
                                                        int i7 = 0;
                                                        Object obj8 = ejxrVar;
                                                        while (i7 < size2) {
                                                            MessagesTable.BindData bindData7 = (MessagesTable.BindData) ekgbVarZ3.get(i7);
                                                            String strAz = bindData7.az("part_count");
                                                            String strAz2 = bindData7.az("part_count_non_media");
                                                            int i8 = Integer.parseInt(strAz);
                                                            int i9 = Integer.parseInt(strAz2);
                                                            Iterator it9 = ekfeVar4.c(bzzd.f(bindData7)).iterator();
                                                            while (true) {
                                                                if (it9.hasNext()) {
                                                                    String str14 = (String) it9.next();
                                                                    if (!map57.containsKey(str14)) {
                                                                        ekgbVar3 = ekgbVarZ3;
                                                                        bzzc bzzcVar2 = (bzzc) map53.get(str14);
                                                                        if (bzzcVar2 != null) {
                                                                            obj2 = ekfeVar4;
                                                                            if (bzzcVar2.a == i8 && bzzcVar2.b == i9) {
                                                                                map57.put(str14, bindData7);
                                                                                break;
                                                                            }
                                                                            ekfeVar4 = obj2;
                                                                        }
                                                                        ekgbVarZ3 = ekgbVar3;
                                                                    }
                                                                } else {
                                                                    ekgbVar3 = ekgbVarZ3;
                                                                    obj2 = ekfeVar4;
                                                                    Iterator it10 = ekfeVar5.c(bzzd.g(bindData7)).iterator();
                                                                    while (true) {
                                                                        if (it10.hasNext()) {
                                                                            String str15 = (String) it10.next();
                                                                            if (!map57.containsKey(str15) && (bzzcVar = (bzzc) map53.get(str15)) != null && bzzcVar.a == i8 && bzzcVar.b == i9) {
                                                                                map57.put(str15, bindData7);
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i7++;
                                                            ekfeVar4 = obj2;
                                                            ekgbVarZ3 = ekgbVar3;
                                                            obj8 = obj2;
                                                        }
                                                        ekgpVarJ2 = ekgp.j(map57);
                                                        obj3 = obj8;
                                                    }
                                                    ekgiVar4.g(ekgpVarJ2);
                                                    obj = obj3;
                                                }
                                                if (map18.isEmpty()) {
                                                    map20 = map19;
                                                } else {
                                                    HashMap map58 = new HashMap();
                                                    ekfe ekfeVar6 = new ekfe();
                                                    ekfe ekfeVar7 = new ekfe();
                                                    String[] strArr3 = MessagesTable.a;
                                                    brec brecVar5 = new brec();
                                                    brecVar5.b(new Function() { // from class: bzyf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj9) {
                                                            brec brecVar6 = (brec) obj9;
                                                            cqce cqceVar = bzzd.a;
                                                            brecVar6.b(new Function() { // from class: bzyc
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj10) {
                                                                    brec brecVar7 = (brec) obj10;
                                                                    cqce cqceVar2 = bzzd.a;
                                                                    brecVar7.i(cpyi.UNKNOWN);
                                                                    return brecVar7;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }, new Function() { // from class: bzyd
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj10) {
                                                                    brec brecVar7 = (brec) obj10;
                                                                    cqce cqceVar2 = bzzd.a;
                                                                    brecVar7.i(cpyi.RESTORED_FROM_TELEPHONY);
                                                                    return brecVar7;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            });
                                                            return brecVar6;
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    });
                                                    ArrayList arrayList4 = new ArrayList();
                                                    for (String str16 : map18.keySet()) {
                                                        HashMap map59 = map19;
                                                        MessagesTable.BindData bindData8 = (MessagesTable.BindData) map59.get(str16);
                                                        if (bindData8 != null) {
                                                            brec brecVar6 = new brec();
                                                            brecVar6.m(bindData8.D());
                                                            brecVar6.b(bzzd.i(bindData8));
                                                            arrayList4.add(brecVar6);
                                                            ekfeVar6.t(bzzd.f(bindData8), str16);
                                                            ekfeVar7.t(bzzd.g(bindData8), str16);
                                                        }
                                                        map19 = map59;
                                                    }
                                                    map20 = map19;
                                                    if (arrayList4.isEmpty()) {
                                                        ekgpVarJ = ekoj.a;
                                                    } else {
                                                        brecVar5.aq((brec[]) arrayList4.toArray(new brec[0]));
                                                        brdr brdrVarD4 = MessagesTable.d();
                                                        brdrVarD4.A("findDuplicationsForMedia");
                                                        brdrVarD4.c(bzzd.d);
                                                        brdrVarD4.k(new brdv(brecVar5));
                                                        brao braoVar2 = MessagesTable.c.a;
                                                        brdrVarD4.w(braoVar2);
                                                        bsgr bsgrVar3 = PartsTable.d;
                                                        brdrVarD4.n(new dqxl("count($V{p})", new Object[]{bsgrVar3.a}), "part_count");
                                                        bsje bsjeVarC3 = PartsTable.c();
                                                        bsgs bsgsVar3 = bsgrVar3.b;
                                                        bsjeVarC3.c(bsgsVar3);
                                                        dqtr dqtrVarI2 = dqts.i(bsjeVarC3.b(), bsgsVar3, braoVar2);
                                                        ((dqos) dqtrVarI2).e = "p";
                                                        brdrVarD4.H(dqtrVarI2.g());
                                                        ekgb ekgbVarZ4 = brdrVarD4.b().z();
                                                        int size3 = ekgbVarZ4.size();
                                                        int i10 = 0;
                                                        while (i10 < size3) {
                                                            MessagesTable.BindData bindData9 = (MessagesTable.BindData) ekgbVarZ4.get(i10);
                                                            try {
                                                                numValueOf = Integer.valueOf(bindData9.az("part_count"));
                                                            } catch (NumberFormatException e) {
                                                                ekrw ekrwVarJ3 = bzzd.b.j();
                                                                ekrwVarJ3.X(eksq.a, "BugleCms");
                                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "findDuplicationWithoutText", (char) 1737, "CmsMessageBugleMergeHandlerImpl.java")).q("Invalid part count");
                                                                numValueOf = 0;
                                                            }
                                                            Iterator it11 = ekfeVar6.c(bzzd.f(bindData9)).iterator();
                                                            while (true) {
                                                                if (it11.hasNext()) {
                                                                    String str17 = (String) it11.next();
                                                                    if (!map58.containsKey(str17)) {
                                                                        map21 = map18;
                                                                        if (numValueOf.equals(Map.EL.getOrDefault(map21, str17, 0))) {
                                                                            map58.put(str17, bindData9);
                                                                            break;
                                                                        }
                                                                        map18 = map21;
                                                                    }
                                                                } else {
                                                                    map21 = map18;
                                                                    Iterator it12 = ekfeVar7.c(bzzd.g(bindData9)).iterator();
                                                                    while (true) {
                                                                        if (it12.hasNext()) {
                                                                            String str18 = (String) it12.next();
                                                                            if (!map58.containsKey(str18) && numValueOf.equals((Integer) Map.EL.getOrDefault(map21, str18, 0))) {
                                                                                map58.put(str18, bindData9);
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i10++;
                                                            map18 = map21;
                                                        }
                                                        ekgpVarJ = ekgp.j(map58);
                                                    }
                                                    ekgiVar4.g(ekgpVarJ);
                                                }
                                                if (!map17.isEmpty()) {
                                                    ekgiVar4.g(bzzd.d(map17));
                                                }
                                                ekgp ekgpVarB3 = ekgiVar4.b();
                                                r32.close();
                                                c = 3;
                                                byvu.k(map20, map55, ekgpVarB3, 6, 5, map11, jA);
                                                obj4 = obj;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                r32 = eieuVarK4;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            Throwable th12 = th;
                                            try {
                                                eieuVar.close();
                                                throw th12;
                                            } catch (Throwable th13) {
                                                th12.addSuppressed(th13);
                                                throw th12;
                                            }
                                        }
                                    }
                                    if (map16.isEmpty()) {
                                        map24 = map16;
                                        byvuVar3 = byvuVar2;
                                    } else {
                                        byvuVar3 = byvuVar2;
                                        map24 = map16;
                                        byvu.k(map24, null, byvuVar3.d.c(map24), 3, 4, map11, jA);
                                    }
                                    ejxr ejxrVar4 = cpyl.W;
                                    if (((Boolean) ((cczi) ejxrVar4.get()).e()).booleanValue() && !map24.isEmpty()) {
                                        bzwr bzwrVar = byvuVar3.d;
                                        if (((Boolean) ((cczi) ejxrVar4.get()).e()).booleanValue() && ((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue() && !map24.isEmpty()) {
                                            eieu eieuVarK5 = eiiy.k("CmsMessageMergeHandler#findDuplicateTombstonesByMessagePersistenceIds");
                                            try {
                                                ekgpVarB2 = ((bzzd) bzwrVar).b((ekgp) Collection.EL.stream(map24.values()).filter(new Predicate() { // from class: bzxs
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
                                                    public final boolean test(Object obj9) {
                                                        cqce cqceVar = bzzd.a;
                                                        return byed.g(((MessagesTable.BindData) obj9).s());
                                                    }
                                                }).collect(ekcv.a(new Function() { // from class: bzxt
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj9) {
                                                        MessagesTable.BindData bindData10 = (MessagesTable.BindData) obj9;
                                                        cqce cqceVar = bzzd.a;
                                                        bindData10.U().getClass();
                                                        return bindData10.U();
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }, new Function() { // from class: bzxu
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj9) {
                                                        MessagesTable.BindData bindData10 = (MessagesTable.BindData) obj9;
                                                        cqce cqceVar = bzzd.a;
                                                        return bindData10;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                })));
                                                eieuVarK5.close();
                                            } finally {
                                            }
                                        } else {
                                            ekgpVarB2 = ekoj.a;
                                        }
                                        byvu.k(map24, null, ekgpVarB2, 4, 7, map11, jA);
                                    }
                                    if (map24.isEmpty()) {
                                        map25 = map11;
                                        i3 = 2;
                                        r30 = 0;
                                        r31 = 1;
                                    } else {
                                        if (map24.isEmpty()) {
                                            ekgpVarJ4 = ekoj.a;
                                            i3 = 2;
                                            z3 = false;
                                            z4 = true;
                                        } else {
                                            eieu eieuVarK6 = eiiy.k("CmsMessageMergeHandler#findDupTombstones");
                                            try {
                                                ekfe ekfeVar8 = new ekfe();
                                                ArrayList arrayList5 = new ArrayList();
                                                for (Map.Entry entry4 : map24.entrySet()) {
                                                    MessagesTable.BindData bindData10 = (MessagesTable.BindData) entry4.getValue();
                                                    ekfeVar8.t(bzzd.h(bindData10), (String) entry4.getKey());
                                                    String[] strArr4 = MessagesTable.a;
                                                    brec brecVar7 = new brec();
                                                    brecVar7.P(bindData10.w());
                                                    brecVar7.m(bindData10.D());
                                                    brecVar7.ae(bindData10.s());
                                                    arrayList5.add(brecVar7);
                                                }
                                                String[] strArr5 = MessagesTable.a;
                                                brec brecVar8 = new brec();
                                                brecVar8.aq((brec[]) arrayList5.toArray(new brec[0]));
                                                i3 = 2;
                                                z3 = false;
                                                z4 = true;
                                                brecVar8.b(new Function() { // from class: bzxn
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj9) {
                                                        brec brecVar9 = (brec) obj9;
                                                        cqce cqceVar = bzzd.a;
                                                        brecVar9.i(cpyi.UNKNOWN);
                                                        return brecVar9;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }, new Function() { // from class: bzxp
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj9) {
                                                        brec brecVar9 = (brec) obj9;
                                                        cqce cqceVar = bzzd.a;
                                                        brecVar9.i(cpyi.RESTORED_FROM_TELEPHONY);
                                                        return brecVar9;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                brdr brdrVarD5 = MessagesTable.d();
                                                brdrVarD5.A("findDuplicateTombstones");
                                                brdrVarD5.k(new brdv(brecVar8));
                                                brdrVarD5.c(bzzd.d);
                                                ekgb ekgbVarZ5 = brdrVarD5.b().z();
                                                HashMap map60 = new HashMap();
                                                ekqh it13 = ekgbVarZ5.iterator();
                                                while (it13.hasNext()) {
                                                    MessagesTable.BindData bindData11 = (MessagesTable.BindData) it13.next();
                                                    Iterator it14 = ekfeVar8.c(bzzd.h(bindData11)).iterator();
                                                    while (true) {
                                                        if (it14.hasNext()) {
                                                            String str19 = (String) it14.next();
                                                            if (!map60.containsKey(str19)) {
                                                                map60.put(str19, bindData11);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                ekgpVarJ4 = ekgp.j(map60);
                                                eieuVarK6.close();
                                            } finally {
                                            }
                                        }
                                        byvu.k(map24, null, ekgpVarJ4, 2, 5, map11, jA);
                                        map25 = map11;
                                        r30 = z3;
                                        r31 = z4;
                                    }
                                    eieuVar.close();
                                    int i11 = ekgb.d;
                                    final ekfw ekfwVar2 = new ekfw();
                                    int i12 = i3;
                                    final ekfw ekfwVar3 = new ekfw();
                                    String str20 = str4;
                                    final java.util.Map map61 = map12;
                                    final java.util.Map map62 = map13;
                                    final java.util.Map map63 = map14;
                                    final HashMap map64 = map15;
                                    Map.EL.forEach(map25, new BiConsumer() { // from class: bytz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.BiConsumer
                                        public final void accept(Object obj9, Object obj10) {
                                            ekfw ekfwVar4 = ekfwVar2;
                                            java.util.Map map65 = map63;
                                            java.util.Map map66 = map62;
                                            java.util.Map map67 = map61;
                                            String str21 = (String) obj9;
                                            bypb bypbVar = (bypb) obj10;
                                            ekfw ekfwVar5 = ekfwVar3;
                                            byvu byvuVar5 = byvuVar3;
                                            try {
                                                if (bypbVar.c()) {
                                                    MessagesTable.BindData bindData12 = (MessagesTable.BindData) bypbVar.b().get();
                                                    MessagesTable.BindData bindData13 = (MessagesTable.BindData) map67.get(str21);
                                                    bindData13.getClass();
                                                    ekgb ekgbVar8 = (ekgb) map66.get(str21);
                                                    ekgbVar8.getClass();
                                                    ekgb ekgbVarN = ekgb.n(ekgbVar8);
                                                    epjf epjfVar = (epjf) map65.get(str21);
                                                    epjfVar.getClass();
                                                    if (ekgbVarN == null) {
                                                        throw new IllegalStateException("Missing required properties:".concat(" duplicatePartsInCms"));
                                                    }
                                                    ekfwVar5.h(new bzwi(bindData12, bindData13, ekgbVarN, epjfVar));
                                                } else {
                                                    ekfwVar4.h(str21);
                                                }
                                                ((ains) byvuVar5.m.b()).e("Bugle.Cms.Restore.Message.Outcome", bypbVar.e() - 1);
                                            } catch (Throwable th14) {
                                                if ((byvuVar5.u.a() || cpyl.a()) && (th14 instanceof Error)) {
                                                    throw th14;
                                                }
                                                java.util.Map map68 = map64;
                                                ekgi ekgiVar5 = ekgiVar3;
                                                eqnd eqndVar = (eqnd) map68.get(str21);
                                                eqndVar.getClass();
                                                Throwable cause = th14.getCause();
                                                cause.getClass();
                                                ekgiVar5.i(eqndVar, (Exception) cause);
                                            }
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                                            return BiConsumer$CC.$default$andThen(this, biConsumer);
                                        }
                                    });
                                    Object objK = eiiy.k("CmsMessageConsumer#overwriteWithCmsMessages");
                                    try {
                                        ?? r2 = byvuVar3.d;
                                        ekgb ekgbVarG = ekfwVar3.g();
                                        try {
                                            if (ekgbVarG.isEmpty()) {
                                                try {
                                                    ekgpVarB = ekoj.a;
                                                    r272 = objK;
                                                    byvuVar2 = byvuVar3;
                                                    map33 = map61;
                                                } catch (Throwable th14) {
                                                    th2 = th14;
                                                    r27 = objK;
                                                    try {
                                                        r27.close();
                                                        throw th2;
                                                    } catch (Throwable th15) {
                                                        th2.addSuppressed(th15);
                                                        throw th2;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    try {
                                                        if (((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue()) {
                                                            obj7 = objK;
                                                            ?? r282 = r2;
                                                            byvuVar2 = byvuVar3;
                                                            map30 = map61;
                                                            brao[] braoVarArr = new brao[15];
                                                            bran branVar = MessagesTable.c;
                                                            brao braoVar3 = branVar.a;
                                                            braoVarArr[r30] = braoVar3;
                                                            braoVarArr[r31] = branVar.M;
                                                            braoVarArr[2] = branVar.j;
                                                            braoVarArr[c] = branVar.m;
                                                            braoVarArr[4] = branVar.k;
                                                            braoVarArr[5] = branVar.n;
                                                            braoVarArr[6] = branVar.B;
                                                            braoVarArr[7] = branVar.D;
                                                            braoVarArr[8] = branVar.L;
                                                            braoVarArr[9] = branVar.N;
                                                            braoVarArr[10] = branVar.X;
                                                            braoVarArr[11] = branVar.G;
                                                            braoVarArr[12] = branVar.C;
                                                            braoVarArr[13] = branVar.af;
                                                            braoVarArr[14] = branVar.ar;
                                                            MatrixCursor matrixCursor2 = new MatrixCursor((String[]) DesugarArrays.stream(braoVarArr).map(new Function() { // from class: bzxj
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj9) {
                                                                    cqce cqceVar = bzzd.a;
                                                                    String strD = ((brao) obj9).d();
                                                                    strD.getClass();
                                                                    return strD;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }).toArray(new IntFunction() { // from class: bzxk
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.IntFunction
                                                                public final Object apply(int i13) {
                                                                    cqce cqceVar = bzzd.a;
                                                                    return new String[i13];
                                                                }
                                                            }));
                                                            ekhv ekhvVar2 = new ekhv();
                                                            ekqh it15 = ekgbVarG.iterator();
                                                            while (it15.hasNext()) {
                                                                bzzn bzznVar2 = (bzzn) it15.next();
                                                                ((bzzd) r282).j(matrixCursor2, bzznVar2);
                                                                ekhvVar2.c(bzznVar2.a().E());
                                                            }
                                                            final ekhx ekhxVarG2 = ekhvVar2.g();
                                                            brdu brduVar = new brdu();
                                                            brduVar.ap("overwriteMessageWithCmsMessageListNew-update");
                                                            brduVar.X(new Function() { // from class: bzxl
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj9) {
                                                                    brec brecVar9 = (brec) obj9;
                                                                    cqce cqceVar = bzzd.a;
                                                                    brecVar9.t(ekhxVarG2);
                                                                    return brecVar9;
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            });
                                                            ekgb ekgbVar8 = (ekgb) DesugarArrays.stream(braoVarArr).skip(1L).collect(ekcv.a);
                                                            Context context = dqru.b;
                                                            Object[] objArr = new Object[2];
                                                            objArr[r30] = "_I._id";
                                                            objArr[r31] = braoVar3;
                                                            brduVar.ao(ekgbVar8, matrixCursor2, new dqxl("$R = $V", objArr));
                                                            brduVar.b().e();
                                                            ekhxVarG = ekhxVarG2;
                                                            map31 = r282;
                                                        } else {
                                                            brao[] braoVarArr2 = new brao[14];
                                                            bran branVar2 = MessagesTable.c;
                                                            brao braoVar4 = branVar2.a;
                                                            braoVarArr2[r30] = braoVar4;
                                                            braoVarArr2[r31] = branVar2.M;
                                                            braoVarArr2[i12] = branVar2.j;
                                                            braoVarArr2[c] = branVar2.m;
                                                            braoVarArr2[4] = branVar2.k;
                                                            braoVarArr2[5] = branVar2.n;
                                                            braoVarArr2[6] = branVar2.B;
                                                            braoVarArr2[7] = branVar2.D;
                                                            braoVarArr2[8] = branVar2.L;
                                                            braoVarArr2[9] = branVar2.N;
                                                            braoVarArr2[10] = branVar2.X;
                                                            braoVarArr2[11] = branVar2.G;
                                                            braoVarArr2[12] = branVar2.C;
                                                            braoVarArr2[13] = branVar2.af;
                                                            Object obj9 = objK;
                                                            try {
                                                                matrixCursor = new MatrixCursor((String[]) DesugarArrays.stream(braoVarArr2).map(new Function() { // from class: bzxg
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj10) {
                                                                        cqce cqceVar = bzzd.a;
                                                                        String strD = ((brao) obj10).d();
                                                                        strD.getClass();
                                                                        return strD;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }).toArray(new IntFunction() { // from class: bzxh
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.IntFunction
                                                                    public final Object apply(int i13) {
                                                                        cqce cqceVar = bzzd.a;
                                                                        return new String[i13];
                                                                    }
                                                                }));
                                                                ekhvVar = new ekhv();
                                                                arrayList = new ArrayList();
                                                                ekqh it16 = ekgbVarG.iterator();
                                                                while (it16.hasNext()) {
                                                                    try {
                                                                        r28 = r2;
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        r28 = r2;
                                                                    }
                                                                    try {
                                                                        bzznVar = (bzzn) it16.next();
                                                                        byvuVar2 = byvuVar3;
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        byvuVar2 = byvuVar3;
                                                                        exc = e;
                                                                        map28 = map61;
                                                                        obj6 = obj9;
                                                                        map29 = r28;
                                                                        ekrw ekrwVarJ4 = bzzd.b.j();
                                                                        ekrwVarJ4.X(eksq.a, "BugleCms");
                                                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ4).g(exc)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "overwriteWithCmsMessageList", (char) 653, "CmsMessageBugleMergeHandlerImpl.java")).q("Failed to bulk edit. Fall back.");
                                                                        str5 = "CmsMessageBugleMergeHandlerImpl.java";
                                                                        ekhxVarG = ekon.a;
                                                                        z2 = r30;
                                                                        obj4 = obj6;
                                                                        map27 = map29;
                                                                        map26 = map28;
                                                                        final HashSet hashSet = new HashSet(ekhxVarG);
                                                                        ekgi ekgiVar5 = new ekgi();
                                                                        it = ekgbVarG.iterator();
                                                                        while (it.hasNext()) {
                                                                        }
                                                                        if (z2) {
                                                                        }
                                                                        ekgpVarB = ekgiVar5.b();
                                                                        r272 = obj4;
                                                                        map33 = map26;
                                                                        ekqgVarListIterator = ekgpVarB.entrySet().listIterator();
                                                                        while (ekqgVarListIterator.hasNext()) {
                                                                        }
                                                                        final ekfw ekfwVar4 = ekfwVar;
                                                                        r272.close();
                                                                        final java.util.Map map65 = map33;
                                                                        final byvu byvuVar5 = byvuVar2;
                                                                        Iterable$EL.forEach(ekfwVar2.g(), new Consumer() { // from class: byuw
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Consumer
                                                                            /* renamed from: accept */
                                                                            public final void z(Object obj10) {
                                                                                String str21 = (String) obj10;
                                                                                MessagesTable.BindData bindData12 = (MessagesTable.BindData) map65.get(str21);
                                                                                bindData12.getClass();
                                                                                ekgb ekgbVar9 = (ekgb) map62.get(str21);
                                                                                ekgbVar9.getClass();
                                                                                epjf epjfVar = (epjf) map63.get(str21);
                                                                                bygd bygdVar = new bygd();
                                                                                bygdVar.c(str21);
                                                                                bygdVar.a = bindData12;
                                                                                bygdVar.b = ekgbVar9;
                                                                                if (byvuVar5.p.a() && cpyl.a() && epjfVar != null) {
                                                                                    bygdVar.b(epjfVar);
                                                                                }
                                                                                ekfwVar4.h(bygdVar.a());
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                                                                return Consumer$CC.$default$andThen(this, consumer2);
                                                                            }
                                                                        });
                                                                        return Boolean.valueOf((boolean) r31);
                                                                    }
                                                                    try {
                                                                        ((bzzd) r28).j(matrixCursor, bzznVar);
                                                                        MessageIdType messageIdTypeE = bzznVar.a().E();
                                                                        ekhvVar.c(messageIdTypeE);
                                                                        arrayList.add(messageIdTypeE);
                                                                        r2 = r28;
                                                                        byvuVar3 = byvuVar2;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        exc = e;
                                                                        map28 = map61;
                                                                        obj6 = obj9;
                                                                        map29 = r28;
                                                                        ekrw ekrwVarJ42 = bzzd.b.j();
                                                                        ekrwVarJ42.X(eksq.a, "BugleCms");
                                                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ42).g(exc)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "overwriteWithCmsMessageList", (char) 653, "CmsMessageBugleMergeHandlerImpl.java")).q("Failed to bulk edit. Fall back.");
                                                                        str5 = "CmsMessageBugleMergeHandlerImpl.java";
                                                                        ekhxVarG = ekon.a;
                                                                        z2 = r30;
                                                                        obj4 = obj6;
                                                                        map27 = map29;
                                                                        map26 = map28;
                                                                        final HashSet hashSet2 = new HashSet(ekhxVarG);
                                                                        ekgi ekgiVar52 = new ekgi();
                                                                        it = ekgbVarG.iterator();
                                                                        while (it.hasNext()) {
                                                                        }
                                                                        if (z2) {
                                                                        }
                                                                        ekgpVarB = ekgiVar52.b();
                                                                        r272 = obj4;
                                                                        map33 = map26;
                                                                        ekqgVarListIterator = ekgpVarB.entrySet().listIterator();
                                                                        while (ekqgVarListIterator.hasNext()) {
                                                                        }
                                                                        final ekfw ekfwVar42 = ekfwVar;
                                                                        r272.close();
                                                                        final java.util.Map map652 = map33;
                                                                        final byvu byvuVar52 = byvuVar2;
                                                                        Iterable$EL.forEach(ekfwVar2.g(), new Consumer() { // from class: byuw
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Consumer
                                                                            /* renamed from: accept */
                                                                            public final void z(Object obj10) {
                                                                                String str21 = (String) obj10;
                                                                                MessagesTable.BindData bindData12 = (MessagesTable.BindData) map652.get(str21);
                                                                                bindData12.getClass();
                                                                                ekgb ekgbVar9 = (ekgb) map62.get(str21);
                                                                                ekgbVar9.getClass();
                                                                                epjf epjfVar = (epjf) map63.get(str21);
                                                                                bygd bygdVar = new bygd();
                                                                                bygdVar.c(str21);
                                                                                bygdVar.a = bindData12;
                                                                                bygdVar.b = ekgbVar9;
                                                                                if (byvuVar52.p.a() && cpyl.a() && epjfVar != null) {
                                                                                    bygdVar.b(epjfVar);
                                                                                }
                                                                                ekfwVar42.h(bygdVar.a());
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                                                                return Consumer$CC.$default$andThen(this, consumer2);
                                                                            }
                                                                        });
                                                                        return Boolean.valueOf((boolean) r31);
                                                                    }
                                                                }
                                                                map32 = r2;
                                                                byvuVar2 = byvuVar3;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                obj5 = obj9;
                                                                map15 = r2;
                                                                byvuVar2 = byvuVar3;
                                                                obj4 = obj5;
                                                                r32 = map61;
                                                                exc = e;
                                                                obj6 = obj4;
                                                                map29 = map15;
                                                                map28 = r32;
                                                                ekrw ekrwVarJ422 = bzzd.b.j();
                                                                ekrwVarJ422.X(eksq.a, "BugleCms");
                                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ422).g(exc)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "overwriteWithCmsMessageList", (char) 653, "CmsMessageBugleMergeHandlerImpl.java")).q("Failed to bulk edit. Fall back.");
                                                                str5 = "CmsMessageBugleMergeHandlerImpl.java";
                                                                ekhxVarG = ekon.a;
                                                                z2 = r30;
                                                                obj4 = obj6;
                                                                map27 = map29;
                                                                map26 = map28;
                                                                final HashSet hashSet22 = new HashSet(ekhxVarG);
                                                                ekgi ekgiVar522 = new ekgi();
                                                                it = ekgbVarG.iterator();
                                                                while (it.hasNext()) {
                                                                }
                                                                if (z2) {
                                                                }
                                                                ekgpVarB = ekgiVar522.b();
                                                                r272 = obj4;
                                                                map33 = map26;
                                                                ekqgVarListIterator = ekgpVarB.entrySet().listIterator();
                                                                while (ekqgVarListIterator.hasNext()) {
                                                                }
                                                                final ekfw ekfwVar422 = ekfwVar;
                                                                r272.close();
                                                                final java.util.Map map6522 = map33;
                                                                final byvu byvuVar522 = byvuVar2;
                                                                Iterable$EL.forEach(ekfwVar2.g(), new Consumer() { // from class: byuw
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj10) {
                                                                        String str21 = (String) obj10;
                                                                        MessagesTable.BindData bindData12 = (MessagesTable.BindData) map6522.get(str21);
                                                                        bindData12.getClass();
                                                                        ekgb ekgbVar9 = (ekgb) map62.get(str21);
                                                                        ekgbVar9.getClass();
                                                                        epjf epjfVar = (epjf) map63.get(str21);
                                                                        bygd bygdVar = new bygd();
                                                                        bygdVar.c(str21);
                                                                        bygdVar.a = bindData12;
                                                                        bygdVar.b = ekgbVar9;
                                                                        if (byvuVar522.p.a() && cpyl.a() && epjfVar != null) {
                                                                            bygdVar.b(epjfVar);
                                                                        }
                                                                        ekfwVar422.h(bygdVar.a());
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                                                        return Consumer$CC.$default$andThen(this, consumer2);
                                                                    }
                                                                });
                                                                return Boolean.valueOf((boolean) r31);
                                                            }
                                                            try {
                                                                brdu brduVar2 = new brdu();
                                                                brduVar2.X(new Function() { // from class: bzxi
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj10) {
                                                                        brec brecVar9 = (brec) obj10;
                                                                        cqce cqceVar = bzzd.a;
                                                                        brecVar9.t(arrayList);
                                                                        return brecVar9;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                });
                                                                map30 = map61;
                                                                ekgb ekgbVar9 = (ekgb) DesugarArrays.stream(braoVarArr2).skip(1L).collect(ekcv.a);
                                                                Context context2 = dqru.b;
                                                                Object[] objArr2 = new Object[i12];
                                                                objArr2[r30] = "_I._id";
                                                                objArr2[r31] = braoVar4;
                                                                brduVar2.ao(ekgbVar9, matrixCursor, new dqxl("$R = $V", objArr2));
                                                                brduVar2.b().e();
                                                                ekhxVarG = ekhvVar.g();
                                                                obj7 = obj9;
                                                                map31 = map32;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                obj4 = obj9;
                                                                map15 = map32;
                                                                r32 = map61;
                                                                exc = e;
                                                                obj6 = obj4;
                                                                map29 = map15;
                                                                map28 = r32;
                                                                ekrw ekrwVarJ4222 = bzzd.b.j();
                                                                ekrwVarJ4222.X(eksq.a, "BugleCms");
                                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ4222).g(exc)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "overwriteWithCmsMessageList", (char) 653, "CmsMessageBugleMergeHandlerImpl.java")).q("Failed to bulk edit. Fall back.");
                                                                str5 = "CmsMessageBugleMergeHandlerImpl.java";
                                                                ekhxVarG = ekon.a;
                                                                z2 = r30;
                                                                obj4 = obj6;
                                                                map27 = map29;
                                                                map26 = map28;
                                                                final HashSet hashSet222 = new HashSet(ekhxVarG);
                                                                ekgi ekgiVar5222 = new ekgi();
                                                                it = ekgbVarG.iterator();
                                                                while (it.hasNext()) {
                                                                }
                                                                if (z2) {
                                                                }
                                                                ekgpVarB = ekgiVar5222.b();
                                                                r272 = obj4;
                                                                map33 = map26;
                                                                ekqgVarListIterator = ekgpVarB.entrySet().listIterator();
                                                                while (ekqgVarListIterator.hasNext()) {
                                                                }
                                                                final ekfw ekfwVar4222 = ekfwVar;
                                                                r272.close();
                                                                final java.util.Map map65222 = map33;
                                                                final byvu byvuVar5222 = byvuVar2;
                                                                Iterable$EL.forEach(ekfwVar2.g(), new Consumer() { // from class: byuw
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj10) {
                                                                        String str21 = (String) obj10;
                                                                        MessagesTable.BindData bindData12 = (MessagesTable.BindData) map65222.get(str21);
                                                                        bindData12.getClass();
                                                                        ekgb ekgbVar92 = (ekgb) map62.get(str21);
                                                                        ekgbVar92.getClass();
                                                                        epjf epjfVar = (epjf) map63.get(str21);
                                                                        bygd bygdVar = new bygd();
                                                                        bygdVar.c(str21);
                                                                        bygdVar.a = bindData12;
                                                                        bygdVar.b = ekgbVar92;
                                                                        if (byvuVar5222.p.a() && cpyl.a() && epjfVar != null) {
                                                                            bygdVar.b(epjfVar);
                                                                        }
                                                                        ekfwVar4222.h(bygdVar.a());
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                                                        return Consumer$CC.$default$andThen(this, consumer2);
                                                                    }
                                                                });
                                                                return Boolean.valueOf((boolean) r31);
                                                            }
                                                        }
                                                        str5 = "CmsMessageBugleMergeHandlerImpl.java";
                                                        z2 = r31;
                                                        obj4 = obj7;
                                                        map27 = map31;
                                                        map26 = map30;
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        exc = e;
                                                        obj6 = obj4;
                                                        map29 = map15;
                                                        map28 = r32;
                                                        ekrw ekrwVarJ42222 = bzzd.b.j();
                                                        ekrwVarJ42222.X(eksq.a, "BugleCms");
                                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ42222).g(exc)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/mergehandlers/CmsMessageBugleMergeHandlerImpl", "overwriteWithCmsMessageList", (char) 653, "CmsMessageBugleMergeHandlerImpl.java")).q("Failed to bulk edit. Fall back.");
                                                        str5 = "CmsMessageBugleMergeHandlerImpl.java";
                                                        ekhxVarG = ekon.a;
                                                        z2 = r30;
                                                        obj4 = obj6;
                                                        map27 = map29;
                                                        map26 = map28;
                                                        final HashSet hashSet2222 = new HashSet(ekhxVarG);
                                                        ekgi ekgiVar52222 = new ekgi();
                                                        it = ekgbVarG.iterator();
                                                        while (it.hasNext()) {
                                                        }
                                                        if (z2) {
                                                        }
                                                        ekgpVarB = ekgiVar52222.b();
                                                        r272 = obj4;
                                                        map33 = map26;
                                                        ekqgVarListIterator = ekgpVarB.entrySet().listIterator();
                                                        while (ekqgVarListIterator.hasNext()) {
                                                        }
                                                        final ekfw ekfwVar42222 = ekfwVar;
                                                        r272.close();
                                                        final java.util.Map map652222 = map33;
                                                        final byvu byvuVar52222 = byvuVar2;
                                                        Iterable$EL.forEach(ekfwVar2.g(), new Consumer() { // from class: byuw
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Consumer
                                                            /* renamed from: accept */
                                                            public final void z(Object obj10) {
                                                                String str21 = (String) obj10;
                                                                MessagesTable.BindData bindData12 = (MessagesTable.BindData) map652222.get(str21);
                                                                bindData12.getClass();
                                                                ekgb ekgbVar92 = (ekgb) map62.get(str21);
                                                                ekgbVar92.getClass();
                                                                epjf epjfVar = (epjf) map63.get(str21);
                                                                bygd bygdVar = new bygd();
                                                                bygdVar.c(str21);
                                                                bygdVar.a = bindData12;
                                                                bygdVar.b = ekgbVar92;
                                                                if (byvuVar52222.p.a() && cpyl.a() && epjfVar != null) {
                                                                    bygdVar.b(epjfVar);
                                                                }
                                                                ekfwVar42222.h(bygdVar.a());
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                                                return Consumer$CC.$default$andThen(this, consumer2);
                                                            }
                                                        });
                                                        return Boolean.valueOf((boolean) r31);
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    obj5 = objK;
                                                }
                                                final HashSet hashSet22222 = new HashSet(ekhxVarG);
                                                ekgi ekgiVar522222 = new ekgi();
                                                it = ekgbVarG.iterator();
                                                while (it.hasNext()) {
                                                    bzzn bzznVar3 = (bzzn) it.next();
                                                    try {
                                                        ((bzzd) map27).k(bzznVar3.a(), bzznVar3.b(), bzznVar3.c(), bzznVar3.d(), z2);
                                                    } catch (Exception e9) {
                                                        String strU = bzznVar3.b().U();
                                                        strU.getClass();
                                                        ekgiVar522222.i(strU, e9);
                                                        if (z2) {
                                                            hashSet22222.remove(bzznVar3.a().E());
                                                        }
                                                    }
                                                }
                                                if (z2) {
                                                    eieu eieuVarK7 = eiiy.k("CmsMessageBugleMergeHandlerImpl#bulkUpdateCmsLifeCycle");
                                                    try {
                                                        String[] strArr6 = MessagesTable.a;
                                                        brdu brduVar3 = new brdu();
                                                        brduVar3.ap("overwriteWithCmsMessageList-update");
                                                        brduVar3.m(cpyi.MERGED_FROM_CMS);
                                                        brduVar3.X(new Function() { // from class: bzyr
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj10) {
                                                                brec brecVar9 = (brec) obj10;
                                                                cqce cqceVar = bzzd.a;
                                                                brecVar9.t(hashSet22222);
                                                                return brecVar9;
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        });
                                                        int iE = brduVar3.b().e();
                                                        ekrw ekrwVarH = bzzd.b.h();
                                                        ekrwVarH.X(eksq.a, "BugleCms");
                                                        ((ekrd) ((ekrd) ekrwVarH).h(str20, "overwriteWithCmsMessageList", 688, str5)).r("Bulk updated status. %d", iE);
                                                        eieuVarK7.close();
                                                    } finally {
                                                        try {
                                                            eieuVarK7.close();
                                                            throw th;
                                                        } catch (Throwable th16) {
                                                            th.addSuppressed(th16);
                                                        }
                                                    }
                                                }
                                                ekgpVarB = ekgiVar522222.b();
                                                r272 = obj4;
                                                map33 = map26;
                                            }
                                            ekqgVarListIterator = ekgpVarB.entrySet().listIterator();
                                            while (ekqgVarListIterator.hasNext()) {
                                                Map.Entry entry5 = (Map.Entry) ekqgVarListIterator.next();
                                                eqnd eqndVar = (eqnd) map64.get((String) entry5.getKey());
                                                eqndVar.getClass();
                                                ekgiVar3.i(eqndVar, (Exception) entry5.getValue());
                                            }
                                            final ekfw ekfwVar422222 = ekfwVar;
                                            r272.close();
                                            final java.util.Map map6522222 = map33;
                                            final byvu byvuVar522222 = byvuVar2;
                                            Iterable$EL.forEach(ekfwVar2.g(), new Consumer() { // from class: byuw
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj10) {
                                                    String str21 = (String) obj10;
                                                    MessagesTable.BindData bindData12 = (MessagesTable.BindData) map6522222.get(str21);
                                                    bindData12.getClass();
                                                    ekgb ekgbVar92 = (ekgb) map62.get(str21);
                                                    ekgbVar92.getClass();
                                                    epjf epjfVar = (epjf) map63.get(str21);
                                                    bygd bygdVar = new bygd();
                                                    bygdVar.c(str21);
                                                    bygdVar.a = bindData12;
                                                    bygdVar.b = ekgbVar92;
                                                    if (byvuVar522222.p.a() && cpyl.a() && epjfVar != null) {
                                                        bygdVar.b(epjfVar);
                                                    }
                                                    ekfwVar422222.h(bygdVar.a());
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                                                    return Consumer$CC.$default$andThen(this, consumer2);
                                                }
                                            });
                                            return Boolean.valueOf((boolean) r31);
                                        } catch (Throwable th17) {
                                            th = th17;
                                            th2 = th;
                                            r27 = obj4;
                                            r27.close();
                                            throw th2;
                                        }
                                    } catch (Throwable th18) {
                                        th = th18;
                                        obj4 = objK;
                                    }
                                } catch (Throwable th19) {
                                    th = th19;
                                }
                            } catch (Throwable th20) {
                                th = th20;
                                eieuVar = eieuVarK2;
                            }
                        } finally {
                        }
                    }
                })).booleanValue();
                return eijx.e(ekfwVar.g());
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f() {
        return this.h.q().i(new eooz() { // from class: byue
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    return eijx.e("");
                }
                final tpi tpiVar = (tpi) this.a.j.b();
                return tpiVar.e.g().i(new eooz() { // from class: tpa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        aulz aulzVar = (aulz) obj2;
                        long jLongValue = aulzVar.d + ((Long) tpi.a.e()).longValue();
                        tpi tpiVar2 = tpiVar;
                        return jLongValue > tpiVar2.f.f().toEpochMilli() ? eork.i(aulzVar.c) : tpiVar2.b();
                    }
                }, tpiVar.g);
            }
        }, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju g() {
        return this.h.q().i(new eooz() { // from class: byvq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    return eijx.e(Optional.empty());
                }
                byvu byvuVar = this.a;
                final tpi tpiVar = (tpi) byvuVar.j.b();
                return tpiVar.e.g().i(new eooz() { // from class: tpb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        aulz aulzVar = (aulz) obj2;
                        long jLongValue = aulzVar.d + ((Long) tpi.a.e()).longValue();
                        final tpi tpiVar2 = tpiVar;
                        return jLongValue > tpiVar2.f.f().toEpochMilli() ? eork.i(tpiVar2.j.n(aulzVar.c)) : tpiVar2.c.a().h(new ejvr() { // from class: toz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Type inference failed for: r2v4, types: [cmfo, java.lang.Object] */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj3) {
                                tpi tpiVar3 = tpiVar2;
                                alqm alqmVarA = tpiVar3.a((eymf) obj3);
                                String strO = alqmVarA.o();
                                ecem.b();
                                auly aulyVar = (auly) aulz.a.createBuilder();
                                aulyVar.copyOnWrite();
                                aulz aulzVar2 = (aulz) aulyVar.instance;
                                aulzVar2.b |= 1;
                                aulzVar2.c = strO;
                                aurx aurxVar = tpiVar3.e;
                                long epochMilli = aurxVar.d.f().toEpochMilli();
                                aulyVar.copyOnWrite();
                                aulz aulzVar3 = (aulz) aulyVar.instance;
                                aulzVar3.b |= 2;
                                aulzVar3.d = epochMilli;
                                final aulz aulzVar4 = (aulz) aulyVar.build();
                                aurxVar.e.get().m(new ejvr() { // from class: aupv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj4) {
                                        cqce cqceVar = aurx.a;
                                        aumg builder = ((aumq) obj4).toBuilder();
                                        builder.copyOnWrite();
                                        aumq aumqVar = (aumq) builder.instance;
                                        aulz aulzVar5 = aulzVar4;
                                        aulzVar5.getClass();
                                        aumqVar.u = aulzVar5;
                                        aumqVar.b |= 131072;
                                        return builder.build();
                                    }
                                });
                                aurxVar.L();
                                return alqmVarA;
                            }
                        }, tpiVar2.h);
                    }
                }, tpiVar.g).h(new ejvr() { // from class: byty
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        return Optional.of((alqm) obj2);
                    }
                }, byvuVar.f);
            }
        }, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(MessagesTable.BindData bindData, final List list, final epjf epjfVar, final String str, final boolean z) {
        if (!z && !byed.g(bindData.s())) {
            Uri uriA = this.z.a(bindData, ekgb.n(list));
            if (uriA == null) {
                throw new bywe(cpyz.RETRY);
            }
            bquu bquuVarJ = bindData.J();
            bquuVarJ.ao(uriA);
            bindData = bquuVarJ.a();
        }
        final MessagesTable.BindData bindData2 = bindData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju i(final ekgb ekgbVar, final Optional optional) {
        final ekgp ekgpVar = (ekgp) Collection.EL.stream(ekgbVar).collect(ekcv.a(new Function() { // from class: byuy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((eqnd) obj).c;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, Function$CC.identity()));
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        final HashMap map3 = new HashMap();
        final HashMap map4 = new HashMap();
        final HashMap map5 = new HashMap();
        final ekgi ekgiVar = new ekgi();
        eiju eijuVarQ = this.h.q();
        eooz eoozVar = new eooz() { // from class: byuz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                final byvu byvuVar = this.a;
                final ekgb ekgbVar2 = ekgbVar;
                final java.util.Map map6 = map;
                final java.util.Map map7 = map2;
                final java.util.Map map8 = map3;
                final java.util.Map map9 = map4;
                final java.util.Map map10 = map5;
                final ekgi ekgiVar2 = ekgiVar;
                if (!zBooleanValue) {
                    return byvuVar.e("", Optional.empty(), ekgbVar2, map6, map7, map8, map9, map10, ekgiVar2);
                }
                cczv cczvVar = alvx.a;
                return ((Boolean) new alvn().get()).booleanValue() ? byvuVar.g().i(new eooz() { // from class: bytl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        return byvuVar.e("", (Optional) obj2, ekgbVar2, map6, map7, map8, map9, map10, ekgiVar2);
                    }
                }, eoqg.a) : byvuVar.f().i(new eooz() { // from class: bytw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        return byvuVar.e((String) obj2, Optional.empty(), ekgbVar2, map6, map7, map8, map9, map10, ekgiVar2);
                    }
                }, eoqg.a);
            }
        };
        eoqg eoqgVar = eoqg.a;
        final eiju eijuVarI = eijuVarQ.i(eoozVar, eoqgVar);
        eooz eoozVar2 = new eooz() { // from class: byva
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ekrg ekrgVar = byvu.b;
                Consumer consumer = new Consumer() { // from class: byua
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        ekrg ekrgVar2 = byvu.b;
                        ((cark) obj2).a("getLists and deduplication results");
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                        return Consumer$CC.$default$andThen(this, consumer2);
                    }
                };
                Optional optional2 = optional;
                optional2.ifPresent(consumer);
                Stream map6 = Collection.EL.stream((ekgb) obj).map(new byub());
                int i = ekgb.d;
                ekgb ekgbVar2 = (ekgb) map6.collect(ekcv.a);
                optional2.ifPresent(new Consumer() { // from class: byuc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        ekrg ekrgVar2 = byvu.b;
                        ((cark) obj2).a("Deduplication logic");
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                        return Consumer$CC.$default$andThen(this, consumer2);
                    }
                });
                return eijx.e(ekgbVar2);
            }
        };
        eosc eoscVar = this.e;
        eiju eijuVarI2 = eijuVarI.i(eoozVar2, eoscVar).h(new ejvr() { // from class: byvb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r0v20, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                final byvu byvuVar;
                epjf epjfVar;
                ekgb ekgbVar2 = (ekgb) obj;
                boolean zIsEmpty = ekgbVar2.isEmpty();
                ekgi ekgiVar2 = ekgiVar;
                if (zIsEmpty) {
                    ekrw ekrwVarH = byvu.b.h();
                    ekrwVarH.X(eksq.a, "BugleCms");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "executeRestoreCmsItemDataList", 483, "CmsMessageObjectConsumerDelegate.java")).q("0 messages to be inserted in BugleDb.");
                    return ekgiVar2.c();
                }
                ekrw ekrwVarH2 = byvu.b.h();
                ekrwVarH2.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "executeRestoreCmsItemDataList", 486, "CmsMessageObjectConsumerDelegate.java")).w("Bulk inserting %d messages in BugleDb. Messages CMS Id's=%s", ekgbVar2.size(), ekgbVar2);
                ekfw ekfwVar = new ekfw();
                int size = ekgbVar2.size();
                int i = 0;
                while (true) {
                    byvuVar = this.a;
                    if (i >= size) {
                        break;
                    }
                    java.util.Map map6 = map3;
                    java.util.Map map7 = map;
                    String str = (String) ekgbVar2.get(i);
                    MessagesTable.BindData bindData = (MessagesTable.BindData) map7.get(str);
                    bindData.getClass();
                    ekgb ekgbVar3 = (ekgb) map6.get(str);
                    ekgbVar3.getClass();
                    apom apomVar = byvuVar.p;
                    Optional optionalEmpty = Optional.empty();
                    if (apomVar.a() && cpyl.a() && (epjfVar = (epjf) map4.get(str)) != null) {
                        optionalEmpty = Optional.of(epjfVar);
                    }
                    java.util.Map map8 = map2;
                    final bygd bygdVar = new bygd();
                    bygdVar.c(str);
                    bygdVar.a = bindData;
                    bygdVar.b = ekgbVar3;
                    optionalEmpty.ifPresent(new Consumer() { // from class: byui
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj2) {
                            bygdVar.b((epjf) obj2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    bpvd bpvdVar = (bpvd) map8.get(str);
                    if (bpvdVar != null) {
                        bygdVar.c = bpvdVar;
                    }
                    ekfwVar.h(bygdVar.a());
                    i++;
                }
                final ekgb ekgbVarG = ekfwVar.g();
                if (!ekgbVarG.isEmpty()) {
                    try {
                        byvuVar.g.d("CmsMessageObjectConsumer#bulkRestoreCmsMessageToBugleDb", new Runnable() { // from class: byud
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: E */
                            /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: E */
                            /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: E */
                            /* JADX DEBUG: Multi-variable search result rejected for r16v1, resolved type: E */
                            /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: E */
                            /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: E */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                ekgb ekgbVar4;
                                int i2;
                                ekgb ekgbVar5 = ekgbVarG;
                                int i3 = 0;
                                long[] jArrB = dqru.B(MessagesTable.f(), 0, true, new BiConsumer() { // from class: bqud
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.BiConsumer
                                    public final void accept(Object obj2, Object obj3) {
                                        MessagesTable.BindData bindData2 = (MessagesTable.BindData) obj2;
                                        Long l = (Long) obj3;
                                        String[] strArr = MessagesTable.a;
                                        if (l.longValue() >= 0) {
                                            bindData2.a = new MessageIdType(l.longValue());
                                            bindData2.fN(0);
                                        }
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                                        return BiConsumer$CC.$default$andThen(this, biConsumer);
                                    }
                                }, (MessagesTable.BindData[]) Collection.EL.stream(ekgbVar5).map(new Function() { // from class: byul
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        ekrg ekrgVar = byvu.b;
                                        bquu bquuVarJ = ((bzar) obj2).b().J();
                                        bquuVarJ.l(cpyi.CMS_RESTORE_IN_PROGRESS);
                                        return bquuVarJ.a();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).toArray(new IntFunction() { // from class: byum
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.IntFunction
                                    public final Object apply(int i4) {
                                        ekrg ekrgVar = byvu.b;
                                        return new MessagesTable.BindData[i4];
                                    }
                                }));
                                if (jArrB == null) {
                                    throw new cpyv(79, "Returned message ids list from bugle bulk insertion is null!", cpyz.NO_RETRY);
                                }
                                int i4 = ((ekoe) ekgbVar5).c;
                                ejwl.b(i4 == jArrB.length, "Container list's size is not equal to length of returned message ids!");
                                Stream streamMapToObj = DesugarArrays.stream(jArrB).mapToObj(new LongFunction() { // from class: byun
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.LongFunction
                                    public final Object apply(long j) {
                                        ekrg ekrgVar = byvu.b;
                                        return new MessageIdType(j);
                                    }
                                });
                                Collector collector = ekcv.a;
                                final ekgb ekgbVar6 = (ekgb) streamMapToObj.collect(collector);
                                byga bygaVar = new byga();
                                bygaVar.a(ekoe.a);
                                ekfw ekfwVar2 = new ekfw();
                                ekfw ekfwVar3 = new ekfw();
                                int i5 = 0;
                                while (i5 < i4) {
                                    bzar bzarVar = (bzar) ekgbVar5.get(i5);
                                    ekgb ekgbVarC = bzarVar.c();
                                    int size2 = ekgbVarC.size();
                                    for (int i6 = i3; i6 < size2; i6++) {
                                        bscl bsclVarW = ((PartsTable.BindData) ekgbVarC.get(i6)).w();
                                        bsclVarW.J((MessageIdType) ekgbVar6.get(i5));
                                        ekfwVar2.h(new bygc(bzarVar.b(), bsclVarW.a()));
                                    }
                                    bpvd bpvdVarA = bzarVar.a();
                                    if (bpvdVarA != null) {
                                        bpvi bpviVar = new bpvi();
                                        bpviVar.c(bpvdVarA, false, bpvdVarA.cL);
                                        bpviVar.n((MessageIdType) ekgbVar6.get(i5));
                                        ekfwVar3.h(bpviVar.a());
                                    }
                                    i5++;
                                    i3 = 0;
                                }
                                ekgb ekgbVarG2 = ekfwVar2.g();
                                if (ekgbVarG2 == null) {
                                    throw new NullPointerException("Null partAndAssociatedMessageList");
                                }
                                bygaVar.a = ekgbVarG2;
                                bygaVar.a(ekfwVar3.g());
                                ekgb ekgbVar7 = bygaVar.a;
                                if (ekgbVar7 == null || (ekgbVar4 = bygaVar.b) == null) {
                                    StringBuilder sb = new StringBuilder();
                                    if (bygaVar.a == null) {
                                        sb.append(" partAndAssociatedMessageList");
                                    }
                                    if (bygaVar.b == null) {
                                        sb.append(" linkPreviewList");
                                    }
                                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                }
                                byvu byvuVar2 = byvuVar;
                                bygb bygbVar = new bygb(ekgbVar7, ekgbVar4);
                                ekgb ekgbVar8 = bygbVar.a;
                                long[] jArrB2 = dqru.B(PartsTable.d(), 0, true, new BiConsumer() { // from class: bsbz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.BiConsumer
                                    public final void accept(Object obj2, Object obj3) {
                                        PartsTable.BindData bindData2 = (PartsTable.BindData) obj2;
                                        Long l = (Long) obj3;
                                        String[] strArr = PartsTable.a;
                                        if (l.longValue() >= 0) {
                                            bindData2.a = String.valueOf(l);
                                            bindData2.fN(0);
                                        }
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                                        return BiConsumer$CC.$default$andThen(this, biConsumer);
                                    }
                                }, (PartsTable.BindData[]) Collection.EL.stream(ekgbVar8).map(new Function() { // from class: byuo
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        return ((byvt) obj2).b();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).toArray(new IntFunction() { // from class: byup
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.IntFunction
                                    public final Object apply(int i7) {
                                        ekrg ekrgVar = byvu.b;
                                        return new PartsTable.BindData[i7];
                                    }
                                }));
                                if (byvuVar2.p.a() && cpyl.a()) {
                                    final ekfw ekfwVar4 = new ekfw();
                                    for (final int i7 = 0; i7 < i4; i7++) {
                                        final bzar bzarVar2 = (bzar) ekgbVar5.get(i7);
                                        bzarVar2.d().ifPresent(new Consumer() { // from class: byux
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: E */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj2) {
                                                ekrg ekrgVar = byvu.b;
                                                ekfwVar4.h(new cajg(((MessageIdType) ekgbVar6.get(i7)).b(), bzarVar2.e(), (epjf) obj2));
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                    }
                                    cajh cajhVar = byvuVar2.o;
                                    cajhVar.a(ekfwVar4.g(), 2);
                                    ekgb ekgbVar9 = (ekgb) Collection.EL.stream(ekgbVar5).map(new byub()).collect(collector);
                                    ekgbVar9.getClass();
                                    ekgb<bmxf> ekgbVarA = cpuv.a(ekgbVar9);
                                    ArrayList arrayList = new ArrayList(fcva.p(ekgbVarA, 10));
                                    for (bmxf bmxfVar : ekgbVarA) {
                                        String strValueOf = String.valueOf(bmxfVar.k());
                                        String strN = bmxfVar.n();
                                        strN.getClass();
                                        epjd epjdVar = (epjd) epjf.a.createBuilder();
                                        epjdVar.a(bmxfVar.m().name(), evqs.x(bmxfVar.o()));
                                        evsn evsnVarBuild = epjdVar.build();
                                        evsnVarBuild.getClass();
                                        arrayList.add(new cajg(strValueOf, strN, (epjf) evsnVarBuild));
                                    }
                                    cajhVar.a(arrayList, 2);
                                }
                                ekgb ekgbVar10 = bygbVar.b;
                                if (ekgbVar10.isEmpty()) {
                                    i2 = 0;
                                } else {
                                    i2 = 0;
                                    dqru.B(bpxj.c(), 5, false, new BiConsumer() { // from class: bpuv
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.BiConsumer
                                        public final void accept(Object obj2, Object obj3) {
                                            bpvd bpvdVar2 = (bpvd) obj2;
                                            Long l = (Long) obj3;
                                            String[] strArr = bpxj.a;
                                            if (l.longValue() >= 0) {
                                                bpvdVar2.a = l.longValue();
                                                bpvdVar2.fN(0);
                                            }
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                                            return BiConsumer$CC.$default$andThen(this, biConsumer);
                                        }
                                    }, (bpvd[]) Collection.EL.stream(ekgbVar10).toArray(new IntFunction() { // from class: byuq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.IntFunction
                                        public final Object apply(int i8) {
                                            ekrg ekrgVar = byvu.b;
                                            return new bpvd[i8];
                                        }
                                    }));
                                }
                                brdu brduVar = new brdu();
                                brduVar.m(cpyi.RESTORED_FROM_CMS);
                                brec brecVar = new brec();
                                brecVar.t(ekgbVar6);
                                brduVar.W(brecVar);
                                brduVar.ap("bulkRestoreCmsMessageToBugleDb-cmsLifeCycle-restored");
                                brduVar.b().e();
                                if (jArrB2 == null) {
                                    throw new cpyv(80, "Returned part ids list from bugle bulk insertion is null!", cpyz.NO_RETRY);
                                }
                                int i8 = ((ekoe) ekgbVar8).c;
                                if (jArrB2.length != i8) {
                                    throw new cpyv(81, "Returned parts id size is different from Part data list size!", cpyz.NO_RETRY);
                                }
                                if (byvuVar2.s.a()) {
                                    return;
                                }
                                while (i2 < i8) {
                                    long j = jArrB2[i2];
                                    byvt byvtVar = (byvt) ekgbVar8.get(i2);
                                    if (le.p(byvtVar.b().I())) {
                                        byvuVar2.r.b(byvtVar.b().v(), byvtVar.a().U(), String.valueOf(j), byvuVar2.k.a(), true);
                                    }
                                    i2++;
                                }
                            }
                        });
                    } catch (RuntimeException e) {
                        if ((e instanceof cpyv) && ((cpyv) e).b == cpyz.RETRY) {
                            throw e;
                        }
                        ekrw ekrwVarJ = byvu.b.j();
                        ekrwVarJ.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "bulkRestoreCmsMessagesWithIterativeFallback", (char) 623, "CmsMessageObjectConsumerDelegate.java")).q("Bulk insert failed with non retriable exception. Falling back to iterative insert.");
                        if (((eoth) ((aqew) byvuVar.y).a.b()).a("bugle.log_restore_failure_for_iterative_fallback")) {
                            byvuVar.x.w(2, 0, e, 0, null);
                        }
                        int i2 = ((ekoe) ekgbVarG).c;
                        for (int i3 = 0; i3 < i2; i3++) {
                            bzar bzarVar = (bzar) ekgbVarG.get(i3);
                            try {
                                byvuVar.h(bzarVar.b(), bzarVar.c(), (epjf) (bzarVar.d().isPresent() ? bzarVar.d().get() : epjf.a), bzarVar.e(), true);
                            } catch (RuntimeException e2) {
                                eqnd eqndVar = (eqnd) ekgpVar.get(bzarVar.e());
                                eqndVar.getClass();
                                ekgiVar2.i(eqndVar, e2);
                            }
                        }
                    }
                }
                optional.ifPresent(new Consumer() { // from class: byuj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        ekrg ekrgVar = byvu.b;
                        ((cark) obj2).a("BugleDb bulk insert");
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return ekgiVar2.c();
            }
        }, eoscVar).i(new eooz() { // from class: byvc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ekgp ekgpVar2 = (ekgp) obj;
                if (ekgpVar2.isEmpty()) {
                    return eijx.e(ekgpVar2);
                }
                ArrayList arrayList = new ArrayList();
                final ekgi ekgiVar2 = new ekgi();
                ekqg ekqgVarListIterator = ekgpVar2.entrySet().listIterator();
                while (true) {
                    byvu byvuVar = this.a;
                    if (!ekqgVarListIterator.hasNext()) {
                        return eijx.j(arrayList).a(new Callable() { // from class: bytt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return ekgiVar2.c();
                            }
                        }, byvuVar.f);
                    }
                    Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                    if (entry.getValue() instanceof bzyy) {
                        java.util.Map map6 = map4;
                        java.util.Map map7 = map3;
                        java.util.Map map8 = map;
                        final eqnd eqndVar = (eqnd) entry.getKey();
                        String str = eqndVar.c;
                        MessageIdType messageIdType = ((bzyy) entry.getValue()).a;
                        MessagesTable.BindData bindData = (MessagesTable.BindData) map8.get(str);
                        bindData.getClass();
                        ekgb ekgbVar2 = (ekgb) map7.get(str);
                        ekgbVar2.getClass();
                        epjf epjfVar = (epjf) map6.get(str);
                        epjfVar.getClass();
                        arrayList.add(byvuVar.b(messageIdType, bindData, ekgbVar2, epjfVar, str, true).e(Exception.class, new ejvr() { // from class: byts
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                ekrg ekrgVar = byvu.b;
                                ekgiVar2.i(eqndVar, (Exception) obj2);
                                return null;
                            }
                        }, byvuVar.f));
                    } else {
                        ekgiVar2.j(entry);
                    }
                }
            }
        }, eoscVar);
        if (this.t.a()) {
            eijuVarI2 = eijuVarI2.i(new eooz() { // from class: byve
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    final ekgp ekgpVar2 = (ekgp) obj;
                    final java.util.Map map6 = map5;
                    final byvu byvuVar = this.a;
                    final ekgp ekgpVar3 = ekgpVar;
                    eiju eijuVarH = eijuVarI.h(new ejvr() { // from class: byvi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            eieu eieuVarK = eiiy.k("CmsMessageObjectConsumerDelegate#deleteMessagesWithPartsFromSameConversation");
                            ekgp ekgpVar4 = ekgpVar3;
                            java.util.Map map7 = map6;
                            ekgp ekgpVar5 = ekgpVar2;
                            byvu byvuVar2 = byvuVar;
                            try {
                                ekgi ekgiVar2 = new ekgi();
                                ekgiVar2.g(ekgpVar5);
                                for (Map.Entry entry : map7.entrySet()) {
                                    String str = (String) entry.getKey();
                                    final ekhx ekhxVarG = ((ekhv) entry.getValue()).g();
                                    if (!ekhxVarG.isEmpty()) {
                                        brdr brdrVarD = MessagesTable.d();
                                        brdrVarD.A("CmsMessageObjectConsumerDelegate#deleteMessagesWithPartsFromSameConversation");
                                        brdrVarD.h(new Function() { // from class: bytx
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj3) {
                                                brec brecVar = (brec) obj3;
                                                ekrg ekrgVar = byvu.b;
                                                brecVar.g(ekhxVarG);
                                                return brecVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        ekgb ekgbVarG = brdrVarD.b().g();
                                        try {
                                            ekrw ekrwVarH = byvu.b.h();
                                            ekrwVarH.X(eksq.a, "BugleCms");
                                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteMessagesWithPartsFromSameConversation", 1980, "CmsMessageObjectConsumerDelegate.java")).D("%s: Deleting messages with parts from same conversation: %s", "CmsMessageObjectConsumerDelegate", str);
                                            byvuVar2.l.f(ekgbVarG);
                                        } catch (RuntimeException e) {
                                            ekrw ekrwVarJ = byvu.b.j();
                                            ekrwVarJ.X(eksq.a, "BugleCms");
                                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteMessagesWithPartsFromSameConversation", 1988, "CmsMessageObjectConsumerDelegate.java")).D("%s: Failed to delete messages with parts from same conversation: %s", "CmsMessageObjectConsumerDelegate", str);
                                            ekqg ekqgVarListIterator = ekhxVarG.listIterator();
                                            while (ekqgVarListIterator.hasNext()) {
                                                eqnd eqndVar = (eqnd) ekgpVar4.get((String) ekqgVarListIterator.next());
                                                eqndVar.getClass();
                                                ekgiVar2.i(eqndVar, e);
                                            }
                                        }
                                    }
                                }
                                eieuVarK.close();
                                return ekgiVar2;
                            } finally {
                            }
                        }
                    }, byvuVar.e);
                    ejvr ejvrVar = new ejvr() { // from class: byvj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            return ((ekgi) obj2).b();
                        }
                    };
                    eosc eoscVar2 = byvuVar.f;
                    return eijuVarH.h(ejvrVar, eoscVar2).e(Exception.class, new ejvr() { // from class: byvk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            ekrw ekrwVarJ = byvu.b.j();
                            ekrwVarJ.X(eksq.a, "BugleCms");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g((Exception) obj2)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsMessageObjectConsumerDelegate", "deleteMessagesWithPartsFromSameConversation", 2005, "CmsMessageObjectConsumerDelegate.java")).t("%s: Failed to deleteMessagesWithPartsFromSameConversation", "CmsMessageObjectConsumerDelegate");
                            return ekgpVar2;
                        }
                    }, eoscVar2);
                }
            }, eoscVar);
        }
        return this.w.a() ? eijuVarI2.i(new eooz() { // from class: byvf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final ekgp ekgpVar2 = (ekgp) obj;
                return this.a.v.b().h(new ejvr() { // from class: byta
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        ekrg ekrgVar = byvu.b;
                        return ekgpVar2;
                    }
                }, eoqg.a);
            }
        }, eoqgVar) : eijuVarI2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(bypb bypbVar, MessagesTable.BindData bindData, String str, Optional optional) {
        if (bypbVar.c()) {
            ConversationIdType conversationIdTypeD = bindData.D();
            if (optional.isEmpty()) {
                throw new byvz(String.format("duplicate message found, but the duplicate message id is not set. cmsId: %s", str), cpyz.NO_RETRY);
            }
            if (conversationIdTypeD.b()) {
                throw new byvv(String.format("ConversationId is not set for message: %s, cmsId: %s", optional.get(), str), cpyz.NO_RETRY);
            }
            bxlc bxlcVar = this.i;
            Object obj = optional.get();
            String[] strArr = MessagesTable.a;
            bxlcVar.l(conversationIdTypeD, (MessageIdType) obj, "messages");
        }
        fcsu fcsuVar = this.m;
        ((ains) fcsuVar.b()).e("Bugle.Cms.Restore.Message.Outcome", bypbVar.e() - 1);
        ((ains) fcsuVar.b()).g("Bugle.Cms.Restore.Message.DuplicateSearchDuration", this.n.a() - bypbVar.a());
    }
}
