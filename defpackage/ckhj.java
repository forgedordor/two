package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ckhj extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ckhm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckhj(ckhm ckhmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ckhmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckhj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x004f -> B:11:0x0052). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object hashSet;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        if (this.c != 0) {
            Object obj2 = this.b;
            hashSet = this.a;
            fctl.b(obj);
            Iterator it2 = obj2;
            cmmh cmmhVar = (cmmh) obj;
            it = it2;
            if (cmmhVar != null) {
                String str = cmmhVar.c;
                it = it2;
                if (str != null) {
                    ((HashSet) hashSet).add(str);
                    it = it2;
                }
            }
            if (it.hasNext()) {
                dggn dggnVar = (dggn) it.next();
                cmlb cmlbVar = (cmlb) this.d.c.b();
                this.a = hashSet;
                this.b = it;
                this.c = 1;
                obj = cmlbVar.w(dggnVar);
                it2 = it;
                if (obj == fcylVar) {
                    return fcylVar;
                }
                cmmh cmmhVar2 = (cmmh) obj;
                it = it2;
                if (cmmhVar2 != null) {
                }
                if (it.hasNext()) {
                    Iterator it3 = ((HashSet) hashSet).iterator();
                    it3.getClass();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        next.getClass();
                        ((ckhg) this.d.d.b()).g((String) next);
                    }
                    return fctx.a;
                }
            }
        } else {
            fctl.b(obj);
            ((eksl) ckhm.a.h()).q("Scheduling config refresh from the debug menu.");
            hashSet = new HashSet();
            it = this.d.g().iterator();
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ckhj(this.d, fcxyVar);
    }
}
