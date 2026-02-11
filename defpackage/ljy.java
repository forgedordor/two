package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ljy extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    /* synthetic */ Object e;
    final /* synthetic */ List f;
    final /* synthetic */ List g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljy(List list, List list2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = list;
        this.g = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ljy) c(obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:19:0x0076) to fix multi-entry loop: BACK_EDGE: B:19:0x0076 -> B:8:0x0031 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0031 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        ?? it;
        lju ljuVar;
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            obj = this.e;
            List list2 = this.f;
            list = this.g;
            it = list2.iterator();
        } else if (i != 1) {
            it = this.a;
            list = (List) this.e;
            fctl.b(obj);
        } else {
            obj3 = this.c;
            ?? r3 = this.b;
            obj2 = this.a;
            List list3 = (List) this.e;
            fctl.b(obj);
            ljuVar = r3;
            list = list3;
            if (!((Boolean) obj).booleanValue()) {
                list.add(new ljx(ljuVar, null));
                this.e = list;
                this.a = obj2;
                this.b = null;
                this.c = null;
                this.d = 2;
                obj = ljuVar.b();
                if (obj != fcylVar) {
                    it = obj2;
                }
                return fcylVar;
            }
            obj = obj3;
            it = obj2;
        }
        if (!it.hasNext()) {
            lju ljuVar2 = (lju) it.next();
            this.e = list;
            this.a = it;
            this.b = ljuVar2;
            this.c = obj;
            this.d = 1;
            Object objC = ljuVar2.c();
            if (objC != fcylVar) {
                Object obj4 = it;
                obj3 = obj;
                obj = objC;
                ljuVar = ljuVar2;
                obj2 = obj4;
                if (!((Boolean) obj).booleanValue()) {
                }
                if (!it.hasNext()) {
                    return obj;
                }
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ljy ljyVar = new ljy(this.f, this.g, fcxyVar);
        ljyVar.e = obj;
        return ljyVar;
    }
}
