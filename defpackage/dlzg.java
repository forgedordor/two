package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlzg extends fcyz implements fdap {
    int a;
    final /* synthetic */ dlzk b;
    final /* synthetic */ dlzl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlzg(dlzk dlzkVar, dlzl dlzlVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = dlzkVar;
        this.c = dlzlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r4.i.a(r1, r3) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        dlzk dlzkVar = this.b;
        this.a = 1;
        if (dlzkVar.b(this) != fcylVar) {
        }
        return fcylVar;
        dlzl dlzlVar = this.c;
        dlzk dlzkVar2 = this.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new dlzg(this.b, this.c, (fcxy) obj).b(fctx.a);
    }
}
