package defpackage;

import android.util.Log;
import com.google.android.libraries.mdi.search.g3appsearch.app.G3AttributionInfo;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dvcj extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ dvcp f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvcj(dvcp dvcpVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = dvcpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dvcj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r0 != r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        r0 = defpackage.dvcq.b(r0);
        r5 = r18.f;
        r0.getClass();
        r5.d.add(r0);
        r0 = new defpackage.agt();
        r0.d(100);
        r7 = r5.a.a("", r0.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
    
        r0 = r7.a();
        r18.a = r8;
        r18.b = r7;
        r18.c = r7;
        r18.d = r5;
        r18.e = r4;
        r0 = defpackage.fdxs.c(r0, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ae, code lost:
    
        if (r0 == r2) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
    
        r9 = r8;
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x018e, code lost:
    
        if (r0 != r2) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bc, code lost:
    
        if (r0.a(r18) == r2) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:71:0x0190, B:29:0x00b4, B:31:0x00bd, B:32:0x00c5, B:40:0x00f7, B:48:0x0116, B:50:0x011c, B:52:0x0129, B:51:0x0124, B:57:0x0143, B:43:0x0101, B:69:0x0183, B:25:0x009c, B:28:0x00b2), top: B:88:0x0190, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0192 -> B:29:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0199 -> B:20:0x0064). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        ags agsVar;
        ags agsVarA;
        dvcp dvcpVar;
        List list;
        Throwable th;
        ?? it;
        G3AttributionInfo g3AttributionInfo;
        ekhx ekhxVarP;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        int i2 = 2;
        ?? r5 = 1;
        if (i == 0) {
            fctl.b(obj);
            ListenableFuture listenableFutureB = this.f.a.b();
            this.e = 1;
            objC = fdxs.c(listenableFutureB, this);
        } else if (i != 1) {
            try {
                if (i == 2) {
                    ?? r0 = this.d;
                    ?? r52 = this.c;
                    ?? r7 = this.b;
                    Object obj3 = this.a;
                    fctl.b(obj);
                    obj2 = obj3;
                    agsVar = r7;
                    agsVarA = r52;
                    dvcpVar = r0;
                    Object objC2 = obj;
                    list = (List) objC2;
                    list.getClass();
                    if (!list.isEmpty()) {
                    }
                } else {
                    if (i != 3) {
                        fctl.b(obj);
                        return fctx.a;
                    }
                    ?? r02 = this.d;
                    ?? r53 = this.c;
                    ?? r72 = this.b;
                    Object obj4 = this.a;
                    fctl.b(obj);
                    obj2 = obj4;
                    agsVar = r72;
                    agsVarA = r53;
                    dvcpVar = r02;
                    Object objC3 = obj;
                    try {
                        list = (List) objC3;
                        list.getClass();
                        if (!list.isEmpty()) {
                            fczl.a(agsVarA, null);
                            it = obj2;
                            i2 = 2;
                            while (true) {
                                if (it.hasNext()) {
                                    dvcp dvcpVar2 = this.f;
                                    this.a = null;
                                    this.b = null;
                                    this.c = null;
                                    this.d = null;
                                    this.e = 4;
                                } else {
                                    String str = ((afo) it.next()).a;
                                    if (dvcq.c(str)) {
                                        break;
                                    }
                                }
                            }
                            return fcylVar;
                        }
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            try {
                                afv afvVarA = ((agr) it2.next()).a();
                                afvVarA.getClass();
                                String strM = afvVarA.m();
                                if (dvcq.c(strM)) {
                                    String strB = dvcq.b(strM);
                                    if (dvcpVar.d.contains(strB)) {
                                        afv afvVarG = afvVarA.g("g3tsattrinfo");
                                        if (afvVarG != null) {
                                            try {
                                                g3AttributionInfo = (G3AttributionInfo) afvVarG.i(G3AttributionInfo.class);
                                            } catch (ahy e) {
                                                Log.w("G3AppSearchTagStore", "Failed to convert document to tag", e);
                                            }
                                        } else {
                                            g3AttributionInfo = null;
                                        }
                                        if (afvVarA.k().startsWith("__G3_TAG__")) {
                                            String[] strArrU = afvVarA.u("tsparenttypes");
                                            if (strArrU != null) {
                                                ekhxVarP = ekhx.p(strArrU);
                                                ekhxVarP.getClass();
                                            } else {
                                                ekhxVarP = ekon.a;
                                                ekhxVarP.getClass();
                                            }
                                            dvcpVar.f.put(strB, new dvcb(g3AttributionInfo, ekhxVarP));
                                        } else if (g3AttributionInfo != null) {
                                            Long lH = fdgn.h(afvVarA.k());
                                            ags agsVar2 = agsVarA;
                                            try {
                                                dvcpVar.g = Math.max(lH != null ? lH.longValue() : -1L, dvcpVar.g);
                                                dvcpVar.e.put(new dvbo(strB, g3AttributionInfo), afvVarA.k());
                                                agsVarA = agsVar2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                agsVarA = agsVar2;
                                                th = th;
                                                r5 = agsVarA;
                                                try {
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    fczl.a(r5, th);
                                                    throw th3;
                                                }
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        ags agsVar3 = agsVarA;
                        ListenableFuture listenableFutureA = agsVar.a();
                        this.a = obj2;
                        this.b = agsVar;
                        agsVarA = agsVar3;
                        this.c = agsVarA;
                        this.d = dvcpVar;
                        this.e = 3;
                        objC3 = fdxs.c(listenableFutureA, this);
                    } catch (Throwable th5) {
                        th = th5;
                        th = th;
                        r5 = agsVarA;
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        } else {
            fctl.b(obj);
            objC = obj;
        }
        it = ((afx) objC).a().iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dvcj(this.f, fcxyVar);
    }
}
