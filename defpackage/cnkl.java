package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnkl extends fcyz implements fdat {
    int a;
    final /* synthetic */ cnkm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnkl(cnkm cnkmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cnkmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cnkl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0105, code lost:
    
        if (defpackage.fdii.a(r11, r10) == r0) goto L25;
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
            return fctx.a;
        }
        cnkm cnkmVar = this.b;
        this.a = 1;
        obj = cnkmVar.b(cnkmVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        Set set = (Set) obj;
        if (set.isEmpty()) {
            ((ekrd) this.b.d.h().h("com/google/android/apps/messaging/shared/tachygram/synclet/TachygramPullMessagesSynclet$sync$1", "invokeSuspend", 47, "TachygramPullMessagesSynclet.kt")).q("Skipping scheduled pull. No Tachygram endpoints found");
            return fctx.a;
        }
        cnkm cnkmVar2 = this.b;
        cgam cgamVar = (cgam) cnkmVar2.c.b();
        febx febxVar = (febx) fecc.a.createBuilder();
        fhaz fhazVarA = cqdr.a();
        febxVar.copyOnWrite();
        fecc feccVar = (fecc) febxVar.instance;
        fhazVarA.getClass();
        feccVar.c = fhazVarA;
        feccVar.b = 1 | feccVar.b;
        febxVar.copyOnWrite();
        ((fecc) febxVar.instance).e = fecb.a(10);
        febxVar.copyOnWrite();
        ((fecc) febxVar.instance).g = feca.a(73);
        cgamVar.a(febxVar);
        ArrayList<ezol> arrayList = new ArrayList(fcva.p(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(cnln.b((aubq) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        for (ezol ezolVar : arrayList) {
            ((ekrd) cnkmVar2.d.h().h("com/google/android/apps/messaging/shared/tachygram/synclet/TachygramPullMessagesSynclet$sync$1", "invokeSuspend", 57, "TachygramPullMessagesSynclet.kt")).t("Executing scheduled pull with forced register refresh for %s", cqcv.b(ezolVar.c));
            eiju eijuVarB = ((cfzf) cnkmVar2.b.b()).b(ezolVar, Optional.of(cedo.FORCE_REFRESH));
            eijuVarB.getClass();
            arrayList2.add(auvw.e(eijuVarB));
        }
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cnkl(this.b, fcxyVar);
    }
}
