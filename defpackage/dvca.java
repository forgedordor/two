package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvca implements dvbf {
    public static final dvbr a = new dvbr();
    public final afp b;
    public final dvcp c;
    private final fdjx d;
    private final feav e = new feaz();
    private final Set f = new css((byte[]) null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvca(afp afpVar, afp afpVar2, fdjx fdjxVar) {
        this.b = afpVar;
        this.d = fdjxVar;
        this.c = new dvcp(afpVar2, afpVar, fdjxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            afv afvVar = (afv) it.next();
            if (this.f.contains(afvVar.m()) && afvVar.g("g3attrinfo") == null) {
                throw new IllegalArgumentException("Document is missing the 'g3attrinfo' document property.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvbf
    public final ListenableFuture a(agh aghVar) {
        aghVar.getClass();
        return fdxs.b(this.d, fcyi.a, fdjz.a, new dvbw(this, aghVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvbf
    public final ListenableFuture b(agj agjVar) {
        agjVar.getClass();
        return this.b.d(agjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvbf
    public final ListenableFuture c(dvbn dvbnVar) {
        return fdxs.b(this.d, fcyi.a, fdjz.a, new dvby(this, dvbnVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvbf
    public final ListenableFuture d(agu aguVar) {
        return this.b.g(aguVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(agh aghVar, fcxy fcxyVar) throws Throwable {
        dvbv dvbvVar;
        feav feavVar;
        if (fcxyVar instanceof dvbv) {
            dvbvVar = (dvbv) fcxyVar;
            int i = dvbvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvbvVar.c = i - Integer.MIN_VALUE;
            } else {
                dvbvVar = new dvbv(this, fcxyVar);
            }
        }
        Object objC = dvbvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dvbvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                feavVar = this.e;
                dvbvVar.d = aghVar;
                dvbvVar.e = (feaz) feavVar;
                dvbvVar.c = 1;
                if (feavVar.b(dvbvVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aghVar = dvbvVar.d;
                fctl.b(objC);
                dvcp dvcpVar = this.c;
                aet aetVar = (aet) objC;
                aetVar.getClass();
                aghVar.getClass();
                ejaa.a(dvcpVar.b, dvcpVar.c, new dvcg(dvcpVar, aghVar, aetVar, null));
                return aetVar;
            }
            feaz feazVar = dvbvVar.e;
            agh aghVar2 = dvbvVar.d;
            fctl.b(objC);
            feavVar = feazVar;
            aghVar = aghVar2;
            List listA = aghVar.a();
            listA.getClass();
            h(listA);
            List listB = aghVar.b();
            listB.getClass();
            h(listB);
            feavVar.d();
            ListenableFuture listenableFutureC = this.b.c(aghVar);
            dvbvVar.d = aghVar;
            dvbvVar.e = null;
            dvbvVar.c = 2;
            objC = fdxs.c(listenableFutureC, dvbvVar);
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dvbn dvbnVar, fcxy fcxyVar) throws Throwable {
        dvbx dvbxVar;
        dvbn dvbnVar2;
        agw agwVar;
        agz agzVar;
        dvbn dvbnVar3;
        if (fcxyVar instanceof dvbx) {
            dvbxVar = (dvbx) fcxyVar;
            int i = dvbxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvbxVar.d = i - Integer.MIN_VALUE;
            } else {
                dvbxVar = new dvbx(this, fcxyVar);
            }
        }
        Object obj = dvbxVar.b;
        Object obj2 = fcyl.a;
        int i2 = dvbxVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            agw agwVar2 = dvbnVar.a;
            ListenableFuture listenableFutureE = this.b.e(agwVar2);
            dvbxVar.e = dvbnVar;
            dvbxVar.a = agwVar2;
            dvbxVar.d = 1;
            Object objC = fdxs.c(listenableFutureE, dvbxVar);
            if (objC != obj2) {
                dvbnVar2 = dvbnVar;
                agwVar = agwVar2;
                obj = objC;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            agzVar = (agz) dvbxVar.a;
            dvbnVar3 = dvbxVar.e;
            fctl.b(obj);
            dvcp dvcpVar = this.c;
            agzVar.getClass();
            dvbnVar3.getClass();
            ejaa.a(dvcpVar.b, dvcpVar.c, new dvch(dvcpVar, dvbnVar3, agzVar, null));
            return agzVar;
        }
        agwVar = (agw) dvbxVar.a;
        dvbnVar2 = dvbxVar.e;
        fctl.b(obj);
        agz agzVar2 = (agz) obj;
        Set setF = agwVar.f();
        setF.getClass();
        dvbxVar.e = dvbnVar2;
        dvbxVar.a = agzVar2;
        dvbxVar.d = 2;
        if (g(setF, dvbxVar) != obj2) {
            agzVar = agzVar2;
            dvbnVar3 = dvbnVar2;
            dvcp dvcpVar2 = this.c;
            agzVar.getClass();
            dvbnVar3.getClass();
            ejaa.a(dvcpVar2.b, dvcpVar2.c, new dvch(dvcpVar2, dvbnVar3, agzVar, null));
            return agzVar;
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Set set, fcxy fcxyVar) throws Throwable {
        dvbz dvbzVar;
        feav feavVar;
        if (fcxyVar instanceof dvbz) {
            dvbzVar = (dvbz) fcxyVar;
            int i = dvbzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvbzVar.d = i - Integer.MIN_VALUE;
            } else {
                dvbzVar = new dvbz(this, fcxyVar);
            }
        }
        Object obj = dvbzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dvbzVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.e;
            dvbzVar.a = set;
            dvbzVar.e = (feaz) feavVar;
            dvbzVar.d = 1;
            if (feavVar.b(dvbzVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = dvbzVar.e;
            Object obj2 = dvbzVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            set = obj2;
        }
        try {
            Set set2 = this.f;
            set2.clear();
            for (afo afoVar : set) {
                Iterator it = afoVar.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (fdbq.f(((afl) it.next()).g(), "g3attrinfo")) {
                        set2.add(afoVar.a);
                        break;
                    }
                }
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }
}
