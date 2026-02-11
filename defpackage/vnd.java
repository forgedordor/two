package defpackage;

import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vnd implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vnh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vnd(fdpm fdpmVar, vnh vnhVar) {
        this.a = fdpmVar;
        this.b = vnhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vnc vncVar;
        dihq dihqVar;
        if (fcxyVar instanceof vnc) {
            vncVar = (vnc) fcxyVar;
            int i = vncVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vncVar.b = i - Integer.MIN_VALUE;
            } else {
                vncVar = new vnc(this, fcxyVar);
            }
        }
        Object obj2 = vncVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vncVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = ((zqw) obj).a;
            dihq dihqVar2 = null;
            if (list.size() == 1) {
                final ajlt ajltVar = (ajlt) fcva.X(list);
                if (vmx.a(ajltVar)) {
                    if (ajltVar.z()) {
                        final vnh vnhVar = this.b;
                        String string = vnhVar.a.getString(R.string.unstar_action);
                        string.getClass();
                        dihqVar = new dihq(string, djrr.dX, false, false, false, false, null, false, null, new fdae() { // from class: vmy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                vnh vnhVar2 = vnhVar;
                                ajlt ajltVar2 = ajltVar;
                                vng vngVar = new vng(vnhVar2, ajltVar2, null);
                                fdjx fdjxVar = vnhVar2.c;
                                auvw.k(fdjxVar, null, null, vngVar, 3);
                                vnhVar2.d.b();
                                auvw.k(fdjxVar, null, null, new vnb(vnhVar2, ajltVar2, null), 3);
                                return fctx.a;
                            }
                        }, 1020);
                    } else {
                        final vnh vnhVar2 = this.b;
                        String string2 = vnhVar2.a.getString(R.string.star_action);
                        string2.getClass();
                        dihqVar = new dihq(string2, djrr.dV, false, false, false, false, null, false, null, new fdae() { // from class: vmz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                vnh vnhVar3 = vnhVar2;
                                vnhVar3.c(ajltVar);
                                vnhVar3.d.b();
                                return fctx.a;
                            }
                        }, 1020);
                    }
                    dihqVar2 = dihqVar;
                }
            }
            vncVar.b = 1;
            if (fdpmVar.fO(dihqVar2, vncVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
