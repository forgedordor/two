package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adhj extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ adhk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adhj(adhk adhkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = adhkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((adhj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:19:0x0080) to fix multi-entry loop: BACK_EDGE: B:19:0x0080 -> B:8:0x0042 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x0042 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [dose] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [dose, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        adhb adhbVar;
        Object obj2;
        Object obj3;
        dorb dorbVar;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        if (i == 0) {
            fctl.b(obj);
            adhk adhkVar = this.f;
            it = fcva.g(dorb.MEDIA_TYPE_IMAGE, dorb.MEDIA_TYPE_VIDEO).iterator();
            adhbVar = adhkVar.c;
            obj2 = adhbVar;
        } else if (i != 1) {
            it = (Iterator) this.c;
            adhbVar = this.b;
            obj2 = this.a;
            fctl.b(obj);
        } else {
            ?? r1 = this.d;
            dorb dorbVar2 = (dorb) this.c;
            Object obj4 = this.b;
            obj3 = this.a;
            fctl.b(obj);
            dorbVar = dorbVar2;
            adhbVar = obj4;
            it = r1;
            if (obj != dosh.a) {
                this.a = obj3;
                this.b = adhbVar;
                this.c = it;
                this.d = null;
                this.e = 2;
                Object objA = adhbVar.a(dorbVar, adik.UNASSIGNED, this);
                if (objA != fcylVar) {
                    objA = fctx.a;
                }
                if (objA != fcylVar) {
                    obj2 = obj3;
                }
                return fcylVar;
            }
        }
        if (!it.hasNext()) {
            dorb dorbVar3 = (dorb) it.next();
            this.a = obj2;
            this.b = adhbVar;
            this.c = dorbVar3;
            this.d = it;
            this.e = 1;
            Object objB = adhbVar.b(dorbVar3, this);
            if (objB != fcylVar) {
                Object obj5 = obj2;
                dorbVar = dorbVar3;
                obj = objB;
                obj3 = obj5;
                it = it;
                adhbVar = adhbVar;
                if (obj != dosh.a) {
                }
                if (!it.hasNext()) {
                    return fctx.a;
                }
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new adhj(this.f, fcxyVar);
    }
}
