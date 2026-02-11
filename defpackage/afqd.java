package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afqd implements fdpm {
    final /* synthetic */ Set a;
    final /* synthetic */ fdat b;
    final /* synthetic */ fdpm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afqd(Set set, fdat fdatVar, fdpm fdpmVar) {
        this.a = set;
        this.b = fdatVar;
        this.c = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (r7.fO(r2, r0) == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afqc afqcVar;
        Object obj2;
        Set set;
        if (fcxyVar instanceof afqc) {
            afqcVar = (afqc) fcxyVar;
            int i = afqcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                afqcVar.e = i - Integer.MIN_VALUE;
            } else {
                afqcVar = new afqc(this, fcxyVar);
            }
        }
        Object obj3 = afqcVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = afqcVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            Set set2 = this.a;
            fdat fdatVar = this.b;
            afqcVar.a = obj;
            afqcVar.b = set2;
            afqcVar.e = 1;
            Object objA = fdatVar.a(obj, afqcVar);
            if (objA != fcylVar) {
                obj2 = obj;
                set = set2;
                obj3 = objA;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
            return fctx.a;
        }
        Object obj4 = afqcVar.b;
        obj2 = afqcVar.a;
        fctl.b(obj3);
        set = obj4;
        if (set.add(obj3)) {
            fdpm fdpmVar = this.c;
            afqcVar.a = null;
            afqcVar.b = null;
            afqcVar.e = 2;
        }
        return fctx.a;
    }
}
