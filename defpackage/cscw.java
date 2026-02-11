package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cscw extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cscx c;
    final /* synthetic */ MessageCoreData d;
    final /* synthetic */ Integer e;
    final /* synthetic */ eyga f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cscw(cscx cscxVar, MessageCoreData messageCoreData, Integer num, eyga eygaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cscxVar;
        this.d = messageCoreData;
        this.e = num;
        this.f = eygaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cscw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Class process forced to load method for inline: csek.b(csek, csch, csdl, eoeo, java.lang.Integer, boolean, java.lang.Integer, java.lang.String, fcxy, int):java.lang.Object */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x00dd */
    /* JADX DEBUG: Type inference failed for r5v10. Raw type applied. Possible types: V */
    /* JADX DEBUG: Type inference failed for r5v9. Raw type applied. Possible types: V */
    /* JADX DEBUG: Type inference failed for r7v7. Raw type applied. Possible types: V */
    /* JADX DEBUG: Type inference failed for r7v9. Raw type applied. Possible types: V */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010c, code lost:
    
        if (r0 == r10) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1  */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [csch, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        cskl csklVar;
        Object objA;
        ?? r0;
        Object obj2;
        cscx cscxVar;
        Object objB;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            cscs cscsVar = (cscs) this.c.g.b();
            MessageCoreData messageCoreData = this.d;
            Integer num = this.e;
            eyga eygaVar = this.f;
            if (eygaVar == null) {
                csklVar = null;
                this.b = 1;
                objA = cscsVar.a(messageCoreData, num, csklVar, this);
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            eyge eygeVar = eyge.a;
            evub evubVar = eygaVar.b;
            eyge eygeVar2 = evubVar.containsKey("http://www.gsma.com/rcs/") ? (eyge) evubVar.get("http://www.gsma.com/rcs/") : eygeVar;
            String str2 = "";
            if (eygeVar2 != null) {
                evub evubVar2 = eygeVar2.b;
                str = evubVar2.containsKey("source") ? (String) evubVar2.get("source") : "";
            } else {
                str = null;
            }
            str.getClass();
            evub evubVar3 = eygaVar.b;
            if (evubVar3.containsKey("http://www.gsma.com/rcs/")) {
                eygeVar = (eyge) evubVar3.get("http://www.gsma.com/rcs/");
            }
            if (eygeVar != null) {
                evub evubVar4 = eygeVar.b;
                if (evubVar4.containsKey("advised-action")) {
                    str2 = (String) evubVar4.get("advised-action");
                }
            } else {
                str2 = null;
            }
            str2.getClass();
            if (fdbq.f(str2, "warn")) {
                csklVar = new cskl(1, str);
            } else if (fdbq.f(str2, "hide")) {
                csklVar = new cskl(2, str);
            }
            this.b = 1;
            objA = cscsVar.a(messageCoreData, num, csklVar, this);
            if (objA != fcylVar) {
            }
            return fcylVar;
            return fctx.a;
        }
        if (i != 1) {
            if (i == 2) {
                r0 = this.a;
                fctl.b(obj);
                obj2 = r0;
                cscxVar = this.c;
                if (!((Set) cscxVar.a.b()).isEmpty()) {
                    csek csekVar = (csek) cscxVar.f.b();
                    this.a = obj2;
                    this.b = 3;
                    objB = csek.b(csekVar, (csch) obj2, null, null, null, false, null, null, this, 190);
                }
                return fctx.a;
            }
            Object obj3 = this.a;
            fctl.b(obj);
            obj2 = obj3;
            objB = obj;
            boolean zBooleanValue = ((Boolean) objB).booleanValue();
            cscx cscxVar2 = this.c;
            for (cscu cscuVar : (Set) cscxVar2.a.b()) {
                if (!zBooleanValue || cscuVar.f()) {
                    auvw.k(cscxVar2.i, null, null, new cscv(cscuVar, cscxVar2, (csch) obj2, null), 3);
                }
            }
            return fctx.a;
        }
        fctl.b(obj);
        objA = obj;
        r0 = (csch) objA;
        csjd csjdVar = (csjd) this.c.h.b();
        this.a = r0;
        this.b = 2;
        Object objA2 = fdin.a(eicg.a(csjdVar.b), new csja(null, csjdVar, r0), this);
        if (objA2 != fcylVar) {
            objA2 = fctx.a;
        }
        if (objA2 != fcylVar) {
            obj2 = r0;
            cscxVar = this.c;
            if (!((Set) cscxVar.a.b()).isEmpty()) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cscw(this.c, this.d, this.e, this.f, fcxyVar);
    }
}
