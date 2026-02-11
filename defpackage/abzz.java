package defpackage;

import android.accounts.Account;
import com.google.android.gms.auth.HasCapabilitiesRequest;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abzz extends fcyz implements fdat {
    int a;
    final /* synthetic */ acaa b;
    final /* synthetic */ efwo c;
    final /* synthetic */ String d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abzz(fcxy fcxyVar, acaa acaaVar, efwo efwoVar, String str) {
        super(2, fcxyVar);
        this.b = acaaVar;
        this.c = efwoVar;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((abzz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
    
        if (r7 == r0) goto L52;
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
            Integer num = (Integer) obj;
            abzs abztVar = (num != null && num.intValue() == 3) ? new abzt(2) : (num != null && num.intValue() == 6) ? new abzt(3) : (num != null && num.intValue() == 4) ? new abzt(4) : (num != null && num.intValue() == -1) ? new abzt(5) : (num != null && num.intValue() == 5) ? new abzt(6) : (num != null && num.intValue() == 2) ? new acab(7, abzu.NO) : (num != null && num.intValue() == 1) ? new acab(8, abzu.YES) : new abzt(1);
            this.b.d(abztVar.b());
            return abztVar.a();
        }
        ListenableFuture listenableFutureA = ((egej) this.b.d.b()).a(this.c);
        this.a = 1;
        obj = fdxs.c(listenableFutureA, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        ListenableFuture listenableFutureA2 = drgi.a(((dbmr) this.b.c.b()).d(new HasCapabilitiesRequest((Account) obj, new String[]{this.d}, null)));
        this.a = 2;
        obj = fdxs.c(listenableFutureA2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        abzz abzzVar = new abzz(fcxyVar, this.b, this.c, this.d);
        abzzVar.e = obj;
        return abzzVar;
    }
}
