package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cion {
    private final dzuc a;
    private final dzqp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cion(dzuc dzucVar, dzqp dzqpVar) {
        dzucVar.getClass();
        dzqpVar.getClass();
        this.a = dzucVar;
        this.b = dzqpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dzfh dzfhVar, dzfh dzfhVar2, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ciom ciomVar;
        dzub dzubVarD;
        dzua dzuaVar;
        dzfh dzfhVar3;
        dzub dzubVar;
        if (fcxyVar instanceof ciom) {
            ciomVar = (ciom) fcxyVar;
            int i = ciomVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciomVar.c = i - Integer.MIN_VALUE;
            } else {
                ciomVar = new ciom(this, fcxyVar);
            }
        }
        Object obj = ciomVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciomVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dzubVarD = this.a.d();
            dzubVarD.getClass();
            dzuaVar = dzua.SUCCESS;
            try {
                ciomVar.d = dzfhVar;
                ciomVar.e = dzfhVar2;
                ciomVar.f = dzubVarD;
                ciomVar.g = dzuaVar;
                ciomVar.c = 1;
                Object objInvoke = fdapVar.invoke(ciomVar);
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
                dzfhVar3 = dzfhVar2;
                dzubVar = dzubVarD;
                obj = objInvoke;
                return obj;
            } catch (Throwable th) {
                th = th;
                dzuaVar = dzua.ERROR;
                throw th;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dzua dzuaVar2 = ciomVar.g;
        dzubVar = ciomVar.f;
        dzfhVar3 = ciomVar.e;
        dzfh dzfhVar4 = ciomVar.d;
        try {
            fctl.b(obj);
            dzuaVar = dzuaVar2;
            dzfhVar = dzfhVar4;
            return obj;
        } catch (Throwable th2) {
            dzubVarD = dzubVar;
            dzfhVar2 = dzfhVar3;
            th = th2;
            dzuaVar = dzuaVar2;
            dzfhVar = dzfhVar4;
            try {
                dzuaVar = dzua.ERROR;
                throw th;
            } finally {
                this.a.f(dzubVarD, dzfhVar, null, dzuaVar);
                this.b.e(dzfhVar2, null);
            }
        }
    }
}
