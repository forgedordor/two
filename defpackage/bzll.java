package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzll {
    public static final List a;
    private static final cczv d = cdag.j(cdag.b, "cms_batch_backup_post_process_dropper_page_size_per_type", 40);
    public final bzbb b;
    public final bzbb c;
    private final byik e;
    private final cpsl f;
    private final cpqb g;
    private final dqsn h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fcva.g(cpyi.FAILED_VIA_BATCH_BACKUP, cpyi.SKIPPED_VIA_BATCH_BACKUP);
        a = fcva.g(cpyi.EXCLUDED, cpyi.FAILED_VIA_BATCH_BACKUP, cpyi.SKIPPED_VIA_BATCH_BACKUP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzll(byik byikVar, cpsl cpslVar, cpqb cpqbVar, bzbb bzbbVar, bzbb bzbbVar2, bykk bykkVar, dqsn dqsnVar) {
        byikVar.getClass();
        bykkVar.getClass();
        dqsnVar.getClass();
        this.e = byikVar;
        this.f = cpslVar;
        this.g = cpqbVar;
        this.b = bzbbVar;
        this.c = bzbbVar2;
        this.h = dqsnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object d(byiv byivVar, ekgb ekgbVar, fcxy fcxyVar) {
        ekgb ekgbVarA = bykk.a(byivVar, ekgbVar);
        new cpyx("Dependency missing for batch backup", ekgbVar);
        Object objC = fdxs.c(this.e.c(byivVar, ekgbVarA, true, 0), fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Class process forced to load method for inline: byin.a(byiu):byiv */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final byiv e(int i, String str, int i2) {
        byiu byiuVar = (byiu) byiv.a.createBuilder();
        byiuVar.getClass();
        byin.b(i, byiuVar);
        byin.f(i2, byiuVar);
        byin.e(str, byiuVar);
        byin.c(bzas.a(17), byiuVar);
        byin.d(true, byiuVar);
        return byin.a(byiuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:20:0x0065) to fix multi-entry loop: BACK_EDGE: B:20:0x0065 -> B:30:0x00c2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x00c2 */
    /* JADX DEBUG: Type inference failed for r10v0. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r14v7. Raw type applied. Possible types: E */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
    
        r5 = r13;
        r13 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [bzll] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, bzlh bzlhVar, fcxy fcxyVar) throws Throwable {
        bzli bzliVar;
        ?? arrayList;
        ekqh it;
        if (fcxyVar instanceof bzli) {
            bzliVar = (bzli) fcxyVar;
            int i2 = bzliVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzliVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bzliVar = new bzli(this, fcxyVar);
            }
        }
        Object obj = bzliVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = bzliVar.e;
        if (i3 == 0) {
            fctl.b(obj);
            List list = bzlhVar.b;
            arrayList = new ArrayList();
            it = ((ekgb) list).iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = bzliVar.a;
            ConversationIdType conversationIdType = bzliVar.g;
            it = bzliVar.h;
            arrayList = bzliVar.b;
            bzlh bzlhVar2 = bzliVar.f;
            fctl.b(obj);
            if (conversationIdType != null) {
                arrayList.add(conversationIdType);
            }
            bzlhVar = bzlhVar2;
            arrayList = arrayList;
            if (it.hasNext()) {
                ConversationIdType conversationIdType2 = (ConversationIdType) it.next();
                Optional optionalC = this.g.c(conversationIdType2);
                if (optionalC.isEmpty()) {
                    bzlhVar2 = bzlhVar;
                    conversationIdType = null;
                } else {
                    cppb cppbVar = (cppb) optionalC.get();
                    int i4 = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    ekgb ekgbVarE = cppbVar.e();
                    int size = ekgbVarE.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        cpre.a((ParticipantsTable.BindData) ekgbVarE.get(i5), ekfwVar);
                    }
                    ParticipantsTable.BindData bindDataD = cppbVar.d();
                    if (bindDataD != null) {
                        cpre.a(bindDataD, ekfwVar);
                    }
                    ekgb ekgbVarG = ekfwVar.g();
                    String strA = conversationIdType2.a();
                    strA.getClass();
                    byiv byivVarE = e(i, strA, 2);
                    ekgbVarG.getClass();
                    ekgb ekgbVarA = ekfv.a(ekgbVarG);
                    bzliVar.f = bzlhVar;
                    bzliVar.b = arrayList;
                    bzliVar.h = (ekfx) it;
                    bzliVar.g = conversationIdType2;
                    bzliVar.a = i;
                    bzliVar.e = 1;
                    if (d(byivVarE, ekgbVarA, bzliVar) == fcylVar) {
                        return fcylVar;
                    }
                    bzlhVar2 = bzlhVar;
                    conversationIdType = null;
                }
                if (conversationIdType != null) {
                }
                bzlhVar = bzlhVar2;
                arrayList = arrayList;
                if (it.hasNext()) {
                    return new fcti(new Integer(((ekoe) bzlhVar.b).c), arrayList);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, final aumf aumfVar, fcxy fcxyVar) throws Throwable {
        bzlj bzljVar;
        bzlh bzlhVar;
        final fcti fctiVar;
        final fcti fctiVar2;
        cczv cczvVar;
        Integer num;
        Integer num2;
        if (fcxyVar instanceof bzlj) {
            bzljVar = (bzlj) fcxyVar;
            int i2 = bzljVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzljVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bzljVar = new bzlj(this, fcxyVar);
            }
        }
        Object objC = bzljVar.c;
        Object obj = fcyl.a;
        int i3 = bzljVar.e;
        boolean z = true;
        if (i3 == 0) {
            fctl.b(objC);
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("queryIgnoredItemsInBatchBackup-messages");
            brdrVarD.f(new Function() { // from class: bzlc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    List list = bzll.a;
                    return ((bran) obj2).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.h(new Function() { // from class: bzld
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
                    List list = bzll.a;
                    brecVar.w(aumfVar.e);
                    brecVar.h();
                    List list2 = bzll.a;
                    int iIntValue = MessagesTable.g().intValue();
                    if (iIntValue < 58210) {
                        dqru.x("cms_life_cycle", iIntValue);
                    }
                    brecVar.ap(new dqpm("messages.cms_life_cycle", 4, brec.as((Iterable) ekpo.a(list2).map(new Function() { // from class: breb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            return Integer.valueOf(((cpyi) obj3).ordinal());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new brdz()))), true));
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            cczv cczvVar2 = d;
            Object objE = cczvVar2.e();
            objE.getClass();
            brdrVarD.y(((Number) objE).intValue());
            ekgb ekgbVarG = brdrVarD.b().g();
            botb botbVarE = botm.e();
            botbVarE.A("queryIgnoredItemsInBatchBackup-conversations");
            botbVarE.g(new Function() { // from class: bzle
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    List list = bzll.a;
                    return ((bopp) obj2).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            botbVarE.i(new Function() { // from class: bzlf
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
                    List list = bzll.a;
                    botlVar.v(aumfVar.d);
                    botlVar.g();
                    List list2 = bzll.a;
                    int iIntValue = botm.g().intValue();
                    if (iIntValue < 58210) {
                        dqru.x("cms_life_cycle", iIntValue);
                    }
                    botlVar.ap(new dqpm("conversations.cms_life_cycle", 4, botl.as((Iterable) ekpo.a(list2).map(new Function() { // from class: boti
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            return Integer.valueOf(((cpyi) obj3).ordinal());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new both()))), true));
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            Object objE2 = cczvVar2.e();
            objE2.getClass();
            botbVarE.y(((Number) objE2).intValue());
            ekgb ekgbVarG2 = botbVarE.b().g();
            ekgbVarG.getClass();
            ekgbVarG2.getClass();
            bzlh bzlhVar2 = new bzlh(ekgbVarG, ekgbVarG2);
            bzljVar.b = bzlhVar2;
            bzljVar.a = i;
            bzljVar.e = 1;
            objC = c(i, bzlhVar2, bzljVar);
            if (objC != obj) {
                bzlhVar = bzlhVar2;
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctiVar = (fcti) bzljVar.b;
            fctl.b(objC);
            fctiVar2 = (fcti) objC;
            this.h.d("DropUnscheduledItemToDlqDelegate#dropIgnoredItemsToDlq", new Runnable() { // from class: bzlg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    Iterable iterable = (Iterable) fctiVar.b;
                    boolean zAy = fcva.ay(iterable);
                    bzll bzllVar = this;
                    if (zAy) {
                        bzllVar.b.b(iterable, cpyi.FAILED_VIA_BATCH_BACKUP);
                    }
                    Object obj2 = fctiVar2.b;
                    if (fcva.ay((Iterable) obj2)) {
                        bzbb bzbbVar = bzllVar.c;
                        Stream stream = Collection.EL.stream((List) obj2);
                        final fdap fdapVar = new fdap() { // from class: bzkz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                List list = bzll.a;
                                return ((ConversationIdType) obj3).a();
                            }
                        };
                        Object objCollect = stream.map(new Function() { // from class: bzla
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                List list = bzll.a;
                                return fdapVar.invoke(obj3);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(Collectors.toCollection(new Supplier() { // from class: bzlb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                List list = bzll.a;
                                return new ArrayList();
                            }
                        }));
                        objCollect.getClass();
                        bzbbVar.b((Iterable) objCollect, cpyi.FAILED_VIA_BATCH_BACKUP);
                    }
                }
            });
            int iIntValue = ((Number) fctiVar.a).intValue();
            cczvVar = d;
            num = (Integer) cczvVar.e();
            if (num != null || iIntValue != num.intValue()) {
                int iIntValue2 = ((Number) fctiVar2.a).intValue();
                num2 = (Integer) cczvVar.e();
                if (num2 != null || iIntValue2 != num2.intValue()) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
        i = bzljVar.a;
        bzlhVar = (bzlh) bzljVar.b;
        fctl.b(objC);
        fcti fctiVar3 = (fcti) objC;
        bzljVar.b = fctiVar3;
        bzljVar.e = 2;
        Object objA = a(i, bzlhVar, bzljVar);
        if (objA != obj) {
            objC = objA;
            fctiVar = fctiVar3;
            fctiVar2 = (fcti) objC;
            this.h.d("DropUnscheduledItemToDlqDelegate#dropIgnoredItemsToDlq", new Runnable() { // from class: bzlg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    Iterable iterable = (Iterable) fctiVar.b;
                    boolean zAy = fcva.ay(iterable);
                    bzll bzllVar = this;
                    if (zAy) {
                        bzllVar.b.b(iterable, cpyi.FAILED_VIA_BATCH_BACKUP);
                    }
                    Object obj2 = fctiVar2.b;
                    if (fcva.ay((Iterable) obj2)) {
                        bzbb bzbbVar = bzllVar.c;
                        Stream stream = Collection.EL.stream((List) obj2);
                        final fdap fdapVar = new fdap() { // from class: bzkz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                List list = bzll.a;
                                return ((ConversationIdType) obj3).a();
                            }
                        };
                        Object objCollect = stream.map(new Function() { // from class: bzla
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                List list = bzll.a;
                                return fdapVar.invoke(obj3);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(Collectors.toCollection(new Supplier() { // from class: bzlb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                List list = bzll.a;
                                return new ArrayList();
                            }
                        }));
                        objCollect.getClass();
                        bzbbVar.b((Iterable) objCollect, cpyi.FAILED_VIA_BATCH_BACKUP);
                    }
                }
            });
            int iIntValue3 = ((Number) fctiVar.a).intValue();
            cczvVar = d;
            num = (Integer) cczvVar.e();
            if (num != null) {
                int iIntValue22 = ((Number) fctiVar2.a).intValue();
                num2 = (Integer) cczvVar.e();
                if (num2 != null) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x009e */
    /* JADX DEBUG: Multi-variable search result rejected for r11v7, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0063 -> B:25:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0097 -> B:24:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, bzlh bzlhVar, fcxy fcxyVar) throws Throwable {
        bzlk bzlkVar;
        ArrayList arrayList;
        ekqh it;
        if (fcxyVar instanceof bzlk) {
            bzlkVar = (bzlk) fcxyVar;
            int i2 = bzlkVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzlkVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bzlkVar = new bzlk(this, fcxyVar);
            }
        }
        Object obj = bzlkVar.c;
        Object obj2 = fcyl.a;
        int i3 = bzlkVar.e;
        if (i3 == 0) {
            fctl.b(obj);
            List list = bzlhVar.a;
            arrayList = new ArrayList();
            it = ((ekgb) list).iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = bzlkVar.a;
            MessageIdType messageIdType = bzlkVar.g;
            it = bzlkVar.h;
            Object obj3 = bzlkVar.b;
            bzlh bzlhVar2 = bzlkVar.f;
            fctl.b(obj);
            ArrayList arrayList2 = obj3;
            String strB = messageIdType.b();
            bzlhVar = bzlhVar2;
            arrayList = arrayList2;
            if (strB != null) {
                arrayList.add(strB);
            }
            if (!it.hasNext()) {
                MessageIdType messageIdType2 = (MessageIdType) it.next();
                Optional optionalF = this.f.f(messageIdType2);
                if (optionalF.isEmpty()) {
                    strB = null;
                    arrayList = arrayList;
                    if (strB != null) {
                    }
                    if (!it.hasNext()) {
                        return new fcti(new Integer(((ekoe) bzlhVar.a).c), arrayList);
                    }
                } else {
                    ekgb ekgbVarG = cpsl.g((cprt) optionalF.get());
                    String strB2 = messageIdType2.b();
                    strB2.getClass();
                    byiv byivVarE = e(i, strB2, 1);
                    ekgbVarG.getClass();
                    ekgb ekgbVarA = ekfv.a(ekgbVarG);
                    bzlkVar.f = bzlhVar;
                    bzlkVar.b = arrayList;
                    bzlkVar.h = (ekfx) it;
                    bzlkVar.g = messageIdType2;
                    bzlkVar.a = i;
                    bzlkVar.e = 1;
                    if (d(byivVarE, ekgbVarA, bzlkVar) == obj2) {
                        return obj2;
                    }
                    bzlhVar2 = bzlhVar;
                    messageIdType = messageIdType2;
                    arrayList2 = arrayList;
                    String strB3 = messageIdType.b();
                    bzlhVar = bzlhVar2;
                    arrayList = arrayList2;
                    if (strB3 != null) {
                    }
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }
}
