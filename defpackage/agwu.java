package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agwu extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ agwv c;
    final /* synthetic */ efwo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agwu(agwv agwvVar, efwo efwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = agwvVar;
        this.d = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agwu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r6 == r0) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4 A[SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        Iterable iterable;
        Iterator it;
        Object next;
        egbe egbeVar;
        Object obj2;
        egbe egbeVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (Exception e) {
            if (!((Boolean) crbf.aJ.e()).booleanValue()) {
                throw e;
            }
            eoqt eoqtVarG = ((egbf) this.c.c.b()).b().a().g();
            eoqtVarG.getClass();
            this.b = 2;
            obj = fdxs.c(eoqtVarG, this);
        }
        if (i == 0) {
            fctl.b(obj);
            agwv agwvVar = this.c;
            ListenableFuture listenableFutureA = agwvVar.d.a(((egbf) agwvVar.c.b()).b(), egzr.DONT_CARE);
            listenableFutureA.getClass();
            this.b = 1;
            obj = fdxs.c(listenableFutureA, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    obj2 = this.a;
                    fctl.b(obj);
                    egbeVar2 = (egbe) obj2;
                    if (!fdbq.f((efwo) obj, egbeVar2.a())) {
                        this.c.b.a = true;
                    }
                    ((cgte) this.c.a.get()).l(egbeVar2.a());
                    return fctx.a;
                }
                fctl.b(obj);
                egyh egyhVar = (egyh) obj;
                if (egyhVar == null || !egyhVar.e() || egyhVar.d() == null) {
                    iterable = fcvo.a;
                } else {
                    Object objD = egyhVar.d();
                    objD.getClass();
                    iterable = (List) objD;
                }
                efwo efwoVar = this.d;
                it = iterable.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (fdbq.f(((egbe) next).a(), efwoVar)) {
                        break;
                    }
                }
                egbeVar = (egbe) next;
                if (egbeVar != null || !fdbq.f(egbeVar.b().k, "google")) {
                    ((cgte) this.c.a.get()).q();
                    return fctx.a;
                }
                cgte cgteVar = (cgte) this.c.a.get();
                this.a = egbeVar;
                this.b = 3;
                Object objE = cgteVar.e(this);
                if (objE != fcylVar) {
                    obj2 = egbeVar;
                    obj = objE;
                    egbeVar2 = (egbe) obj2;
                    if (!fdbq.f((efwo) obj, egbeVar2.a())) {
                    }
                    ((cgte) this.c.a.get()).l(egbeVar2.a());
                    return fctx.a;
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        obj.getClass();
        iterable = (List) obj;
        efwo efwoVar2 = this.d;
        it = iterable.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        egbeVar = (egbe) next;
        if (egbeVar != null) {
        }
        ((cgte) this.c.a.get()).q();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agwu(this.c, this.d, fcxyVar);
    }
}
