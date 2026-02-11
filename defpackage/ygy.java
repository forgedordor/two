package defpackage;

import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ygy implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ yhw b;
    final /* synthetic */ fdjx c;
    final /* synthetic */ fdpl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ygy(fdpm fdpmVar, yhw yhwVar, fdjx fdjxVar, fdpl fdplVar) {
        this.a = fdpmVar;
        this.b = yhwVar;
        this.c = fdjxVar;
        this.d = fdplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r4v2. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [dlpy] */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ygx ygxVar;
        if (fcxyVar instanceof ygx) {
            ygxVar = (ygx) fcxyVar;
            int i = ygxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ygxVar.b = i - Integer.MIN_VALUE;
            } else {
                ygxVar = new ygx(this, fcxyVar);
            }
        }
        Object obj2 = ygxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ygxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ekgb ekgbVar = (ekgb) obj;
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
            Iterator it = ekgbVar.iterator();
            while (it.hasNext()) {
                arrayList.add(((cphz) this.b.e.b()).c(((ajld) it.next()).a()));
            }
            String dlpyVar = null;
            if (!arrayList.isEmpty()) {
                yhw yhwVar = this.b;
                if (!ekgbVar.isEmpty()) {
                    String strX = ((ajld) fcva.N(ekgbVar)).a().x(false);
                    String strA = aqbw.a() ? cssf.a(strX) : yhwVar.f.d(strX);
                    if (ekgbVar.size() == 1) {
                        dlpyVar = yhwVar.b.getResources().getString(R.string.typing_indicator_one, strA);
                    } else {
                        int size = ekgbVar.size() - 1;
                        dlpyVar = yhwVar.b.getResources().getQuantityString(R.plurals.typing_indicator_many, size, strA, Integer.valueOf(size));
                    }
                }
                dlpyVar = new dlpy(arrayList, dlpyVar, new yhv(yhwVar, this.c, ekgbVar, this.d));
            }
            ygxVar.b = 1;
            if (fdpmVar.fO(dlpyVar, ygxVar) == fcylVar) {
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
