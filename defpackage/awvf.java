package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awvf extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ awvh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awvf(awvh awvhVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = awvhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awvf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073 A[LOOP:0: B:13:0x006d->B:15:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[LOOP:1: B:17:0x008a->B:19:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c0 A[LOOP:2: B:21:0x00ba->B:23:0x00c0, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterable iterable;
        Iterator it;
        Iterator it2;
        Iterator it3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            awzf awzfVar = (awzf) this.c.c.b();
            this.b = 1;
            obj = awzfVar.e(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj2 = this.a;
            fctl.b(obj);
            iterable = obj2;
            Iterable iterable2 = (Iterable) obj;
            ekrw ekrwVarE = awvh.a.e();
            ekrwVarE.X(eksq.a, "BugleCME");
            ekrd ekrdVar = (ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/core/myidentity/CachedMyIdentityManager$refreshAllCacheFromDelegate$2", "invokeSuspend", 85, "CachedMyIdentityManager.kt");
            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
            it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((awxn) it.next()).b());
            }
            ArrayList arrayList2 = new ArrayList();
            it2 = iterable.iterator();
            while (it2.hasNext()) {
                ekhx ekhxVarJ = ((awxn) it2.next()).j();
                ekhxVarJ.getClass();
                fcva.y(arrayList2, ekhxVarJ);
            }
            ekrdVar.D("Active MyIdentities %s have subIds: %s", arrayList, arrayList2);
            awye awyeVar = this.c.b;
            awyeVar.d(iterable2);
            ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
            it3 = iterable.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((awxn) it3.next()).b());
            }
            awyeVar.c(arrayList3);
            return awuq.a(awyeVar);
        }
        fctl.b(obj);
        Iterable iterable3 = (Iterable) obj;
        awzf awzfVar2 = (awzf) this.c.c.b();
        this.a = iterable3;
        this.b = 2;
        Object objF = awzfVar2.f(this);
        if (objF != fcylVar) {
            iterable = iterable3;
            obj = objF;
            Iterable iterable22 = (Iterable) obj;
            ekrw ekrwVarE2 = awvh.a.e();
            ekrwVarE2.X(eksq.a, "BugleCME");
            ekrd ekrdVar2 = (ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/core/myidentity/CachedMyIdentityManager$refreshAllCacheFromDelegate$2", "invokeSuspend", 85, "CachedMyIdentityManager.kt");
            ArrayList arrayList4 = new ArrayList(fcva.p(iterable, 10));
            it = iterable.iterator();
            while (it.hasNext()) {
            }
            ArrayList arrayList22 = new ArrayList();
            it2 = iterable.iterator();
            while (it2.hasNext()) {
            }
            ekrdVar2.D("Active MyIdentities %s have subIds: %s", arrayList4, arrayList22);
            awye awyeVar2 = this.c.b;
            awyeVar2.d(iterable22);
            ArrayList arrayList32 = new ArrayList(fcva.p(iterable, 10));
            it3 = iterable.iterator();
            while (it3.hasNext()) {
            }
            awyeVar2.c(arrayList32);
            return awuq.a(awyeVar2);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awvf(this.c, fcxyVar);
    }
}
