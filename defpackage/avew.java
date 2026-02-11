package defpackage;

import j$.time.Instant;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avew extends fcyz implements fdat {
    int a;
    final /* synthetic */ avgc b;
    final /* synthetic */ Instant c;
    Object d;
    Object e;
    Object f;
    Object g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avew(fcxy fcxyVar, avgc avgcVar, Instant instant) {
        super(2, fcxyVar);
        this.b = avgcVar;
        this.c = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avew) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x0019 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x0064 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:4:0x000a, B:25:0x0057], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:37:0x00b5, B:39:0x00bb, B:42:0x00e7, B:48:0x0119, B:21:0x004f, B:31:0x0085, B:34:0x008f, B:36:0x0093), top: B:67:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:37:0x00b5, B:39:0x00bb, B:42:0x00e7, B:48:0x0119, B:21:0x004f, B:31:0x0085, B:34:0x008f, B:36:0x0093), top: B:67:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0117  */
    /* JADX WARN: Type inference failed for: r0v0, types: [fcyl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r14v22, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0104 -> B:45:0x010a). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVarA;
        Closeable closeable;
        Closeable closeable2;
        List list;
        List listQ;
        ArrayList arrayList;
        Object obj2;
        ehvv ehvvVarD;
        ArrayList arrayList2;
        Object objX;
        Closeable closeable3;
        ?? it;
        ArrayList arrayList3;
        ?? r0 = fcyl.a;
        int i = this.a;
        try {
            try {
                if (i == 0) {
                    fctl.b(obj);
                    eieuVarA = eiiy.a("Cp2DataService#queryChangedContacts");
                    try {
                        avgc avgcVar = this.b;
                        String[] strArr = avgc.a;
                        if (((Boolean) avgcVar.g.b()).booleanValue()) {
                            Instant instant = this.c;
                            this.h = eieuVarA;
                            this.a = 1;
                            Object objT = avgcVar.t(instant, this);
                            eieuVarA = eieuVarA;
                            if (objT != r0) {
                                closeable2 = eieuVarA;
                                obj = objT;
                                if (true != fcva.ay((List) obj)) {
                                }
                                list = (List) obj;
                                if (list != null) {
                                }
                                closeable = closeable2;
                                listQ = fcvo.a;
                                closeable2 = closeable;
                                fczl.a(closeable2, null);
                                return listQ;
                            }
                        } else {
                            Instant instant2 = this.c;
                            avef avefVar = avef.a;
                            ehvv ehvvVarE = avgc.E(instant2, avefVar);
                            this.h = eieuVarA;
                            this.a = 4;
                            Object objX2 = avgcVar.x(ehvvVarE, avefVar, this);
                            eieuVarA = eieuVarA;
                            if (objX2 != r0) {
                                closeable = eieuVarA;
                                obj = objX2;
                                listQ = (List) obj;
                                closeable2 = closeable;
                                fczl.a(closeable2, null);
                                return listQ;
                            }
                        }
                        return r0;
                    } catch (Throwable th) {
                        r0 = eieuVarA;
                        th = th;
                        throw th;
                    }
                }
                if (i == 1) {
                    closeable2 = (Closeable) this.h;
                    try {
                        fctl.b(obj);
                        if (true != fcva.ay((List) obj)) {
                            obj = null;
                        }
                        list = (List) obj;
                        if (list != null) {
                            Object objE = avbs.h.e();
                            objE.getClass();
                            List listAa = fcva.aa(list, ((Number) objE).intValue());
                            arrayList3 = new ArrayList(fcva.p(listAa, 10));
                            it = listAa.iterator();
                            if (it.hasNext()) {
                            }
                        }
                        closeable = closeable2;
                        listQ = fcvo.a;
                        closeable2 = closeable;
                        fczl.a(closeable2, null);
                        return listQ;
                    } catch (Throwable th2) {
                        th = th2;
                        r0 = closeable2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            fczl.a(r0, th);
                            throw th3;
                        }
                    }
                }
                if (i == 2) {
                    ehvv ehvvVar = (ehvv) this.g;
                    ?? r5 = this.f;
                    Object obj3 = this.e;
                    ?? r7 = this.d;
                    Closeable closeable4 = (Closeable) this.h;
                    fctl.b(obj);
                    ehvvVarD = ehvvVar;
                    closeable2 = closeable4;
                    arrayList = r7;
                    obj2 = obj3;
                    arrayList2 = r5;
                    ?? r14 = (Collection) obj;
                    avgc avgcVar2 = this.b;
                    ehvvVarD.getClass();
                    avef avefVar2 = avef.b;
                    this.h = closeable2;
                    this.d = arrayList;
                    this.e = obj2;
                    this.f = arrayList2;
                    this.g = r14;
                    this.a = 3;
                    String[] strArr2 = avgc.a;
                    objX = avgcVar2.x(ehvvVarD, avefVar2, this);
                    eieuVarA = r14;
                    if (objX != r0) {
                    }
                    return r0;
                }
                if (i != 3) {
                    closeable = (Closeable) this.h;
                    fctl.b(obj);
                    listQ = (List) obj;
                    closeable2 = closeable;
                    fczl.a(closeable2, null);
                    return listQ;
                }
                Collection collection = (Collection) this.g;
                ?? r52 = this.f;
                Object obj4 = this.e;
                ?? r72 = this.d;
                closeable3 = (Closeable) this.h;
                fctl.b(obj);
                ArrayList arrayList4 = r52;
                arrayList4.add(fcva.ah(collection, (Iterable) obj));
                it = obj4;
                arrayList3 = r72;
                closeable2 = closeable3;
                if (it.hasNext()) {
                    List list2 = (List) it.next();
                    avgc avgcVar3 = this.b;
                    avef avefVar3 = avef.a;
                    String[] strArr3 = avgc.a;
                    ehvv ehvvVarD2 = avgc.D(list2, avefVar3);
                    ehvvVarD = avgc.D(list2, avef.b);
                    this.h = closeable2;
                    this.d = arrayList3;
                    this.e = it;
                    this.f = arrayList3;
                    this.g = ehvvVarD;
                    this.a = 2;
                    Object objX3 = avgcVar3.x(ehvvVarD2, avefVar3, this);
                    eieuVarA = it;
                    if (objX3 != r0) {
                        obj2 = it;
                        obj = objX3;
                        arrayList = arrayList3;
                        arrayList2 = arrayList3;
                        ?? r142 = (Collection) obj;
                        avgc avgcVar22 = this.b;
                        ehvvVarD.getClass();
                        avef avefVar22 = avef.b;
                        this.h = closeable2;
                        this.d = arrayList;
                        this.e = obj2;
                        this.f = arrayList2;
                        this.g = r142;
                        this.a = 3;
                        String[] strArr22 = avgc.a;
                        objX = avgcVar22.x(ehvvVarD, avefVar22, this);
                        eieuVarA = r142;
                        if (objX != r0) {
                            Closeable closeable5 = closeable2;
                            collection = r142;
                            obj = objX;
                            obj4 = obj2;
                            r72 = arrayList;
                            closeable3 = closeable5;
                            arrayList4 = arrayList2;
                            arrayList4.add(fcva.ah(collection, (Iterable) obj));
                            it = obj4;
                            arrayList3 = r72;
                            closeable2 = closeable3;
                            if (it.hasNext()) {
                                if (arrayList3 != null) {
                                    listQ = fcva.q(arrayList3);
                                    fczl.a(closeable2, null);
                                    return listQ;
                                }
                                closeable = closeable2;
                                listQ = fcvo.a;
                                closeable2 = closeable;
                                fczl.a(closeable2, null);
                                return listQ;
                            }
                        }
                    }
                    return r0;
                }
            } catch (Throwable th4) {
                th = th4;
                r0 = closeable3;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        avew avewVar = new avew(fcxyVar, this.b, this.c);
        avewVar.h = obj;
        return avewVar;
    }
}
