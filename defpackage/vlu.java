package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vlu implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vly b;
    final /* synthetic */ ajlt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vlu(fdpm fdpmVar, vly vlyVar, ajlt ajltVar) {
        this.a = fdpmVar;
        this.b = vlyVar;
        this.c = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vlt vltVar;
        dihq dihqVar;
        if (fcxyVar instanceof vlt) {
            vltVar = (vlt) fcxyVar;
            int i = vltVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vltVar.b = i - Integer.MIN_VALUE;
            } else {
                vltVar = new vlt(this, fcxyVar);
            }
        }
        Object obj2 = vltVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vltVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                final vly vlyVar = this.b;
                final ajlt ajltVar = this.c;
                String string = vlyVar.a.getString(R.string.reply_action);
                string.getClass();
                dihqVar = new dihq(string, djrr.f10do, false, true, false, false, null, false, null, new fdae() { // from class: vls
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        vly vlyVar2 = vlyVar;
                        vlyVar2.c.b();
                        auvw.k(vlyVar2.b, null, null, new vlx(vlyVar2, ajltVar, null), 3);
                        return fctx.a;
                    }
                }, 1012);
            } else {
                dihqVar = null;
            }
            vltVar.b = 1;
            if (fdpmVar.fO(dihqVar, vltVar) == fcylVar) {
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
