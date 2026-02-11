package defpackage;

import android.util.Log;
import com.google.android.libraries.mdi.search.g3appsearch.app.G3AttributionInfo;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvcp {
    public final afp a;
    public final fdjx b;
    public final eizx c;
    public final css d;
    public final csq e;
    public final csq f;
    public long g;
    private final afp h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvcp(afp afpVar, afp afpVar2, fdjx fdjxVar) {
        afpVar.getClass();
        afpVar2.getClass();
        fdjxVar.getClass();
        this.a = afpVar;
        this.h = afpVar2;
        this.b = fdjxVar;
        this.c = new eizx();
        this.d = new css((byte[]) null);
        this.e = new csq();
        this.f = new csq();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        r9 = new defpackage.agt();
        r9.d(1);
        defpackage.lcg.f(1, 1, 2, "Term match type");
        r9.b();
        r9.c = 1;
        r2 = new java.lang.String[]{r2.a};
        r9.b();
        r9.c(java.util.Arrays.asList(r2));
        r9.b();
        r9.a.add("VERBATIM_SEARCH");
        r2 = r11.h.a(r12, r9.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c0, code lost:
    
        r12 = r2.a();
        r0.e = r8;
        r0.a = r7;
        r0.f = r6;
        r0.g = (defpackage.aig) r2;
        r0.d = 1;
        r12 = defpackage.fdxs.c(r12, r0);
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (r12 == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fe, code lost:
    
        if (b(r8, r0) != r1) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d5 -> B:32:0x00d7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dvce dvceVar;
        css cssVar;
        Iterator it;
        String str;
        if (fcxyVar instanceof dvce) {
            dvceVar = (dvce) fcxyVar;
            int i = dvceVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvceVar.d = i - Integer.MIN_VALUE;
            } else {
                dvceVar = new dvce(this, fcxyVar);
            }
        }
        Object objC = dvceVar.b;
        Object obj = fcyl.a;
        int i2 = dvceVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            cssVar = new css((byte[]) null);
            it = this.e.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                }
                str.getClass();
                cssVar.add(str);
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        ags agsVarA = dvceVar.g;
        str = dvceVar.f;
        Object obj2 = dvceVar.a;
        cssVar = dvceVar.e;
        try {
            fctl.b(objC);
            Iterator it2 = obj2;
            if (((List) objC).isEmpty()) {
                str.getClass();
                cssVar.add(str);
            }
            fczl.a(agsVarA, null);
            it = it2;
            while (true) {
                if (!it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    dvbo dvboVar = (dvbo) entry.getKey();
                    str = (String) entry.getValue();
                    String str2 = dvboVar.b.g;
                    String strA = str2 == null ? null : a.a(str2, "g3attrinfo.normal:\"", "\"");
                    if (strA != null) {
                        break;
                    }
                    str.getClass();
                    cssVar.add(str);
                } else {
                    dvceVar.e = null;
                    dvceVar.a = null;
                    dvceVar.f = null;
                    dvceVar.g = null;
                    dvceVar.d = 2;
                }
            }
            return obj;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: java.util.Collection */
    /* JADX DEBUG: Multi-variable search result rejected for r6v15, resolved type: java.util.Collection */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Collection collection, fcxy fcxyVar) throws Throwable {
        dvcf dvcfVar;
        Collection collection2;
        if (fcxyVar instanceof dvcf) {
            dvcfVar = (dvcf) fcxyVar;
            int i = dvcfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvcfVar.d = i - Integer.MIN_VALUE;
            } else {
                dvcfVar = new dvcf(this, fcxyVar);
            }
        }
        Object objC = dvcfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dvcfVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (collection.isEmpty()) {
                return fctx.a;
            }
            agi agiVar = new agi("G3_TS_TAGS");
            agiVar.b(collection);
            ListenableFuture listenableFutureD = this.a.d(agiVar.a());
            dvcfVar.a = collection;
            dvcfVar.d = 1;
            objC = fdxs.c(listenableFutureD, dvcfVar);
            collection2 = collection;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dvcfVar.a;
            fctl.b(objC);
            collection2 = obj;
        }
        aet aetVar = (aet) objC;
        if (aetVar.c()) {
            this.e.values().removeAll(collection2);
            return fctx.a;
        }
        collection2.removeAll(aetVar.b().keySet());
        this.e.values().removeAll(collection2);
        throw new IllegalStateException("Failed to delete tag documents from TagStore");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b0, code lost:
    
        if (e(r0) != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dvbn dvbnVar, agz agzVar, fcxy fcxyVar) throws Throwable {
        dvci dvciVar;
        agz agzVar2;
        Set setUnmodifiableSet;
        if (fcxyVar instanceof dvci) {
            dvciVar = (dvci) fcxyVar;
            int i = dvciVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvciVar.d = i - Integer.MIN_VALUE;
            } else {
                dvciVar = new dvci(this, fcxyVar);
            }
        }
        Object obj = dvciVar.b;
        Object obj2 = fcyl.a;
        int i2 = dvciVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            agw agwVar = dvbnVar.a;
            dvciVar.a = dvbnVar;
            dvciVar.e = agzVar;
            dvciVar.d = 1;
            if (g(agwVar, dvciVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            agzVar = dvciVar.e;
            dvbnVar = (dvbn) dvciVar.a;
            fctl.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            agzVar2 = (agz) dvciVar.a;
            fctl.b(obj);
            if (agzVar2.c == null) {
                List list = agzVar2.b;
                lcg.i(list);
                agzVar2.c = new css(list);
            }
            setUnmodifiableSet = DesugarCollections.unmodifiableSet(agzVar2.c);
            setUnmodifiableSet.getClass();
            if (setUnmodifiableSet.isEmpty()) {
                if (agzVar2.d == null) {
                    List list2 = agzVar2.a;
                    lcg.i(list2);
                    agzVar2.d = new css(list2);
                }
                Set setUnmodifiableSet2 = DesugarCollections.unmodifiableSet(agzVar2.d);
                setUnmodifiableSet2.getClass();
                if (!setUnmodifiableSet2.isEmpty()) {
                }
                return fctx.a;
            }
            dvciVar.a = null;
            dvciVar.d = 3;
        }
        dvciVar.a = agzVar;
        dvciVar.e = null;
        dvciVar.d = 2;
        if (f(dvbnVar.b, dvciVar) != obj2) {
            agzVar2 = agzVar;
            if (agzVar2.c == null) {
            }
            setUnmodifiableSet = DesugarCollections.unmodifiableSet(agzVar2.c);
            setUnmodifiableSet.getClass();
            if (setUnmodifiableSet.isEmpty()) {
            }
            dvciVar.a = null;
            dvciVar.d = 3;
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v17, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Collection collection, fcxy fcxyVar) {
        dvcl dvclVar;
        csq csqVar;
        if (fcxyVar instanceof dvcl) {
            dvclVar = (dvcl) fcxyVar;
            int i = dvclVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvclVar.d = i - Integer.MIN_VALUE;
            } else {
                dvclVar = new dvcl(this, fcxyVar);
            }
        }
        Object objC = dvclVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dvclVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (!collection.isEmpty()) {
                agg aggVar = new agg();
                csq csqVar2 = new csq();
                csr csrVar = new csr((css) collection);
                while (csrVar.hasNext()) {
                    dvbo dvboVar = (dvbo) csrVar.next();
                    try {
                        long j = this.g + 1;
                        this.g = j;
                        String strValueOf = String.valueOf(j);
                        String str = dvboVar.a;
                        afu afuVar = new afu("G3_TS_TAGS", strValueOf, dvcq.a(str));
                        G3AttributionInfo g3AttributionInfo = dvboVar.b;
                        aggVar.d(afuVar.a("g3tsattrinfo", afv.f(g3AttributionInfo)).e());
                        csqVar2.put(new dvbo(str, g3AttributionInfo), strValueOf);
                    } catch (ahy e) {
                        new Integer(Log.w("G3AppSearchTagStore", "Failed to create Tag document", e));
                    }
                }
                if (!csqVar2.isEmpty()) {
                    ListenableFuture listenableFutureC = this.a.c(aggVar.a());
                    dvclVar.a = csqVar2;
                    dvclVar.d = 1;
                    objC = fdxs.c(listenableFutureC, dvclVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                    csqVar = csqVar2;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = dvclVar.a;
        fctl.b(objC);
        csqVar = obj;
        aet aetVar = (aet) objC;
        if (aetVar.c()) {
            csq csqVar3 = this.e;
            fdcm.g(csqVar);
            csqVar3.putAll(csqVar);
            return fctx.a;
        }
        csqVar.values().removeAll(aetVar.b().keySet());
        csq csqVar4 = this.e;
        fdcm.g(csqVar);
        csqVar4.putAll(csqVar);
        throw new IllegalStateException("Failed to insert tag documents into TagStore");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x0029 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r13v10. Raw type applied. Possible types: E */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0160, code lost:
    
        if (r0 != r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018a, code lost:
    
        if (b(r0, r2) != r3) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed A[Catch: all -> 0x0067, TryCatch #2 {all -> 0x0067, blocks: (B:19:0x0053, B:54:0x0162, B:35:0x00e4, B:37:0x00ed, B:38:0x00f8, B:40:0x00fe, B:42:0x0117, B:44:0x011d, B:46:0x0136, B:47:0x013a, B:50:0x013f, B:52:0x0148, B:22:0x0062, B:34:0x00e2, B:31:0x00c7), top: B:73:0x0029, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r16v0, types: [dvcp] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0160 -> B:54:0x0162). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dvcm dvcmVar;
        css cssVar;
        Object csqVar;
        ags agsVar;
        ags agsVar2;
        List list;
        Object obj;
        afv afvVarG;
        if (fcxyVar instanceof dvcm) {
            dvcmVar = (dvcm) fcxyVar;
            int i = dvcmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvcmVar.e = i - Integer.MIN_VALUE;
            } else {
                dvcmVar = new dvcm(this, fcxyVar);
            }
        }
        Object objC = dvcmVar.c;
        fcyl fcylVar = fcyl.a;
        aig aigVar = dvcmVar.e;
        try {
            if (aigVar == 0) {
                fctl.b(objC);
                cssVar = new css((byte[]) null);
                csqVar = new csq(this.e);
                agt agtVar = new agt();
                agtVar.d(100);
                agtVar.c(this.d);
                ekgb ekgbVarR = ekgb.r("g3attrinfo");
                lcg.i(ekgbVarR);
                agtVar.b();
                ArrayList<String> arrayList = new ArrayList<>(((ekoe) ekgbVarR).c);
                ekqh it = ekgbVarR.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    lcg.i(str);
                    arrayList.add(str);
                }
                agtVar.b.putStringArrayList("*", arrayList);
                ags agsVarA = this.h.a("", agtVar.a());
                ListenableFuture listenableFutureA = agsVarA.a();
                dvcmVar.a = cssVar;
                dvcmVar.b = csqVar;
                dvcmVar.f = (aig) agsVarA;
                dvcmVar.g = (aig) agsVarA;
                dvcmVar.e = 1;
                objC = fdxs.c(listenableFutureA, dvcmVar);
                if (objC != fcylVar) {
                    agsVar = agsVarA;
                    agsVar2 = agsVarA;
                }
                return fcylVar;
            }
            if (aigVar == 1) {
                aig aigVar2 = dvcmVar.g;
                agsVar = dvcmVar.f;
                csqVar = dvcmVar.b;
                cssVar = (css) dvcmVar.a;
                fctl.b(objC);
                agsVar2 = aigVar2;
            } else {
                if (aigVar == 2) {
                    aig aigVar3 = dvcmVar.g;
                    agsVar = dvcmVar.f;
                    csqVar = dvcmVar.b;
                    cssVar = (css) dvcmVar.a;
                    fctl.b(objC);
                    aigVar = aigVar3;
                    list = (List) objC;
                    aigVar = aigVar;
                    list.getClass();
                    if (list.isEmpty()) {
                        Set setKeySet = ((csq) csqVar).keySet();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            afv afvVarA = ((agr) it2.next()).a();
                            afvVarA.getClass();
                            String strM = afvVarA.m();
                            if (this.d.contains(strM) && (afvVarG = afvVarA.g("g3attrinfo")) != null) {
                                try {
                                    dvbo dvboVar = new dvbo(strM, dvbg.a((G3AttributionInfo) afvVarG.i(G3AttributionInfo.class)));
                                    if (this.e.containsKey(dvboVar)) {
                                        setKeySet.remove(dvboVar);
                                    } else {
                                        cssVar.add(dvboVar);
                                    }
                                } catch (ahy e) {
                                    Log.w("G3AppSearchTagStore", "Failed to extract tag from document", e);
                                }
                            }
                        }
                        ListenableFuture listenableFutureA2 = agsVar.a();
                        dvcmVar.a = cssVar;
                        dvcmVar.b = csqVar;
                        dvcmVar.f = (aig) agsVar;
                        dvcmVar.g = aigVar;
                        dvcmVar.e = 2;
                        objC = fdxs.c(listenableFutureA2, dvcmVar);
                        aigVar = aigVar;
                    } else {
                        fczl.a(aigVar, null);
                        dvcmVar.a = csqVar;
                        dvcmVar.b = null;
                        dvcmVar.f = null;
                        dvcmVar.g = null;
                        dvcmVar.e = 3;
                        if (d(cssVar, dvcmVar) != fcylVar) {
                            obj = csqVar;
                            Collection collectionValues = ((csq) obj).values();
                            dvcmVar.a = null;
                            dvcmVar.e = 4;
                        }
                    }
                    return fcylVar;
                }
                if (aigVar != 3) {
                    if (aigVar != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    return fctx.a;
                }
                obj = (csq) dvcmVar.a;
                fctl.b(objC);
                Collection collectionValues2 = ((csq) obj).values();
                dvcmVar.a = null;
                dvcmVar.e = 4;
            }
            list = (List) objC;
            aigVar = agsVar2;
            list.getClass();
            if (list.isEmpty()) {
            }
            return fcylVar;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dvbi dvbiVar, fcxy fcxyVar) throws Throwable {
        dvcn dvcnVar;
        csq csqVar;
        if (fcxyVar instanceof dvcn) {
            dvcnVar = (dvcn) fcxyVar;
            int i = dvcnVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvcnVar.d = i - Integer.MIN_VALUE;
            } else {
                dvcnVar = new dvcn(this, fcxyVar);
            }
        }
        Object objC = dvcnVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dvcnVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            agg aggVar = new agg();
            ekgp ekgpVar = dvbiVar.a;
            csq csqVar2 = new csq();
            csr csrVar = new csr(this.d);
            while (csrVar.hasNext()) {
                String str = (String) csrVar.next();
                G3AttributionInfo g3AttributionInfo = (G3AttributionInfo) ekgpVar.get(str);
                ekon ekonVar = ekon.a;
                ekonVar.getClass();
                dvcb dvcbVar = new dvcb(g3AttributionInfo, ekonVar);
                if (!fdbq.f(dvcbVar, this.f.get(str))) {
                    try {
                        String strA = dvcq.a(str);
                        afu afuVar = new afu("G3_TS_TAGS", strA, strA);
                        String[] strArr = (String[]) ekonVar.toArray(new String[0]);
                        afu afuVarB = afuVar.b("tsparenttypes", (String[]) Arrays.copyOf(strArr, strArr.length));
                        if (g3AttributionInfo != null) {
                            afuVarB.a("g3tsattrinfo", afv.f(g3AttributionInfo));
                        }
                        aggVar.d(afuVarB.e());
                        csqVar2.put(str, dvcbVar);
                    } catch (ahy e) {
                        new Integer(Log.w("G3AppSearchTagStore", "Failed to create document for schema G3AttributionInfo", e));
                    }
                }
            }
            if (csqVar2.isEmpty()) {
                return fctx.a;
            }
            ListenableFuture listenableFutureC = this.a.c(aggVar.a());
            dvcnVar.a = csqVar2;
            dvcnVar.d = 1;
            objC = fdxs.c(listenableFutureC, dvcnVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            csqVar = csqVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dvcnVar.a;
            fctl.b(objC);
            csqVar = obj;
        }
        aet aetVar = (aet) objC;
        if (aetVar.c()) {
            csq csqVar3 = this.f;
            fdcm.g(csqVar);
            csqVar3.putAll(csqVar);
            return fctx.a;
        }
        csqVar.keySet().removeAll(aetVar.b().keySet());
        csq csqVar4 = this.f;
        fdcm.g(csqVar);
        csqVar4.putAll(csqVar);
        throw new IllegalStateException("Failed to insert schema tag documents into TagStore");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(agw agwVar, fcxy fcxyVar) throws Throwable {
        dvco dvcoVar;
        final css cssVar;
        if (fcxyVar instanceof dvco) {
            dvcoVar = (dvco) fcxyVar;
            int i = dvcoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvcoVar.c = i - Integer.MIN_VALUE;
            } else {
                dvcoVar = new dvco(this, fcxyVar);
            }
        }
        Object objC = dvcoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dvcoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            agv agvVar = new agv();
            agvVar.b();
            agvVar.f = true;
            css cssVar2 = new css((byte[]) null);
            for (afo afoVar : agwVar.f()) {
                String str = afoVar.a;
                Iterator it = afoVar.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (fdbq.f(((afl) it.next()).g(), "g3attrinfo")) {
                        afb afbVar = new afb(dvcq.a(str));
                        afe afeVar = new afe("g3tsattrinfo", "G3AttributionInfo");
                        afeVar.b(2);
                        afeVar.a = false;
                        afbVar.c(afeVar.a());
                        afm afmVar = new afm("tsparenttypes");
                        afmVar.b(1);
                        afbVar.c(afmVar.a());
                        afo afoVarA = afbVar.a();
                        agvVar.f(afoVarA);
                        String str2 = afoVarA.a;
                        if (agwVar.g().contains(str)) {
                            agvVar.d(str2);
                        }
                        Set set = (Set) agwVar.e().get(str);
                        if (set != null) {
                            Iterator it2 = set.iterator();
                            while (it2.hasNext()) {
                                agvVar.e(str2, (agd) it2.next());
                            }
                        }
                        agd agdVar = (agd) agwVar.b().get(str);
                        if (agdVar != null) {
                            agvVar.b();
                            if (agdVar.a().isEmpty()) {
                                agvVar.c.remove(str2);
                            } else {
                                agvVar.c.put(str2, agdVar);
                            }
                        }
                        Set<agl> set2 = (Set) agwVar.d().get(str);
                        if (set2 != null) {
                            for (agl aglVar : set2) {
                                lcg.i(aglVar);
                                agvVar.b();
                                Set cssVar3 = (Set) agvVar.d.get(str2);
                                if (cssVar3 == null) {
                                    cssVar3 = new css();
                                    agvVar.d.put(str2, cssVar3);
                                }
                                cssVar3.add(aglVar);
                            }
                        }
                        Set<Set> set3 = (Set) agwVar.c().get(str);
                        if (set3 != null) {
                            for (Set set4 : set3) {
                                lcg.i(set4);
                                Iterator it3 = set4.iterator();
                                while (it3.hasNext()) {
                                    lcg.f(((Integer) it3.next()).intValue(), 1, 11, "permission");
                                }
                                agvVar.b();
                                Set cssVar4 = (Set) agvVar.b.get(str2);
                                if (cssVar4 == null) {
                                    cssVar4 = new css();
                                    agvVar.b.put(str2, cssVar4);
                                }
                                cssVar4.add(set4);
                            }
                        }
                        cssVar2.add(str);
                    }
                }
            }
            if (!cssVar2.isEmpty()) {
                agvVar.f(G3AttributionInfo.b);
                agvVar.d("G3AttributionInfo");
            }
            ListenableFuture listenableFutureE = this.a.e(agvVar.a());
            dvcoVar.d = cssVar2;
            dvcoVar.c = 1;
            objC = fdxs.c(listenableFutureE, dvcoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            cssVar = cssVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cssVar = dvcoVar.d;
            fctl.b(objC);
        }
        css cssVar5 = this.d;
        cssVar5.clear();
        cssVar5.c(cssVar);
        this.f.keySet().retainAll(cssVar5);
        Set setKeySet = this.e.keySet();
        final fdap fdapVar = new fdap() { // from class: dvcc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return Boolean.valueOf(!cssVar.contains(((dvbo) obj).a));
            }
        };
        Collection.EL.removeIf(setKeySet, new Predicate() { // from class: dvcd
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
                return ((Boolean) fdapVar.invoke(obj)).booleanValue();
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(afv afvVar, Set set) {
        afv afvVarG;
        css cssVar = this.d;
        String strM = afvVar.m();
        if (cssVar.contains(strM) && (afvVarG = afvVar.g("g3attrinfo")) != null) {
            try {
                dvbo dvboVar = new dvbo(strM, dvbg.a((G3AttributionInfo) afvVarG.i(G3AttributionInfo.class)));
                if (this.e.containsKey(dvboVar)) {
                    return;
                }
                set.add(dvboVar);
            } catch (ahy e) {
                Log.w("G3AppSearchTagStore", "Failed to extract tag from document", e);
            }
        }
    }
}
