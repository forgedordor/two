package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxix implements dxia {
    private static final eksp a = eksp.c("GnpSdk");
    private final dxrk b;
    private final dxlw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxix(dxrk dxrkVar, dxlw dxlwVar) {
        dxrkVar.getClass();
        dxlwVar.getClass();
        this.b = dxrkVar;
        this.c = dxlwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r6.length() != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r6.b == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        if (r0.length() != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        if (r0.length() == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        r6 = r6.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        if (r6 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        r6 = defpackage.evkh.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0097, code lost:
    
        r6 = defpackage.evjs.b(r6.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        if (r6 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        r6 = defpackage.evjs.UNKNOWN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
    
        if (r6 != defpackage.evjs.IN_APP) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
    
        return defpackage.dxiu.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
    
        return defpackage.dxiu.b;
     */
    @Override // defpackage.dxia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dxiu a(evih evihVar) {
        if (evihVar != null) {
            int i = evihVar.b;
            if ((i & 4) != 0) {
                evjg evjgVar = evihVar.e;
                if (evjgVar == null) {
                    evjgVar = evjg.a;
                }
                String str = evjgVar.e;
                str.getClass();
            } else if ((i & 8) != 0) {
                evkh evkhVar = evihVar.f;
                if (evkhVar == null) {
                    evkhVar = evkh.a;
                }
                evkg evkgVarB = evkg.b(evkhVar.b);
                if (evkgVarB == null) {
                    evkgVarB = evkg.UNKNOWN_INSTRUCTION;
                }
                evkgVarB.getClass();
                evkg evkgVar = evkg.STORE_ALL_ACCOUNTS;
                evkg evkgVar2 = evkg.UPDATE_BADGE_COUNT;
                if (fcva.g(evkg.SYNC, evkg.FULL_SYNC, evkgVar, evkg.UPDATE_THREAD, evkgVar2).contains(evkgVarB)) {
                    if (evkgVarB != evkgVar2) {
                        if (evkgVarB != evkgVar) {
                            if (fbdc.b()) {
                                evjx evjxVar = evihVar.d;
                                if (evjxVar == null) {
                                    evjxVar = evjx.a;
                                }
                                String str2 = evjxVar.d;
                                str2.getClass();
                            } else {
                                String str3 = evihVar.c;
                                str3.getClass();
                            }
                        }
                        return dxiu.b;
                    }
                    evju evjuVar = evihVar.g;
                    if (evjuVar == null) {
                        evjuVar = evju.a;
                    }
                }
            }
        }
        return dxiu.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxia
    public final Object b(evih evihVar, fcxy fcxyVar) {
        return fbdc.b() ? d(evihVar, fcxyVar) : c(evihVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x00e8 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e0, code lost:
    
        if (r13 == r1) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:52:0x0133). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0097 -> B:52:0x0133). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e8 -> B:52:0x0133). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0112 -> B:48:0x0113). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(evih evihVar, fcxy fcxyVar) throws Throwable {
        dxiv dxivVar;
        String str;
        dxft dxftVar;
        String str2;
        List list;
        Iterator it;
        dxhe dxheVar;
        dxhe dxheVarA;
        String str3;
        dxft dxftVar2;
        if (fcxyVar instanceof dxiv) {
            dxivVar = (dxiv) fcxyVar;
            int i = dxivVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxivVar.e = i - Integer.MIN_VALUE;
            } else {
                dxivVar = new dxiv(this, fcxyVar);
            }
        }
        Object objB = dxivVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dxivVar.e;
        if (i2 == 0) {
            fctl.b(objB);
            String str4 = evihVar.c;
            str4.getClass();
            if (str4.length() > 0) {
                dxrk dxrkVar = this.b;
                dxivVar.f = str4;
                dxivVar.e = 1;
                Object objC = dxrkVar.c(dxivVar);
                if (objC != fcylVar) {
                    objB = objC;
                    str = str4;
                    dxftVar = (dxft) objB;
                    if (dxftVar instanceof dxfx) {
                    }
                }
            } else {
                evjx evjxVar = evihVar.d;
                if (evjxVar == null) {
                    evjxVar = evjx.a;
                }
                if (evjxVar.b != 6 || !((Boolean) evjxVar.c).booleanValue()) {
                    return new dxfp("Payload does not contain an oid or a YouTube visitor user.");
                }
                dxrk dxrkVar2 = this.b;
                dxwf dxwfVar = dxwf.a;
                dxivVar.e = 3;
                objB = dxrkVar2.b(dxwfVar, dxivVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            str = dxivVar.f;
            fctl.b(objB);
            dxftVar = (dxft) objB;
            if (dxftVar instanceof dxfx) {
                if (!(dxftVar instanceof dxfo)) {
                    throw new fctg();
                }
                dxfo dxfoVar = (dxfo) dxftVar;
                ((eksl) ((eksl) a.j()).g(dxfoVar.a())).q("Failed to fetch accounts from storage.");
                return dxfoVar;
            }
            List list2 = (List) ((dxfx) dxftVar).a;
            str2 = str;
            list = list2;
            it = list2.iterator();
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                dxft dxftVar3 = (dxft) objB;
                if (dxftVar3 instanceof dxfx) {
                    dxhe dxheVar2 = (dxhe) ((dxfx) dxftVar3).a;
                    return dxheVar2 == null ? new dxfp("No YouTube visitor account in storage.") : new dxfx(dxheVar2);
                }
                if (!(dxftVar3 instanceof dxfo)) {
                    throw new fctg();
                }
                dxfo dxfoVar2 = (dxfo) dxftVar3;
                ((eksl) a.j()).q("Failed getting YouTube visitor from account storage.");
                return dxfoVar2;
            }
            str3 = dxivVar.g;
            dxheVarA = dxivVar.h;
            Object obj = dxivVar.b;
            Object obj2 = dxivVar.a;
            str2 = dxivVar.f;
            fctl.b(objB);
            it = obj;
            list = obj2;
            dxftVar2 = (dxft) objB;
            if (dxftVar2 instanceof dxfo) {
                ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar2).a())).t("Failed to update oid for account %s", str3);
            }
            dxheVar = dxheVarA;
            it = it;
            list = list;
            if (fdbq.f(str2, dxheVar.n())) {
                return new dxfx(dxheVar);
            }
        }
        if (!it.hasNext()) {
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(((dxhe) it2.next()).e()));
            }
            ((eksl) a.j()).I("The recipient [%s] is not found in SDK's storage. Accounts IDs found: [%s] (%s)", str2, arrayList.isEmpty() ? "None" : fcva.aF(arrayList, ", ", null, null, null, 62), new esvh(esvg.NO_USER_DATA, new Integer(arrayList.size())));
            return new dxfp("Recipient is not found in storage");
        }
        dxheVar = (dxhe) it.next();
        String strN = dxheVar.n();
        if ((strN == null || strN.length() == 0) && !dxheVar.t()) {
            dxft dxftVarA = this.c.a(dxheVar.j());
            String str5 = null;
            if (dxftVarA.g()) {
                ((eksl) ((eksl) a.i()).g(dxftVarA.f())).s("Failed to get the obfuscated account ID for account with ID [%s].", dxheVar.e());
            } else {
                String str6 = (String) dxftVarA.c();
                if (str6 == null || str6.length() == 0) {
                    ((eksl) a.i()).s("AuthUtil returned empty obfuscated account ID for account with ID [%s].", dxheVar.e());
                } else {
                    str5 = str6;
                }
            }
            if (str5 != null) {
                dxhd dxhdVarH = dxheVar.h();
                ((dxhb) dxhdVarH).a = str5;
                dxheVarA = dxhdVarH.a();
                dxrk dxrkVar3 = this.b;
                List listB = fcva.b(dxheVar);
                dxivVar.f = str2;
                dxivVar.a = list;
                dxivVar.b = it;
                dxivVar.h = (dxhc) dxheVarA;
                dxivVar.g = str5;
                dxivVar.e = 2;
                objB = dxrkVar3.e(listB, dxivVar);
                if (objB != fcylVar) {
                    str3 = str5;
                    it = it;
                    list = list;
                    dxftVar2 = (dxft) objB;
                    if (dxftVar2 instanceof dxfo) {
                    }
                    dxheVar = dxheVarA;
                }
                return fcylVar;
            }
        }
        it = it;
        list = list;
        if (fdbq.f(str2, dxheVar.n())) {
        }
        if (!it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(evih evihVar, fcxy fcxyVar) throws Throwable {
        dxiw dxiwVar;
        String str;
        if (fcxyVar instanceof dxiw) {
            dxiwVar = (dxiw) fcxyVar;
            int i = dxiwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxiwVar.c = i - Integer.MIN_VALUE;
            } else {
                dxiwVar = new dxiw(this, fcxyVar);
            }
        }
        Object objC = dxiwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxiwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if ((evihVar.b & 2) != 0) {
                evjx evjxVar = evihVar.d;
                if (evjxVar == null) {
                    evjxVar = evjx.a;
                }
                str = evjxVar.d;
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                ((eksl) a.i()).q("Representative target id in payload is empty, can't find account");
                return new dxfp("Payload does not contain an RTID");
            }
            dxrk dxrkVar = this.b;
            dxiwVar.d = str;
            dxiwVar.c = 1;
            objC = dxrkVar.c(dxiwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = dxiwVar.d;
            fctl.b(objC);
        }
        dxft dxftVar = (dxft) objC;
        if (dxftVar instanceof dxfx) {
            for (dxhe dxheVar : (List) ((dxfx) dxftVar).a) {
                if (fdbq.f(dxheVar.p(), str)) {
                    return new dxfx(dxheVar);
                }
            }
            return new dxfp("An account with the requested RTID was not found in storage");
        }
        if (!(dxftVar instanceof dxfo)) {
            throw new fctg();
        }
        dxfo dxfoVar = (dxfo) dxftVar;
        ((eksl) ((eksl) a.j()).g(dxfoVar.a())).q("Failed to fetch accounts from storage.");
        return dxfoVar;
    }
}
