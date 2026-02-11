package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpr implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpr(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zpq zpqVar;
        zph zphVar;
        if (fcxyVar instanceof zpq) {
            zpqVar = (zpq) fcxyVar;
            int i = zpqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpqVar.b = i - Integer.MIN_VALUE;
            } else {
                zpqVar = new zpq(this, fcxyVar);
            }
        }
        Object obj2 = zpqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zpqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ArrayList arrayList = new ArrayList();
            for (alff alffVar : (ekgb) obj) {
                alffVar.getClass();
                if (alffVar instanceof albt) {
                    albt albtVar = (albt) alffVar;
                    zphVar = new zph(bary.b(albtVar.b.a()), albtVar.a, albtVar.c);
                } else {
                    zphVar = null;
                }
                if (zphVar != null) {
                    arrayList.add(zphVar);
                }
            }
            ekgb ekgbVarA = ekfv.a(arrayList);
            zpqVar.b = 1;
            if (fdpmVar.fO(ekgbVarA, zpqVar) == fcylVar) {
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
