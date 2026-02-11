package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class osm extends fcyz implements fdau {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ osu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osm(osu osuVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.d = osuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        osm osmVar = new osm(this.d, (fcxy) obj3);
        osmVar.c = (osh) obj;
        return osmVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        owe oweVar;
        List list;
        owe oweVar2;
        Object objB;
        owe oweVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            Object obj4 = this.c;
            osu osuVar = this.d;
            owd owdVar = obj4 != null ? ((osh) obj4).a.a : null;
            this.c = obj4;
            this.b = 1;
            Object objA = osuVar.a(owdVar, this);
            if (objA != fcylVar) {
                obj2 = obj4;
                obj = objA;
            }
            return fcylVar;
        }
        if (i != 1) {
            obj3 = this.a;
            obj2 = this.c;
            fctl.b(obj);
            oweVar = (owe) obj;
            list = oweVar != null ? oweVar.a : null;
            if ((list == null || list.isEmpty()) && obj2 != null && (oweVar2 = ((osh) obj2).b) != null && !oweVar2.a.isEmpty()) {
            }
            if ((oweVar != null ? oweVar.b : null) == null) {
                if (((obj2 == null || (oweVar3 = ((osh) obj2).b) == null) ? null : oweVar3.b) != null) {
                    oweVar = ((osh) obj2).b;
                }
            }
            if (oweVar == null) {
                objB = this.d.a;
            } else {
                objB = ((owd) obj3).b(oweVar);
                if (ovs.a(3)) {
                    ovs.b(3, a.i(obj3, objB, "Refresh key ", " returned from PagingSource "));
                }
            }
            Object obj5 = objB;
            if (obj2 != null) {
                ((osh) obj2).a.g();
            }
            if (obj2 != null) {
                ((osh) obj2).c.t(null);
            }
            osu osuVar2 = this.d;
            return new osh(new ots(obj5, (owd) obj3, osuVar2.b, osuVar2.d.a, new osl(osuVar2)), oweVar, new fdlt(null));
        }
        obj2 = this.c;
        fctl.b(obj);
        owd owdVar2 = (owd) obj;
        if (obj2 == null) {
            obj3 = owdVar2;
            oweVar = null;
            if (oweVar != null) {
            }
            if (list == null) {
            }
            if ((oweVar != null ? oweVar.b : null) == null) {
            }
            if (oweVar == null) {
            }
            Object obj52 = objB;
            if (obj2 != null) {
            }
            if (obj2 != null) {
            }
            osu osuVar22 = this.d;
            return new osh(new ots(obj52, (owd) obj3, osuVar22.b, osuVar22.d.a, new osl(osuVar22)), oweVar, new fdlt(null));
        }
        this.c = obj2;
        this.a = owdVar2;
        this.b = 2;
        Object objB2 = ((osh) obj2).a.b(this);
        if (objB2 != fcylVar) {
            obj3 = owdVar2;
            obj = objB2;
            oweVar = (owe) obj;
            if (oweVar != null) {
            }
            oweVar = list == null ? oweVar2 : oweVar2;
            if ((oweVar != null ? oweVar.b : null) == null) {
            }
            if (oweVar == null) {
            }
            Object obj522 = objB;
            if (obj2 != null) {
            }
            if (obj2 != null) {
            }
            osu osuVar222 = this.d;
            return new osh(new ots(obj522, (owd) obj3, osuVar222.b, osuVar222.d.a, new osl(osuVar222)), oweVar, new fdlt(null));
        }
        return fcylVar;
    }
}
