package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfou implements cfol {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/conversationdetails/DittoConversationsDetailsLoaderImpl");
    private final Context b;
    private final bafp c;
    private final alrj d;
    private final aofc e;
    private final bvur f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final aqac j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfou(fdjx fdjxVar, Context context, bafp bafpVar, alrj alrjVar, aofc aofcVar, bvur bvurVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, aqac aqacVar) {
        fdjxVar.getClass();
        context.getClass();
        bafpVar.getClass();
        alrjVar.getClass();
        aofcVar.getClass();
        bvurVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = context;
        this.c = bafpVar;
        this.d = alrjVar;
        this.e = aofcVar;
        this.f = bvurVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.i = fcsuVar3;
        this.j = aqacVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b4 A[EDGE_INSN: B:76:0x00b4->B:40:0x00b4 BREAK  A[LOOP:1: B:12:0x004c->B:79:0x004c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x004c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final List g(Uri uri, bafo bafoVar) {
        Object next;
        Uri uriN;
        List<String> listW = cpbr.w(uri);
        ArrayList arrayListC = bafoVar.c();
        fcww fcwwVar = new fcww((byte[]) null);
        for (String str : listW) {
            str.getClass();
            String strT = cpbr.t(Uri.parse(str));
            if (fdbq.f(strT, "o")) {
                fcwwVar.add("_isBlocked");
            } else if (fdbq.f(strT, "p")) {
                fcwwVar.add("_isSpam");
            } else {
                arrayListC.getClass();
                Iterator it = arrayListC.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String strT2 = ((ParticipantsTable.BindData) next).T();
                    Uri uri2 = Uri.parse(str);
                    String strT3 = cpbr.t(uri2);
                    if (!TextUtils.isEmpty(strT2) && strT3 != null) {
                        int iHashCode = strT3.hashCode();
                        if (iHashCode != 100) {
                            if (iHashCode == 108) {
                                if (strT3.equals("l")) {
                                    if (!fdbq.f(strT2, cpbr.C(uri2))) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                if (iHashCode == 114 && strT3.equals("r") && (uriN = cpbr.n(uri2)) != null && fdbq.f(strT2, cpbr.C(uriN))) {
                                    break;
                                }
                            }
                        } else if (!strT3.equals("d")) {
                            continue;
                        } else if (!fdbq.f(strT2, cpbr.C(uri2))) {
                        }
                    }
                }
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) next;
                if (bindData != null) {
                    String strR = bindData.R();
                    strR.getClass();
                    fcwwVar.add(strR);
                }
            }
        }
        List listA = fcva.a(fcwwVar);
        if (((fcww) listA).c == listW.size()) {
            return listA;
        }
        arrayListC.getClass();
        int iMin = Math.min(arrayListC.size(), listW.size());
        if (arrayListC.size() > 4) {
            iMin = 4;
        }
        List listSubList = arrayListC.subList(0, iMin);
        ArrayList arrayList = new ArrayList(fcva.p(listSubList, 10));
        Iterator it2 = listSubList.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ParticipantsTable.BindData) it2.next()).R());
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:28:0x00b4) to fix multi-entry loop: BACK_EDGE: B:28:0x00b4 -> B:33:0x00f9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x00f9 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r14 != r1) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [cfou] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00f6 -> B:32:0x00f7). Please report as a decompilation issue!!! */
    @Override // defpackage.cfol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, List list2, fcxy fcxyVar) throws Throwable {
        cfot cfotVar;
        List list3;
        Object arrayList;
        ?? r6;
        Map map;
        ?? it;
        ?? r12;
        eowm eowmVar;
        if (fcxyVar instanceof cfot) {
            cfotVar = (cfot) fcxyVar;
            int i = cfotVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfotVar.h = i - Integer.MIN_VALUE;
            } else {
                cfotVar = new cfot(this, fcxyVar);
            }
        }
        Object objF = cfotVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = cfotVar.h;
        if (i2 == 0) {
            fctl.b(objF);
            cfotVar.a = list;
            cfotVar.b = list2;
            cfotVar.h = 1;
            objF = f(list, cfotVar);
            list3 = list;
        } else if (i2 == 1) {
            list2 = (List) cfotVar.b;
            ?? r122 = cfotVar.a;
            fctl.b(objF);
            list3 = r122;
        } else if (i2 == 2) {
            r12 = cfotVar.e;
            it = cfotVar.d;
            arrayList = cfotVar.c;
            map = (Map) cfotVar.b;
            r6 = cfotVar.a;
            fctl.b(objF);
            eowmVar = (eowm) objF;
            r12.add(eowmVar);
            r6 = r6;
            it = it;
            r12 = arrayList;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = cfotVar.e;
            Object obj2 = cfotVar.d;
            arrayList = cfotVar.c;
            map = (Map) cfotVar.b;
            Object obj3 = cfotVar.a;
            fctl.b(objF);
            r6 = obj3;
            r12 = obj;
            it = obj2;
            eowmVar = (eowm) objF;
            r12.add(eowmVar);
            r6 = r6;
            it = it;
            r12 = arrayList;
            if (it.hasNext()) {
                bajf bajfVar = (bajf) it.next();
                if (map.get(bajfVar.J()) != null) {
                    cfon cfonVar = (cfon) map.get(bajfVar.J());
                    cfotVar.a = r6;
                    cfotVar.b = map;
                    cfotVar.c = r12;
                    cfotVar.d = it;
                    cfotVar.e = r12;
                    cfotVar.h = 2;
                    Object objB = b(bajfVar, r6, cfonVar, cfotVar);
                    if (objB != fcylVar) {
                        arrayList = r12;
                        eowmVar = (eowm) objB;
                        r12.add(eowmVar);
                        r6 = r6;
                        it = it;
                        r12 = arrayList;
                        if (it.hasNext()) {
                            return r12;
                        }
                    }
                } else {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleDitto");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.S, "DittoConversationsDetialsLoaderImpl");
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/conversationdetails/DittoConversationsDetailsLoaderImpl", "loadConversationsWithDetails", 95, "DittoConversationsDetailsLoaderImpl.kt")).t("No loaded data from Database for conversation [%s].", bajfVar.J());
                    cfotVar.a = r6;
                    cfotVar.b = map;
                    cfotVar.c = r12;
                    cfotVar.d = it;
                    cfotVar.e = r12;
                    cfotVar.h = 3;
                    objF = c(bajfVar, r6, cfotVar);
                    if (objF != fcylVar) {
                        arrayList = r12;
                        r6 = r6;
                        r12 = r12;
                        it = it;
                        eowmVar = (eowm) objF;
                        r12.add(eowmVar);
                        r6 = r6;
                        it = it;
                        r12 = arrayList;
                        if (it.hasNext()) {
                        }
                    }
                }
                return fcylVar;
            }
        }
        arrayList = new ArrayList(fcva.p(list3, 10));
        r6 = list2;
        map = (Map) objF;
        it = list3.iterator();
        r12 = arrayList;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1 A[LOOP:0: B:46:0x00eb->B:48:0x00f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bajf bajfVar, List list, cfon cfonVar, fcxy fcxyVar) throws Throwable {
        cfoo cfooVar;
        Object obj;
        Object obj2;
        eowm eowmVar;
        bafo bafoVar;
        boolean z;
        ParticipantsTable.BindData bindDataA;
        Iterator it;
        bajf bajfVar2;
        Uri uriN;
        String string;
        Uri uriO;
        if (fcxyVar instanceof cfoo) {
            cfooVar = (cfoo) fcxyVar;
            int i = cfooVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfooVar.e = i - Integer.MIN_VALUE;
            } else {
                cfooVar = new cfoo(this, fcxyVar);
            }
        }
        Object objC = cfooVar.c;
        Object obj3 = fcyl.a;
        int i2 = cfooVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            if (cfonVar == null || cfonVar.a.isEmpty()) {
                cfooVar.e = 3;
                Object objC2 = c(bajfVar, list, cfooVar);
                if (objC2 != obj3) {
                    return objC2;
                }
            } else {
                cfooVar.a = bajfVar;
                cfooVar.b = cfonVar;
                cfooVar.e = 1;
                objC = c(bajfVar, list, cfooVar);
                obj = bajfVar;
                if (objC != obj3) {
                }
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            eowmVar = (eowm) cfooVar.b;
            obj2 = cfooVar.a;
            fctl.b(objC);
            bafoVar = (bafo) objC;
            eowi eowiVar = (eowi) eowmVar.toBuilder();
            eowiVar.getClass();
            if (!bafoVar.e()) {
                if (!((aqbh) this.h.b()).a() || (bindDataA = bafoVar.a()) == null) {
                    int iA = ((bajf) obj2).a();
                    z = false;
                    if (iA != 0 && iA != 1) {
                        z = true;
                    }
                } else {
                    String strT = bindDataA.T();
                    if (alpd.a(strT) || alpd.b(strT)) {
                    }
                }
            }
            eowiVar.copyOnWrite();
            ((eowm) eowiVar.instance).l = z;
            boolean zD = bafoVar.d();
            eowiVar.copyOnWrite();
            ((eowm) eowiVar.instance).A = zD;
            DesugarCollections.unmodifiableList(((eowm) eowiVar.instance).r).getClass();
            ArrayList arrayList = new ArrayList(fcva.p(bafoVar, 10));
            it = bafoVar.iterator();
            while (it.hasNext()) {
                arrayList.add(((cehg) this.g.b()).s((ParticipantsTable.BindData) it.next(), true));
            }
            eown.b(arrayList, eowiVar);
            bajfVar2 = (bajf) obj2;
            if (!TextUtils.isEmpty(bajfVar2.n())) {
                DesugarCollections.unmodifiableList(((eowm) eowiVar.instance).s).getClass();
                String strN = bajfVar2.n();
                strN.getClass();
                Uri uri = Uri.parse(strN);
                Iterable iterableG = fdbq.f(cpbr.t(uri), "g") ? g(uri, bafoVar) : (((areg) this.i.b()).a() && bajfVar2.Q() && (uriN = cpbr.n(uri)) != null && fdbq.f(cpbr.t(uriN), "g")) ? g(uriN, bafoVar) : fcvo.a;
                iterableG.getClass();
                eowiVar.copyOnWrite();
                eowm eowmVar2 = (eowm) eowiVar.instance;
                eowmVar2.a();
                evpz.addAll(iterableG, eowmVar2.s);
                String strN2 = bajfVar2.n();
                strN2.getClass();
                Uri uri2 = Uri.parse(strN2);
                String strT2 = cpbr.t(uri2);
                if (((areg) this.i.b()).a() && bajfVar2.Q() && !fdbq.f(strT2, "g") && (uriO = cpbr.o(uri2)) != null && cqmz.v(uriO)) {
                    string = uriO.toString();
                    string.getClass();
                } else {
                    string = "";
                }
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).E = string;
            }
            return eown.a(eowiVar);
        }
        cfonVar = (cfon) cfooVar.b;
        Object obj4 = cfooVar.a;
        fctl.b(objC);
        obj = obj4;
        eowm eowmVar3 = (eowm) objC;
        int i3 = eowmVar3.t;
        cfooVar.a = obj;
        cfooVar.b = eowmVar3;
        cfooVar.e = 2;
        objC = d((bajf) obj, i3, cfonVar.a, cfooVar);
        if (objC != obj3) {
            obj2 = obj;
            eowmVar = eowmVar3;
            bafoVar = (bafo) objC;
            eowi eowiVar2 = (eowi) eowmVar.toBuilder();
            eowiVar2.getClass();
            if (!bafoVar.e()) {
            }
            eowiVar2.copyOnWrite();
            ((eowm) eowiVar2.instance).l = z;
            boolean zD2 = bafoVar.d();
            eowiVar2.copyOnWrite();
            ((eowm) eowiVar2.instance).A = zD2;
            DesugarCollections.unmodifiableList(((eowm) eowiVar2.instance).r).getClass();
            ArrayList arrayList2 = new ArrayList(fcva.p(bafoVar, 10));
            it = bafoVar.iterator();
            while (it.hasNext()) {
            }
            eown.b(arrayList2, eowiVar2);
            bajfVar2 = (bajf) obj2;
            if (!TextUtils.isEmpty(bajfVar2.n())) {
            }
            return eown.a(eowiVar2);
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v40, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v29, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bajf bajfVar, List list, fcxy fcxyVar) throws Throwable {
        cfop cfopVar;
        MessageIdType messageIdTypeI;
        Object objC;
        List list2;
        if (fcxyVar instanceof cfop) {
            cfopVar = (cfop) fcxyVar;
            int i = cfopVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfopVar.e = i - Integer.MIN_VALUE;
            } else {
                cfopVar = new cfop(this, fcxyVar);
            }
        }
        Object obj = cfopVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cfopVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            messageIdTypeI = bajfVar.d.i();
            eiju eijuVarG = ((cehg) this.g.b()).g(bajfVar);
            eijuVarG.getClass();
            cfopVar.a = bajfVar;
            cfopVar.b = list;
            cfopVar.f = messageIdTypeI;
            cfopVar.e = 1;
            objC = fdxs.c(eijuVarG, cfopVar);
            list2 = list;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MessageIdType messageIdType = cfopVar.f;
            Object obj2 = cfopVar.b;
            Object obj3 = cfopVar.a;
            fctl.b(obj);
            messageIdTypeI = messageIdType;
            bajfVar = obj3;
            objC = obj;
            list2 = obj2;
        }
        eows eowsVarA = ((cedt) objC).a();
        eowi eowiVar = (eowi) eowm.a.createBuilder();
        eowiVar.getClass();
        bajf bajfVar2 = bajfVar;
        String string = bajfVar2.J().toString();
        string.getClass();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).c = string;
        String strO = bajfVar2.o();
        if (strO == null) {
            strO = "";
        }
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).d = strO;
        long micros = TimeUnit.MILLISECONDS.toMicros(bajfVar2.G());
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).f = micros;
        String strB = messageIdTypeI.b();
        strB.getClass();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).o = strB;
        boolean z = !bajfVar2.x();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).h = z;
        int i3 = !bajfVar2.S() ? 1 : 0;
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).g = i3;
        bvdk bvdkVarK = bajfVar2.K();
        bvdkVarK.getClass();
        Object orDefault = cehg.g.getOrDefault(bvdkVarK, eowr.ACTIVE);
        orDefault.getClass();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).k = ((eowr) orDefault).a();
        boolean zQ = bajfVar2.Q();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).i = zQ;
        String str = ((SelfIdentityIdImpl) bajfVar2.f()).a;
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).j = str;
        boolean zP = bajfVar2.P();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).m = zP;
        fcsu fcsuVar = this.g;
        int I = ((cehg) fcsuVar.b()).I(bajfVar2);
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).p = eowq.a(I);
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).t = eowsVarA.a();
        boolean z2 = eowsVarA == eows.RCS && bajfVar2.D();
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).u = z2;
        long micros2 = bajfVar2.R() ? TimeUnit.MILLISECONDS.toMicros(bajfVar2.G() + 1) : 0L;
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).y = micros2;
        DesugarCollections.unmodifiableList(((eowm) eowiVar.instance).r).getClass();
        eown.b(list2, eowiVar);
        epqc epqcVar = (epqc) epqd.a.createBuilder();
        epqcVar.getClass();
        String strA = bajfVar2.J().a();
        strA.getClass();
        epqcVar.copyOnWrite();
        ((epqd) epqcVar.instance).c = strA;
        if (bajfVar2.r() != null) {
            epqe epqeVar = (epqe) epqf.a.createBuilder();
            epqeVar.getClass();
            String strR = bajfVar2.r();
            if (strR == null) {
                strR = "";
            }
            epqeVar.copyOnWrite();
            ((epqf) epqeVar.instance).b = strR;
            evsn evsnVarBuild = epqeVar.build();
            evsnVarBuild.getClass();
            epqcVar.copyOnWrite();
            epqd epqdVar = (epqd) epqcVar.instance;
            epqdVar.d = (epqf) evsnVarBuild;
            epqdVar.b |= 1;
        } else {
            String strM = bajfVar2.d.m();
            if (strM != null) {
                epqcVar.copyOnWrite();
                ((epqd) epqcVar.instance).e = strM;
            }
        }
        evsn evsnVarBuild2 = epqcVar.build();
        evsnVarBuild2.getClass();
        eowiVar.copyOnWrite();
        eowm eowmVar = (eowm) eowiVar.instance;
        eowmVar.B = (epqd) evsnVarBuild2;
        eowmVar.b |= 32;
        boolean zN = this.f.o() ? bajfVar2.N() : false;
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).z = zN;
        if (!bajfVar2.y()) {
            eowj eowjVar = (eowj) eowl.a.createBuilder();
            eowjVar.getClass();
            int iB = bajfVar2.b();
            String strU = bajfVar2.u(this.b.getResources().getString(R.string.conversation_list_snippet_link));
            String str2 = strU != null ? strU : "";
            eowjVar.copyOnWrite();
            ((eowl) eowjVar.instance).c = str2;
            int iH = ((cehg) fcsuVar.b()).H(bajfVar2);
            eowjVar.copyOnWrite();
            ((eowl) eowjVar.instance).e = eowk.a(iH);
            boolean zA = bajfVar2.A();
            eowjVar.copyOnWrite();
            ((eowl) eowjVar.instance).d = zA;
            String strS = bajfVar2.s();
            strS.getClass();
            eowjVar.copyOnWrite();
            ((eowl) eowjVar.instance).f = strS;
            epbu epbuVar = (epbu) epbx.a.createBuilder();
            epbuVar.getClass();
            epbuVar.copyOnWrite();
            ((epbx) epbuVar.instance).c = iB;
            evsn evsnVarBuild3 = epbuVar.build();
            evsnVarBuild3.getClass();
            eowjVar.copyOnWrite();
            eowl eowlVar = (eowl) eowjVar.instance;
            eowlVar.g = (epbx) evsnVarBuild3;
            eowlVar.b |= 1;
            evsn evsnVarBuild4 = eowjVar.build();
            evsnVarBuild4.getClass();
            eowiVar.copyOnWrite();
            eowm eowmVar2 = (eowm) eowiVar.instance;
            eowmVar2.e = (eowl) evsnVarBuild4;
            eowmVar2.b |= 1;
        }
        if (this.j.a()) {
            basd basdVarJ = bajfVar2.d.j();
            epqg epqgVar = (epqg) epqh.a.createBuilder();
            epqgVar.getClass();
            String strB2 = messageIdTypeI.b();
            strB2.getClass();
            epqgVar.copyOnWrite();
            epqh epqhVar = (epqh) epqgVar.instance;
            epqhVar.b |= 1;
            epqhVar.c = strB2;
            String strF = basdVarJ.f();
            epqgVar.copyOnWrite();
            epqh epqhVar2 = (epqh) epqgVar.instance;
            epqhVar2.b |= 2;
            epqhVar2.d = strF;
            evsn evsnVarBuild5 = epqgVar.build();
            evsnVarBuild5.getClass();
            eowiVar.copyOnWrite();
            eowm eowmVar3 = (eowm) eowiVar.instance;
            eowmVar3.F = (epqh) evsnVarBuild5;
            eowmVar3.b |= 256;
        }
        return eown.a(eowiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bajf bajfVar, int i, List list, fcxy fcxyVar) throws Throwable {
        cfoq cfoqVar;
        bafp bafpVar;
        if (fcxyVar instanceof cfoq) {
            cfoqVar = (cfoq) fcxyVar;
            int i2 = cfoqVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cfoqVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cfoqVar = new cfoq(this, fcxyVar);
            }
        }
        Object obj = cfoqVar.a;
        Object obj2 = fcyl.a;
        int i3 = cfoqVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            bafp bafpVar2 = this.c;
            cfoqVar.d = bafpVar2;
            cfoqVar.c = 1;
            Object objE = e(bajfVar, i, list, cfoqVar);
            if (objE == obj2) {
                return obj2;
            }
            obj = objE;
            bafpVar = bafpVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bafpVar = cfoqVar.d;
            fctl.b(obj);
        }
        return bafpVar.a(ekfv.a((Collection) obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bajf bajfVar, int i, List list, fcxy fcxyVar) throws Throwable {
        cfor cforVar;
        List list2;
        if (fcxyVar instanceof cfor) {
            cforVar = (cfor) fcxyVar;
            int i2 = cforVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cforVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cforVar = new cfor(this, fcxyVar);
            }
        }
        Object objC = cforVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = cforVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            if (!bvdi.d(i)) {
                return list;
            }
            eiju eijuVarE = this.e.e(bajfVar.f());
            cforVar.a = list;
            cforVar.d = 1;
            objC = fdxs.c(eijuVarE, cforVar);
            list2 = list;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = cforVar.a;
            fctl.b(objC);
            list2 = obj;
        }
        objC.getClass();
        aoer aoerVar = (aoer) fdct.b((Optional) objC);
        if (aoerVar == null) {
            return list2;
        }
        Optional optionalO = aoerVar.o();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (!fdbq.f(this.d.q((ParticipantsTable.BindData) obj2), optionalO)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0022 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List list, fcxy fcxyVar) throws Throwable {
        cfos cfosVar;
        fcyl fcylVar;
        if (fcxyVar instanceof cfos) {
            cfosVar = (cfos) fcxyVar;
            int i = cfosVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfosVar.d = i - Integer.MIN_VALUE;
            } else {
                cfosVar = new cfos(this, fcxyVar);
            }
        }
        Object objA = cfosVar.b;
        fcyl fcylVar2 = fcyl.a;
        int i2 = cfosVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                final ArrayList arrayList = new ArrayList(fcva.p((Iterable) list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bajf) it.next()).J());
                }
                String[] strArr = boiv.a;
                boiq boiqVar = new boiq(boiv.a);
                boic boicVar = boiv.c;
                boiqVar.w(boicVar.a);
                boiqVar.A("DittoConversationsDetailsLoader#loadConversationPropertiesFromDatabase");
                boiq boiqVar2 = (boiq) boiqVar.j(dqts.i(ParticipantsTable.e().b(), ParticipantsTable.c.a, boicVar.b));
                boiqVar2.f(new Function() { // from class: cfom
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
                        ekfw ekfwVar = new ekfw();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ekfwVar.h(String.valueOf(barn.a((ConversationIdType) it2.next())));
                        }
                        boiuVar.ap(new dqpm("conversation_to_participants.conversation_id", 3, boiu.as(ekfwVar.g()), true));
                        return boiuVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                dqqj dqqjVarP = boiqVar2.b().p();
                fdpl fdplVarA = dqqi.a((boie) dqqjVarP);
                cfosVar.a = dqqjVarP;
                cfosVar.d = 1;
                objA = fdqb.a(fdplVarA, new ArrayList(), cfosVar);
                list = dqqjVarP;
                fcylVar = fcylVar2;
                if (objA != fcylVar2) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = cfosVar.a;
            fctl.b(objA);
            list = obj;
            Iterable<bohm> iterable = (Iterable) objA;
            ?? linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
            for (bohm bohmVar : iterable) {
                String[] strArr2 = ParticipantsTable.a;
                ParticipantsTable.BindData[] bindDataArr = (ParticipantsTable.BindData[]) bohmVar.aH("participants", new ParticipantsTable.BindData[0]);
                ConversationIdType conversationIdTypeN = bohmVar.n();
                bindDataArr.getClass();
                fcti fctiVar = new fcti(conversationIdTypeN, new cfon(fcur.M(bindDataArr)));
                linkedHashMap.put(fctiVar.a, fctiVar.b);
            }
            fczl.a(list, null);
            fcylVar = linkedHashMap;
            return fcylVar;
        } finally {
        }
    }
}
