package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cmlv extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cmlx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmlv(cmlx cmlxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cmlxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cmlv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a9 A[LOOP:0: B:17:0x00a3->B:19:0x00a9, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object obj2;
        Object objU;
        Object obj3;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            StringBuilder sb = new StringBuilder();
            sb.append("Section: default_sim_subscription_info_psd\n");
            cmlx cmlxVar = this.c;
            this.a = sb;
            this.b = 1;
            objA = cmlxVar.a(this);
            obj2 = sb;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            obj3 = this.a;
            fctl.b(obj);
            objU = obj;
            Iterable iterable = (Iterable) objU;
            cmlu cmluVar = new cmlu();
            iterable.getClass();
            TreeSet treeSet = new TreeSet(cmluVar);
            fcva.aG(iterable, treeSet);
            for (it = treeSet.iterator(); it.hasNext(); it = it) {
                cmmh cmmhVar = (cmmh) it.next();
                StringBuilder sb2 = (StringBuilder) obj3;
                sb2.append("SimSubscriptionInfo:");
                sb2.append("\n      carrier: " + cmmhVar.r + "\n      sub_id: " + cmmhVar.d + "\n      sim_loggable_guid: " + cmmhVar.p + "\n      sim_id: " + dhiz.SIM_ID.c(cmmhVar.c) + "\n      raw MSISDN: " + dhiz.PHONE_NUMBER.c(cmmhVar.g) + "\n      slot_index: " + cmmhVar.e + "\n      imsi: " + dhiz.IMSI.c(cmmhVar.f) + "\n      mcc: " + cmmhVar.k + "\n      mnc: " + cmmhVar.l + "\n      sim_operator: " + cmmhVar.s + "\n      GID1: " + cmmhVar.t + "\n      preferred_subscription_name: " + cmmhVar.u + "\n");
                obj3 = obj3;
            }
            String string = ((StringBuilder) obj3).toString();
            string.getClass();
            return string;
        }
        Object obj4 = this.a;
        fctl.b(obj);
        objA = obj;
        obj2 = obj4;
        for (cdff cdffVar : (List) objA) {
            ((StringBuilder) obj2).append(cdffVar.a() + ": " + cdffVar.b() + "\n");
        }
        ((StringBuilder) obj2).append("Section: sim_subscription_info_psd\n");
        cmlb cmlbVar = (cmlb) this.c.a.b();
        this.a = obj2;
        this.b = 2;
        objU = cmlbVar.u();
        if (objU != fcylVar) {
            obj3 = obj2;
            Iterable iterable2 = (Iterable) objU;
            cmlu cmluVar2 = new cmlu();
            iterable2.getClass();
            TreeSet treeSet2 = new TreeSet(cmluVar2);
            fcva.aG(iterable2, treeSet2);
            while (it.hasNext()) {
            }
            String string2 = ((StringBuilder) obj3).toString();
            string2.getClass();
            return string2;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cmlv(this.c, fcxyVar);
    }
}
