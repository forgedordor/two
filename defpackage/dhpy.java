package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhpy {
    private final fbrg a;
    private final dhqs b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhpy(dhqs dhqsVar, fbrg fbrgVar) {
        fbrgVar.getClass();
        this.b = dhqsVar;
        this.a = fbrgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dhpx dhpxVar;
        Throwable th;
        Object obj;
        if (fcxyVar instanceof dhpx) {
            dhpxVar = (dhpx) fcxyVar;
            int i = dhpxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhpxVar.d = i - Integer.MIN_VALUE;
            } else {
                dhpxVar = new dhpx(this, fcxyVar);
            }
        }
        Object obj2 = dhpxVar.b;
        Object obj3 = fcyl.a;
        int i2 = dhpxVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = dhpxVar.a;
            try {
                fctl.b(obj2);
                ((fbqm) obj).d();
                return obj2;
            } catch (Throwable th2) {
                th = th2;
                ((fbqm) obj).d();
                throw th;
            }
        }
        fctl.b(obj2);
        dhqs dhqsVar = this.b;
        List listB = fbqt.a().b();
        fbqq fbqqVar = listB.isEmpty() ? null : (fbqq) listB.get(0);
        if (fbqqVar == null) {
            throw new fbqp();
        }
        fbqo fbqoVarB = fbqqVar.b(dhqsVar.a);
        ejwl.b(true, "negative max");
        ((fcox) fbqoVarB).l = 104857600;
        fbqm fbqmVarA = fbqoVarB.a();
        Object obj4 = (etqt) new etqt(fbqmVarA, fbnc.a).m(new fcrz(this.a));
        try {
            dhpxVar.a = fbqmVarA;
            dhpxVar.d = 1;
            Object objA = fdatVar.a(obj4, dhpxVar);
            if (objA == obj3) {
                return obj3;
            }
            obj2 = objA;
            obj = fbqmVarA;
            ((fbqm) obj).d();
            return obj2;
        } catch (Throwable th3) {
            th = th3;
            obj = fbqmVarA;
            ((fbqm) obj).d();
            throw th;
        }
    }
}
