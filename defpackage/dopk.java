package defpackage;

import io.grpc.Status;
import io.grpc.StatusException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dopk implements doph {
    public final fbnd a;
    private final fctc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dopk(fbnd fbndVar) {
        fbndVar.getClass();
        this.a = fbndVar;
        this.b = fctd.a(new fdae() { // from class: dopi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new eaik(this.a.a, fbnc.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Exception b(Exception exc, Status status) {
        int iOrdinal = status.getCode().ordinal();
        return iOrdinal != 3 ? iOrdinal != 7 ? iOrdinal != 12 ? iOrdinal != 16 ? exc : new dooa(exc.getMessage()) : new doob(exc.getMessage()) : new donz(exc.getMessage()) : new dony(exc.getMessage());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doph
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdat fdatVar, fcxy fcxyVar) throws Exception {
        dopj dopjVar;
        if (fcxyVar instanceof dopj) {
            dopjVar = (dopj) fcxyVar;
            int i = dopjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dopjVar.c = i - Integer.MIN_VALUE;
            } else {
                dopjVar = new dopj(this, fcxyVar);
            }
        }
        Object obj = dopjVar.a;
        Object obj2 = fcyl.a;
        int i2 = dopjVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            Object obj3 = (eaik) this.b.a();
            dopjVar.c = 1;
            Object objA = fdatVar.a(obj3, dopjVar);
            return objA == obj2 ? obj2 : objA;
        } catch (fbtf e) {
            Status status = e.a;
            status.getClass();
            throw b(e, status);
        } catch (StatusException e2) {
            Status status2 = e2.a;
            status2.getClass();
            throw b(e2, status2);
        }
    }
}
