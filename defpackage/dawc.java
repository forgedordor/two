package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dawc implements dggm {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/welcome/v1/consent/ConsentRcsProvisioningListenerImpl");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final fdjx e;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dawc(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.e = fdjxVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        davy davyVar;
        Duration durationA;
        boolean z;
        if (fcxyVar instanceof davy) {
            davyVar = (davy) fcxyVar;
            int i = davyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                davyVar.c = i - Integer.MIN_VALUE;
            } else {
                davyVar = new davy(this, fcxyVar);
            }
        }
        Object objC = davyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = davyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ctcm ctcmVar = (ctcm) this.b.b();
            davyVar.c = 1;
            objC = ctcmVar.c(davyVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Instant instant = (Instant) objC;
        if (instant != null) {
            Instant instantF = ((cogw) this.c.b()).f();
            instantF.getClass();
            durationA = eooc.a(instantF, instant);
        } else {
            durationA = null;
        }
        if (durationA != null) {
            z = durationA.toDays() <= ((Number) this.f.b()).longValue();
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggm
    public final void b(Set set) {
        auvw.k(this.e, null, null, new dawa(this, set, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Set set, fcxy fcxyVar) throws Throwable {
        davz davzVar;
        Set set2;
        if (fcxyVar instanceof davz) {
            davzVar = (davz) fcxyVar;
            int i = davzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                davzVar.d = i - Integer.MIN_VALUE;
            } else {
                davzVar = new davz(this, fcxyVar);
            }
        }
        Object objE = davzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = davzVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objE);
            ctcm ctcmVar = (ctcm) this.b.b();
            davzVar.a = set;
            davzVar.d = 1;
            objE = ctcmVar.e(davzVar);
            set2 = set;
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = davzVar.a;
            fctl.b(objE);
            set2 = obj;
        }
        ekhx ekhxVar = (ekhx) objE;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            z = false;
        } else {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (!ekhxVar.contains((String) it.next())) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x0068 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005e -> B:19:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Set set, fcxy fcxyVar) throws Throwable {
        dawb dawbVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof dawb) {
            dawbVar = (dawb) fcxyVar;
            int i = dawbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawbVar.e = i - Integer.MIN_VALUE;
            } else {
                dawbVar = new dawb(this, fcxyVar);
            }
        }
        Object objK = dawbVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dawbVar.e;
        if (i2 == 0) {
            fctl.b(objK);
            ArrayList arrayList2 = new ArrayList();
            it = set.iterator();
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dawbVar.b;
            Object obj2 = dawbVar.a;
            fctl.b(objK);
            arrayList = obj2;
            it = obj;
            dggk dggkVar = (dggk) objK;
            String str = dggkVar == null ? dggkVar.a : null;
            if (str != null) {
                arrayList.add(str);
            }
            if (it.hasNext()) {
                dggn dggnVar = (dggn) it.next();
                dghj dghjVar = (dghj) this.g.b();
                dawbVar.a = arrayList;
                dawbVar.b = it;
                dawbVar.e = 1;
                objK = dghjVar.k(dggnVar, dawbVar);
                arrayList = arrayList;
                it = it;
                if (objK == fcylVar) {
                    return fcylVar;
                }
                dggk dggkVar2 = (dggk) objK;
                if (dggkVar2 == null) {
                }
                if (str != null) {
                }
                if (it.hasNext()) {
                    return ekfv.f(arrayList);
                }
            }
        }
    }
}
