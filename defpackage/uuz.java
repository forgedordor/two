package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class uuz extends fcyz implements fdat {
    int a;
    final /* synthetic */ uva b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uuz(uva uvaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = uvaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((uuz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        return (defpackage.agqo) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        if (r8 != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0095, code lost:
    
        return (defpackage.agqo) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != 1) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            cczi ccziVar = crbf.bd;
            if (((Boolean) ccziVar.e()).booleanValue() || ((Boolean) crbf.ba.e()).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                if (((Boolean) crbf.ba.e()).booleanValue()) {
                    arrayList.add(new Integer((int) ((Number) crbf.bb.e()).longValue()));
                }
                if (((Boolean) ccziVar.e()).booleanValue()) {
                    arrayList.add(new Integer((int) ((Number) crbf.be.e()).longValue()));
                }
                uva uvaVar = this.b;
                this.a = 1;
                obj = agqm.a(uvaVar.a, arrayList, false, this, 2);
            } else {
                uva uvaVar2 = this.b;
                this.a = 2;
                obj = agqm.a(uvaVar2.a, null, false, this, 3);
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new uuz(this.b, fcxyVar);
    }
}
