package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oop extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ooq c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oop(ooq ooqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ooqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((oop) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpm fdpmVar2 = (fdpm) this.d;
            ooq ooqVar = this.c;
            this.d = fdpmVar2;
            this.b = 1;
            Object objA = ooqVar.a.a(this);
            if (objA != fcylVar) {
                fdpmVar = fdpmVar2;
                obj = objA;
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj2 = this.a;
            fdpmVar = (fdpm) this.d;
            fctl.b(obj);
            it = obj2;
            while (it.hasNext()) {
                fcvv fcvvVar = (fcvv) it.next();
                this.d = fdpmVar;
                this.a = it;
                this.b = 2;
                if (fdpmVar.fO(fcvvVar, this) == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        fdpm fdpmVar3 = (fdpm) this.d;
        fctl.b(obj);
        fdpmVar = fdpmVar3;
        this.c.d.z();
        it = ((List) obj).iterator();
        while (it.hasNext()) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        oop oopVar = new oop(this.c, fcxyVar);
        oopVar.d = obj;
        return oopVar;
    }
}
