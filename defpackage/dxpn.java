package defpackage;

import com.google.android.gms.pseudonymous.PseudonymousIdToken;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxpn {
    private static final eksp a = eksp.c("GnpSdk");
    private final ejwi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxpn(ejwi ejwiVar) {
        this.b = ejwiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(dxnj dxnjVar, fcxy fcxyVar) {
        int iOrdinal = dxnjVar.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? new dxfx(null) : b(fcxyVar) : c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dxpl dxplVar;
        if (fcxyVar instanceof dxpl) {
            dxplVar = (dxpl) fcxyVar;
            int i = dxplVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxplVar.c = i - Integer.MIN_VALUE;
            } else {
                dxplVar = new dxpl(this, fcxyVar);
            }
        }
        Object obj = dxplVar.a;
        int i2 = dxplVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ((eksl) a.i()).q("YouTubeVisitorDataProvider not found, can't get YouTube Visitor cookie");
            return new dxfp(new IllegalStateException("YouTubeVisitorDataProvider not found, can't get YouTube Visitor cookie"), 9);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            fctl.b(obj);
            return new dxfx(obj);
        } catch (Exception e) {
            ((eksl) ((eksl) a.i()).g(e)).q("Failed getting YouTube visitor data cookie");
            return new dxfp(e, 10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dxpm dxpmVar;
        if (fcxyVar instanceof dxpm) {
            dxpmVar = (dxpm) fcxyVar;
            int i = dxpmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxpmVar.c = i - Integer.MIN_VALUE;
            } else {
                dxpmVar = new dxpm(this, fcxyVar);
            }
        }
        Object objC = dxpmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxpmVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = ((dxva) ((ejwt) this.b).a).a();
            dxpmVar.c = 1;
            objC = fdxs.c(listenableFutureA, dxpmVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        String str = ((PseudonymousIdToken) objC).a;
        if (str != null) {
            return new dxfx(str);
        }
        ((eksl) a.i()).q("Failed to get Zwieback ID");
        return new dxfq(new IllegalStateException("Failed to get Zwieback ID"), 8);
    }
}
