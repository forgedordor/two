package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auxw extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdpl c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auxw(fdpl fdplVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((auxw) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r2.fO(r6, r5) == r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        ArrayList arrayList;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpm fdpmVar2 = (fdpm) this.d;
            ArrayList arrayList2 = new ArrayList();
            fdpl fdplVar = this.c;
            auxv auxvVar = new auxv(arrayList2, fdpmVar2);
            this.d = fdpmVar2;
            this.a = arrayList2;
            this.b = 1;
            if (fdplVar.a(auxvVar, this) != fcylVar) {
                fdpmVar = fdpmVar2;
                arrayList = arrayList2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj2 = this.a;
        fdpmVar = (fdpm) this.d;
        fctl.b(obj);
        arrayList = obj2;
        if (!arrayList.isEmpty()) {
            List listAo = fcva.ao(arrayList);
            this.d = null;
            this.a = null;
            this.b = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        auxw auxwVar = new auxw(this.c, fcxyVar);
        auxwVar.d = obj;
        return auxwVar;
    }
}
