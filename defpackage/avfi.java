package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avfi extends fcyz implements fdat {
    int a;
    final /* synthetic */ List b;
    final /* synthetic */ avgc c;
    Object d;
    Object e;
    Object f;
    Object g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avfi(fcxy fcxyVar, List list, avgc avgcVar) {
        super(2, fcxyVar);
        this.b = list;
        this.c = avgcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avfi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:17:0x005c, B:19:0x0062, B:24:0x0099, B:16:0x0037), top: B:41:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[Catch: all -> 0x00d1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:17:0x005c, B:19:0x0062, B:24:0x0099, B:16:0x0037), top: B:41:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be A[Catch: all -> 0x0013, LOOP:0: B:28:0x00b8->B:30:0x00be, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x0013, blocks: (B:6:0x000e, B:27:0x00ad, B:28:0x00b8, B:30:0x00be), top: B:43:0x000e }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0090 -> B:22:0x0092). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVarA;
        fdjx fdjxVar;
        Closeable closeable;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar2 = (fdjx) this.h;
            eieuVarA = eiiy.a("Cp2DataService#queryContactsByContactIds");
            try {
                List list = this.b;
                Object objE = avbs.h.e();
                objE.getClass();
                List listAa = fcva.aa(list, ((Number) objE).intValue());
                ArrayList arrayList2 = new ArrayList(fcva.p(listAa, 10));
                fdjxVar = fdjxVar2;
                it = listAa.iterator();
                arrayList = arrayList2;
                if (it.hasNext()) {
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                closeable = eieuVarA;
                throw th;
            }
        }
        if (i != 1) {
            closeable = (Closeable) this.h;
            try {
                fctl.b(obj);
                ArrayList arrayList3 = new ArrayList();
                it2 = ((Iterable) obj).iterator();
                while (it2.hasNext()) {
                    fcva.y(arrayList3, fcva.ao((List) it2.next()));
                }
                fczl.a(closeable, null);
                return arrayList3;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(closeable, th);
                    throw th3;
                }
            }
        }
        ?? r1 = this.g;
        ?? r4 = this.f;
        ?? r5 = this.e;
        ?? r6 = this.d;
        fdjxVar = (fdjx) this.h;
        try {
            fctl.b(obj);
            ArrayList arrayList4 = r1;
            Iterator it3 = r4;
            ArrayList arrayList5 = r5;
            r6 = r6;
            arrayList4.add((fdkf) obj);
            eieuVarA = r6;
            it = it3;
            arrayList = arrayList5;
            if (it.hasNext()) {
                List list2 = (List) it.next();
                avgc avgcVar = this.c;
                avfj avfjVar = new avfj(list2);
                this.h = fdjxVar;
                this.d = eieuVarA;
                this.e = arrayList;
                this.f = it;
                this.g = arrayList;
                this.a = 1;
                String[] strArr = avgc.a;
                fcyi fcyiVar = fcyi.a;
                obj = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new avfz(null, avgcVar, avfjVar));
                if (obj != fcylVar) {
                    r6 = eieuVarA;
                    arrayList4 = arrayList;
                    it3 = it;
                    arrayList5 = arrayList;
                    arrayList4.add((fdkf) obj);
                    eieuVarA = r6;
                    it = it3;
                    arrayList = arrayList5;
                    if (it.hasNext()) {
                        this.h = eieuVarA;
                        this.d = null;
                        this.e = null;
                        this.f = null;
                        this.g = null;
                        this.a = 2;
                        obj = fdii.a(arrayList, this);
                        if (obj != fcylVar) {
                            closeable = eieuVarA;
                            ArrayList arrayList32 = new ArrayList();
                            it2 = ((Iterable) obj).iterator();
                            while (it2.hasNext()) {
                            }
                            fczl.a(closeable, null);
                            return arrayList32;
                        }
                    }
                }
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
            closeable = r6;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        avfi avfiVar = new avfi(fcxyVar, this.b, this.c);
        avfiVar.h = obj;
        return avfiVar;
    }
}
