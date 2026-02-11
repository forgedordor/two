package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dnfx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(dnga dngaVar, int i, fcxy fcxyVar) throws Throwable {
        dnfy dnfyVar;
        Object obj;
        if (fcxyVar instanceof dnfy) {
            dnfyVar = (dnfy) fcxyVar;
            int i2 = dnfyVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dnfyVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dnfyVar = new dnfy(dngaVar, fcxyVar);
            }
        }
        Object objC = dnfyVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = dnfyVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            dnfyVar.a = dngaVar;
            dnfyVar.c = 1;
            objC = dngaVar.c(i, dnfyVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = dnfyVar.a;
            fctl.b(objC);
            return new fcti(obj, objC);
        }
        dngaVar = (dnga) dnfyVar.a;
        fctl.b(objC);
        dnfyVar.a = objC;
        dnfyVar.c = 2;
        Object objH = dngaVar.h();
        if (objH != fcylVar) {
            Object obj2 = objC;
            objC = objH;
            obj = obj2;
            return new fcti(obj, objC);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(dnga dngaVar, int i, fcxy fcxyVar) throws Throwable {
        dnfz dnfzVar;
        if (fcxyVar instanceof dnfz) {
            dnfzVar = (dnfz) fcxyVar;
            int i2 = dnfzVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dnfzVar.b = i2 - Integer.MIN_VALUE;
            } else {
                dnfzVar = new dnfz(dngaVar, fcxyVar);
            }
        }
        Object objC = dnfzVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dnfzVar.b;
        if (i3 == 0) {
            fctl.b(objC);
            dnfzVar.c = (dnfr) dngaVar;
            dnfzVar.b = 1;
            objC = dngaVar.c(i, dnfzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dngaVar = dnfzVar.c;
            fctl.b(objC);
        }
        dnfr dnfrVar = (dnfr) dngaVar;
        return new fcto(objC, dnfrVar.d(), dnfrVar.i);
    }
}
