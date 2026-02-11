package defpackage;

import com.google.android.libraries.compose.ui.composable.HugoHostFragment;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpda implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ HugoHostFragment b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpda(fdpm fdpmVar, HugoHostFragment hugoHostFragment) {
        this.a = fdpmVar;
        this.b = hugoHostFragment;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dpcz dpczVar;
        if (fcxyVar instanceof dpcz) {
            dpczVar = (dpcz) fcxyVar;
            int i = dpczVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpczVar.b = i - Integer.MIN_VALUE;
            } else {
                dpczVar = new dpcz(this, fcxyVar);
            }
        }
        Object obj2 = dpczVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dpczVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dpyt dpytVar = (dpyt) obj;
            HugoHostFragment hugoHostFragment = this.b;
            boolean z = false;
            if (!fdbq.f(dpytVar, dpyk.a) && !(dpytVar instanceof dpym) && !(dpytVar instanceof dpys)) {
                if (!(dpytVar instanceof dpyl)) {
                    throw new fctg();
                }
                dpbq dpbqVar = hugoHostFragment.al;
                if (dpbqVar == null) {
                    fdbq.c("hugoManager");
                    dpbqVar = null;
                }
                if (dpbqVar.c() != dpuv.d) {
                    z = true;
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            dpczVar.b = 1;
            if (fdpmVar.fO(boolValueOf, dpczVar) == fcylVar) {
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
