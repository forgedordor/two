package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzco implements bzbe {
    public static final EnumSet b = EnumSet.of(bzcg.b);
    public static final EnumSet c = EnumSet.of(bzcg.a);
    public static final EnumSet d = EnumSet.of(bzcg.c);
    public static final EnumSet e = EnumSet.of(cpot.FREQUENTLY_CHANGED_PART);
    public static final EnumSet f = EnumSet.of(cpot.RARELY_CHANGED_PART);
    public static final EnumSet g = EnumSet.of(cpot.ADDITIONAL_FIELDS_PART);
    public final cpou h;
    private final cpqb i;
    private final fcyh j;
    private final aqfl k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzco(cpqb cpqbVar, cpou cpouVar, fcyh fcyhVar, aqfl aqflVar) {
        fcyhVar.getClass();
        this.i = cpqbVar;
        this.h = cpouVar;
        this.j = fcyhVar;
        this.k = aqflVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzbe
    public final /* bridge */ /* synthetic */ cpyi a(Object obj) {
        cppb cppbVar = (cppb) obj;
        cppbVar.getClass();
        return cppbVar.c().O();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzbe
    public final /* bridge */ /* synthetic */ Object b(Object obj, bnar bnarVar, boolean z, EnumSet enumSet, fcxy fcxyVar) {
        return g((cppb) obj, bnarVar, enumSet, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzbe
    public final /* bridge */ /* synthetic */ String d(Object obj) {
        cppb cppbVar = (cppb) obj;
        cppbVar.getClass();
        return cppbVar.c().S();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzbe
    public final Map e(Collection collection, EnumSet enumSet) {
        Object objA;
        collection.getClass();
        enumSet.getClass();
        if (!((eoth) ((aqeu) this.k).a.b()).a("bugle.implement_batch_fetch_local_data_for_cms_conversations")) {
            int i = bzbc.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collection, 10)), 16));
            for (Object obj : collection) {
                try {
                    objA = c((String) obj, enumSet);
                } catch (Throwable th) {
                    objA = fctl.a(th);
                }
                linkedHashMap.put(obj, new fctk(objA));
            }
            return linkedHashMap;
        }
        final cpqb cpqbVar = this.i;
        ArrayList arrayList = new ArrayList(fcva.p(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(barn.b((String) it.next()));
        }
        final ekgb ekgbVarA = ekfv.a(arrayList);
        ekgp ekgpVar = (ekgp) cpqbVar.d.c("CmsConversationFetcher#fetchCmsConversationDataList", new ejxr() { // from class: cpps
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:9:0x006c A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000c, B:6:0x0014, B:8:0x0022, B:9:0x006c), top: B:18:0x000c }] */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                final ekgp ekgpVar2;
                final cpqb cpqbVar2 = cpqbVar;
                final ParticipantsTable.BindData bindDataA = cpqbVar2.a();
                eieu eieuVarK = eiiy.k("CmsConversationFetcher#fetchAdditionalFields#batched");
                try {
                    boolean zA = cpyl.a();
                    ekgb ekgbVar = ekgbVarA;
                    if (zA) {
                        fcsu fcsuVar = cpqbVar2.b;
                        ekgpVar2 = ((Optional) fcsuVar.b()).isPresent() ? (ekgp) Collection.EL.stream(((cpme) cpqbVar2.c.b()).a((Map) ((Optional) fcsuVar.b()).get(), (ekgb) Collection.EL.stream(ekgbVar).map(new Function() { // from class: cppt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return ((ConversationIdType) obj2).a();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(ekcv.a)).entrySet()).collect(ekcv.a(new Function() { // from class: cppu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return barn.b((String) ((Map.Entry) obj2).getKey());
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: cppv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                return (ekgp) ((Map.Entry) obj2).getValue();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        })) : ekoj.a;
                    }
                    eieuVarK.close();
                    return (ekgp) Collection.EL.stream(((bakt) cpqbVar2.a.b()).C(ekgbVar).entrySet()).collect(ekcv.a(new Function() { // from class: cppw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return (ConversationIdType) ((Map.Entry) obj2).getKey();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: cppx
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
                            return cpqbVar2.b((bojh) entry.getValue(), bindDataA, (ekgp) ekgpVar2.getOrDefault(entry.getKey(), null), (ConversationIdType) entry.getKey());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }));
                } catch (Throwable th2) {
                    try {
                        eieuVarK.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        });
        ekgpVar.getClass();
        ArrayList arrayList2 = new ArrayList(ekgpVar.size());
        Iterator it2 = ekgpVar.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            arrayList2.add(new fcti(((ConversationIdType) entry.getKey()).a(), new fctk((cppb) entry.getValue())));
        }
        Map mapK = fcwa.k(arrayList2);
        Set setE = fcwm.e(fcva.av(collection), mapK.keySet());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(setE, 10)), 16));
        for (Object obj2 : setE) {
            String str = (String) obj2;
            str.getClass();
            linkedHashMap2.put(obj2, new fctk(fctl.a(new bzdd(str))));
        }
        return fcwa.j(mapK, linkedHashMap2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/String;Ljava/util/EnumSet;)Ljava/lang/Object; */
    @Override // defpackage.bzbe
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final cppb c(final String str, EnumSet enumSet) throws X {
        str.getClass();
        enumSet.getClass();
        Object objOrElseThrow = this.i.c(barn.b(str)).orElseThrow(new Supplier() { // from class: bzcl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                EnumSet enumSet2 = bzco.b;
                return new bzdd(str);
            }
        });
        objOrElseThrow.getClass();
        return (cppb) objOrElseThrow;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cppb cppbVar, bnar bnarVar, EnumSet enumSet, fcxy fcxyVar) throws Throwable {
        bzcn bzcnVar;
        if (fcxyVar instanceof bzcn) {
            bzcnVar = (bzcn) fcxyVar;
            int i = bzcnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzcnVar.c = i - Integer.MIN_VALUE;
            } else {
                bzcnVar = new bzcn(this, fcxyVar);
            }
        }
        Object objA = bzcnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzcnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.j);
            bzcm bzcmVar = new bzcm(null, this, cppbVar, bnarVar, enumSet);
            bzcnVar.c = 1;
            objA = fdin.a(fcyhVarA, bzcmVar, bzcnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
