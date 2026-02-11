package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvlc extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ bvld d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvlc(bvld bvldVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = bvldVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvlc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009c, code lost:
    
        if (r2.d(r3, r9) != r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object fdciVar;
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            fdciVar = new fdci();
            cmfo cmfoVarC = this.d.c();
            this.a = fdciVar;
            this.b = fdciVar;
            this.c = 1;
            obj = cmfoVarC.c(this);
            if (obj != fcylVar) {
                obj2 = fdciVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            obj3 = this.a;
            fctl.b(obj);
            return ((fdci) obj3).a;
        }
        Object obj4 = this.b;
        Object obj5 = this.a;
        fctl.b(obj);
        obj2 = obj4;
        fdciVar = obj5;
        evqs evqsVar = ((bvkv) obj).b;
        evqsVar.getClass();
        ((fdci) obj2).a = evqsVar;
        final fdci fdciVar2 = (fdci) fdciVar;
        if (fdbq.f(fdciVar2.a, evqs.b)) {
            bvld bvldVar = this.d;
            byte[] bArr = new byte[32];
            ejwx.a.nextBytes(bArr);
            fdciVar2.a = evwm.a(bArr);
            ekrw ekrwVarH = bvld.a.h();
            ekrwVarH.X(eksq.a, "BugleDittoRcs");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/directrcs/CryptoKeyDataServiceImpl$getOutOfBandCryptoKey$1", "invokeSuspend", 53, "CryptoKeyDataServiceImpl.kt")).q("Generated a new key. Storing it in DITTO_RCS_CRYPTO_KEY_SETTINGS");
            cmfo cmfoVarC2 = bvldVar.c();
            fdap fdapVar = new fdap() { // from class: bvlb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj6) {
                    bvkv bvkvVar = (bvkv) obj6;
                    if (!fdbq.f(bvkvVar.b, evqs.b)) {
                        return bvkvVar;
                    }
                    fdci fdciVar3 = fdciVar2;
                    bvkvVar.getClass();
                    bvku bvkuVar = (bvku) bvkvVar.toBuilder();
                    bvkuVar.getClass();
                    evqs evqsVar2 = (evqs) fdciVar3.a;
                    evqsVar2.getClass();
                    bvkuVar.copyOnWrite();
                    ((bvkv) bvkuVar.instance).b = evqsVar2;
                    return bvkw.a(bvkuVar);
                }
            };
            this.a = fdciVar;
            this.b = null;
            this.c = 2;
        }
        obj3 = fdciVar;
        return ((fdci) obj3).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvlc(this.d, fcxyVar);
    }
}
