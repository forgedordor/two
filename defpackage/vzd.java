package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vzd implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vzk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vzd(fdpm fdpmVar, vzk vzkVar) {
        this.a = fdpmVar;
        this.b = vzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        if (r2.fO(r5, r0) != r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vzc vzcVar;
        long jC;
        int iB;
        boolean z;
        int i;
        long j;
        fdpm fdpmVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof vzc) {
            vzcVar = (vzc) fcxyVar;
            int i2 = vzcVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vzcVar.b = i2 - Integer.MIN_VALUE;
            } else {
                vzcVar = new vzc(this, fcxyVar);
            }
        }
        Object obj2 = vzcVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = vzcVar.b;
        if (i3 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar3 = this.a;
            ajlh ajlhVar = (ajlh) obj;
            jC = ajlhVar.c();
            iB = ajlhVar.b();
            aoer aoerVarG = ajlhVar.g();
            if (aoerVarG != null) {
                fcyh fcyhVarA = eicg.a(this.b.e);
                vzf vzfVar = new vzf(null, aoerVarG);
                vzcVar.c = fdpmVar3;
                vzcVar.e = iB;
                vzcVar.f = jC;
                vzcVar.b = 1;
                Object objA = fdin.a(fcyhVarA, vzfVar, vzcVar);
                if (objA != fcylVar) {
                    obj2 = objA;
                    i = iB;
                    j = jC;
                    fdpmVar2 = fdpmVar3;
                }
                return fcylVar;
            }
            z = false;
            fdpmVar = fdpmVar3;
            vws vwsVar = new vws(jC, iB, z);
            vzcVar.c = null;
            vzcVar.b = 2;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            j = vzcVar.f;
            i = vzcVar.e;
            Object obj3 = vzcVar.c;
            fctl.b(obj2);
            fdpmVar2 = obj3;
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        iB = i;
        z = zBooleanValue;
        jC = j;
        fdpmVar = fdpmVar2;
        vws vwsVar2 = new vws(jC, iB, z);
        vzcVar.c = null;
        vzcVar.b = 2;
    }
}
