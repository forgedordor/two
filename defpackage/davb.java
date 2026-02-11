package defpackage;

import android.accounts.Account;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class davb extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ davc e;
    final /* synthetic */ egbe f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public davb(davc davcVar, egbe egbeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = davcVar;
        this.f = egbeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((davb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Account account;
        fduf fdufVar;
        fduf fdufVar2;
        Object obj2;
        Object objA;
        Object obj3;
        Object obj4;
        fduf fdufVar3;
        Object obj5;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            davc davcVar = this.e;
            egbe egbeVar = this.f;
            boolean zA = ((askd) davcVar.c.b()).a();
            fduf fdufVar4 = davcVar.d;
            if (zA) {
                ListenableFuture listenableFutureA = ((egej) davcVar.b.b()).a(egbeVar.a());
                this.a = fdufVar4;
                this.b = egbeVar;
                this.d = 1;
                obj = fdxs.c(listenableFutureA, this);
                if (obj != fcylVar) {
                    fdufVar2 = fdufVar4;
                    obj4 = egbeVar;
                }
                return fcylVar;
            }
            account = null;
            fdufVar = fdufVar4;
            obj2 = egbeVar;
            dauv dauvVar = (dauv) this.e.a.b();
            egbe egbeVar2 = this.f;
            this.a = fdufVar;
            this.b = obj2;
            this.c = account;
            this.d = 2;
            objA = dauvVar.a(egbeVar2, this);
            if (objA != fcylVar) {
                obj3 = account;
                obj = objA;
                obj5 = obj2;
                fdufVar3 = fdufVar;
                fdufVar3.f(new dauy((egbe) obj5, (Account) obj3, ((Boolean) obj).booleanValue()));
                return fctx.a;
            }
            return fcylVar;
        }
        if (i != 1) {
            obj3 = this.c;
            Object obj6 = this.b;
            Object obj7 = this.a;
            fctl.b(obj);
            obj5 = obj6;
            fdufVar3 = obj7;
            fdufVar3.f(new dauy((egbe) obj5, (Account) obj3, ((Boolean) obj).booleanValue()));
            return fctx.a;
        }
        Object obj8 = this.b;
        Object obj9 = this.a;
        fctl.b(obj);
        obj4 = obj8;
        fdufVar2 = obj9;
        account = (Account) obj;
        obj2 = obj4;
        fdufVar = fdufVar2;
        dauv dauvVar2 = (dauv) this.e.a.b();
        egbe egbeVar22 = this.f;
        this.a = fdufVar;
        this.b = obj2;
        this.c = account;
        this.d = 2;
        objA = dauvVar2.a(egbeVar22, this);
        if (objA != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new davb(this.e, this.f, fcxyVar);
    }
}
