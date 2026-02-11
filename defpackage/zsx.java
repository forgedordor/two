package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zsx extends fcyz implements fdap {
    int a;
    final /* synthetic */ alff b;
    final /* synthetic */ ztv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsx(alff alffVar, ztv ztvVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = alffVar;
        this.c = ztvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r6 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r6 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        if (r6 != r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean zBooleanValue;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            alff alffVar = this.b;
            switch (alffVar.a().ordinal()) {
                case 19:
                    ztv ztvVar = this.c;
                    aaab aaabVar = aaab.a;
                    bbdo bbdoVar = (bbdo) alffVar;
                    String str = bbdoVar.a;
                    String str2 = bbdoVar.b;
                    this.a = 1;
                    obj = ztvVar.n(aaabVar, str, str2);
                    break;
                case 20:
                    ztv ztvVar2 = this.c;
                    aaab aaabVar2 = aaab.c;
                    bbdo bbdoVar2 = (bbdo) alffVar;
                    String str3 = bbdoVar2.a;
                    String str4 = bbdoVar2.b;
                    this.a = 2;
                    obj = ztvVar2.n(aaabVar2, str3, str4);
                    break;
                case 21:
                    ztv ztvVar3 = this.c;
                    aaab aaabVar3 = aaab.b;
                    bbdo bbdoVar3 = (bbdo) alffVar;
                    String str5 = bbdoVar3.a;
                    String str6 = bbdoVar3.b;
                    this.a = 3;
                    obj = ztvVar3.n(aaabVar3, str5, str6);
                    break;
                default:
                    zBooleanValue = false;
                    break;
            }
        } else {
            fctl.b(obj);
            if (i != 1) {
                zBooleanValue = i != 2 ? ((Boolean) obj).booleanValue() : ((Boolean) obj).booleanValue();
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new zsx(this.b, this.c, (fcxy) obj).b(fctx.a);
    }
}
