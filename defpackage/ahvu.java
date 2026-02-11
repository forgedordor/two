package defpackage;

import java.util.Iterator;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahvu extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ahwd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahvu(ahwd ahwdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ahwdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahvu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r6 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            ahwd ahwdVar = this.d;
            this.c = 1;
            obj = ahwdVar.k(this);
        } else {
            if (i != 1) {
                Object obj3 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                it = obj3;
                while (it.hasNext()) {
                    UUID uuid = ((ahto) it.next()).a;
                    aiaf aiafVar = aiaf.WAITING_ON_APP_UPDATE_INITIAL_PROMPT_SHOWN;
                    this.a = obj2;
                    this.b = it;
                    this.c = 2;
                    if (((ahwd) obj2).s(uuid, aiafVar, this) == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            fctl.b(obj);
        }
        obj2 = this.d;
        it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ahvu(this.d, fcxyVar);
    }
}
