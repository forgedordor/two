package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class owz {
    public final oww a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public owz() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        owx owxVar;
        if (fcxyVar instanceof owx) {
            owxVar = (owx) fcxyVar;
            int i = owxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                owxVar.c = i - Integer.MIN_VALUE;
            } else {
                owxVar = new owx(this, fcxyVar);
            }
        }
        Object obj = owxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = owxVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                owy owyVar = new owy(this, fdapVar, null);
                owxVar.c = 1;
                if (fdjy.a(owyVar, owxVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (owt e) {
            if (e.a != this) {
                throw e;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [owz.<init>():void] */
    public /* synthetic */ owz(byte[] bArr) {
        this.a = new oww(this);
    }
}
