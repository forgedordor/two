package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atez implements athk {
    private final athk a;
    private final atjr b = atjr.k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atez(athk athkVar) {
        this.a = athkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (r2 != r4) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        atey ateyVar;
        atha athaVar2;
        atii atiiVar2;
        atii atiiVar3;
        Object obj;
        atii atiiVar4 = atiiVar;
        if (fcxyVar instanceof atey) {
            ateyVar = (atey) fcxyVar;
            int i = ateyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ateyVar.d = i - Integer.MIN_VALUE;
            } else {
                ateyVar = new atey(this, fcxyVar);
            }
        }
        Object obj2 = ateyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ateyVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            athaVar2 = athaVar;
            ateyVar.a = athaVar2;
            ateyVar.e = atiiVar4;
            ateyVar.d = 1;
            if (atiiVar4 != fcylVar) {
                atiiVar2 = atiiVar4;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atiiVar3 = (atim) ateyVar.a;
            fctl.b(obj2);
            obj = obj2;
            atim atimVar = (atim) obj;
            atiiVar3.getClass();
            atimVar.getClass();
            if ((atiiVar3 instanceof atik) || (atimVar instanceof atik)) {
                return atiiVar3;
            }
            atii atiiVar5 = (atii) atimVar;
            return atii.b((atii) atiiVar3, atiiVar5.f, atiiVar5.b, atiiVar5.h, atiiVar5.d, null, 3615);
        }
        atii atiiVar6 = ateyVar.e;
        atha athaVar3 = (atha) ateyVar.a;
        fctl.b(obj2);
        atiiVar2 = atiiVar6;
        atiiVar4 = obj2;
        athaVar2 = athaVar3;
        atiiVar3 = atiiVar4;
        if (!(atiiVar3 instanceof atii)) {
            return new atii(null, null, null, null, null, null, null, null, null, null, null, null, 4095);
        }
        athk athkVar = this.a;
        ateyVar.a = atiiVar3;
        ateyVar.e = null;
        ateyVar.d = 2;
        Object objH = athkVar.h(athaVar2, atiiVar2, ateyVar);
        obj = objH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean j() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean k() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean l() {
        return false;
    }
}
