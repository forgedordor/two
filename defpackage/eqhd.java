package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqhd extends fcyz implements fdap {
    int a;
    final /* synthetic */ eqhr b;
    final /* synthetic */ String c;
    final /* synthetic */ eqgk d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhd(eqhr eqhrVar, String str, eqgk eqgkVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = eqhrVar;
        this.c = str;
        this.d = eqgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x00a5 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070 A[PHI: r5
      0x0070: PHI (r5v9 java.lang.Object) = (r5v15 java.lang.Object), (r5v0 java.lang.Object) binds: [B:13:0x006d, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v0, types: [fcyl] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.Collection] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object arrayList = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eqhr eqhrVar = this.b;
            String str = this.c;
            this.a = 1;
            obj = eqhrVar.l(str, null, this);
            if (obj != arrayList) {
            }
            return arrayList;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i != 2) {
                evtg<ezol> evtgVar = ((ezrf) obj).b;
                evtgVar.getClass();
                arrayList = new ArrayList(fcva.p(evtgVar, 10));
                for (ezol ezolVar : evtgVar) {
                    eqdc eqdcVar = new eqdc();
                    ezolVar.getClass();
                    eqdcVar.c(ezolVar);
                    arrayList.add(eqdcVar.a());
                }
            }
            return arrayList;
        }
        eqhr eqhrVar2 = this.b;
        eqhrVar2.a.a(this.d.b());
        this.a = 3;
        obj = eqhrVar2.c.a.a().e((ezrd) obj, new fbrg(), this);
        if (obj != arrayList) {
        }
        return arrayList;
        ezpp ezppVar = (ezpp) obj;
        this.a = 2;
        ezrc ezrcVar = (ezrc) ezrd.a.createBuilder();
        ezrcVar.getClass();
        ezppVar.getClass();
        ezrcVar.copyOnWrite();
        ezrd ezrdVar = (ezrd) ezrcVar.instance;
        ezrdVar.c = ezppVar;
        ezrdVar.b |= 1;
        evsn evsnVarBuild = ezrcVar.build();
        evsnVarBuild.getClass();
        obj = (ezrd) evsnVarBuild;
        if (obj != arrayList) {
            eqhr eqhrVar22 = this.b;
            eqhrVar22.a.a(this.d.b());
            this.a = 3;
            obj = eqhrVar22.c.a.a().e((ezrd) obj, new fbrg(), this);
            if (obj != arrayList) {
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhd(this.b, this.c, this.d, (fcxy) obj).b(fctx.a);
    }
}
