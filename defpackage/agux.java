package defpackage;

import j$.time.LocalDateTime;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agux extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aguy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agux(aguy aguyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aguyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agux) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        aguy aguyVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            aguy aguyVar2 = this.c;
            this.b = 1;
            obj = agqm.a(aguyVar2.c, null, true, this, 1);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj2 = this.a;
            fctl.b(obj);
            list = obj2;
            aguyVar = this.c;
            if (fdbq.f(obj, aguyVar.a) && !list.contains(agqp.d) && !list.contains(agqp.c) && !list.contains(agqp.f) && !list.contains(agqp.e)) {
                LocalDateTime localDateTimeG = aguyVar.d.g();
                int hour = localDateTimeG.getHour();
                int iC = hour >= 9 ? (((9 - hour) + fddf.a.c(8)) * 60) - localDateTimeG.getMinute() : hour >= 17 ? (((33 - hour) + fddf.a.c(8)) * 60) - localDateTimeG.getMinute() : 0;
                aguw aguwVar = aguyVar.e;
                auvw.k(aguwVar.a, null, null, new aguv(aguwVar, iC, null), 3);
                return fctx.a;
            }
            return fctx.a;
        }
        fctl.b(obj);
        List list2 = ((agqo) obj).b;
        if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && ((Boolean) ((cczi) crbf.aG.get()).e()).booleanValue()) {
            aguy aguyVar3 = this.c;
            this.a = list2;
            this.b = 2;
            Object objE = aguyVar3.b.e(this);
            if (objE != fcylVar) {
                list = list2;
                obj = objE;
                aguyVar = this.c;
                if (fdbq.f(obj, aguyVar.a)) {
                    LocalDateTime localDateTimeG2 = aguyVar.d.g();
                    int hour2 = localDateTimeG2.getHour();
                    if (hour2 >= 9) {
                    }
                    aguw aguwVar2 = aguyVar.e;
                    auvw.k(aguwVar2.a, null, null, new aguv(aguwVar2, iC, null), 3);
                    return fctx.a;
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agux(this.c, fcxyVar);
    }
}
