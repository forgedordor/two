package defpackage;

import android.content.Context;
import android.database.MatrixCursor;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.BiFunction$CC;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byos {
    public static final cqce a = cqce.g("BugleCms", "CmsConversationConsumerDelegate");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate");
    public static final bopq[] c;
    public final cpmc d;
    public final cppe e;
    public final byxd f;
    public final ains g;
    public final eosc h;
    public final eosc i;
    public final byox j;
    public final fcsu k;
    public final cajh l;
    public final caim m;
    public final dqsn n;
    public final aukz o;
    public final bzap p;
    public final appa q;
    public final aqfk r;
    public final fcsu s;
    private final bzwj t;
    private final bywk u;
    private final apow v;
    private final aurx w;
    private final cogw x;
    private final appc y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        bopp boppVar = botm.c;
        c = new bopq[]{boppVar.a, boppVar.c, boppVar.Z, boppVar.q, boppVar.g, boppVar.d, boppVar.N, boppVar.aa, boppVar.al, boppVar.r, boppVar.as, boppVar.aw};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byos(appa appaVar, cpmc cpmcVar, bzwj bzwjVar, cppe cppeVar, byxd byxdVar, bywk bywkVar, aurx aurxVar, apow apowVar, ains ainsVar, byox byoxVar, cajh cajhVar, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar, bzap bzapVar, dqsn dqsnVar, cogw cogwVar, caim caimVar, aukz aukzVar, appc appcVar, aqfk aqfkVar, fcsu fcsuVar2) {
        this.q = appaVar;
        this.d = cpmcVar;
        this.t = bzwjVar;
        this.e = cppeVar;
        this.f = byxdVar;
        this.u = bywkVar;
        this.v = apowVar;
        this.w = aurxVar;
        this.g = ainsVar;
        this.j = byoxVar;
        this.l = cajhVar;
        this.h = eoscVar;
        this.i = eoscVar2;
        this.k = fcsuVar;
        this.p = bzapVar;
        this.n = dqsnVar;
        this.x = cogwVar;
        this.m = caimVar;
        this.o = aukzVar;
        this.y = appcVar;
        this.r = aqfkVar;
        this.s = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgp e(Collection collection, Map map, cpyi cpyiVar, final Map map2) {
        if (!collection.isEmpty()) {
            bopp boppVar = botm.c;
            bopq bopqVar = boppVar.a;
            bopq[] bopqVarArr = {bopqVar, boppVar.al};
            try {
                MatrixCursor matrixCursor = new MatrixCursor((String[]) DesugarArrays.stream(bopqVarArr).map(new Function() { // from class: byno
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        cqce cqceVar = byos.a;
                        String strD = ((bopq) obj).d();
                        strD.getClass();
                        return strD;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).toArray(new IntFunction() { // from class: bynp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i) {
                        cqce cqceVar = byos.a;
                        return new String[i];
                    }
                }));
                try {
                    final ArrayList arrayList = new ArrayList();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        bojh bojhVar = (bojh) map.get((String) it.next());
                        if (bojhVar != null) {
                            ConversationIdType conversationIdTypeC = bojhVar.C();
                            matrixCursor.addRow(new Object[]{Long.valueOf(conversationIdTypeC.a), Integer.valueOf(cpyiVar.ordinal())});
                            arrayList.add(conversationIdTypeC);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ekgp ekgpVar = ekoj.a;
                        matrixCursor.close();
                        return ekgpVar;
                    }
                    bote boteVar = new bote();
                    boteVar.ap("CmsConversationConsumerDelegate-update");
                    boteVar.ad(new Function() { // from class: bynq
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
                            cqce cqceVar = byos.a;
                            botlVar.u(arrayList);
                            return botlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    Stream streamSkip = DesugarArrays.stream(bopqVarArr).skip(1L);
                    int i = ekgb.d;
                    ekgb ekgbVar = (ekgb) streamSkip.collect(ekcv.a);
                    Context context = dqru.b;
                    boteVar.ao(ekgbVar, matrixCursor, new dqxl("$R = $V", new Object[]{"_I._id", bopqVar}));
                    boteVar.b().t(5);
                    matrixCursor.close();
                } finally {
                }
            } catch (RuntimeException e) {
                return (ekgp) Collection.EL.stream(collection).collect(ekcv.a(new Function() { // from class: bynr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        cqce cqceVar = byos.a;
                        ejwj ejwjVar = (ejwj) map2.get((String) obj);
                        ejwjVar.getClass();
                        return (eqjv) ejwjVar.a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: byns
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        cqce cqceVar = byos.a;
                        return e;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }));
            }
        }
        return ekoj.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final eqjv eqjvVar, final boolean z) {
        eiju eijuVarH = eijx.h(new eooy() { // from class: byop
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final byos byosVar = this.a;
                cppe cppeVar = byosVar.e;
                final eqjv eqjvVar2 = eqjvVar;
                final cppr cpprVarA = cppeVar.a(eqjvVar2);
                ekhx ekhxVarD = cpprVarA.d();
                boolean zIsEmpty = ekhxVarD.isEmpty();
                final boolean z2 = z;
                if (zIsEmpty) {
                    return byosVar.d(cpprVarA, eqjvVar2, z2);
                }
                cqbd cqbdVarC = byos.a.c();
                cqbdVarC.I("Encountered unknown cms_ids in participants list for conversation.");
                cqbdVarC.b(barn.b(eqjvVar2.c).a);
                cqbdVarC.y("missingParticipantCount", ekhxVarD.size());
                cqbdVarC.r();
                eiju eijuVarE = byosVar.d.e(ekhxVarD.g());
                eooz eoozVar = new eooz() { // from class: bynt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        final byos byosVar2;
                        ekgp ekgpVar = (ekgp) obj;
                        ekqg ekqgVarListIterator = ekgpVar.entrySet().listIterator();
                        boolean z3 = true;
                        while (true) {
                            byosVar2 = byosVar;
                            if (!ekqgVarListIterator.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                            if (((Optional) entry.getValue()).isPresent()) {
                                byosVar2.g.e("Bugle.Cms.Restore.RestoreParticipantFromConversationConsumer", 1);
                            } else {
                                cqbd cqbdVarE = byos.a.e();
                                cqbdVarE.I("Could not find participant for conversation");
                                cqbdVarE.A("participantId", entry.getKey());
                                cqbdVarE.r();
                                byosVar2.g.e("Bugle.Cms.Restore.RestoreParticipantFromConversationConsumer", 2);
                                z3 = false;
                            }
                        }
                        if (!z3) {
                            throw new byoq();
                        }
                        final boolean z4 = z2;
                        Stream map = Collection.EL.stream(ekgpVar.values()).flatMap(new Function() { // from class: bymx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return ((Optional) obj2).stream();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).map(new Function() { // from class: bymz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return byosVar2.f.f((eqnl) obj2, z4);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        int i = ekgb.d;
                        return eijx.l((Iterable) map.collect(ekcv.a)).a(new Callable() { // from class: byna
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                cqce cqceVar = byos.a;
                                return null;
                            }
                        }, byosVar2.h).f(Exception.class, new eooz() { // from class: bynb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) throws Exception {
                                Exception exc = (Exception) obj2;
                                byosVar2.g.e("Bugle.Cms.Restore.RestoreParticipantFromConversationConsumer", 2);
                                throw exc;
                            }
                        }, byosVar2.i);
                    }
                };
                eosc eoscVar = byosVar.h;
                return eijuVarE.i(eoozVar, eoscVar).e(cpma.class, new ejvr() { // from class: bynv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        byos.a.s("Exception when looking up CMS participants", (cpma) obj);
                        throw new byoq();
                    }
                }, eoscVar).i(new eooz() { // from class: bymp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return byosVar.d(cpprVarA, eqjvVar2, z2);
                    }
                }, eoscVar);
            }
        }, this.h);
        return this.q.a() ? eijuVarH.i(new eooz() { // from class: bylt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.p.a().h(new ejvr() { // from class: bynn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cqce cqceVar = byos.a;
                        return null;
                    }
                }, eoqg.a);
            }
        }, eoqg.a) : eijuVarH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(final ekgb ekgbVar, final Optional optional) {
        if (ekgbVar.isEmpty()) {
            return eijx.e(ekoj.a);
        }
        eiju eijuVarF = eijx.h(new eooy() { // from class: byml
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final byos byosVar;
                eiju eijuVarE;
                final HashMap map = new HashMap();
                final ekgi ekgiVar = new ekgi();
                ekhv ekhvVar = new ekhv();
                ekha ekhaVar = new ekha();
                final ekgb ekgbVar2 = ekgbVar;
                int size = ekgbVar2.size();
                int i = 0;
                while (true) {
                    byosVar = this.a;
                    if (i >= size) {
                        break;
                    }
                    eqjv eqjvVar = (eqjv) ekgbVar2.get(i);
                    String str = eqjvVar.c;
                    try {
                        cppr cpprVarA = byosVar.e.a(eqjvVar);
                        ekhx ekhxVarD = cpprVarA.d();
                        ekhvVar.j(ekhxVarD);
                        ekqg ekqgVarListIterator = ekhxVarD.listIterator();
                        while (ekqgVarListIterator.hasNext()) {
                            ekhaVar.l((String) ekqgVarListIterator.next(), eqjvVar);
                        }
                        map.put(str, new ejwj(eqjvVar, cpprVarA));
                    } catch (RuntimeException e) {
                        ekrw ekrwVarJ = byos.b.j();
                        ekrwVarJ.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "prepareForConversationRestore", 975, "CmsConversationConsumerDelegate.java")).t("Failed to prepare a conversation to restore %s.", str);
                        ekgiVar.i(eqjvVar, e);
                    }
                    i++;
                }
                final ekhe ekheVarF = ekhaVar.f();
                final ekgb ekgbVarG = ekhvVar.g().g();
                eiju eijuVarE2 = eijx.e(null);
                if (!ekgbVarG.isEmpty()) {
                    if (ekgbVarG.isEmpty()) {
                        eijuVarE = eijx.e(ekoj.a);
                    } else {
                        final Optional optional2 = optional;
                        eijuVarE = byosVar.d.e(ekgbVarG).i(new eooz() { // from class: bymq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                ekgp ekgpVar = (ekgp) obj;
                                final ekgi ekgiVar2 = new ekgi();
                                ekqg ekqgVarListIterator2 = ekgpVar.entrySet().listIterator();
                                while (ekqgVarListIterator2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) ekqgVarListIterator2.next();
                                    if (((Optional) entry.getValue()).isEmpty()) {
                                        ekrw ekrwVarH = byos.b.h();
                                        ekrwVarH.X(eksq.a, "BugleCms");
                                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "fetchMissingParticipantsFromCmsForBatch", 1145, "CmsConversationConsumerDelegate.java")).t("Could not find participant:%s for conversation restore.", entry.getKey());
                                        ekgiVar2.i((String) entry.getKey(), new byoq());
                                    }
                                }
                                Optional optional3 = optional2;
                                ekgb ekgbVar3 = ekgbVarG;
                                final byos byosVar2 = byosVar;
                                Stream map2 = Collection.EL.stream(ekgpVar.values()).filter(new Predicate() { // from class: byms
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
                                        return ((Optional) obj2).isPresent();
                                    }
                                }).map(new Function() { // from class: bymt
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        return (eqnl) ((Optional) obj2).get();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                int i2 = ekgb.d;
                                ekgb ekgbVar4 = (ekgb) map2.collect(ekcv.a);
                                final int size2 = ekgbVar3.size();
                                return byosVar2.f.a(ekgbVar4, optional3, false).h(new ejvr() { // from class: bymu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        ekgp ekgpVar2 = (ekgp) obj2;
                                        boolean zIsEmpty = ekgpVar2.isEmpty();
                                        final byos byosVar3 = byosVar2;
                                        if (!zIsEmpty) {
                                            Collection.EL.stream(ekgpVar2.entrySet()).limit(5L).forEach(new Consumer() { // from class: byoj
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj3) {
                                                    Map.Entry entry2 = (Map.Entry) obj3;
                                                    byosVar3.o.w(4, 0, (Throwable) entry2.getValue(), 0, ((eqnl) entry2.getKey()).c);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                            throw new cpyv(12, cpyz.RETRY);
                                        }
                                        ekgp ekgpVarB = ekgiVar2.b();
                                        if (!ekgpVarB.isEmpty()) {
                                            byosVar3.g.f("Bugle.Cms.Restore.RestoreParticipantFromConversationConsumer", 2, ((ekoj) ekgpVarB).d);
                                        }
                                        if (size2 > ((ekoj) ekgpVarB).d) {
                                            byosVar3.g.f("Bugle.Cms.Restore.RestoreParticipantFromConversationConsumer", 1, r0 - r3);
                                        }
                                        return ekgpVarB;
                                    }
                                }, byosVar2.i);
                            }
                        }, byosVar.h).e(cpma.class, new ejvr() { // from class: bymr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                ekrw ekrwVarJ2 = byos.b.j();
                                ekrwVarJ2.X(eksq.a, "BugleCms");
                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g((cpma) obj)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "fetchMissingParticipantsFromCmsForBatch", 1207, "CmsConversationConsumerDelegate.java")).q("Exception when looking up CMS participants");
                                throw new byoq();
                            }
                        }, byosVar.i);
                    }
                    eijuVarE2 = eijuVarE.h(new ejvr() { // from class: byoe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            cqce cqceVar = byos.a;
                            ekqg ekqgVarListIterator2 = ((ekgp) obj).entrySet().listIterator();
                            while (ekqgVarListIterator2.hasNext()) {
                                ekhe ekheVar = ekheVarF;
                                Map.Entry entry = (Map.Entry) ekqgVarListIterator2.next();
                                ekqg ekqgVarListIterator3 = ekheVar.c((String) entry.getKey()).listIterator();
                                while (ekqgVarListIterator3.hasNext()) {
                                    Map map2 = map;
                                    ekgi ekgiVar2 = ekgiVar;
                                    eqjv eqjvVar2 = (eqjv) ekqgVarListIterator3.next();
                                    ekgiVar2.i(eqjvVar2, (Exception) entry.getValue());
                                    map2.remove(eqjvVar2.c);
                                }
                            }
                            return null;
                        }
                    }, byosVar.i);
                }
                final eiju eijuVarH = eijuVarE2.h(new ejvr() { // from class: byok
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        final byos byosVar2 = byosVar;
                        boolean zA = ((eoth) ((aqes) byosVar2.r).a.b()).a("bugle.enable_batch_conversation_restore");
                        final HashMap map2 = map;
                        final ekgi ekgiVar2 = ekgiVar;
                        if (!zA) {
                            return (ekgp) byosVar2.n.b(new ejxr() { // from class: bymv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejxr
                                public final Object get() {
                                    String str2;
                                    ConversationIdType conversationIdTypeA;
                                    ekgi ekgiVar3 = new ekgi();
                                    HashMap map3 = map2;
                                    Iterator it = map3.entrySet().iterator();
                                    while (true) {
                                        ekgi ekgiVar4 = ekgiVar2;
                                        byos byosVar3 = byosVar2;
                                        if (!it.hasNext()) {
                                            final ekgp ekgpVarC = ekgiVar3.c();
                                            cajh cajhVar = byosVar3.l;
                                            Stream map4 = Collection.EL.stream(map3.entrySet()).filter(new Predicate() { // from class: bynd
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
                                                    Map.Entry entry = (Map.Entry) obj2;
                                                    cqce cqceVar = byos.a;
                                                    return ekgpVarC.containsKey(entry.getKey()) && ((ejwj) entry.getValue()).b != null;
                                                }
                                            }).map(new Function() { // from class: byne
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    Map.Entry entry = (Map.Entry) obj2;
                                                    cqce cqceVar = byos.a;
                                                    String str3 = (String) entry.getKey();
                                                    cppd cppdVar = (cppd) ((ejwj) entry.getValue()).b;
                                                    ConversationIdType conversationIdType = (ConversationIdType) ekgpVarC.get(str3);
                                                    conversationIdType.getClass();
                                                    return new cajg(conversationIdType.a(), str3, cppdVar.e());
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            int i2 = ekgb.d;
                                            cajhVar.a((List) map4.collect(ekcv.a), 3);
                                            return ekgiVar4.b();
                                        }
                                        Map.Entry entry = (Map.Entry) it.next();
                                        String str3 = (String) entry.getKey();
                                        try {
                                            cppd cppdVar = (cppd) ((ejwj) entry.getValue()).b;
                                            caim caimVar = byosVar3.m;
                                            cppdVar.getClass();
                                            str3.getClass();
                                            bojl bojlVarF = cppdVar.a().F();
                                            bojlVarF.as(new cnqj());
                                            bojh bojhVarA = bojlVarF.a();
                                            if (bojhVarA.k() == 2) {
                                                bojhVarA.getClass();
                                                bojl bojlVarF2 = bojhVarA.F();
                                                bojlVarF2.ak(caimVar.f.a(bojhVarA, bojhVarA.S()));
                                                bojh bojhVarA2 = bojlVarF2.a();
                                                cicq cicqVarW = cicr.w();
                                                bojhVarA2.getClass();
                                                caim.k(cicqVarW, bojhVarA2);
                                                ekgb ekgbVarC = cppdVar.c();
                                                ekgbVarC.getClass();
                                                ArrayList arrayList = new ArrayList(fcva.p(ekgbVarC, 10));
                                                Iterator<E> it2 = ekgbVarC.iterator();
                                                while (it2.hasNext()) {
                                                    arrayList.add(Long.valueOf(((bohm) it2.next()).k()));
                                                }
                                                final ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                                                Iterator it3 = arrayList.iterator();
                                                while (it3.hasNext()) {
                                                    arrayList2.add(String.valueOf(((Number) it3.next()).longValue()));
                                                }
                                                bsbo bsboVarE = ParticipantsTable.e();
                                                bsboVarE.A("CmsConversationRestoreBcmProxy#loadParticipants");
                                                bsboVarE.h(new Function() { // from class: caib
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        bsbx bsbxVar = (bsbx) obj2;
                                                        bsbxVar.m(arrayList2);
                                                        return bsbxVar;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                cicqVarW.r(bsboVarE.b().z());
                                                ((ciai) cicqVarW).e = 3;
                                                conversationIdTypeA = caimVar.b(cicqVarW, cppdVar, bojhVarA2, false);
                                                str2 = str3;
                                            } else {
                                                bojhVarA.getClass();
                                                long jA = caimVar.j.a();
                                                Optional optionalR = caimVar.b.r(caimVar.c(cppdVar));
                                                epjf epjfVar = epjf.a;
                                                optionalR.getClass();
                                                epjfVar.getClass();
                                                conversationIdTypeA = caimVar.a(optionalR, bojhVarA, epjfVar, jA, cppdVar, str3, false);
                                                str2 = str3;
                                            }
                                            try {
                                                if (byosVar3.q.a() && cppdVar.f()) {
                                                    byosVar3.p.e(str2);
                                                }
                                                ekgiVar3.i(str2, conversationIdTypeA);
                                            } catch (RuntimeException e2) {
                                                e = e2;
                                                ekgiVar4.i((eqjv) ((ejwj) entry.getValue()).a, e);
                                                ekrw ekrwVarJ2 = byos.b.j();
                                                ekrwVarJ2.X(eksq.a, "BugleCms");
                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "runConversationRestoreUsingBcm", 902, "CmsConversationConsumerDelegate.java")).t("Restore conversation failed for cmsId:%s", str2);
                                            }
                                        } catch (RuntimeException e3) {
                                            e = e3;
                                            str2 = str3;
                                        }
                                    }
                                }
                            });
                        }
                        final ekgp ekgpVar = (ekgp) Collection.EL.stream(map2.entrySet()).collect(ekcv.a(new bymc(), new Function() { // from class: bymn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                cppd cppdVar = (cppd) ((ejwj) ((Map.Entry) obj2).getValue()).b;
                                cppdVar.getClass();
                                bojh bojhVarA = cppdVar.a();
                                byos byosVar3 = byosVar2;
                                if (byosVar3.q.a() && cppdVar.f()) {
                                    bzap bzapVar = byosVar3.p;
                                    String strS = bojhVarA.S();
                                    strS.getClass();
                                    bzapVar.e(strS);
                                }
                                return bojhVarA;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }));
                        return (ekgp) byosVar2.n.c("runBatchedConversationRestore", new ejxr() { // from class: bync
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:110:0x05db */
                            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:120:0x05eb */
                            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:148:0x048c */
                            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:77:0x0413 */
                            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:81:0x0419 */
                            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                            /* JADX DEBUG: Type inference failed for r10v1. Raw type applied. Possible types: V */
                            /* JADX DEBUG: Type inference failed for r11v1. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
                            /* JADX DEBUG: Type inference failed for r3v12. Raw type applied. Possible types: java.util.Set<K>, java.util.Set */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:128:0x06c4 A[LOOP:3: B:126:0x06be->B:128:0x06c4, LOOP_END] */
                            /* JADX WARN: Removed duplicated region for block: B:148:0x048c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:92:0x0486  */
                            /* JADX WARN: Type inference failed for: r19v10 */
                            /* JADX WARN: Type inference failed for: r19v14 */
                            /* JADX WARN: Type inference failed for: r19v15 */
                            /* JADX WARN: Type inference failed for: r19v16 */
                            /* JADX WARN: Type inference failed for: r19v17 */
                            /* JADX WARN: Type inference failed for: r19v18 */
                            /* JADX WARN: Type inference failed for: r19v5 */
                            /* JADX WARN: Type inference failed for: r19v6 */
                            /* JADX WARN: Type inference failed for: r19v7 */
                            /* JADX WARN: Type inference failed for: r19v8 */
                            /* JADX WARN: Type inference failed for: r19v9 */
                            @Override // defpackage.ejxr
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object get() throws Throwable {
                                ekgp ekgpVar2;
                                java.util.Collection collection;
                                java.util.Collection collection2;
                                java.util.Collection collection3;
                                ekgp ekgpVar3;
                                java.util.Collection collection4;
                                ?? r19;
                                ekgp ekgpVar4;
                                MatrixCursor matrixCursor;
                                final ArrayList arrayList;
                                Iterator it;
                                int i2;
                                Iterator it2;
                                ekgi ekgiVar3 = new ekgi();
                                ekgi ekgiVar4 = new ekgi();
                                String[] strArr = boiv.a;
                                boiq boiqVar = new boiq(boiv.a);
                                boiqVar.A("findExistingConversationsInBugleDb");
                                boiqVar.d(new Function() { // from class: bylu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        boic boicVar = (boic) obj2;
                                        cqce cqceVar = byos.a;
                                        return new boid[]{boicVar.a, boicVar.b};
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                bsbo bsboVarE = ParticipantsTable.e();
                                bsboVarE.f(new Function() { // from class: bylz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cqce cqceVar = byos.a;
                                        return ((brzh) obj2).E;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                bsbm bsbmVarB = bsboVarE.b();
                                brzi brziVar = ParticipantsTable.c.a;
                                boic boicVar = boiv.c;
                                boiqVar.G(dqts.i(bsbmVarB, brziVar, boicVar.b));
                                botb botbVarE = botm.e();
                                botbVarE.g(new Function() { // from class: byma
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cqce cqceVar = byos.a;
                                        return ((bopp) obj2).aa;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                bosz boszVarB = botbVarE.b();
                                bopq bopqVar = botm.c.a;
                                boid boidVar = boicVar.a;
                                boiqVar.G(dqts.i(boszVarB, bopqVar, boidVar));
                                boiqVar.w(boidVar);
                                boiqVar.s();
                                boie boieVar = (boie) boiqVar.b().p();
                                while (boieVar.moveToNext()) {
                                    try {
                                        bohm bohmVar = (bohm) boieVar.cQ();
                                        String strAe = ((bojh[]) bohmVar.aH("conversations", new bojh[0]))[0].ae();
                                        if (!TextUtils.isEmpty(strAe)) {
                                            ekgiVar4.i(strAe, bohmVar.n());
                                        }
                                        ekgiVar3.i(Arrays.toString((String[]) DesugarArrays.stream((ParticipantsTable.BindData[]) bohmVar.aH("participants", new ParticipantsTable.BindData[0])).map(new Function() { // from class: bymb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                String strL = ((ParticipantsTable.BindData) obj2).L();
                                                strL.getClass();
                                                return strL;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).sorted().toArray(new IntFunction() { // from class: bymd
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.IntFunction
                                            public final Object apply(int i3) {
                                                cqce cqceVar = byos.a;
                                                return new String[i3];
                                            }
                                        })), boieVar.e());
                                    } finally {
                                    }
                                }
                                final Map map3 = map2;
                                final ekgp ekgpVar5 = ekgpVar;
                                boieVar.close();
                                final ekgp ekgpVarB = ekgiVar4.b();
                                final ekgp ekgpVarB2 = ekgiVar3.b();
                                final ekgp ekgpVar6 = (ekgp) Collection.EL.stream(((ekgp) Collection.EL.stream(map3.entrySet()).collect(ekcv.a(new bymc(), new Function() { // from class: byme
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        ConversationIdType conversationIdType;
                                        Map.Entry entry = (Map.Entry) obj2;
                                        cqce cqceVar = byos.a;
                                        bojh bojhVar = (bojh) ekgpVar5.get(entry.getKey());
                                        bojhVar.getClass();
                                        String strAe2 = bojhVar.ae();
                                        ejwj ejwjVar = (ejwj) entry.getValue();
                                        ejwjVar.getClass();
                                        return (strAe2 == null || strAe2.isEmpty() || (conversationIdType = (ConversationIdType) ekgpVarB.get(strAe2)) == null) ? Optional.ofNullable((ConversationIdType) ekgpVarB2.get(Arrays.toString(Collection.EL.stream(((cppd) ejwjVar.b).b()).sorted().toArray(new IntFunction() { // from class: byls
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.IntFunction
                                            public final Object apply(int i3) {
                                                cqce cqceVar2 = byos.a;
                                                return new String[i3];
                                            }
                                        })))) : Optional.of(conversationIdType);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }))).entrySet()).filter(new Predicate() { // from class: bymf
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
                                        cqce cqceVar = byos.a;
                                        return ((Optional) ((Map.Entry) obj2).getValue()).isPresent();
                                    }
                                }).collect(ekcv.a(new Function() { // from class: bymg
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cqce cqceVar = byos.a;
                                        return (ConversationIdType) ((Optional) ((Map.Entry) obj2).getValue()).orElseThrow();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, new bymc()));
                                botb botbVarE2 = botm.e();
                                botbVarE2.A("findExistingConversationsInBugleDb2");
                                botbVarE2.c(byos.c);
                                botbVarE2.i(new Function() { // from class: bylv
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
                                        cqce cqceVar = byos.a;
                                        botlVar.u(ekgpVar6.keySet());
                                        return botlVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                final Map map4 = (Map) botbVarE2.b().E().collect(Collectors.toMap(new Function() { // from class: bylw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cqce cqceVar = byos.a;
                                        String str2 = (String) ekgpVar6.get(((bojh) obj2).C());
                                        str2.getClass();
                                        return str2;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, Function$CC.identity(), new BinaryOperator() { // from class: bylx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ BiFunction andThen(Function function) {
                                        return BiFunction$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.BiFunction
                                    public final Object apply(Object obj2, Object obj3) {
                                        bojh bojhVar = (bojh) obj2;
                                        cqce cqceVar = byos.a;
                                        return bojhVar;
                                    }
                                }, new Supplier() { // from class: byly
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new HashMap();
                                    }
                                }));
                                ekgi ekgiVar5 = new ekgi();
                                int i3 = 0;
                                for (String str2 : ekgpVar5.keySet()) {
                                    bojh bojhVar = (bojh) ekgpVar5.get(str2);
                                    bojh bojhVar2 = (bojh) map4.get(str2);
                                    if (bojhVar == bojhVar2 || (bojhVar != null && bojhVar2 != null && Objects.equals(bojhVar.Y(), bojhVar2.Y()) && Objects.equals(bojhVar.S(), bojhVar2.S()) && Objects.equals(bojhVar.G(), bojhVar2.G()) && Objects.equals(bojhVar.ah(), bojhVar2.ah()) && Objects.equals(bojhVar.H(), bojhVar2.H()) && bojhVar.n() == bojhVar2.n() && Objects.equals(bojhVar.ae(), bojhVar2.ae()) && Objects.equals(bojhVar.O(), bojhVar2.O()) && bojhVar.x() == bojhVar2.x() && Objects.equals(bojhVar.M(), bojhVar2.M()) && Objects.equals(bojhVar.R(), bojhVar2.R()))) {
                                        i3++;
                                    } else {
                                        ekgiVar5.i(str2, bojhVar);
                                    }
                                }
                                final byos byosVar3 = byosVar2;
                                ains ainsVar = byosVar3.g;
                                ainsVar.f("Bugle.Cms.Restore.Conversation.Outcome", 1, i3);
                                ekgp ekgpVarB3 = ekgiVar5.b();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                for (bojh bojhVar3 : ekgpVarB3.values()) {
                                    if (map4.containsKey(bojhVar3.S())) {
                                        arrayList3.add(bojhVar3);
                                    } else {
                                        arrayList2.add(bojhVar3);
                                    }
                                }
                                ejwj ejwjVar = new ejwj(arrayList2, arrayList3);
                                java.util.Collection collection5 = (java.util.Collection) ejwjVar.a;
                                collection5.getClass();
                                java.util.Collection collection6 = (java.util.Collection) ejwjVar.b;
                                collection6.getClass();
                                if (collection5.isEmpty()) {
                                    ekgpVar3 = ekoj.a;
                                    ekgpVar2 = ekgpVarB3;
                                    collection = collection5;
                                    collection2 = collection6;
                                } else {
                                    try {
                                        bsbo bsboVarE2 = ParticipantsTable.e();
                                        bsboVarE2.A("CmsConversationConsumerDelegate-bulkInsert");
                                        bsboVarE2.h(new Function() { // from class: bynw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                bsbx bsbxVar = (bsbx) obj2;
                                                cqce cqceVar = byos.a;
                                                bsbxVar.e((Iterable) Collection.EL.stream(map3.values()).flatMap(new Function() { // from class: bymw
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj3) {
                                                        cqce cqceVar2 = byos.a;
                                                        return Collection.EL.stream(((cppd) ((ejwj) obj3).b).b());
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).collect(ekcv.b));
                                                return bsbxVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        final ekgp ekgpVar7 = (ekgp) bsboVarE2.b().E().collect(ekcv.a(new Function() { // from class: bynx
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                String strL = ((ParticipantsTable.BindData) obj2).L();
                                                strL.getClass();
                                                return strL;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }, Function$CC.identity()));
                                        Stream map5 = Collection.EL.stream(collection5).map(new Function() { // from class: byny
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                bojh bojhVar4 = (bojh) obj2;
                                                ejwj ejwjVar2 = (ejwj) map3.get(bojhVar4.S());
                                                ejwjVar2.getClass();
                                                final ekgb ekgbVarB = ((cppd) ejwjVar2.b).b();
                                                bojl bojlVarF = bojhVar4.F();
                                                axjf axjfVar = (axjf) byosVar3.s.b();
                                                Stream map6 = Collection.EL.stream(ekgpVar7.entrySet()).filter(new Predicate() { // from class: bymy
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
                                                    public final boolean test(Object obj3) {
                                                        cqce cqceVar = byos.a;
                                                        return ekgbVarB.contains(((Map.Entry) obj3).getKey());
                                                    }
                                                }).map(new Function() { // from class: bynj
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj3) {
                                                        return (ParticipantsTable.BindData) ((Map.Entry) obj3).getValue();
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                int i4 = ekgb.d;
                                                bojlVarF.A(axjfVar.b((List) map6.collect(ekcv.a)).toString());
                                                return bojlVarF.a();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        int i4 = ekgb.d;
                                        java.util.Collection collection7 = (java.util.Collection) map5.collect(ekcv.a);
                                        try {
                                            collection4 = collection7;
                                            try {
                                                collection = collection5;
                                                collection2 = collection6;
                                                try {
                                                    dqru.B(botm.f(), 5, true, new BiConsumer() { // from class: boiy
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.BiConsumer
                                                        public final void accept(Object obj2, Object obj3) {
                                                            bojh bojhVar4 = (bojh) obj2;
                                                            Long l = (Long) obj3;
                                                            String[] strArr2 = botm.a;
                                                            if (l.longValue() >= 0) {
                                                                bojhVar4.a = new ConversationIdType(l.longValue());
                                                                bojhVar4.fN(0);
                                                            }
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                                                            return BiConsumer$CC.$default$andThen(this, biConsumer);
                                                        }
                                                    }, (bojh[]) Collection.EL.stream(collection7).toArray(new IntFunction() { // from class: bynz
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.IntFunction
                                                        public final Object apply(int i5) {
                                                            cqce cqceVar = byos.a;
                                                            return new bojh[i5];
                                                        }
                                                    }));
                                                    map4.putAll((Map) Collection.EL.stream(collection4).collect(ekcv.a(new Function() { // from class: byoa
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            cqce cqceVar = byos.a;
                                                            String strS = ((bojh) obj2).S();
                                                            strS.getClass();
                                                            return strS;
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    }, Function$CC.identity())));
                                                    ArrayList arrayList4 = new ArrayList();
                                                    Iterator it3 = collection4.iterator();
                                                    while (it3.hasNext()) {
                                                        bojh bojhVar4 = (bojh) it3.next();
                                                        ConversationIdType conversationIdTypeC = bojhVar4.C();
                                                        ejwj ejwjVar2 = (ejwj) map3.get(bojhVar4.S());
                                                        ejwjVar2.getClass();
                                                        ekqh it4 = ((cppd) ejwjVar2.b).b().iterator();
                                                        while (it4.hasNext()) {
                                                            String str3 = (String) it4.next();
                                                            Iterator it5 = it3;
                                                            bohr bohrVar = new bohr();
                                                            bohrVar.c(conversationIdTypeC);
                                                            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) ekgpVar7.get(str3);
                                                            bindData.getClass();
                                                            ekgpVar2 = ekgpVarB3;
                                                            ekqh ekqhVar = it4;
                                                            try {
                                                                bohrVar.e(Long.parseLong(bindData.R()));
                                                                arrayList4.add(bohrVar.a());
                                                                it3 = it5;
                                                                ekgpVarB3 = ekgpVar2;
                                                                it4 = ekqhVar;
                                                            } catch (RuntimeException e2) {
                                                                e = e2;
                                                                collection3 = collection4;
                                                                ekrw ekrwVarJ2 = byos.b.j();
                                                                ekrwVarJ2.X(eksq.a, "BugleCms");
                                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "bulkInsert", 705, "CmsConversationConsumerDelegate.java")).t("Failed to bulk insert in conversations, conversation_to_participants, or conversation_participants: %s", Collection.EL.stream(collection3).map(new Function() { // from class: byob
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        cqce cqceVar = byos.a;
                                                                        String strS = ((bojh) obj2).S();
                                                                        strS.getClass();
                                                                        return strS;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }).toArray());
                                                                ekgpVar3 = (ekgp) Collection.EL.stream(collection3).collect(ekcv.a(new Function() { // from class: byoc
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        cqce cqceVar = byos.a;
                                                                        ejwj ejwjVar3 = (ejwj) map3.get(((bojh) obj2).S());
                                                                        ejwjVar3.getClass();
                                                                        return (eqjv) ejwjVar3.a;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }, new Function() { // from class: byod
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        cqce cqceVar = byos.a;
                                                                        return e;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }));
                                                                r19 = collection4;
                                                                ekgi ekgiVar6 = ekgiVar2;
                                                                ekgiVar6.g(ekgpVar3);
                                                                if (collection2.isEmpty()) {
                                                                }
                                                                ekgiVar6.g(ekgpVar4);
                                                                cajh cajhVar = byosVar3.l;
                                                                Stream map6 = Collection.EL.stream(map4.keySet()).map(new Function() { // from class: bynm
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        String str4 = (String) obj2;
                                                                        cqce cqceVar = byos.a;
                                                                        ejwj ejwjVar3 = (ejwj) map3.get(str4);
                                                                        ejwjVar3.getClass();
                                                                        cppd cppdVar = (cppd) ejwjVar3.b;
                                                                        cppdVar.getClass();
                                                                        bojh bojhVar5 = (bojh) map4.get(str4);
                                                                        bojhVar5.getClass();
                                                                        return new cajg(bojhVar5.C().a(), str4, cppdVar.e());
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                });
                                                                int i5 = ekgb.d;
                                                                Collector collector = ekcv.a;
                                                                cajhVar.a((List) map6.collect(collector), i2);
                                                                ekgiVar6.g(byos.e((java.util.Collection) Collection.EL.stream(collection).map(new Function() { // from class: bymh
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        cqce cqceVar = byos.a;
                                                                        String strS = ((bojh) obj2).S();
                                                                        strS.getClass();
                                                                        return strS;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }).collect(collector), map4, cpyi.RESTORED_FROM_CMS, map3));
                                                                ekgiVar6.g(byos.e((java.util.Collection) Collection.EL.stream(collection2).map(new Function() { // from class: bymi
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        cqce cqceVar = byos.a;
                                                                        String strS = ((bojh) obj2).S();
                                                                        strS.getClass();
                                                                        return strS;
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }).collect(collector), map4, cpyi.MERGED_FROM_CMS, map3));
                                                                final ekgp ekgpVar8 = ekgpVar2;
                                                                it2 = ((java.util.Collection) Collection.EL.stream(map4.entrySet()).filter(new Predicate() { // from class: bymj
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
                                                                        cqce cqceVar = byos.a;
                                                                        return ekgpVar8.containsKey(((Map.Entry) obj2).getKey());
                                                                    }
                                                                }).map(new Function() { // from class: bymk
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj2) {
                                                                        return (bojh) ((Map.Entry) obj2).getValue();
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }).collect(collector)).iterator();
                                                                while (it2.hasNext()) {
                                                                }
                                                                return ekgiVar6.b();
                                                            }
                                                        }
                                                    }
                                                    ekgpVar2 = ekgpVarB3;
                                                    boiv.b(5, (bohm[]) arrayList4.toArray(new bohm[0]));
                                                    ArrayList arrayList5 = new ArrayList();
                                                    Iterator it6 = collection4.iterator();
                                                    while (it6.hasNext()) {
                                                        bojh bojhVar5 = (bojh) it6.next();
                                                        ConversationIdType conversationIdTypeC2 = bojhVar5.C();
                                                        ejwj ejwjVar3 = (ejwj) map3.get(bojhVar5.S());
                                                        ejwjVar3.getClass();
                                                        for (ekqh it7 = ((cppd) ejwjVar3.b).b().iterator(); it7.hasNext(); it7 = it7) {
                                                            String str4 = (String) it7.next();
                                                            String[] strArr2 = bocg.a;
                                                            boau boauVar = new boau();
                                                            boauVar.b(conversationIdTypeC2);
                                                            ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) ekgpVar7.get(str4);
                                                            bindData2.getClass();
                                                            boauVar.c(Long.parseLong(bindData2.R()));
                                                            arrayList5.add(boauVar.a());
                                                            it6 = it6;
                                                        }
                                                    }
                                                    bocg.f(5, (boar[]) arrayList5.toArray(new boar[0]));
                                                    ainsVar.f("Bugle.Cms.Restore.Conversation.Outcome", 5, collection4.size());
                                                    ekgpVar3 = ekoj.a;
                                                    r19 = collection4;
                                                } catch (RuntimeException e3) {
                                                    e = e3;
                                                    ekgpVar2 = ekgpVarB3;
                                                }
                                            } catch (RuntimeException e4) {
                                                e = e4;
                                                ekgpVar2 = ekgpVarB3;
                                                collection = collection5;
                                                collection2 = collection6;
                                                collection3 = collection4;
                                                ekrw ekrwVarJ22 = byos.b.j();
                                                ekrwVarJ22.X(eksq.a, "BugleCms");
                                                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ22).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "bulkInsert", 705, "CmsConversationConsumerDelegate.java")).t("Failed to bulk insert in conversations, conversation_to_participants, or conversation_participants: %s", Collection.EL.stream(collection3).map(new Function() { // from class: byob
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        cqce cqceVar = byos.a;
                                                        String strS = ((bojh) obj2).S();
                                                        strS.getClass();
                                                        return strS;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).toArray());
                                                ekgpVar3 = (ekgp) Collection.EL.stream(collection3).collect(ekcv.a(new Function() { // from class: byoc
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        cqce cqceVar = byos.a;
                                                        ejwj ejwjVar32 = (ejwj) map3.get(((bojh) obj2).S());
                                                        ejwjVar32.getClass();
                                                        return (eqjv) ejwjVar32.a;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }, new Function() { // from class: byod
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        cqce cqceVar = byos.a;
                                                        return e;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }));
                                                r19 = collection4;
                                                ekgi ekgiVar62 = ekgiVar2;
                                                ekgiVar62.g(ekgpVar3);
                                                if (collection2.isEmpty()) {
                                                }
                                                ekgiVar62.g(ekgpVar4);
                                                cajh cajhVar2 = byosVar3.l;
                                                Stream map62 = Collection.EL.stream(map4.keySet()).map(new Function() { // from class: bynm
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        String str42 = (String) obj2;
                                                        cqce cqceVar = byos.a;
                                                        ejwj ejwjVar32 = (ejwj) map3.get(str42);
                                                        ejwjVar32.getClass();
                                                        cppd cppdVar = (cppd) ejwjVar32.b;
                                                        cppdVar.getClass();
                                                        bojh bojhVar52 = (bojh) map4.get(str42);
                                                        bojhVar52.getClass();
                                                        return new cajg(bojhVar52.C().a(), str42, cppdVar.e());
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                int i52 = ekgb.d;
                                                Collector collector2 = ekcv.a;
                                                cajhVar2.a((List) map62.collect(collector2), i2);
                                                ekgiVar62.g(byos.e((java.util.Collection) Collection.EL.stream(collection).map(new Function() { // from class: bymh
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        cqce cqceVar = byos.a;
                                                        String strS = ((bojh) obj2).S();
                                                        strS.getClass();
                                                        return strS;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).collect(collector2), map4, cpyi.RESTORED_FROM_CMS, map3));
                                                ekgiVar62.g(byos.e((java.util.Collection) Collection.EL.stream(collection2).map(new Function() { // from class: bymi
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        cqce cqceVar = byos.a;
                                                        String strS = ((bojh) obj2).S();
                                                        strS.getClass();
                                                        return strS;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).collect(collector2), map4, cpyi.MERGED_FROM_CMS, map3));
                                                final ekgp ekgpVar82 = ekgpVar2;
                                                it2 = ((java.util.Collection) Collection.EL.stream(map4.entrySet()).filter(new Predicate() { // from class: bymj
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
                                                        cqce cqceVar = byos.a;
                                                        return ekgpVar82.containsKey(((Map.Entry) obj2).getKey());
                                                    }
                                                }).map(new Function() { // from class: bymk
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        return (bojh) ((Map.Entry) obj2).getValue();
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                }).collect(collector2)).iterator();
                                                while (it2.hasNext()) {
                                                }
                                                return ekgiVar62.b();
                                            }
                                        } catch (RuntimeException e5) {
                                            e = e5;
                                            collection4 = collection7;
                                        }
                                    } catch (RuntimeException e6) {
                                        e = e6;
                                        ekgpVar2 = ekgpVarB3;
                                        collection = collection5;
                                        collection2 = collection6;
                                        collection3 = collection;
                                    }
                                }
                                ekgi ekgiVar622 = ekgiVar2;
                                ekgiVar622.g(ekgpVar3);
                                if (collection2.isEmpty()) {
                                    ekgpVar4 = ekoj.a;
                                    i2 = 3;
                                } else {
                                    try {
                                        try {
                                            bopq[] bopqVarArr = byos.c;
                                            MatrixCursor matrixCursor2 = new MatrixCursor((String[]) DesugarArrays.stream(bopqVarArr).map(new Function() { // from class: bynf
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    cqce cqceVar = byos.a;
                                                    String strD = ((bopq) obj2).d();
                                                    strD.getClass();
                                                    return strD;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).toArray(new IntFunction() { // from class: byng
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.IntFunction
                                                public final Object apply(int i6) {
                                                    cqce cqceVar = byos.a;
                                                    return new String[i6];
                                                }
                                            }));
                                            try {
                                                arrayList = new ArrayList();
                                                it = collection2.iterator();
                                            } catch (Throwable th) {
                                                th = th;
                                                matrixCursor = matrixCursor2;
                                                r19 = 3;
                                            }
                                            while (true) {
                                                i2 = 3;
                                                r19 = 3;
                                                r19 = 3;
                                                r19 = 3;
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                try {
                                                    bojh bojhVar6 = (bojh) it.next();
                                                    bojh bojhVar7 = (bojh) map4.get(bojhVar6.S());
                                                    bojhVar7.getClass();
                                                    ConversationIdType conversationIdTypeC3 = bojhVar7.C();
                                                    MatrixCursor matrixCursor3 = matrixCursor2;
                                                    try {
                                                        bopq[] bopqVarArr2 = bopqVarArr;
                                                        matrixCursor = matrixCursor3;
                                                        try {
                                                            matrixCursor.addRow(new Object[]{Long.valueOf(conversationIdTypeC3.a), bojhVar6.Y(), bojhVar6.S(), Integer.valueOf(bojhVar6.G().ordinal()), bojhVar6.ah(), Integer.valueOf(bojhVar6.H().ordinal()), Integer.valueOf(bojhVar6.n()), bojhVar6.ae(), Integer.valueOf(bojhVar6.O().ordinal()), Long.valueOf(bojhVar6.x()), Integer.valueOf(bojhVar6.M().k), bojhVar6.R()});
                                                            arrayList.add(conversationIdTypeC3);
                                                            matrixCursor2 = matrixCursor;
                                                            bopqVarArr = bopqVarArr2;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        matrixCursor = matrixCursor3;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    matrixCursor = matrixCursor2;
                                                }
                                                th = th2;
                                                Throwable th5 = th;
                                                try {
                                                    matrixCursor.close();
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    th5.addSuppressed(th6);
                                                    throw th5;
                                                }
                                            }
                                            bopq[] bopqVarArr3 = bopqVarArr;
                                            matrixCursor = matrixCursor2;
                                            bote boteVar = new bote();
                                            boteVar.ap("CmsConversationConsumerDelete-bulkUpdate");
                                            boteVar.ad(new Function() { // from class: bynh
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
                                                    cqce cqceVar = byos.a;
                                                    botlVar.u(arrayList);
                                                    return botlVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            Stream streamSkip = DesugarArrays.stream(bopqVarArr3).skip(1L);
                                            int i6 = ekgb.d;
                                            ekgb ekgbVar3 = (ekgb) streamSkip.collect(ekcv.a);
                                            Context context = dqru.b;
                                            boteVar.ao(ekgbVar3, matrixCursor, new dqxl("$R = $V", new Object[]{"_I._id", botm.c.a}));
                                            boteVar.b().t(5);
                                            byosVar3.g.f("Bugle.Cms.Restore.Conversation.Outcome", 4, collection2.size());
                                            matrixCursor.close();
                                            ekgpVar4 = ekoj.a;
                                        } catch (RuntimeException e7) {
                                            e = e7;
                                            r19 = 3;
                                            ekrw ekrwVarJ3 = byos.b.j();
                                            ekrwVarJ3.X(eksq.a, "BugleCms");
                                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "bulkUpdate", 776, "CmsConversationConsumerDelegate.java")).t("Failed to bulk update conversations: %s", Collection.EL.stream(collection2).map(new Function() { // from class: byni
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    cqce cqceVar = byos.a;
                                                    String strS = ((bojh) obj2).S();
                                                    strS.getClass();
                                                    return strS;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).toArray());
                                            ekgpVar4 = (ekgp) Collection.EL.stream(collection2).collect(ekcv.a(new Function() { // from class: bynk
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    cqce cqceVar = byos.a;
                                                    ejwj ejwjVar4 = (ejwj) map3.get(((bojh) obj2).S());
                                                    ejwjVar4.getClass();
                                                    return (eqjv) ejwjVar4.a;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }, new Function() { // from class: bynl
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    cqce cqceVar = byos.a;
                                                    return e;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }));
                                            i2 = r19;
                                            ekgiVar622.g(ekgpVar4);
                                            cajh cajhVar22 = byosVar3.l;
                                            Stream map622 = Collection.EL.stream(map4.keySet()).map(new Function() { // from class: bynm
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    String str42 = (String) obj2;
                                                    cqce cqceVar = byos.a;
                                                    ejwj ejwjVar32 = (ejwj) map3.get(str42);
                                                    ejwjVar32.getClass();
                                                    cppd cppdVar = (cppd) ejwjVar32.b;
                                                    cppdVar.getClass();
                                                    bojh bojhVar52 = (bojh) map4.get(str42);
                                                    bojhVar52.getClass();
                                                    return new cajg(bojhVar52.C().a(), str42, cppdVar.e());
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            int i522 = ekgb.d;
                                            Collector collector22 = ekcv.a;
                                            cajhVar22.a((List) map622.collect(collector22), i2);
                                            ekgiVar622.g(byos.e((java.util.Collection) Collection.EL.stream(collection).map(new Function() { // from class: bymh
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    cqce cqceVar = byos.a;
                                                    String strS = ((bojh) obj2).S();
                                                    strS.getClass();
                                                    return strS;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).collect(collector22), map4, cpyi.RESTORED_FROM_CMS, map3));
                                            ekgiVar622.g(byos.e((java.util.Collection) Collection.EL.stream(collection2).map(new Function() { // from class: bymi
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    cqce cqceVar = byos.a;
                                                    String strS = ((bojh) obj2).S();
                                                    strS.getClass();
                                                    return strS;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).collect(collector22), map4, cpyi.MERGED_FROM_CMS, map3));
                                            final ekgp ekgpVar822 = ekgpVar2;
                                            it2 = ((java.util.Collection) Collection.EL.stream(map4.entrySet()).filter(new Predicate() { // from class: bymj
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
                                                    cqce cqceVar = byos.a;
                                                    return ekgpVar822.containsKey(((Map.Entry) obj2).getKey());
                                                }
                                            }).map(new Function() { // from class: bymk
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    return (bojh) ((Map.Entry) obj2).getValue();
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).collect(collector22)).iterator();
                                            while (it2.hasNext()) {
                                            }
                                            return ekgiVar622.b();
                                        }
                                    } catch (RuntimeException e8) {
                                        e = e8;
                                        ekrw ekrwVarJ32 = byos.b.j();
                                        ekrwVarJ32.X(eksq.a, "BugleCms");
                                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ32).g(e)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "bulkUpdate", 776, "CmsConversationConsumerDelegate.java")).t("Failed to bulk update conversations: %s", Collection.EL.stream(collection2).map(new Function() { // from class: byni
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                String strS = ((bojh) obj2).S();
                                                strS.getClass();
                                                return strS;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).toArray());
                                        ekgpVar4 = (ekgp) Collection.EL.stream(collection2).collect(ekcv.a(new Function() { // from class: bynk
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                ejwj ejwjVar4 = (ejwj) map3.get(((bojh) obj2).S());
                                                ejwjVar4.getClass();
                                                return (eqjv) ejwjVar4.a;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }, new Function() { // from class: bynl
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                return e;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }));
                                        i2 = r19;
                                        ekgiVar622.g(ekgpVar4);
                                        cajh cajhVar222 = byosVar3.l;
                                        Stream map6222 = Collection.EL.stream(map4.keySet()).map(new Function() { // from class: bynm
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                String str42 = (String) obj2;
                                                cqce cqceVar = byos.a;
                                                ejwj ejwjVar32 = (ejwj) map3.get(str42);
                                                ejwjVar32.getClass();
                                                cppd cppdVar = (cppd) ejwjVar32.b;
                                                cppdVar.getClass();
                                                bojh bojhVar52 = (bojh) map4.get(str42);
                                                bojhVar52.getClass();
                                                return new cajg(bojhVar52.C().a(), str42, cppdVar.e());
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        int i5222 = ekgb.d;
                                        Collector collector222 = ekcv.a;
                                        cajhVar222.a((List) map6222.collect(collector222), i2);
                                        ekgiVar622.g(byos.e((java.util.Collection) Collection.EL.stream(collection).map(new Function() { // from class: bymh
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                String strS = ((bojh) obj2).S();
                                                strS.getClass();
                                                return strS;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(collector222), map4, cpyi.RESTORED_FROM_CMS, map3));
                                        ekgiVar622.g(byos.e((java.util.Collection) Collection.EL.stream(collection2).map(new Function() { // from class: bymi
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                cqce cqceVar = byos.a;
                                                String strS = ((bojh) obj2).S();
                                                strS.getClass();
                                                return strS;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(collector222), map4, cpyi.MERGED_FROM_CMS, map3));
                                        final ekgp ekgpVar8222 = ekgpVar2;
                                        it2 = ((java.util.Collection) Collection.EL.stream(map4.entrySet()).filter(new Predicate() { // from class: bymj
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
                                                cqce cqceVar = byos.a;
                                                return ekgpVar8222.containsKey(((Map.Entry) obj2).getKey());
                                            }
                                        }).map(new Function() { // from class: bymk
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                return (bojh) ((Map.Entry) obj2).getValue();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(collector222)).iterator();
                                        while (it2.hasNext()) {
                                        }
                                        return ekgiVar622.b();
                                    }
                                }
                                ekgiVar622.g(ekgpVar4);
                                cajh cajhVar2222 = byosVar3.l;
                                Stream map62222 = Collection.EL.stream(map4.keySet()).map(new Function() { // from class: bynm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        String str42 = (String) obj2;
                                        cqce cqceVar = byos.a;
                                        ejwj ejwjVar32 = (ejwj) map3.get(str42);
                                        ejwjVar32.getClass();
                                        cppd cppdVar = (cppd) ejwjVar32.b;
                                        cppdVar.getClass();
                                        bojh bojhVar52 = (bojh) map4.get(str42);
                                        bojhVar52.getClass();
                                        return new cajg(bojhVar52.C().a(), str42, cppdVar.e());
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                int i52222 = ekgb.d;
                                Collector collector2222 = ekcv.a;
                                cajhVar2222.a((List) map62222.collect(collector2222), i2);
                                ekgiVar622.g(byos.e((java.util.Collection) Collection.EL.stream(collection).map(new Function() { // from class: bymh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cqce cqceVar = byos.a;
                                        String strS = ((bojh) obj2).S();
                                        strS.getClass();
                                        return strS;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).collect(collector2222), map4, cpyi.RESTORED_FROM_CMS, map3));
                                ekgiVar622.g(byos.e((java.util.Collection) Collection.EL.stream(collection2).map(new Function() { // from class: bymi
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cqce cqceVar = byos.a;
                                        String strS = ((bojh) obj2).S();
                                        strS.getClass();
                                        return strS;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).collect(collector2222), map4, cpyi.MERGED_FROM_CMS, map3));
                                final ekgp ekgpVar82222 = ekgpVar2;
                                it2 = ((java.util.Collection) Collection.EL.stream(map4.entrySet()).filter(new Predicate() { // from class: bymj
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
                                        cqce cqceVar = byos.a;
                                        return ekgpVar82222.containsKey(((Map.Entry) obj2).getKey());
                                    }
                                }).map(new Function() { // from class: bymk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        return (bojh) ((Map.Entry) obj2).getValue();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).collect(collector2222)).iterator();
                                while (it2.hasNext()) {
                                    ((baqi) byosVar3.k.b()).b(((bojh) it2.next()).C(), false, null);
                                }
                                return ekgiVar622.b();
                            }
                        });
                    }
                }, byosVar.h);
                eooz eoozVar = new eooz() { // from class: byol
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return byosVar.c(ekgbVar2.size() - ((ekgp) obj).size());
                    }
                };
                eosc eoscVar = byosVar.i;
                return eijuVarH.i(eoozVar, eoscVar).i(new eooz() { // from class: byom
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        cqce cqceVar = byos.a;
                        return eijx.e((ekgp) eork.q(eijuVarH));
                    }
                }, eoscVar);
            }
        }, this.h).f(Exception.class, new eooz() { // from class: bymm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ekrg ekrgVar = byos.b;
                ekrw ekrwVarJ = ekrgVar.j();
                ekrz ekrzVar = eksq.a;
                ekrwVarJ.X(ekrzVar, "BugleCms");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g((Exception) obj)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "executeRestoreCmsItemDataList", 307, "CmsConversationConsumerDelegate.java")).q("Conversation restore failed as a batch.");
                ekrw ekrwVarH = ekrgVar.h();
                ekrwVarH.X(ekrzVar, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "executeRestoreCmsItemDataList", 309, "CmsConversationConsumerDelegate.java")).q("Conversation restore falling back to one-by-one.");
                final ekgi ekgiVar = new ekgi();
                ekgb ekgbVar2 = ekgbVar;
                eiju eijuVarE = eijx.e(null);
                int size = ekgbVar2.size();
                for (int i = 0; i < size; i++) {
                    final byos byosVar = this.a;
                    final eqjv eqjvVar = (eqjv) ekgbVar2.get(i);
                    eooz eoozVar = new eooz() { // from class: byog
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            return byosVar.a(eqjvVar, true);
                        }
                    };
                    eosc eoscVar = byosVar.i;
                    eijuVarE = eijuVarE.i(eoozVar, eoscVar).e(Exception.class, new ejvr() { // from class: byoh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            Exception exc = (Exception) obj2;
                            ekrw ekrwVarJ2 = byos.b.j();
                            ekrwVarJ2.X(eksq.a, "BugleCms");
                            ekrd ekrdVar = (ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(exc)).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsConversationConsumerDelegate", "fallbackToOneByOneRestore", 940, "CmsConversationConsumerDelegate.java");
                            eqjv eqjvVar2 = eqjvVar;
                            ekrdVar.t("A conversation restore failed. Id:%s", eqjvVar2.c);
                            ekgiVar.i(eqjvVar2, exc);
                            return null;
                        }
                    }, eoscVar);
                }
                return eijuVarE.h(new ejvr() { // from class: byoi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cqce cqceVar = byos.a;
                        return ekgiVar.b();
                    }
                }, eoqg.a);
            }
        }, this.i);
        return this.q.a() ? eijuVarF.i(new eooz() { // from class: bymo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final ekgp ekgpVar = (ekgp) obj;
                return this.a.p.a().h(new ejvr() { // from class: bynu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cqce cqceVar = byos.a;
                        return ekgpVar;
                    }
                }, eoqg.a);
            }
        }, eoqg.a) : eijuVarF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(int i) {
        return (cpyl.a() && this.v.a() && !this.y.a()) ? this.w.t(i) : eijx.e(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [alqm, java.lang.Object] */
    public final eiju d(final cppd cppdVar, final eqjv eqjvVar, final boolean z) {
        long jA;
        Optional optionalOfNullable;
        ekgb ekgbVarR;
        appa appaVar = this.q;
        final bojh bojhVarA = cppdVar.a();
        if (appaVar.a() && ((cppr) cppdVar).g && !TextUtils.isEmpty(bojhVarA.S())) {
            this.p.e(bojhVarA.S());
        }
        if (((Boolean) avos.a.e()).booleanValue()) {
            caim caimVar = this.m;
            String str = eqjvVar.c;
            str.getClass();
            return auvw.c(caimVar.g, fcyi.a, fdjz.a, new caij(z, cppdVar, caimVar, str, null)).i(new eooz() { // from class: byof
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    return z ? this.a.c(1) : eijx.e(null);
                }
            }, this.i);
        }
        if (bojhVarA.k() == 2) {
            String str2 = ((cppq) ((cppr) cppdVar).f).get().k;
            if (true == TextUtils.isEmpty(str2)) {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                throw new byor();
            }
            bywk bywkVar = this.u;
            if (bojhVarA.k() != 2) {
                throw new bywi();
            }
            String strA = bywkVar.f.a(bojhVarA, bojhVarA.S());
            if (strA != null) {
                ekgbVarR = ekgb.r(bywkVar.d.a(strA, str2, bojhVarA.Y()));
            } else {
                eksl ekslVar = (eksl) bywk.a.j();
                ekslVar.X(bzmz.h, bojhVarA.S());
                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsParticipantAndConversationToTelephonyPersister", "createParticipantsForRcsGroupConversation", 149, "CmsParticipantAndConversationToTelephonyPersister.java")).q("Cannot get MSISDN when creating fake participants name for Rcs group conversation");
                int i = ekgb.d;
                ekgbVarR = ekoe.a;
            }
            jA = bywkVar.a(ekgbVarR, bojhVarA);
        } else {
            bywk bywkVar2 = this.u;
            int i2 = ekgb.d;
            ekgb ekgbVar = ekoe.a;
            ekgb ekgbVarC = cppdVar.c();
            if (bojhVarA.k() == 2) {
                throw new bywj();
            }
            ArrayList arrayList = new ArrayList();
            int size = ekgbVarC.size();
            for (int i3 = 0; i3 < size; i3++) {
                long jK = ((bohm) ekgbVarC.get(i3)).k();
                ParticipantsTable.BindData bindDataB = ((bbca) bywkVar2.b.b()).b(String.valueOf(jK));
                if (bindDataB == null) {
                    throw new cajp(String.format(Locale.US, "Restore for participant %d failed", Long.valueOf(jK)));
                }
                Optional optionalOf = Optional.of(bywkVar2.e.q(bindDataB));
                optionalOf.isPresent();
                String strO = ((alqk) optionalOf.get()).o();
                optionalOf.isPresent();
                if (optionalOf.get().D()) {
                    throw new cajo(String.format(Locale.US, "Normalized destination for participant %d is not restored properly", Long.valueOf(jK)));
                }
                arrayList.add(strO);
            }
            jA = bywkVar2.a(ekgb.n(arrayList), bojhVarA);
        }
        bojl bojlVarF = bojhVarA.F();
        bojlVarF.as(cnqj.b(jA));
        bywk bywkVar3 = this.u;
        final bojh bojhVarA2 = bojlVarF.a();
        bywkVar3.c.L(jA, bojhVarA2.G().d());
        final epjf epjfVarE = cpyl.a() ? cppdVar.e() : epjf.a;
        cogw cogwVar = this.x;
        bzwj bzwjVar = this.t;
        long jA2 = cogwVar.a();
        String strS = bojhVarA2.S();
        if (strS == null) {
            optionalOfNullable = Optional.empty();
        } else {
            bojh bojhVarA3 = botm.a(strS);
            if (bojhVarA3 != null) {
                ((ains) ((bzwm) bzwjVar).a.b()).e("Bugle.Cms.Restore.Conversation.Outcome", 3);
            }
            optionalOfNullable = Optional.ofNullable(bojhVarA3);
        }
        if (!optionalOfNullable.isPresent()) {
            final cnqj cnqjVarN = bojhVarA2.N();
            if (cnqjVarN.d()) {
                optionalOfNullable = Optional.empty();
            } else {
                botb botbVarE = botm.e();
                botbVarE.A("findDuplicationWithSameThreadId");
                botbVarE.i(new Function() { // from class: bzwk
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
                        botlVar.L(cnqjVarN);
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
                        ((ains) ((bzwm) bzwjVar).a.b()).e("Bugle.Cms.Restore.Conversation.Outcome", 4);
                        Optional optionalOf2 = Optional.of((bojh) boprVar.cQ());
                        boprVar.close();
                        optionalOfNullable = optionalOf2;
                    } else {
                        boprVar.close();
                        optionalOfNullable = Optional.empty();
                    }
                } finally {
                }
            }
        }
        if (!optionalOfNullable.isPresent()) {
            this.g.e("Bugle.Cms.Restore.Conversation.Outcome", 5);
            return eijx.e((ConversationIdType) this.n.c("CmsConversationConsumer#restoreCmsItemData", new ejxr() { // from class: byon
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    bojh bojhVar = bojhVarA2;
                    eqjv eqjvVar2 = eqjvVar;
                    ConversationIdType conversationIdTypeA = byox.a(bojhVar, eqjvVar2.c);
                    byox.d(cppdVar, conversationIdTypeA);
                    byos byosVar = this.a;
                    if (cpyl.a()) {
                        byosVar.l.b(epjfVarE, conversationIdTypeA.toString(), eqjvVar2.c, 3);
                    }
                    byosVar.j.c(conversationIdTypeA, bojhVarA);
                    return conversationIdTypeA;
                }
            })).h(new ejvr() { // from class: byoo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    cqce cqceVar = byos.a;
                    byox.b((ConversationIdType) obj);
                    return null;
                }
            }, this.h);
        }
        ConversationIdType conversationIdTypeC = ((bojh) optionalOfNullable.get()).C();
        bzwjVar.a(bojhVarA2, epjfVarE, conversationIdTypeC);
        this.j.c(conversationIdTypeC, bojhVarA);
        this.g.g("Bugle.Cms.Restore.Conversation.DuplicateSearchDuration", cogwVar.a() - jA2);
        return eijx.e(null);
    }
}
