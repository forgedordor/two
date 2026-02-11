package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbno {
    public final cazg a;
    public final String b;
    public final List c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbno(cazg cazgVar, String str, List list) {
        str.getClass();
        this.a = cazgVar;
        this.b = str;
        this.c = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cbnm cbnmVar;
        if (fcxyVar instanceof cbnm) {
            cbnmVar = (cbnm) fcxyVar;
            int i = cbnmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbnmVar.c = i - Integer.MIN_VALUE;
            } else {
                cbnmVar = new cbnm(this, fcxyVar);
            }
        }
        Object objC = cbnmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbnmVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarS = this.a.s(new cbnn(this), ekfv.a(this.c));
            eijuVarS.getClass();
            cbnmVar.c = 1;
            objC = fdxs.c(eijuVarS, cbnmVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbno)) {
            return false;
        }
        cbno cbnoVar = (cbno) obj;
        return fdbq.f(this.a, cbnoVar.a) && fdbq.f(this.b, cbnoVar.b) && fdbq.f(this.c, cbnoVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Tranche(handler=" + this.a + ", queueName=" + this.b + ", items=" + this.c + ")";
    }
}
