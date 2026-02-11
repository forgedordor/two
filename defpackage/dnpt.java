package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnpt implements fdpm {
    final /* synthetic */ dnpz a;
    final /* synthetic */ fdce b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnpt(dnpz dnpzVar, fdce fdceVar) {
        this.a = dnpzVar;
        this.b = fdceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fdev fdevVar, fcxy fcxyVar) throws Throwable {
        dnps dnpsVar;
        if (fcxyVar instanceof dnps) {
            dnpsVar = (dnps) fcxyVar;
            int i = dnpsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnpsVar.c = i - Integer.MIN_VALUE;
            } else {
                dnpsVar = new dnps(this, fcxyVar);
            }
        }
        Object obj = dnpsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnpsVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dnpz dnpzVar = this.a;
            dnpzVar.ap.invoke(new fdfk(fdey.k(fdevVar, new fdap() { // from class: dnpr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    dnes dnesVar = (dnes) obj2;
                    dnesVar.getClass();
                    return (dnmj) dnesVar.a;
                }
            })));
            fdce fdceVar = this.b;
            if (!fdceVar.a) {
                fdceVar.a = true;
                dnpsVar.c = 1;
                if (dnpzVar.aW(dnpsVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        this.a.bL();
        return fctx.a;
    }
}
