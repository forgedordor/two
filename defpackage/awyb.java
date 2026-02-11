package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awyb implements bati {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityAddressDeduper");
    private final awzf b;
    private final awzo c;
    private final awvj d;
    private final fdjx e;
    private final fdjx f;
    private final bvdj g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awyb(awzf awzfVar, awzo awzoVar, awvj awvjVar, fdjx fdjxVar, fdjx fdjxVar2) {
        awzfVar.getClass();
        awzoVar.getClass();
        awvjVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.b = awzfVar;
        this.c = awzoVar;
        this.d = awvjVar;
        this.e = fdjxVar;
        this.f = fdjxVar2;
        this.g = bvdj.MY_IDENTITY_ADDRESS_DEDUPER;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final long a() {
        return 1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final bvdj b() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final eiju c() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new awxv(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final eiju d(long j) {
        return auvw.c(this.f, fcyi.a, fdjz.a, new awxw(this, j, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final eiju e(Optional optional) {
        optional.getClass();
        return auvw.c(this.f, fcyi.a, fdjz.a, new awya(this, optional, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0120, code lost:
    
        if (r11.j(r0) == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        awxz awxzVar;
        if (fcxyVar instanceof awxz) {
            awxzVar = (awxz) fcxyVar;
            int i = awxzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awxzVar.c = i - Integer.MIN_VALUE;
            } else {
                awxzVar = new awxz(this, fcxyVar);
            }
        }
        Object objF = awxzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awxzVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            awzf awzfVar = this.b;
            awxzVar.c = 1;
            objF = awzfVar.f(awxzVar);
            if (objF != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return fctx.a;
        }
        fctl.b(objF);
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objF) {
            if (((awxn) obj).d().isPresent()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            Optional optionalD = ((awxn) obj2).d();
            Object arrayList2 = linkedHashMap.get(optionalD);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(optionalD, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() > 1) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityAddressDeduper", "upgrade", 49, "MyIdentityAddressDeduper.kt")).r("Conflating %s MyIdentities with the same address", list.size());
                List listAl = fcva.al(list, new awxy(new awxx()));
                awxn awxnVar = (awxn) fcva.N(listAl);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listAl) {
                    if (!fdbq.f(((awxn) obj3).b(), awxnVar.b())) {
                        arrayList3.add(obj3);
                    }
                }
                this.d.h(awxnVar, arrayList3);
            }
        }
        awzo awzoVar = this.c;
        awxzVar.c = 2;
    }
}
