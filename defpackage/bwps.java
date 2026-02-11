package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.etouffee.info.DetailsPageE2eeInfoRequest;
import com.google.android.apps.messaging.shared.datamodel.etouffee.info.E2eeInfo;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwps implements egyi {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final DetailsPageE2eeInfoRequest e;
    private final fdjx f;
    private final fcyh g;
    private final fcyh h;
    private final cogw i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwps(fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cogw cogwVar, fcsu fcsuVar5, DetailsPageE2eeInfoRequest detailsPageE2eeInfoRequest) {
        this.f = fdjxVar;
        this.g = fcyhVar;
        this.h = fcyhVar2;
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.i = cogwVar;
        this.j = fcsuVar5;
        this.e = detailsPageE2eeInfoRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object h(Conversation conversation, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.h), new bwpk(null, conversation), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object i(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.g), new bwpn(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final eopy a() {
        return auvw.j(this.f, new bwpo(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final /* bridge */ /* synthetic */ ListenableFuture b() {
        return auvw.c(this.f, fcyi.a, fdjz.a, new bwpl(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final /* bridge */ /* synthetic */ Object c() {
        return bwuu.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e7, code lost:
    
        if (r5.a(r4, r2, r6, r0) != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be A[LOOP:0: B:29:0x00b8->B:31:0x00be, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        bwpf bwpfVar;
        bwps bwpsVar;
        bwqa bwqaVar;
        elyd elydVar;
        Object objI;
        aubq aubqVar;
        Iterator it;
        if (fcxyVar instanceof bwpf) {
            bwpfVar = (bwpf) fcxyVar;
            int i = bwpfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpfVar.d = i - Integer.MIN_VALUE;
            } else {
                bwpfVar = new bwpf(this, fcxyVar);
            }
        }
        Object objF = bwpfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bwpfVar.d;
        if (i2 == 0) {
            fctl.b(objF);
            bwpfVar.a = this;
            bwpfVar.d = 1;
            objF = f(bwpfVar);
            if (objF != fcylVar) {
                bwpsVar = this;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            bwpsVar = (bwps) bwpfVar.a;
            fctl.b(objF);
        } else {
            if (i2 == 2) {
                fctl.b(objF);
                bwqaVar = (bwqa) this.c.b();
                Optional optionalO = ((aoer) objF).o();
                final fdap fdapVar = new fdap() { // from class: bwpd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        return ((alqm) obj).e();
                    }
                };
                Object objOrElseThrow = optionalO.flatMap(new Function() { // from class: bwpe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return fdapVar.invoke(obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElseThrow();
                objOrElseThrow.getClass();
                DetailsPageE2eeInfoRequest detailsPageE2eeInfoRequest = this.e;
                aubq aubqVar2 = (aubq) objOrElseThrow;
                bwpfVar.a = bwqaVar;
                bwpfVar.e = aubqVar2;
                elydVar = detailsPageE2eeInfoRequest.c;
                bwpfVar.f = elydVar;
                bwpfVar.d = 3;
                objI = i(bwpfVar);
                if (objI != fcylVar) {
                    aubqVar = aubqVar2;
                    objF = objI;
                    Iterable iterable = (Iterable) objF;
                    ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                    }
                    bwpfVar.a = null;
                    bwpfVar.e = null;
                    bwpfVar.f = null;
                    bwpfVar.d = 4;
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objF);
                return fctx.a;
            }
            elydVar = bwpfVar.f;
            aubqVar = bwpfVar.e;
            bwqaVar = (bwqa) bwpfVar.a;
            fctl.b(objF);
            Iterable iterable2 = (Iterable) objF;
            ArrayList arrayList2 = new ArrayList(fcva.p(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                String str = ((aubq) ((ResolvedRecipient) it.next()).g().e().get()).d;
                str.getClass();
                arrayList2.add(str);
            }
            bwpfVar.a = null;
            bwpfVar.e = null;
            bwpfVar.f = null;
            bwpfVar.d = 4;
        }
        bwpfVar.a = null;
        bwpfVar.d = 2;
        objF = bwpsVar.h((Conversation) objF, bwpfVar);
        if (objF != fcylVar) {
            bwqaVar = (bwqa) this.c.b();
            Optional optionalO2 = ((aoer) objF).o();
            final fdap fdapVar2 = new fdap() { // from class: bwpd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    return ((alqm) obj).e();
                }
            };
            Object objOrElseThrow2 = optionalO2.flatMap(new Function() { // from class: bwpe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return fdapVar2.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElseThrow();
            objOrElseThrow2.getClass();
            DetailsPageE2eeInfoRequest detailsPageE2eeInfoRequest2 = this.e;
            aubq aubqVar22 = (aubq) objOrElseThrow2;
            bwpfVar.a = bwqaVar;
            bwpfVar.e = aubqVar22;
            elydVar = detailsPageE2eeInfoRequest2.c;
            bwpfVar.f = elydVar;
            bwpfVar.d = 3;
            objI = i(bwpfVar);
            if (objI != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013e A[LOOP:1: B:35:0x0138->B:37:0x013e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fd A[LOOP:0: B:64:0x01f7->B:66:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fdjx fdjxVar, fcxy fcxyVar) throws Throwable {
        bwpi bwpiVar;
        fdjx fdjxVar2;
        Object objF;
        Conversation conversation;
        Object objH;
        fdjx fdjxVar3;
        Object objA;
        aoer aoerVar;
        fdjx fdjxVar4;
        Object objG;
        E2eeInfo e2eeInfo;
        aoer aoerVar2;
        List listAo;
        fdkf fdkfVarB;
        Object objC;
        Map map;
        List listG;
        Iterator it;
        int i;
        Object objC2;
        bwur bwurVar;
        List list;
        Iterator it2;
        if (fcxyVar instanceof bwpi) {
            bwpiVar = (bwpi) fcxyVar;
            int i2 = bwpiVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bwpiVar.h = i2 - Integer.MIN_VALUE;
            } else {
                bwpiVar = new bwpi(this, fcxyVar);
            }
        }
        Object obj = bwpiVar.f;
        Object obj2 = fcyl.a;
        switch (bwpiVar.h) {
            case 0:
                fctl.b(obj);
                fdjxVar2 = fdjxVar;
                bwpiVar.a = fdjxVar2;
                bwpiVar.h = 1;
                objF = f(bwpiVar);
                if (objF != obj2) {
                    conversation = (Conversation) objF;
                    bwpiVar.a = fdjxVar2;
                    bwpiVar.b = conversation;
                    bwpiVar.h = 2;
                    objH = h(conversation, bwpiVar);
                    if (objH != obj2) {
                        fdjxVar3 = fdjxVar2;
                        obj = objH;
                        aoer aoerVar3 = (aoer) obj;
                        fcyh fcyhVarA = eicg.a(this.h);
                        bwph bwphVar = new bwph(null, aoerVar3, this);
                        bwpiVar.a = fdjxVar3;
                        bwpiVar.b = conversation;
                        bwpiVar.c = aoerVar3;
                        bwpiVar.h = 3;
                        objA = fdin.a(fcyhVarA, bwphVar, bwpiVar);
                        if (objA != obj2) {
                            aoerVar = aoerVar3;
                            obj = objA;
                            fdjxVar4 = fdjxVar3;
                            E2eeInfo e2eeInfo2 = (E2eeInfo) obj;
                            bwpiVar.a = fdjxVar4;
                            bwpiVar.b = aoerVar;
                            bwpiVar.c = e2eeInfo2;
                            bwpiVar.h = 4;
                            objG = g(bwpiVar);
                            if (objG != obj2) {
                                e2eeInfo = e2eeInfo2;
                                aoerVar2 = aoerVar;
                                obj = objG;
                                Map map2 = (Map) obj;
                                listAo = fcva.ao(map2.keySet());
                                fdkfVarB = fdin.b(fdjxVar4, eicg.a(fcyi.a), fdjz.a, new bwpg(null, this, listAo));
                                bwqa bwqaVar = (bwqa) this.c.b();
                                bwpiVar.a = aoerVar2;
                                bwpiVar.b = e2eeInfo;
                                bwpiVar.c = map2;
                                bwpiVar.d = listAo;
                                bwpiVar.e = fdkfVarB;
                                bwpiVar.h = 5;
                                objC = bwqaVar.c(listAo, bwpiVar);
                                if (objC != obj2) {
                                    map = map2;
                                    obj = objC;
                                    Map map3 = (Map) obj;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map3.size()));
                                    for (Map.Entry entry : map3.entrySet()) {
                                        Object obj3 = map.get((String) entry.getKey());
                                        obj3.getClass();
                                        linkedHashMap.put((ResolvedRecipient) obj3, entry.getValue());
                                    }
                                    bwqo bwqoVar = (bwqo) this.j.b();
                                    e2eeInfo.getClass();
                                    int i3 = 0;
                                    listG = fcva.g(bwus.c, bwus.b);
                                    it = linkedHashMap.entrySet().iterator();
                                    while (it.hasNext()) {
                                        if (!((E2eeInfo) ((Map.Entry) it.next()).getValue()).a.containsAll(listG)) {
                                            i3++;
                                        }
                                    }
                                    if (e2eeInfo.a.containsAll(listG)) {
                                        i = i3 != 0 ? i3 != 1 ? 3 : 2 : 1;
                                    } else {
                                        if (i3 != 0) {
                                            i = i3 != 1 ? i3 != 2 ? 6 : 5 : 4;
                                        }
                                        bwur bwurVar2 = new bwur(e2eeInfo, linkedHashMap, aoerVar2);
                                        bwpiVar.a = listAo;
                                        bwpiVar.b = bwurVar2;
                                        bwpiVar.c = null;
                                        bwpiVar.d = null;
                                        bwpiVar.e = null;
                                        bwpiVar.h = 6;
                                        objC2 = fdkfVarB.c(bwpiVar);
                                        if (objC2 != obj2) {
                                            bwurVar = bwurVar2;
                                            obj = objC2;
                                            list = listAo;
                                            Iterable iterable = (Iterable) obj;
                                            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                                            it2 = iterable.iterator();
                                            while (it2.hasNext()) {
                                                arrayList.add(((btmj) it2.next()).m());
                                            }
                                            return !arrayList.containsAll(list) ? egyh.a(bwurVar, this.i.f()) : egyh.b(bwurVar);
                                        }
                                    }
                                    ((ains) bwqoVar.a.b()).e("Bugle.Etouffee.Details.Page.Data.Source.Encryption.Status", i);
                                    bwur bwurVar22 = new bwur(e2eeInfo, linkedHashMap, aoerVar2);
                                    bwpiVar.a = listAo;
                                    bwpiVar.b = bwurVar22;
                                    bwpiVar.c = null;
                                    bwpiVar.d = null;
                                    bwpiVar.e = null;
                                    bwpiVar.h = 6;
                                    objC2 = fdkfVarB.c(bwpiVar);
                                    if (objC2 != obj2) {
                                    }
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                fdjx fdjxVar5 = (fdjx) bwpiVar.a;
                fctl.b(obj);
                objF = obj;
                fdjxVar2 = fdjxVar5;
                conversation = (Conversation) objF;
                bwpiVar.a = fdjxVar2;
                bwpiVar.b = conversation;
                bwpiVar.h = 2;
                objH = h(conversation, bwpiVar);
                if (objH != obj2) {
                }
                return obj2;
            case 2:
                conversation = (Conversation) bwpiVar.b;
                fdjxVar3 = (fdjx) bwpiVar.a;
                fctl.b(obj);
                aoer aoerVar32 = (aoer) obj;
                fcyh fcyhVarA2 = eicg.a(this.h);
                bwph bwphVar2 = new bwph(null, aoerVar32, this);
                bwpiVar.a = fdjxVar3;
                bwpiVar.b = conversation;
                bwpiVar.c = aoerVar32;
                bwpiVar.h = 3;
                objA = fdin.a(fcyhVarA2, bwphVar2, bwpiVar);
                if (objA != obj2) {
                }
                return obj2;
            case 3:
                aoerVar = (aoer) bwpiVar.c;
                fdjxVar3 = (fdjx) bwpiVar.a;
                fctl.b(obj);
                fdjxVar4 = fdjxVar3;
                E2eeInfo e2eeInfo22 = (E2eeInfo) obj;
                bwpiVar.a = fdjxVar4;
                bwpiVar.b = aoerVar;
                bwpiVar.c = e2eeInfo22;
                bwpiVar.h = 4;
                objG = g(bwpiVar);
                if (objG != obj2) {
                }
                return obj2;
            case 4:
                E2eeInfo e2eeInfo3 = (E2eeInfo) bwpiVar.c;
                aoer aoerVar4 = (aoer) bwpiVar.b;
                fdjxVar4 = (fdjx) bwpiVar.a;
                fctl.b(obj);
                e2eeInfo = e2eeInfo3;
                aoerVar2 = aoerVar4;
                Map map22 = (Map) obj;
                listAo = fcva.ao(map22.keySet());
                fdkfVarB = fdin.b(fdjxVar4, eicg.a(fcyi.a), fdjz.a, new bwpg(null, this, listAo));
                bwqa bwqaVar2 = (bwqa) this.c.b();
                bwpiVar.a = aoerVar2;
                bwpiVar.b = e2eeInfo;
                bwpiVar.c = map22;
                bwpiVar.d = listAo;
                bwpiVar.e = fdkfVarB;
                bwpiVar.h = 5;
                objC = bwqaVar2.c(listAo, bwpiVar);
                if (objC != obj2) {
                }
                return obj2;
            case 5:
                Object obj4 = bwpiVar.e;
                Object obj5 = bwpiVar.d;
                map = (Map) bwpiVar.c;
                e2eeInfo = (E2eeInfo) bwpiVar.b;
                aoerVar2 = (aoer) bwpiVar.a;
                fctl.b(obj);
                fdkfVarB = obj4;
                listAo = obj5;
                Map map32 = (Map) obj;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(map32.size()));
                while (r1.hasNext()) {
                }
                bwqo bwqoVar2 = (bwqo) this.j.b();
                e2eeInfo.getClass();
                int i32 = 0;
                listG = fcva.g(bwus.c, bwus.b);
                it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                }
                if (e2eeInfo.a.containsAll(listG)) {
                }
                ((ains) bwqoVar2.a.b()).e("Bugle.Etouffee.Details.Page.Data.Source.Encryption.Status", i);
                bwur bwurVar222 = new bwur(e2eeInfo, linkedHashMap2, aoerVar2);
                bwpiVar.a = listAo;
                bwpiVar.b = bwurVar222;
                bwpiVar.c = null;
                bwpiVar.d = null;
                bwpiVar.e = null;
                bwpiVar.h = 6;
                objC2 = fdkfVarB.c(bwpiVar);
                if (objC2 != obj2) {
                }
                return obj2;
            case 6:
                bwurVar = (bwur) bwpiVar.b;
                list = (List) bwpiVar.a;
                fctl.b(obj);
                Iterable iterable2 = (Iterable) obj;
                ArrayList arrayList2 = new ArrayList(fcva.p(iterable2, 10));
                it2 = iterable2.iterator();
                while (it2.hasNext()) {
                }
                if (!arrayList2.containsAll(list)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        bwpq bwpqVar;
        if (fcxyVar instanceof bwpq) {
            bwpqVar = (bwpq) fcxyVar;
            int i = bwpqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpqVar.c = i - Integer.MIN_VALUE;
            } else {
                bwpqVar = new bwpq(this, fcxyVar);
            }
        }
        Object objA = bwpqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwpqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            Conversation conversation = this.e.b;
            if (conversation != null) {
                return conversation;
            }
            fcyh fcyhVarA = eicg.a(this.h);
            bwpp bwppVar = new bwpp(null, this);
            bwpqVar.c = 1;
            objA = fdin.a(fcyhVarA, bwppVar, bwpqVar);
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
        return (Conversation) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0079 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v0, types: [fcyl] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        bwpm bwpmVar;
        if (fcxyVar instanceof bwpm) {
            bwpmVar = (bwpm) fcxyVar;
            int i = bwpmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpmVar.c = i - Integer.MIN_VALUE;
            } else {
                bwpmVar = new bwpm(this, fcxyVar);
            }
        }
        Object objI = bwpmVar.a;
        Object linkedHashMap = fcyl.a;
        int i2 = bwpmVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            bwpmVar.c = 1;
            objI = i(bwpmVar);
            if (objI != linkedHashMap) {
            }
            return linkedHashMap;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objI);
        List list = (List) objI;
        linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
        for (Object obj : list) {
            String str = ((aubq) ((ResolvedRecipient) obj).g().e().get()).d;
            str.getClass();
            linkedHashMap.put(str, obj);
        }
        return linkedHashMap;
    }
}
