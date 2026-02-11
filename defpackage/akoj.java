package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akoj extends fcyz implements fdat {
    int a;
    final /* synthetic */ akol b;
    final /* synthetic */ ekgb c;
    final /* synthetic */ ekgb d;
    final /* synthetic */ Optional e;
    final /* synthetic */ boolean f;
    final /* synthetic */ Integer g;
    final /* synthetic */ boolean h;
    final /* synthetic */ boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akoj(akol akolVar, ekgb ekgbVar, ekgb ekgbVar2, Optional optional, boolean z, Integer num, boolean z2, boolean z3, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = akolVar;
        this.c = ekgbVar;
        this.d = ekgbVar2;
        this.e = optional;
        this.f = z;
        this.g = num;
        this.h = z2;
        this.i = z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akoj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017b A[Catch: all -> 0x01bf, TRY_ENTER, TryCatch #6 {all -> 0x01bf, blocks: (B:34:0x0124, B:39:0x0133, B:41:0x014b, B:43:0x0151, B:48:0x015c, B:50:0x0162, B:55:0x017b, B:58:0x0183), top: B:105:0x0124, outer: #3 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            objB = obj;
        } else {
            akol akolVar = this.b;
            this.a = 1;
            objB = akolVar.b(this);
            if (objB == fcylVar) {
                return fcylVar;
            }
        }
        final int iIntValue = ((Number) objB).intValue();
        final akol akolVar2 = this.b;
        final ekgb ekgbVar = this.c;
        ekgb ekgbVar2 = this.d;
        Optional optional = this.e;
        boolean z = this.f;
        Integer num = this.g;
        boolean z2 = this.h;
        boolean z3 = this.i;
        if (ekgbVar.isEmpty() && ekgbVar2.isEmpty() && !optional.isPresent()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        fcsu fcsuVar = akolVar2.b;
        dzub dzubVarD = ((dzuc) fcsuVar.b()).d();
        dzubVarD.getClass();
        try {
            eieu eieuVarH = eiiy.h("ConversationSearcher#findAllConversationPartialMatchInternal");
            try {
                ArrayList arrayList = new ArrayList();
                final List listG = z ? fcva.g(1, 2) : fcva.b(0);
                akzf akzfVarA = akzi.a();
                akzfVarA.A("findAllConversationPartialMatchInternal");
                akzfVarA.e(new Function() { // from class: aknq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        akzh akzhVar = (akzh) obj2;
                        akzh akzhVar2 = akol.a;
                        akzhVar.b(listG);
                        akzhVar.c(ekgbVar.size());
                        return akzhVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                if (z2) {
                    akzfVarA.d(akol.a);
                }
                akzfVarA.c(new akzc(akzi.b.a));
                akzfVarA.s();
                dqqj dqqjVarP = akzfVarA.b().p();
                try {
                    akza akzaVar = (akza) dqqjVarP;
                    while (akzaVar.moveToNext() && (num == null || arrayList.size() < num.intValue())) {
                        akza akzaVar2 = akzaVar;
                        Stream streamOf = Stream.CC.of((Object[]) new String[][]{akzaVar.h(), akzaVar.i(), akzaVar.j()});
                        final akoe akoeVar = akoe.a;
                        Stream streamFlatMap = streamOf.flatMap(new Function() { // from class: aknr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                akzh akzhVar = akol.a;
                                return akoeVar.invoke(obj2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        final fdap fdapVar = new fdap() { // from class: akns
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                String str = (String) obj2;
                                akzh akzhVar = akol.a;
                                return Boolean.valueOf(str != null);
                            }
                        };
                        final ekhx ekhxVar = (ekhx) streamFlatMap.filter(new Predicate() { // from class: aknt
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
                                akzh akzhVar = akol.a;
                                return ((Boolean) fdapVar.invoke(obj2)).booleanValue();
                            }
                        }).collect(ekcv.b);
                        ekhxVar.getClass();
                        String strF = akzaVar2.f();
                        ConversationIdType conversationIdTypeD = akzaVar2.d();
                        ekgb ekgbVar3 = ekgbVar;
                        eieuVarH = eiiy.h("ConversationSearcherImpl#isPartiallMatch");
                        try {
                            if (akolVar2.c(z3, conversationIdTypeD)) {
                                fczl.a(eieuVarH, null);
                                akzaVar = akzaVar2;
                                ekgbVar = ekgbVar3;
                            } else {
                                Stream stream = Collection.EL.stream(ekgbVar3);
                                ekgb ekgbVar4 = ekgbVar2;
                                final fdap fdapVar2 = new fdap() { // from class: akob
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        String str = (String) obj2;
                                        str.getClass();
                                        return Boolean.valueOf(akolVar2.d(ekhxVar, str, iIntValue));
                                    }
                                };
                                Optional optional2 = optional;
                                if (stream.allMatch(new Predicate() { // from class: akoc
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
                                        akzh akzhVar = akol.a;
                                        return ((Boolean) fdapVar2.invoke(obj2)).booleanValue();
                                    }
                                })) {
                                    if (ekgbVar4.isEmpty() && optional2.isEmpty()) {
                                        fczl.a(eieuVarH, null);
                                    } else if (!ekgbVar4.isEmpty()) {
                                        Stream stream2 = Collection.EL.stream(ekgbVar4);
                                        final fdap fdapVar3 = new fdap() { // from class: akno
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj2) {
                                                String str = (String) obj2;
                                                str.getClass();
                                                return Boolean.valueOf(akolVar2.d(ekhxVar, str, iIntValue));
                                            }
                                        };
                                        if (stream2.anyMatch(new Predicate() { // from class: aknp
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
                                                akzh akzhVar = akol.a;
                                                return ((Boolean) fdapVar3.invoke(obj2)).booleanValue();
                                            }
                                        })) {
                                            fczl.a(eieuVarH, null);
                                        } else {
                                            if (optional2.isPresent() && strF != null) {
                                                Locale locale = akolVar2.d;
                                                locale.getClass();
                                                String lowerCase = strF.toLowerCase(locale);
                                                lowerCase.getClass();
                                                String str = (String) optional2.get();
                                                locale.getClass();
                                                String lowerCase2 = str.toLowerCase(locale);
                                                lowerCase2.getClass();
                                                if (fdgn.G(lowerCase, lowerCase2, false)) {
                                                    fczl.a(eieuVarH, null);
                                                }
                                            }
                                            fczl.a(eieuVarH, null);
                                            ekgbVar2 = ekgbVar4;
                                            akzaVar = akzaVar2;
                                            ekgbVar = ekgbVar3;
                                            optional = optional2;
                                        }
                                    }
                                    arrayList.add(akzaVar2.d());
                                    ekgbVar2 = ekgbVar4;
                                    akzaVar = akzaVar2;
                                    ekgbVar = ekgbVar3;
                                    optional = optional2;
                                } else {
                                    fczl.a(eieuVarH, null);
                                    ekgbVar2 = ekgbVar4;
                                    akzaVar = akzaVar2;
                                    ekgbVar = ekgbVar3;
                                    optional = optional2;
                                }
                            }
                        } finally {
                        }
                    }
                    fczl.a(dqqjVarP, null);
                    ekgb ekgbVarA = ekfv.a(arrayList);
                    fczl.a(eieuVarH, null);
                    ((dzuc) fcsuVar.b()).f(dzubVarD, new dzfh("ConversationSearcher#findAllConversationPartialMatchInternal"), null, dzua.SUCCESS);
                    ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVarA, 10));
                    Iterator<E> it = ekgbVarA.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new BugleConversationId((ConversationIdType) it.next()));
                    }
                    return ekfv.a(arrayList2);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            ((dzuc) akolVar2.b.b()).f(dzubVarD, new dzfh("ConversationSearcher#findAllConversationPartialMatchInternal"), null, dzua.SUCCESS);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akoj(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, fcxyVar);
    }
}
