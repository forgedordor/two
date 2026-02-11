package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aokg implements aokn {
    public final alrj a;
    private final fdjx b;
    private final awhh c;
    private final fctc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aokg(fdjx fdjxVar, awhh awhhVar, alrj alrjVar) {
        fdjxVar.getClass();
        alrjVar.getClass();
        this.b = fdjxVar;
        this.c = awhhVar;
        this.a = alrjVar;
        this.d = fctd.a(new fdae() { // from class: aokd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return this.a.a.f();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final alqm c() {
        return (alqm) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aokn
    public final eiju a(aoer aoerVar) {
        return auvw.c(this.b, fcyi.a, fdjz.a, new aokf(this, aoerVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.aokn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aoer aoerVar, fcxy fcxyVar) {
        aoke aokeVar;
        if (fcxyVar instanceof aoke) {
            aokeVar = (aoke) fcxyVar;
            int i = aokeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aokeVar.c = i - Integer.MIN_VALUE;
            } else {
                aokeVar = new aoke(this, fcxyVar);
            }
        }
        Object objB = aokeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aokeVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            awhh awhhVar = this.c;
            eiju eijuVarA = awhhVar.a(awhi.SMS, aoerVar.b(), c());
            eijuVarA.getClass();
            fdkf fdkfVarE = auvw.e(eijuVarA);
            eiju eijuVarA2 = awhhVar.a(awhi.MMS, aoerVar.b(), c());
            eijuVarA2.getClass();
            fdkf[] fdkfVarArr = {fdkfVarE, auvw.e(eijuVarA2)};
            aokeVar.c = 1;
            objB = fdii.b(fdkfVarArr, aokeVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        List list = (List) objB;
        return new aokh((awhe) list.get(0), (awhe) list.get(1));
    }
}
