package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxpb implements dxml {
    public static final eksp a = eksp.c("GnpSdk");
    public final dxnp b;
    private final dxni c;
    private final dxrk d;
    private final fcyh e;
    private final dxpk f;
    private final dxtx g;
    private final Context h;
    private final dxpn i;
    private final dxmz j;
    private final dxnh k;
    private final dxmn l;
    private final dxml m;
    private final dxgy n;
    private final String o;
    private final dxpf p;
    private final dxpd q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxpb(dxni dxniVar, dxrk dxrkVar, fcyh fcyhVar, dxpf dxpfVar, dxpd dxpdVar, dxpk dxpkVar, dxtx dxtxVar, Context context, dxpn dxpnVar, dxmz dxmzVar, dxnh dxnhVar, dxmn dxmnVar, dxml dxmlVar, dxgy dxgyVar, dxnp dxnpVar) {
        dxniVar.getClass();
        dxrkVar.getClass();
        fcyhVar.getClass();
        dxpfVar.getClass();
        dxtxVar.getClass();
        context.getClass();
        dxmzVar.getClass();
        dxnhVar.getClass();
        dxmnVar.getClass();
        this.c = dxniVar;
        this.d = dxrkVar;
        this.e = fcyhVar;
        this.p = dxpfVar;
        this.q = dxpdVar;
        this.f = dxpkVar;
        this.g = dxtxVar;
        this.h = context;
        this.i = dxpnVar;
        this.j = dxmzVar;
        this.k = dxnhVar;
        this.l = dxmnVar;
        this.m = dxmlVar;
        this.n = dxgyVar;
        this.b = dxnpVar;
        this.o = "GNP_REGISTRATION";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final int a() {
        return 15;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final long b() {
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final Long c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final Object d(Bundle bundle, fcxy fcxyVar) {
        return fdin.a(this.e, new dxou(this, bundle, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final String e() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final boolean f() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final boolean g() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxml
    public final int h() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        dxov dxovVar;
        if (fcxyVar instanceof dxov) {
            dxovVar = (dxov) fcxyVar;
            int i = dxovVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxovVar.c = i - Integer.MIN_VALUE;
            } else {
                dxovVar = new dxov(this, fcxyVar);
            }
        }
        Object objC = dxovVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxovVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            dxrk dxrkVar = this.d;
            dxovVar.c = 1;
            objC = dxrkVar.c(dxovVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        dxft dxftVar = (dxft) objC;
        if (!(dxftVar instanceof dxfx)) {
            if (dxftVar instanceof dxfo) {
                return (dxfo) dxftVar;
            }
            throw new fctg();
        }
        List list = (List) ((dxfx) dxftVar).a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((dxhe) obj).s(), obj);
        }
        return new dxfx(linkedHashMap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        if (r9.a(r11, r12, r13, r0) == r1) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(dxft dxftVar, List list, Map map, evjz evjzVar, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxow dxowVar;
        Map map2;
        List list2;
        if (fcxyVar instanceof dxow) {
            dxowVar = (dxow) fcxyVar;
            int i = dxowVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxowVar.e = i - Integer.MIN_VALUE;
            } else {
                dxowVar = new dxow(this, fcxyVar);
            }
        }
        Object obj = dxowVar.c;
        Object obj2 = fcyl.a;
        int i2 = dxowVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            dxtx dxtxVar = this.g;
            Context context = this.h;
            dxtxVar.e(context.getPackageName(), "FAILURE", evjzVar.name(), dxhaVar.name());
            dxtxVar.f(list.size(), context.getPackageName(), "FAILURE");
            dxftVar.getClass();
            dxowVar.a = list;
            dxowVar.b = map;
            dxowVar.f = dxhaVar;
            dxowVar.e = 1;
            list2 = list;
            map2 = map;
            if (m(dxowVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        dxhaVar = dxowVar.f;
        Object obj3 = dxowVar.b;
        Object obj4 = dxowVar.a;
        fctl.b(obj);
        list2 = obj4;
        map2 = obj3;
        dxpf dxpfVar = this.p;
        dxox dxoxVar = new dxox(list2);
        dxowVar.a = null;
        dxowVar.b = null;
        dxowVar.f = null;
        dxowVar.e = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0220 A[RETURN] */
    /* JADX WARN: Type inference failed for: r12v3, types: [dxni] */
    /* JADX WARN: Type inference failed for: r16v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r17v0, types: [dxpb] */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10, types: [dxni] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v10, types: [dxft] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(List list, Map map, evjz evjzVar, dxha dxhaVar, dxnj dxnjVar, fcxy fcxyVar) throws Throwable {
        dxoy dxoyVar;
        dxnj dxnjVar2;
        Object objA;
        List list2;
        Object obj;
        evjz evjzVar2;
        dxha dxhaVar2;
        dxft dxftVar;
        dxnj dxnjVar3;
        List list3;
        dxha dxhaVar3;
        evjz evjzVar3;
        Object obj2;
        evfy evfyVar;
        Object obj3;
        dxft dxftVar2;
        List list4;
        Object obj4;
        dxft dxftVar3;
        evjz evjzVar4;
        evfy evfyVar2;
        dxft dxftVar4;
        String str;
        List list5;
        Object objJ;
        dxft dxftVar5;
        dxft dxftVar6;
        if (fcxyVar instanceof dxoy) {
            dxoyVar = (dxoy) fcxyVar;
            int i = dxoyVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxoyVar.g = i - Integer.MIN_VALUE;
            } else {
                dxoyVar = new dxoy(this, fcxyVar);
            }
        }
        dxoy dxoyVar2 = dxoyVar;
        Object objA2 = dxoyVar2.e;
        fcyl fcylVar = fcyl.a;
        switch (dxoyVar2.g) {
            case 0:
                fctl.b(objA2);
                dxpk dxpkVar = this.f;
                String strB = this.q.b();
                dxoyVar2.a = list;
                dxoyVar2.b = map;
                dxoyVar2.h = evjzVar;
                dxoyVar2.i = dxhaVar;
                dxnjVar2 = dxnjVar;
                dxoyVar2.j = dxnjVar2;
                dxoyVar2.g = 1;
                objA = fdin.a(dxpkVar.k, new dxpi(dxpkVar, dxhaVar, list, evjzVar, strB, map, null), dxoyVar2);
                if (objA != fcylVar) {
                    list2 = list;
                    obj = map;
                    evjzVar2 = evjzVar;
                    dxhaVar2 = dxhaVar;
                    dxftVar = (dxft) objA;
                    if (!dxftVar.g()) {
                        dxftVar.getClass();
                        return (dxfo) dxftVar;
                    }
                    Object objC = dxftVar.c();
                    if (objC == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    dxpn dxpnVar = this.i;
                    evfy evfyVar3 = (evfy) objC;
                    dxoyVar2.a = list2;
                    dxoyVar2.b = obj;
                    dxoyVar2.h = evjzVar2;
                    dxoyVar2.i = dxhaVar2;
                    dxoyVar2.j = dxnjVar2;
                    dxoyVar2.c = dxftVar;
                    dxoyVar2.k = evfyVar3;
                    dxoyVar2.g = 2;
                    Object objA3 = dxpnVar.a(dxnjVar2, dxoyVar2);
                    if (objA3 != fcylVar) {
                        Object obj5 = obj;
                        dxnjVar3 = dxnjVar2;
                        objA2 = objA3;
                        list3 = list2;
                        dxhaVar3 = dxhaVar2;
                        evjzVar3 = evjzVar2;
                        obj2 = dxftVar;
                        evfyVar = evfyVar3;
                        obj3 = obj5;
                        dxftVar2 = (dxft) objA2;
                        if (!dxftVar2.g()) {
                            dxftVar2.getClass();
                            return (dxfo) dxftVar2;
                        }
                        ?? r12 = this.c;
                        String str2 = (String) dxftVar2.c();
                        dxoyVar2.a = list3;
                        dxoyVar2.b = obj3;
                        dxoyVar2.h = evjzVar3;
                        dxoyVar2.i = dxhaVar3;
                        dxoyVar2.j = dxnjVar3;
                        dxoyVar2.c = obj2;
                        dxoyVar2.k = evfyVar;
                        dxoyVar2.d = dxftVar2;
                        dxoyVar2.g = 3;
                        evfy evfyVar4 = evfyVar;
                        ?? r20 = obj3;
                        List list6 = list3;
                        Object objB = r12.b(list6, r20, str2, evfyVar4, dxoyVar2);
                        list4 = list6;
                        obj4 = r20;
                        if (objB != fcylVar) {
                            dxftVar3 = dxftVar2;
                            objA2 = objB;
                            evjzVar4 = evjzVar3;
                            evfyVar2 = evfyVar4;
                            dxftVar4 = (dxft) objA2;
                            if (dxftVar4.g()) {
                                evjz evjzVar5 = evjzVar4;
                                ?? r7 = obj2;
                                List list7 = list4;
                                ?? r16 = obj4;
                                dxnj dxnjVar4 = dxnjVar3;
                                Object objC2 = dxftVar4.c();
                                if (objC2 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                dxnq dxnqVar = (dxnq) objC2;
                                Object objC3 = r7.c();
                                if (objC3 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                int iA = dxpq.a((evfy) objC3, list7, r16);
                                if (dxhaVar3.a()) {
                                    evhj evhjVar = evfyVar2.d;
                                    if (evhjVar == null) {
                                        evhjVar = evhj.a;
                                    }
                                    evff evffVar = evhjVar.d;
                                    if (evffVar == null) {
                                        evffVar = evff.a;
                                    }
                                    str = (evffVar.b == 1 ? (evfs) evffVar.c : evfs.a).c;
                                } else {
                                    str = null;
                                }
                                ?? r3 = this.c;
                                String str3 = (String) dxftVar3.c();
                                dxoyVar2.a = list7;
                                dxoyVar2.b = null;
                                dxoyVar2.h = null;
                                dxoyVar2.i = null;
                                dxoyVar2.j = null;
                                dxoyVar2.c = null;
                                dxoyVar2.k = null;
                                dxoyVar2.d = null;
                                dxoyVar2.g = 5;
                                objA2 = r3.a(list7, r16, dxnqVar, str3, iA, dxnjVar4, dxhaVar3, evjzVar5, str, dxoyVar2);
                                dxoyVar2 = dxoyVar2;
                                if (objA2 != fcylVar) {
                                    list5 = list7;
                                    dxftVar6 = (dxft) objA2;
                                    dxoyVar2.a = dxftVar6;
                                    dxoyVar2.g = 6;
                                    if (l(dxftVar6, list5, dxoyVar2) == fcylVar) {
                                        return dxftVar6;
                                    }
                                }
                            } else {
                                dxoyVar2.a = dxftVar4;
                                dxoyVar2.b = null;
                                dxoyVar2.h = null;
                                dxoyVar2.i = null;
                                dxoyVar2.j = null;
                                dxoyVar2.c = null;
                                dxoyVar2.k = null;
                                dxoyVar2.d = null;
                                dxoyVar2.g = 4;
                                if (dxftVar4 instanceof dxqo) {
                                    if (dxhaVar3.a()) {
                                        this.j.a();
                                    }
                                    if (dxhaVar3.b()) {
                                        this.k.c();
                                    }
                                    ((eksl) a.h()).q("Conflict detected and token was reset, retrying registration job.");
                                } else {
                                    if (dxftVar4 instanceof dxfw) {
                                        objJ = j(dxftVar4, list4, obj4, evjzVar4, dxhaVar3, dxoyVar2);
                                        if (objJ != fcylVar) {
                                            objJ = fctx.a;
                                        }
                                    }
                                    if (objJ != fcylVar) {
                                        dxftVar5 = dxftVar4;
                                        dxftVar5.getClass();
                                        return (dxfo) dxftVar5;
                                    }
                                }
                                objJ = fctx.a;
                                if (objJ != fcylVar) {
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                dxnj dxnjVar5 = dxoyVar2.j;
                dxhaVar2 = dxoyVar2.i;
                evjzVar2 = dxoyVar2.h;
                obj = dxoyVar2.b;
                list2 = (List) dxoyVar2.a;
                fctl.b(objA2);
                objA = objA2;
                dxnjVar2 = dxnjVar5;
                dxftVar = (dxft) objA;
                if (!dxftVar.g()) {
                }
                break;
            case 2:
                evfyVar = dxoyVar2.k;
                Object obj6 = dxoyVar2.c;
                dxnj dxnjVar6 = dxoyVar2.j;
                dxha dxhaVar4 = dxoyVar2.i;
                evjz evjzVar6 = dxoyVar2.h;
                obj3 = dxoyVar2.b;
                list3 = (List) dxoyVar2.a;
                fctl.b(objA2);
                obj2 = obj6;
                evjzVar3 = evjzVar6;
                dxhaVar3 = dxhaVar4;
                dxnjVar3 = dxnjVar6;
                dxftVar2 = (dxft) objA2;
                if (!dxftVar2.g()) {
                }
                break;
            case 3:
                ?? r2 = dxoyVar2.d;
                evfyVar2 = dxoyVar2.k;
                obj2 = dxoyVar2.c;
                dxnjVar3 = dxoyVar2.j;
                dxhaVar3 = dxoyVar2.i;
                evjzVar4 = dxoyVar2.h;
                obj4 = dxoyVar2.b;
                list4 = (List) dxoyVar2.a;
                fctl.b(objA2);
                dxftVar3 = r2;
                dxftVar4 = (dxft) objA2;
                if (dxftVar4.g()) {
                }
                return fcylVar;
            case 4:
                dxftVar5 = (dxft) dxoyVar2.a;
                fctl.b(objA2);
                dxftVar5.getClass();
                return (dxfo) dxftVar5;
            case 5:
                list5 = (List) dxoyVar2.a;
                fctl.b(objA2);
                dxftVar6 = (dxft) objA2;
                dxoyVar2.a = dxftVar6;
                dxoyVar2.g = 6;
                if (l(dxftVar6, list5, dxoyVar2) == fcylVar) {
                    return fcylVar;
                }
                break;
            case 6:
                dxft dxftVar7 = (dxft) dxoyVar2.a;
                fctl.b(objA2);
                return dxftVar7;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r10 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (r8.b(17, r6) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(dxft dxftVar, List list, fcxy fcxyVar) throws Throwable {
        dxpa dxpaVar;
        if (fcxyVar instanceof dxpa) {
            dxpaVar = (dxpa) fcxyVar;
            int i = dxpaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxpaVar.c = i - Integer.MIN_VALUE;
            } else {
                dxpaVar = new dxpa(this, fcxyVar);
            }
        }
        dxpa dxpaVar2 = dxpaVar;
        Object objA = dxpaVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxpaVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (((dxgw) this.n).g == 0 || (dxftVar.i() && list.isEmpty())) {
                dxmn dxmnVar = this.l;
                dxpaVar2.c = 1;
            } else if (dxftVar.i()) {
                dxmn dxmnVar2 = this.l;
                dxml dxmlVar = this.m;
                Bundle bundle = new Bundle();
                Long l = new Long(((dxob) dxmlVar).a);
                dxpaVar2.c = 2;
                objA = dxmnVar2.a(dxmlVar, null, bundle, l, dxpaVar2);
            }
        } else if (i2 == 1) {
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(fcxy fcxyVar) throws Throwable {
        dxoz dxozVar;
        if (fcxyVar instanceof dxoz) {
            dxozVar = (dxoz) fcxyVar;
            int i = dxozVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxozVar.c = i - Integer.MIN_VALUE;
            } else {
                dxozVar = new dxoz(this, fcxyVar);
            }
        }
        Object obj = dxozVar.a;
        int i2 = dxozVar.c;
        if (i2 == 0) {
            fctl.b(obj);
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                fctl.b(obj);
            } catch (Exception e) {
                ((eksl) ((eksl) a.j()).g(e)).q("Failed to report registration results");
            }
        }
        return fctx.a;
    }
}
