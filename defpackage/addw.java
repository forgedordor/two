package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class addw extends fcyz implements fdat {
    int a;
    final /* synthetic */ addx b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public addw(fcxy fcxyVar, addx addxVar) {
        super(2, fcxyVar);
        this.b = addxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((addw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            str = (String) obj;
            if (str != null) {
                return null;
            }
            return new dlsu(str);
        }
        addx addxVar = this.b;
        this.a = 1;
        obj = addxVar.a(this);
        if (obj == fcylVar) {
            return fcylVar;
        }
        egbs egbsVar = (egbs) obj;
        if (egbsVar != null) {
            String strE = this.b.c.e(egbsVar);
            dlsu dlsuVar = strE != null ? new dlsu(strE) : null;
            if (dlsuVar != null) {
                return dlsuVar;
            }
        }
        addx addxVar2 = this.b;
        ListenableFuture listenableFutureB = addxVar2.c.b(addxVar2.a);
        this.a = 2;
        obj = fdxs.c(listenableFutureB, this);
        if (obj == fcylVar) {
            return fcylVar;
        }
        str = (String) obj;
        if (str != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        addw addwVar = new addw(fcxyVar, this.b);
        addwVar.c = obj;
        return addwVar;
    }
}
