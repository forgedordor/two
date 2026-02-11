package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejdp implements fdpm {
    final /* synthetic */ ejfj a;
    final /* synthetic */ ejfn b;
    final /* synthetic */ fdci c;
    final /* synthetic */ ejdt d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejdp(ejfj ejfjVar, ejfn ejfnVar, fdci fdciVar, ejdt ejdtVar) {
        this.a = ejfjVar;
        this.b = ejfnVar;
        this.c = fdciVar;
        this.d = ejdtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, fcxy fcxyVar) throws Throwable {
        ejdo ejdoVar;
        if (fcxyVar instanceof ejdo) {
            ejdoVar = (ejdo) fcxyVar;
            int i = ejdoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejdoVar.c = i - Integer.MIN_VALUE;
            } else {
                ejdoVar = new ejdo(this, fcxyVar);
            }
        }
        Object objA = ejdoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ejdoVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (this.a.m.a() == null) {
                ejfn ejfnVar = this.b;
                fdci fdciVar = this.c;
                ejfr ejfrVarH = ejfnVar.H();
                Uri uri = (Uri) fdciVar.a;
                kjg kjgVar = new kjg(j);
                ejdoVar.c = 1;
                objA = ejfrVarH.a(uri, kjgVar, ejdoVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objA);
        Bitmap bitmap = (Bitmap) objA;
        if (bitmap == null) {
            ejdt ejdtVar = this.d;
            abvd abvdVar = ejdtVar.c;
            if (abvdVar != null) {
                abvdVar.b(dnwz.b);
            }
            ejdtVar.a(0, new Intent());
        } else {
            this.a.m.b(bitmap);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        return b(((kjg) obj).a, fcxyVar);
    }
}
