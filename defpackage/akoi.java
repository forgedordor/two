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
final class akoi extends fcyz implements fdat {
    int a;
    final /* synthetic */ akol b;
    final /* synthetic */ ekgb c;
    final /* synthetic */ Optional d;
    final /* synthetic */ boolean e;
    final /* synthetic */ boolean f;
    final /* synthetic */ Integer g;
    final /* synthetic */ boolean h;
    final /* synthetic */ boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akoi(akol akolVar, ekgb ekgbVar, Optional optional, boolean z, boolean z2, Integer num, boolean z3, boolean z4, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = akolVar;
        this.c = ekgbVar;
        this.d = optional;
        this.e = z;
        this.f = z2;
        this.g = num;
        this.h = z3;
        this.i = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akoi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01be A[Catch: all -> 0x021b, TRY_LEAVE, TryCatch #3 {all -> 0x021b, blocks: (B:21:0x00b1, B:22:0x00b4, B:25:0x00bc, B:27:0x00c6, B:31:0x0125, B:35:0x0138, B:62:0x01b9, B:64:0x01be, B:70:0x01d3, B:71:0x01d6, B:68:0x01d1, B:32:0x0131, B:37:0x0143, B:40:0x015c, B:50:0x0177, B:53:0x018a, B:44:0x0167), top: B:103:0x00b1, outer: #1, inners: #0, #6 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        boolean z;
        boolean z2;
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
        Optional optional = this.d;
        boolean z3 = this.e;
        boolean z4 = this.f;
        Integer num = this.g;
        boolean z5 = this.h;
        boolean z6 = this.i;
        if (ekgbVar.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        fcsu fcsuVar = akolVar2.b;
        dzub dzubVarD = ((dzuc) fcsuVar.b()).d();
        dzubVarD.getClass();
        try {
            eieu eieuVarH = eiiy.h("ConversationSearcher#findAllConversationExactMatchSyncInternal");
            try {
                ArrayList arrayList = new ArrayList();
                final List listG = z3 ? fcva.g(1, 2) : fcva.b(0);
                akzf akzfVarA = akzi.a();
                akzfVarA.A("findAllConversationExactMatchSyncInternal");
                akzfVarA.e(new Function() { // from class: aknx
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
                if (z5) {
                    akzfVarA.d(akol.a);
                }
                akyy akyyVar = akzi.b;
                akzfVarA.c(new akzc(akyyVar.b), new akzc(akyyVar.a));
                akzfVarA.s();
                dqqj dqqjVarP = akzfVarA.b().p();
                try {
                    akza akzaVar = (akza) dqqjVarP;
                    while (akzaVar.moveToNext() && (num == null || arrayList.size() < num.intValue())) {
                        akza akzaVar2 = akzaVar;
                        Stream streamOf = Stream.CC.of((Object[]) new String[][]{akzaVar.h(), akzaVar.i(), akzaVar.j()});
                        final akod akodVar = akod.a;
                        Stream streamFlatMap = streamOf.flatMap(new Function() { // from class: akny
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
                                return akodVar.invoke(obj2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        final fdap fdapVar = new fdap() { // from class: aknz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                String str = (String) obj2;
                                akzh akzhVar = akol.a;
                                return Boolean.valueOf(str != null);
                            }
                        };
                        final ekhx ekhxVar = (ekhx) streamFlatMap.filter(new Predicate() { // from class: akoa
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
                        int length = akzaVar2.g().length;
                        ekhxVar.getClass();
                        String strF = akzaVar2.f();
                        int iC = akzaVar2.c();
                        boolean z7 = z4;
                        Integer num2 = num;
                        boolean z8 = akzaVar2.e() == bvdp.NAME_IS_AUTOMATIC;
                        ConversationIdType conversationIdTypeD = akzaVar2.d();
                        boolean z9 = z8;
                        eieuVarH = eiiy.h("ConversationSearcherImpl#isExactMatch");
                        try {
                            if (akolVar2.c(z6, conversationIdTypeD)) {
                                fczl.a(eieuVarH, null);
                                akzaVar = akzaVar2;
                                z4 = z7;
                                num = num2;
                            } else {
                                Stream stream = Collection.EL.stream(ekgbVar);
                                boolean z10 = z6;
                                final fdap fdapVar2 = new fdap() { // from class: aknn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        String str = (String) obj2;
                                        str.getClass();
                                        return Boolean.valueOf(akolVar2.d(ekhxVar, str, iIntValue));
                                    }
                                };
                                boolean zAllMatch = stream.allMatch(new Predicate() { // from class: aknu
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
                                });
                                if (iC == 2) {
                                    if (zAllMatch && length == ekgbVar.size() + 1) {
                                    }
                                } else {
                                    z = zAllMatch && length == ekgbVar.size();
                                }
                                if (z7) {
                                    Object objOrElse = optional.orElse("");
                                    objOrElse.getClass();
                                    if (((CharSequence) objOrElse).length() > 0) {
                                        if (strF != null) {
                                            Locale locale = akolVar2.d;
                                            locale.getClass();
                                            String lowerCase = strF.toLowerCase(locale);
                                            lowerCase.getClass();
                                            String str = (String) optional.get();
                                            locale.getClass();
                                            String lowerCase2 = str.toLowerCase(locale);
                                            lowerCase2.getClass();
                                            if (fdbq.f(lowerCase, lowerCase2)) {
                                            }
                                        }
                                        z9 = false;
                                    }
                                    if (z) {
                                        fczl.a(eieuVarH, null);
                                        if (z2) {
                                        }
                                        akzaVar = akzaVar2;
                                        z4 = z7;
                                        num = num2;
                                        z6 = z10;
                                    }
                                } else {
                                    z9 = true;
                                    z2 = !z && z9;
                                    fczl.a(eieuVarH, null);
                                    if (z2) {
                                        arrayList.add(akzaVar2.d());
                                    }
                                    akzaVar = akzaVar2;
                                    z4 = z7;
                                    num = num2;
                                    z6 = z10;
                                }
                            }
                        } finally {
                        }
                    }
                    fczl.a(dqqjVarP, null);
                    ekgb ekgbVarA = ekfv.a(arrayList);
                    fczl.a(eieuVarH, null);
                    ((dzuc) fcsuVar.b()).f(dzubVarD, new dzfh("ConversationSearcher#findAllConversationExactMatchSyncInternal"), null, dzua.SUCCESS);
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
            ((dzuc) akolVar2.b.b()).f(dzubVarD, new dzfh("ConversationSearcher#findAllConversationExactMatchSyncInternal"), null, dzua.SUCCESS);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akoi(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, fcxyVar);
    }
}
