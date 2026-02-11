package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cryk {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcyh n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cryk(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar13.getClass();
        fcyhVar.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fcsuVar6;
        this.i = fcsuVar7;
        this.j = fcsuVar8;
        this.k = fcsuVar9;
        this.l = fcsuVar10;
        this.m = fcsuVar11;
        this.g = fcsuVar12;
        this.h = fcsuVar13;
        this.n = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(cryl crylVar, final ConversationIdType conversationIdType) {
        if (crylVar.b != null) {
            return;
        }
        bqqz bqqzVarA = bqrg.a();
        bqqzVarA.A("SpamLoggingMetadata#cacheClassification");
        bqqzVarA.c(new Function() { // from class: cryf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bqrf bqrfVar = (bqrf) obj;
                bqrfVar.b(conversationIdType);
                return bqrfVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bqqzVarA.D((String) DesugarArrays.stream(new bqqw[]{new bqqw(bqrg.b.h)}).map(new Function() { // from class: bqqy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bqqw) obj).a();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.joining(", ")));
        crylVar.b = bqqzVarA.b().z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cryl a(csdr csdrVar) {
        ecem.b();
        cryl crylVar = new cryl(((cogw) this.g.b()).f().toEpochMilli());
        cspl csplVar = (cspl) csdrVar;
        ConversationIdType conversationIdType = csplVar.d;
        j(crylVar, conversationIdType);
        i(crylVar, csplVar.h, conversationIdType);
        e(crylVar, conversationIdType);
        crylVar.d = csdrVar;
        return crylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cryl b(ParticipantsTable.BindData bindData, bvdk bvdkVar) {
        ecem.b();
        cryl crylVar = new cryl(((cogw) this.g.b()).f().toEpochMilli());
        crylVar.f = ((csqi) this.j.b()).a(bindData);
        crylVar.g = bvdkVar;
        return crylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eofc eofcVar, ConversationIdType conversationIdType, cryl crylVar, fcxy fcxyVar) throws Throwable {
        cryi cryiVar;
        ConversationIdType conversationIdType2;
        cryl crylVar2;
        List list;
        eofc eofcVar2;
        eofc eofcVar3;
        crzd crzdVar;
        Object next;
        Object next2;
        String strN;
        Object next3;
        if (fcxyVar instanceof cryi) {
            cryiVar = (cryi) fcxyVar;
            int i = cryiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cryiVar.d = i - Integer.MIN_VALUE;
            } else {
                cryiVar = new cryi(this, fcxyVar);
            }
        }
        Object obj = cryiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cryiVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            List list2 = crylVar.h;
            list2.getClass();
            fcsu fcsuVar = this.a;
            crzd crzdVar2 = crzf.b;
            crzf crzfVar = (crzf) fcsuVar.b();
            cryiVar.e = eofcVar;
            cryiVar.f = conversationIdType;
            cryiVar.g = crylVar;
            cryiVar.a = list2;
            cryiVar.h = eofcVar;
            cryiVar.i = crzdVar2;
            cryiVar.d = 1;
            Object objF = crzfVar.f(cryiVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
            conversationIdType2 = conversationIdType;
            crylVar2 = crylVar;
            list = list2;
            obj = objF;
            eofcVar2 = eofcVar;
            eofcVar3 = eofcVar2;
            crzdVar = crzdVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            crzdVar = cryiVar.i;
            eofcVar2 = cryiVar.h;
            Object obj2 = cryiVar.a;
            crylVar2 = cryiVar.g;
            conversationIdType2 = cryiVar.f;
            eofcVar3 = cryiVar.e;
            fctl.b(obj);
            list = obj2;
        }
        evqs evqsVarA = crzdVar.a((String) obj);
        eofcVar2.copyOnWrite();
        eofe eofeVar = (eofe) eofcVar2.instance;
        eofe eofeVar2 = eofe.a;
        eofeVar.b |= 1;
        eofeVar.e = evqsVarA;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                crzm crzmVar = (crzm) next;
                crzmVar.aA(2, "conversation_id");
                if (fdbq.f(crzmVar.c, conversationIdType2) && crzmVar.m() != null) {
                    break;
                }
            }
            crzm crzmVar2 = (crzm) next;
            String strM = crzmVar2 != null ? crzmVar2.m() : null;
            if (strM != null) {
                evqs evqsVarA2 = crzf.b.a(strM);
                eofcVar3.copyOnWrite();
                eofe eofeVar3 = (eofe) eofcVar3.instance;
                eofeVar3.b = 2 | eofeVar3.b;
                eofeVar3.f = evqsVarA2;
            }
            csdr csdrVar = crylVar2.d;
            MessageIdType messageIdTypeD = csdrVar != null ? csdrVar.d() : null;
            if (messageIdTypeD != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                    crzm crzmVar3 = (crzm) next3;
                    if (fdbq.f(crzmVar3.k(), messageIdTypeD) && crzmVar3.n() != null) {
                        break;
                    }
                }
                crzm crzmVar4 = (crzm) next3;
                strN = crzmVar4 != null ? crzmVar4.n() : null;
                if (strN != null) {
                    evqs evqsVarA3 = crzf.b.a(strN);
                    eofcVar3.copyOnWrite();
                    eofe eofeVar4 = (eofe) eofcVar3.instance;
                    eofeVar4.b |= 4;
                    eofeVar4.g = evqsVarA3;
                }
            } else {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    if (((crzm) next2).n() != null) {
                        break;
                    }
                }
                crzm crzmVar5 = (crzm) next2;
                strN = crzmVar5 != null ? crzmVar5.n() : null;
                if (strN != null) {
                    evqs evqsVarA4 = crzf.b.a(strN);
                    eofcVar3.copyOnWrite();
                    eofe eofeVar5 = (eofe) eofcVar3.instance;
                    eofeVar5.b |= 4;
                    eofeVar5.g = evqsVarA4;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eofc eofcVar, csnx csnxVar, cryl crylVar, fcxy fcxyVar) throws Throwable {
        cryj cryjVar;
        csnx csnxVar2;
        cryl crylVar2;
        List list;
        eofc eofcVar2;
        eofc eofcVar3;
        crzd crzdVar;
        Object next;
        Object next2;
        String str;
        Object next3;
        if (fcxyVar instanceof cryj) {
            cryjVar = (cryj) fcxyVar;
            int i = cryjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cryjVar.d = i - Integer.MIN_VALUE;
            } else {
                cryjVar = new cryj(this, fcxyVar);
            }
        }
        Object obj = cryjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cryjVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            List list2 = crylVar.i;
            list2.getClass();
            fcsu fcsuVar = this.a;
            crzd crzdVar2 = crzf.b;
            crzf crzfVar = (crzf) fcsuVar.b();
            cryjVar.e = eofcVar;
            cryjVar.i = (csog) csnxVar;
            cryjVar.f = crylVar;
            cryjVar.a = list2;
            cryjVar.g = eofcVar;
            cryjVar.h = crzdVar2;
            cryjVar.d = 1;
            Object objF = crzfVar.f(cryjVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
            csnxVar2 = csnxVar;
            crylVar2 = crylVar;
            list = list2;
            obj = objF;
            eofcVar2 = eofcVar;
            eofcVar3 = eofcVar2;
            crzdVar = crzdVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            crzdVar = cryjVar.h;
            eofcVar2 = cryjVar.g;
            Object obj2 = cryjVar.a;
            crylVar2 = cryjVar.f;
            csnxVar2 = cryjVar.i;
            eofcVar3 = cryjVar.e;
            fctl.b(obj);
            list = obj2;
        }
        evqs evqsVarA = crzdVar.a((String) obj);
        eofcVar2.copyOnWrite();
        eofe eofeVar = (eofe) eofcVar2.instance;
        eofe eofeVar2 = eofe.a;
        eofeVar.b |= 1;
        eofeVar.e = evqsVarA;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (fdbq.f(((crze) next).a, csnxVar2)) {
                    break;
                }
            }
            crze crzeVar = (crze) next;
            String str2 = crzeVar != null ? crzeVar.b : null;
            if (str2 != null) {
                evqs evqsVarA2 = crzf.b.a(str2);
                eofcVar3.copyOnWrite();
                eofe eofeVar3 = (eofe) eofcVar3.instance;
                eofeVar3.b |= 2;
                eofeVar3.f = evqsVarA2;
            }
            csdr csdrVar = crylVar2.d;
            csnz csnzVarF = csdrVar != null ? csdrVar.f() : null;
            if (csnzVarF != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                    crze crzeVar2 = (crze) next3;
                    if (fdbq.f(crzeVar2.c, csnzVarF) && crzeVar2.d != null) {
                        break;
                    }
                }
                crze crzeVar3 = (crze) next3;
                str = crzeVar3 != null ? crzeVar3.d : null;
                if (str != null) {
                    evqs evqsVarA3 = crzf.b.a(str);
                    eofcVar3.copyOnWrite();
                    eofe eofeVar4 = (eofe) eofcVar3.instance;
                    eofeVar4.b |= 4;
                    eofeVar4.g = evqsVarA3;
                }
            } else {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    if (((crze) next2).d != null) {
                        break;
                    }
                }
                crze crzeVar4 = (crze) next2;
                str = crzeVar4 != null ? crzeVar4.d : null;
                if (str != null) {
                    evqs evqsVarA4 = crzf.b.a(str);
                    eofcVar3.copyOnWrite();
                    eofe eofeVar5 = (eofe) eofcVar3.instance;
                    eofeVar5.b |= 4;
                    eofeVar5.g = evqsVarA4;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(cryl crylVar, ConversationIdType conversationIdType) {
        bvdk bvdkVarS;
        if (crylVar.g == null && (bvdkVarS = ((bakt) this.l.b()).s(conversationIdType)) != null) {
            crylVar.g = bvdkVarS;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(cryl crylVar, ConversationIdType conversationIdType) {
        if (crylVar.c != null) {
            return;
        }
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("SpamLoggingMetadata#cacheLatestMessages");
        brdrVarD.g(baxe.E(conversationIdType));
        brdrVarD.d(new brdo(MessagesTable.c.i, false));
        Object objE = crtr.g.e();
        objE.getClass();
        brdrVarD.y(((Number) objE).intValue());
        ekgb<MessagesTable.BindData> ekgbVarA = brdrVarD.b().z().a();
        ekgbVarA.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVarA, 10));
        for (MessagesTable.BindData bindData : ekgbVarA) {
            cspm cspmVar = (cspm) this.i.b();
            bindData.getClass();
            arrayList.add(cspmVar.b(bindData));
        }
        crylVar.c = arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(cryl crylVar, ConversationIdType conversationIdType) {
        if (crylVar.e != null) {
            return;
        }
        crylVar.e = ((bakt) this.l.b()).K(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(cryl crylVar, MessageIdType messageIdType, ConversationIdType conversationIdType) {
        MessageCoreData messageCoreDataA;
        if (crylVar.d != null) {
            return;
        }
        f(crylVar, conversationIdType);
        List list = crylVar.c;
        list.getClass();
        Object obj = null;
        if (messageIdType != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (fdbq.f(((csdr) next).d(), messageIdType)) {
                    obj = next;
                    break;
                }
            }
            crylVar.d = (csdr) obj;
            if (crylVar.d != null || (messageCoreDataA = ((baxe) this.m.b()).A(messageIdType)) == null) {
                return;
            }
            crylVar.d = ((cspm) this.i.b()).a(messageCoreDataA);
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            if (((csdr) objPrevious).i()) {
                obj = objPrevious;
                break;
            }
        }
        crylVar.d = (csdr) obj;
        if (crylVar.d == null) {
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("SpamLoggingMetadata#cacheTargetMessage");
            brec brecVarE = baxe.E(conversationIdType);
            brecVarE.aj(100, 117);
            brdrVarD.g(brecVarE);
            brdrVarD.d(new brdo(MessagesTable.c.i, false));
            brdrVarD.y(1);
            ekgb ekgbVarZ = brdrVarD.b().z();
            ekgbVarZ.getClass();
            MessagesTable.BindData bindData = (MessagesTable.BindData) fcva.Y(ekgbVarZ);
            if (bindData != null) {
                crylVar.d = ((cspm) this.i.b()).b(bindData);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(cryl crylVar, String str, ConversationIdType conversationIdType) {
        Object next;
        ParticipantsTable.BindData bindDataB;
        if (crylVar.f != null) {
            return;
        }
        g(crylVar, conversationIdType);
        List list = crylVar.e;
        list.getClass();
        Object obj = null;
        if (str != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (fdbq.f(((ParticipantsTable.BindData) next2).R(), str)) {
                    obj = next2;
                    break;
                }
            }
            bindDataB = (ParticipantsTable.BindData) obj;
            if (bindDataB == null) {
                bindDataB = ((bbca) this.k.b()).b(str);
            }
        } else {
            f(crylVar, conversationIdType);
            List list2 = crylVar.c;
            list2.getClass();
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (((csdr) next).i()) {
                        break;
                    }
                }
            }
            csdr csdrVar = (csdr) next;
            String strG = csdrVar != null ? csdrVar.g() : null;
            if (strG != null) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    if (fdbq.f(((ParticipantsTable.BindData) next3).R(), strG)) {
                        obj = next3;
                        break;
                    }
                }
                bindDataB = (ParticipantsTable.BindData) obj;
                if (bindDataB == null) {
                    bindDataB = (ParticipantsTable.BindData) fcva.P(list);
                }
            } else {
                bindDataB = (ParticipantsTable.BindData) fcva.P(list);
            }
        }
        if (bindDataB != null) {
            crylVar.f = ((csqi) this.j.b()).a(bindDataB);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(MessageIdType messageIdType, ConversationIdType conversationIdType, csnx csnxVar, cryl crylVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new cryh(null, csnxVar, this, crylVar, conversationIdType, messageIdType), fcxyVar);
    }
}
