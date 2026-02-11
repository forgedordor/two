package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteConstraintException;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.protobuf.contrib.android.ProtoParsers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxoq implements dxnl {
    public static final eksp a = eksp.c("GnpSdk");
    private final ejwi b;
    private final ejwi c;
    private final dxpk d;
    private final dxnh e;
    private final fcyh f;
    private final dxni g;
    private final dxml h;
    private final dxmn i;
    private final dxpn j;
    private final diep k;
    private final dxgy l;
    private final fcsu m;
    private final dxmz n;
    private final Context o;
    private final dxtx p;
    private final dxnp q;
    private final fcsu r;
    private final fcsu s;
    private final feav t;
    private final dxud u;
    private final dxsc v;
    private final dxpd w;
    private final dxpd x;
    private final dxpf y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxoq(ejwi ejwiVar, ejwi ejwiVar2, dxud dxudVar, dxsc dxscVar, dxpk dxpkVar, dxnh dxnhVar, fcyh fcyhVar, dxpd dxpdVar, dxpd dxpdVar2, dxni dxniVar, dxml dxmlVar, dxmn dxmnVar, dxpf dxpfVar, dxpn dxpnVar, diep diepVar, dxgy dxgyVar, fcsu fcsuVar, dxmz dxmzVar, Context context, dxtx dxtxVar, dxnp dxnpVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        dxudVar.getClass();
        dxnhVar.getClass();
        fcyhVar.getClass();
        dxniVar.getClass();
        dxmlVar.getClass();
        dxmnVar.getClass();
        dxpfVar.getClass();
        diepVar.getClass();
        fcsuVar.getClass();
        dxmzVar.getClass();
        context.getClass();
        dxtxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = ejwiVar;
        this.c = ejwiVar2;
        this.u = dxudVar;
        this.v = dxscVar;
        this.d = dxpkVar;
        this.e = dxnhVar;
        this.f = fcyhVar;
        this.w = dxpdVar;
        this.x = dxpdVar2;
        this.g = dxniVar;
        this.h = dxmlVar;
        this.i = dxmnVar;
        this.y = dxpfVar;
        this.j = dxpnVar;
        this.k = diepVar;
        this.l = dxgyVar;
        this.m = fcsuVar;
        this.n = dxmzVar;
        this.o = context;
        this.p = dxtxVar;
        this.q = dxnpVar;
        this.r = fcsuVar2;
        this.s = fcsuVar3;
        this.t = new feaz();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0006: INVOKE 
      (wrap:fbdg:0x0002: INVOKE (wrap:fbdf:0x0000: SGET  A[WRAPPED] (LINE:1) fbdf.a fbdf) VIRTUAL call: fbdf.a():fbdg A[MD:():fbdg (m), WRAPPED] (LINE:3))
     INTERFACE call: fbdg.e():boolean A[MD:():boolean (m), WRAPPED] (LINE:7)) != false) ? (wrap:java.lang.Object:0x000c: INVOKE (r1v0 dxoq), (r2v0 fdjx), (r3v0 evjz), (r4v0 boolean), (r5v0 dxha), (r6v0 fcxy) VIRTUAL call: dxoq.i(fdjx, evjz, boolean, dxha, fcxy):java.lang.Object A[MD:(fdjx, evjz, boolean, dxha, fcxy):java.lang.Object throws java.lang.Throwable (m), WRAPPED] (LINE:13)) : (wrap:java.lang.Object:0x0011: INVOKE (r1v0 dxoq), (r2v0 fdjx), (r3v0 evjz), (r4v0 boolean), (r5v0 dxha), (r6v0 fcxy) VIRTUAL call: dxoq.k(fdjx, evjz, boolean, dxha, fcxy):java.lang.Object A[MD:(fdjx, evjz, boolean, dxha, fcxy):java.lang.Object throws java.lang.Throwable (m), WRAPPED] (LINE:18)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ Object h(dxoq dxoqVar, fdjx fdjxVar, evjz evjzVar, boolean z, dxha dxhaVar, fcxy fcxyVar) {
        return fbdf.a.get().e() ? dxoqVar.i(fdjxVar, evjzVar, z, dxhaVar, fcxyVar) : dxoqVar.k(fdjxVar, evjzVar, z, dxhaVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void l(dxoq dxoqVar, evjz evjzVar, dxha dxhaVar, String str) {
        ((ecoe) dxoqVar.p.g.get()).a(dxoqVar.o.getPackageName(), evjzVar.name(), str, dxhaVar.name());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dxpd m(dxha dxhaVar) {
        if (dxhaVar.a()) {
            return this.w;
        }
        if (dxhaVar.b()) {
            return this.x;
        }
        throw new IllegalStateException("Unsupported targetType for GnpRegistrationHandlerImpl");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dxnl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dxvi dxviVar, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxof dxofVar;
        if (fcxyVar instanceof dxof) {
            dxofVar = (dxof) fcxyVar;
            int i = dxofVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxofVar.c = i - Integer.MIN_VALUE;
            } else {
                dxofVar = new dxof(this, fcxyVar);
            }
        }
        Object objB = dxofVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxofVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dxrk dxrkVarA = this.v.a(dxhaVar);
            dxofVar.d = dxhaVar;
            dxofVar.c = 1;
            objB = dxrkVarA.b(dxviVar, dxofVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dxhaVar = dxofVar.d;
            fctl.b(objB);
        }
        dxft dxftVar = (dxft) objB;
        if (dxftVar instanceof dxfo) {
            ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar).a())).q("Failed to get account from storage.");
        }
        dxhe dxheVar = (dxhe) dxftVar.c();
        if (dxheVar == null) {
            return ejud.a;
        }
        dxne dxneVar = new dxne();
        dxneVar.b(dxheVar.b());
        dxneVar.a = m(dxhaVar).c();
        return ejwi.i(dxneVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxnl
    public final Object b(evjz evjzVar, dxha dxhaVar, fcxy fcxyVar) {
        return fdin.a(this.f, new dxog(this, evjzVar, dxhaVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxnl
    public final Object c(evjz evjzVar, dxha dxhaVar, fcxy fcxyVar) {
        return fdin.a(this.f, new dxop(this, evjzVar, dxhaVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v25, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018f, code lost:
    
        if (r2 != r4) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Map map, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxoe dxoeVar;
        Map map2;
        dxha dxhaVar2;
        Map map3;
        ArrayList arrayList;
        ArrayList arrayList2;
        dxha dxhaVar3;
        Map map4;
        dxft dxftVar;
        dxha dxhaVar4 = dxhaVar;
        if (fcxyVar instanceof dxoe) {
            dxoeVar = (dxoe) fcxyVar;
            int i = dxoeVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxoeVar.f = i - Integer.MIN_VALUE;
            } else {
                dxoeVar = new dxoe(this, fcxyVar);
            }
        }
        Object objC = dxoeVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dxoeVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            dxrk dxrkVarA = this.v.a(dxhaVar4);
            map2 = map;
            dxoeVar.a = map2;
            dxoeVar.b = dxhaVar4;
            dxoeVar.f = 1;
            objC = dxrkVarA.c(dxoeVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map4 = (Map) dxoeVar.a;
                fctl.b(objC);
                dxft dxftVar2 = (dxft) objC;
                if (dxftVar2 instanceof dxfx) {
                    ((Number) ((dxfx) dxftVar2).a).intValue();
                    return new dxfx(map4);
                }
                if (dxftVar2 instanceof dxfo) {
                    return (dxfo) dxftVar2;
                }
                throw new fctg();
            }
            Object obj = dxoeVar.c;
            map3 = (Map) dxoeVar.b;
            dxhaVar3 = (dxha) dxoeVar.a;
            fctl.b(objC);
            arrayList2 = obj;
            dxftVar = (dxft) objC;
            if (dxftVar instanceof dxfx) {
                if (dxftVar instanceof dxfo) {
                    return (dxfo) dxftVar;
                }
                throw new fctg();
            }
            for (dxhe dxheVar : (List) ((dxfx) dxftVar).a) {
                map3.put(dxheVar.s(), dxheVar);
            }
            arrayList = arrayList2;
            dxhaVar2 = dxhaVar3;
            map4 = map3;
            if (!arrayList.isEmpty()) {
                dxrk dxrkVarA2 = this.v.a(dxhaVar2);
                dxoeVar.a = map4;
                dxoeVar.b = null;
                dxoeVar.c = null;
                dxoeVar.f = 3;
                objC = dxrkVarA2.e(arrayList, dxoeVar);
            }
            return new dxfx(map4);
        }
        dxhaVar4 = (dxha) dxoeVar.b;
        map2 = (Map) dxoeVar.a;
        fctl.b(objC);
        dxhaVar2 = dxhaVar4;
        Map map5 = map2;
        dxft dxftVar3 = (dxft) objC;
        if (!(dxftVar3 instanceof dxfx)) {
            if (dxftVar3 instanceof dxfo) {
                return (dxfo) dxftVar3;
            }
            throw new fctg();
        }
        List<dxhe> list = (List) ((dxfx) dxftVar3).a;
        map3 = new HashMap();
        arrayList = new ArrayList();
        for (dxhe dxheVar2 : list) {
            dxvi dxviVarS = dxheVar2.s();
            map3.put(dxviVarS, dxheVar2);
            dxvg dxvgVar = (dxvg) map5.get(dxviVarS);
            if (dxvgVar != null) {
                ekhx ekhxVarI = dxheVar2.i();
                if (ekhxVarI == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Set set = dxvgVar.a;
                boolean zContainsAll = ekhxVarI.containsAll(set);
                boolean z = false;
                if ((dxviVarS instanceof dxvl) && !fdbq.f(dxheVar2.k(), null)) {
                    z = true;
                }
                if (!zContainsAll) {
                    dxhd dxhdVarH = dxheVar2.h();
                    if (!zContainsAll) {
                        ((dxhb) dxhdVarH).e = ekfv.f(set);
                    }
                    if (z) {
                        dxhb dxhbVar = (dxhb) dxhdVarH;
                        dxhbVar.b = null;
                        dxhbVar.c = null;
                    }
                    dxhe dxheVarA = dxhdVarH.a();
                    arrayList.add(dxheVarA);
                    map3.put(dxviVarS, dxheVarA);
                } else if (z) {
                    z = true;
                    dxhd dxhdVarH2 = dxheVar2.h();
                    if (!zContainsAll) {
                    }
                    if (z) {
                    }
                    dxhe dxheVarA2 = dxhdVarH2.a();
                    arrayList.add(dxheVarA2);
                    map3.put(dxviVarS, dxheVarA2);
                }
            }
        }
        Set setKeySet = map5.keySet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (!map3.containsKey((dxvi) obj2)) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            map4 = map3;
            if (!arrayList.isEmpty()) {
            }
            return new dxfx(map4);
        }
        dxud dxudVar = this.u;
        dxoeVar.a = dxhaVar2;
        dxoeVar.b = map3;
        dxoeVar.c = arrayList;
        dxoeVar.f = 2;
        Object objA = fdin.a(dxudVar.a, new dxuc(dxudVar, arrayList3, dxhaVar2, map5, null), dxoeVar);
        if (objA != fcylVar) {
            objC = objA;
            arrayList2 = arrayList;
            dxhaVar3 = dxhaVar2;
            dxftVar = (dxft) objC;
            if (dxftVar instanceof dxfx) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x015a, code lost:
    
        if (g(r22, r23, r7, r9) == r10) goto L126;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* JADX WARN: Type inference failed for: r21v0, types: [dxoq] */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(List list, Map map, String str, dxft dxftVar, int i, int i2, dxvv dxvvVar, boolean z, evjz evjzVar, dxha dxhaVar, String str2, fcxy fcxyVar) throws Throwable {
        dxok dxokVar;
        boolean z2;
        String str3;
        dxvv dxvvVar2;
        List list2;
        String str4;
        Object obj;
        Object obj2;
        evjz evjzVar2;
        dxft dxftVar2;
        List list3;
        Map map2;
        String str5;
        evfy evfyVar;
        dxha dxhaVar2;
        Object obj3;
        int i3;
        dxvv dxvvVar3;
        dxft dxftVar3;
        String str6;
        List list4;
        final Map map3;
        dxvv dxvvVar4;
        ?? r3;
        dxft dxftVar4;
        dxft dxftVar5;
        String str7 = str;
        dxft dxftVar6 = dxftVar;
        int i4 = i2;
        dxha dxhaVar3 = dxhaVar;
        if (fcxyVar instanceof dxok) {
            dxokVar = (dxok) fcxyVar;
            int i5 = dxokVar.m;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dxokVar.m = i5 - Integer.MIN_VALUE;
            } else {
                dxokVar = new dxok(this, fcxyVar);
            }
        }
        Object objF = dxokVar.k;
        fcyl fcylVar = fcyl.a;
        switch (dxokVar.m) {
            case 0:
                fctl.b(objF);
                if (!dxftVar6.g()) {
                    z2 = z;
                } else {
                    if (dxftVar6.h() || !z) {
                        dxftVar6.getClass();
                        return (dxfo) dxftVar6;
                    }
                    z2 = true;
                }
                if (i == 0 || i != i4 || !fdbq.f(m(dxhaVar3).c(), this.m.b())) {
                    str3 = "Required value was null.";
                    a.o().q("New registration request hash is different from previous successful registration request");
                } else if (str7 == null || fdbq.f(str7, m(dxhaVar3).d())) {
                    if (dxhaVar3.a()) {
                        str3 = "Required value was null.";
                        long epochMilli = this.k.f().toEpochMilli() - ((SharedPreferences) m(dxhaVar3).a.b()).getLong("last_successful_registration_time_ms", 0L);
                        long jMax = Math.max(0L, ((dxgw) this.l).d);
                        if (epochMilli > jMax) {
                            a.o().s("Last registration was more than [%d] ms ago, considering this as new registration", jMax);
                        }
                    }
                    dxokVar.m = 1;
                    break;
                } else {
                    a.o().q("Pseudonymous cookie is different from last successful registration");
                    str3 = "Required value was null.";
                }
                dxpf dxpfVar = this.y;
                dxom dxomVar = new dxom(list);
                dxokVar.a = list;
                dxokVar.b = map;
                dxokVar.c = str7;
                dxokVar.d = dxftVar6;
                dxvvVar2 = dxvvVar;
                dxokVar.e = dxvvVar2;
                dxokVar.f = evjzVar;
                dxokVar.g = dxhaVar3;
                dxokVar.h = str2;
                dxokVar.i = i4;
                dxokVar.j = z2;
                dxokVar.m = 2;
                Object objA = dxpfVar.a(map, dxomVar, dxhaVar3, dxokVar);
                if (objA != fcylVar) {
                    list2 = list;
                    str4 = str2;
                    obj = map;
                    obj2 = objA;
                    evjzVar2 = evjzVar;
                    dxftVar2 = (dxft) obj2;
                    if (dxftVar2 instanceof dxfx) {
                        if (dxftVar2 instanceof dxfo) {
                            return (dxfo) dxftVar2;
                        }
                        throw new fctg();
                    }
                    Map map4 = (Map) ((dxfx) dxftVar2).a;
                    if (z2) {
                        dxnj dxnjVarA = dxnk.a(dxvvVar2);
                        dxokVar.a = null;
                        dxokVar.b = null;
                        dxokVar.c = null;
                        dxokVar.d = null;
                        dxokVar.e = null;
                        dxokVar.f = null;
                        dxokVar.g = null;
                        dxokVar.h = null;
                        dxokVar.m = 3;
                        Bundle bundle = new Bundle();
                        ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(dxnd.a((dxvi) it.next()));
                        }
                        Bundle bundle2 = new Bundle();
                        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new ProtoParsers.InternalDontUse(null, (evuh) it2.next()));
                        }
                        bundle2.putParcelableArrayList("protoparsers", arrayList2);
                        bundle.putParcelable("GNP_ACCOUNTS_TO_REGISTER", bundle2);
                        bundle.putInt("GNP_ACCOUNT_TYPE_GROUP", dxnjVarA.ordinal());
                        bundle.putInt("GNP_REGISTRATION_REASON", evjzVar2.ordinal());
                        bundle.putInt("GNP_FCM_TARGET_TYPE", dxhaVar3.ordinal());
                        Object objB = dxmm.b(this.i, this.h, null, bundle, dxokVar, 10);
                        if (objB != fcylVar) {
                            return objB;
                        }
                    } else {
                        Object objC = dxftVar6.c();
                        if (objC == null) {
                            throw new IllegalStateException(str3);
                        }
                        evfy evfyVar2 = (evfy) objC;
                        dxokVar.a = list2;
                        dxokVar.b = obj;
                        dxokVar.c = str7;
                        dxokVar.d = dxvvVar2;
                        dxokVar.e = evjzVar2;
                        dxokVar.f = dxhaVar3;
                        dxokVar.g = map4;
                        dxokVar.h = evfyVar2;
                        dxokVar.i = i4;
                        dxokVar.m = 4;
                        String str8 = str7;
                        dxha dxhaVar4 = dxhaVar3;
                        ?? r28 = obj;
                        List list5 = list2;
                        objF = f(list5, map4, str8, evfyVar2, dxhaVar4, r28, evjzVar2, str4, dxokVar);
                        list3 = list5;
                        map2 = map4;
                        str5 = str8;
                        evfyVar = evfyVar2;
                        dxhaVar2 = dxhaVar4;
                        if (objF != fcylVar) {
                            obj3 = r28;
                            i3 = i4;
                            dxvvVar3 = dxvvVar2;
                            dxftVar3 = (dxft) objF;
                            if (dxftVar3.g()) {
                                if (dxhaVar2.a()) {
                                    evhj evhjVar = evfyVar.d;
                                    if (evhjVar == null) {
                                        evhjVar = evhj.a;
                                    }
                                    evff evffVar = evhjVar.d;
                                    if (evffVar == null) {
                                        evffVar = evff.a;
                                    }
                                    str6 = (evffVar.b == 1 ? (evfs) evffVar.c : evfs.a).c;
                                } else {
                                    str6 = null;
                                }
                                Object objC2 = dxftVar3.c();
                                if (objC2 == null) {
                                    throw new IllegalStateException(str3);
                                }
                                dxnj dxnjVarA2 = dxnk.a(dxvvVar3);
                                dxokVar.a = list3;
                                dxokVar.b = obj3;
                                dxokVar.c = dxvvVar3;
                                dxokVar.d = map2;
                                dxokVar.e = null;
                                dxokVar.f = null;
                                dxokVar.g = null;
                                dxokVar.h = null;
                                dxokVar.m = 6;
                                Map map5 = map2;
                                List list6 = list3;
                                objF = this.g.a(list6, map5, (dxnq) objC2, str5, i3, dxnjVarA2, dxhaVar2, evjzVar2, str6, dxokVar);
                                list4 = list6;
                                map3 = map5;
                                if (objF != fcylVar) {
                                    dxvvVar4 = dxvvVar3;
                                    r3 = obj3;
                                    dxftVar5 = (dxft) objF;
                                    dxft dxftVarC = dxfv.c(dxftVar5, new fdap() { // from class: dxoc
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj4) {
                                            eksp ekspVar = dxoq.a;
                                            ((Map) obj4).getClass();
                                            return fctx.a;
                                        }
                                    });
                                    if (dxftVar5.i()) {
                                        if (fbdf.b()) {
                                            dxft dxftVarC2 = dxfv.c(dxftVar5, new fdap() { // from class: dxod
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj4) {
                                                    Map map6 = (Map) obj4;
                                                    eksp ekspVar = dxoq.a;
                                                    map6.getClass();
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map6.size()));
                                                    for (Map.Entry entry : map6.entrySet()) {
                                                        Map map7 = map3;
                                                        linkedHashMap.put((dxhe) fcwa.e(map7, entry.getKey()), entry.getValue());
                                                    }
                                                    return linkedHashMap;
                                                }
                                            });
                                            ArrayList arrayList3 = new ArrayList(fcva.p(list4, 10));
                                            Iterator it3 = list4.iterator();
                                            while (it3.hasNext()) {
                                                arrayList3.add((dxhe) fcwa.e(map3, (dxvi) it3.next()));
                                            }
                                            this.q.a(dxftVarC2, fcva.av(arrayList3));
                                            return dxftVarC;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        for (Map.Entry entry : r3.entrySet()) {
                                            if (((ekgp) dxvvVar4.a()).keySet().contains((dxvi) entry.getKey())) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        this.q.b(linkedHashMap, dxftVarC);
                                    }
                                    return dxftVarC;
                                }
                            } else {
                                dxpf dxpfVar2 = this.y;
                                dxol dxolVar = new dxol(list3);
                                dxokVar.a = dxftVar3;
                                dxokVar.b = null;
                                dxokVar.c = null;
                                dxokVar.d = null;
                                dxokVar.e = null;
                                dxokVar.f = null;
                                dxokVar.g = null;
                                dxokVar.h = null;
                                dxokVar.m = 5;
                                if (dxpfVar2.a(map2, dxolVar, dxhaVar2, dxokVar) != fcylVar) {
                                    dxftVar4 = dxftVar3;
                                    dxftVar4.getClass();
                                    return (dxfo) dxftVar4;
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(objF);
                return new dxfx(fctx.a);
            case 2:
                boolean z3 = dxokVar.j;
                int i6 = dxokVar.i;
                String str9 = (String) dxokVar.h;
                dxha dxhaVar5 = (dxha) dxokVar.g;
                evjzVar2 = (evjz) dxokVar.f;
                dxvv dxvvVar5 = (dxvv) dxokVar.e;
                dxft dxftVar7 = (dxft) dxokVar.d;
                String str10 = (String) dxokVar.c;
                obj = dxokVar.b;
                list2 = (List) dxokVar.a;
                fctl.b(objF);
                dxhaVar3 = dxhaVar5;
                dxftVar6 = dxftVar7;
                str3 = "Required value was null.";
                dxvvVar2 = dxvvVar5;
                i4 = i6;
                obj2 = objF;
                z2 = z3;
                str4 = str9;
                str7 = str10;
                dxftVar2 = (dxft) obj2;
                if (dxftVar2 instanceof dxfx) {
                }
                break;
            case 3:
                fctl.b(objF);
                return objF;
            case 4:
                i3 = dxokVar.i;
                evfyVar = (evfy) dxokVar.h;
                map2 = (Map) dxokVar.g;
                dxhaVar2 = (dxha) dxokVar.f;
                evjzVar2 = (evjz) dxokVar.e;
                dxvvVar3 = (dxvv) dxokVar.d;
                str5 = (String) dxokVar.c;
                obj3 = dxokVar.b;
                list3 = (List) dxokVar.a;
                fctl.b(objF);
                str3 = "Required value was null.";
                dxftVar3 = (dxft) objF;
                if (dxftVar3.g()) {
                }
                return fcylVar;
            case 5:
                dxftVar4 = (dxft) dxokVar.a;
                fctl.b(objF);
                dxftVar4.getClass();
                return (dxfo) dxftVar4;
            case 6:
                map3 = (Map) dxokVar.d;
                dxvvVar4 = (dxvv) dxokVar.c;
                Object obj4 = dxokVar.b;
                list4 = (List) dxokVar.a;
                fctl.b(objF);
                r3 = obj4;
                dxftVar5 = (dxft) objF;
                dxft dxftVarC3 = dxfv.c(dxftVar5, new fdap() { // from class: dxoc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj42) {
                        eksp ekspVar = dxoq.a;
                        ((Map) obj42).getClass();
                        return fctx.a;
                    }
                });
                if (dxftVar5.i()) {
                }
                return dxftVarC3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [dxni] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List list, Map map, String str, evfy evfyVar, dxha dxhaVar, Map map2, evjz evjzVar, String str2, fcxy fcxyVar) throws Throwable {
        dxon dxonVar;
        evjz evjzVar2;
        String str3;
        String str4;
        dxha dxhaVar2;
        Object obj;
        Object obj2;
        Object obj3;
        Object objB;
        Object obj4;
        String str5;
        Object obj5;
        dxft dxftVar;
        if (fcxyVar instanceof dxon) {
            dxonVar = (dxon) fcxyVar;
            int i = dxonVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxonVar.f = i - Integer.MIN_VALUE;
            } else {
                dxonVar = new dxon(this, fcxyVar);
            }
        }
        dxon dxonVar2 = dxonVar;
        Object objB2 = dxonVar2.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dxonVar2.f;
        if (i2 == 0) {
            fctl.b(objB2);
            dxni dxniVar = this.g;
            dxonVar2.a = list;
            dxonVar2.b = map;
            dxonVar2.g = str;
            dxonVar2.h = dxhaVar;
            dxonVar2.c = map2;
            evjzVar2 = evjzVar;
            dxonVar2.i = evjzVar2;
            str3 = str2;
            dxonVar2.j = str3;
            dxonVar2.f = 1;
            objB2 = dxniVar.b(list, map, str, evfyVar, dxonVar2);
            if (objB2 != fcylVar) {
                str4 = str;
                dxhaVar2 = dxhaVar;
                obj = map2;
                obj2 = list;
                obj3 = map;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB2);
                return objB2;
            }
            str5 = dxonVar2.g;
            obj5 = dxonVar2.b;
            obj4 = dxonVar2.a;
            fctl.b(objB2);
            dxftVar = (dxft) objB2;
            if (dxftVar instanceof dxfx) {
                ((eksl) ((eksl) a.j()).g(dxftVar.f())).q("Failed to recreate registration request after token was reset.");
                dxftVar.getClass();
                return (dxfo) dxftVar;
            }
            ?? r6 = this.g;
            evfy evfyVar2 = (evfy) ((dxfx) dxftVar).a;
            dxonVar2.a = null;
            dxonVar2.b = null;
            dxonVar2.g = null;
            dxonVar2.f = 3;
            objB = r6.b(obj4, obj5, str5, evfyVar2, dxonVar2);
            return objB == fcylVar ? fcylVar : objB;
        }
        String str6 = dxonVar2.j;
        evjz evjzVar3 = dxonVar2.i;
        obj = dxonVar2.c;
        dxhaVar2 = dxonVar2.h;
        str4 = dxonVar2.g;
        obj3 = dxonVar2.b;
        obj2 = dxonVar2.a;
        fctl.b(objB2);
        str3 = str6;
        evjzVar2 = evjzVar3;
        objB = (dxft) objB2;
        if (objB instanceof dxqo) {
            if (dxhaVar2.a()) {
                this.n.a();
            }
            if (dxhaVar2.b()) {
                this.e.c();
            }
            ((eksl) a.h()).q("Conflict detected and tokens were reset, recreating request and trying to register again.");
            dxpk dxpkVar = this.d;
            dxonVar2.a = obj2;
            dxonVar2.b = obj3;
            dxonVar2.g = str4;
            dxonVar2.h = null;
            dxonVar2.c = null;
            dxonVar2.i = null;
            dxonVar2.j = null;
            dxonVar2.f = 2;
            ?? r18 = obj2;
            objB2 = fdin.a(dxpkVar.k, new dxpi(dxpkVar, dxhaVar2, r18, evjzVar2, str3, obj, null), dxonVar2);
            obj4 = r18;
            if (objB2 != fcylVar) {
                str5 = str4;
                obj5 = obj3;
                dxftVar = (dxft) objB2;
                if (dxftVar instanceof dxfx) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, Map map, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxoo dxooVar;
        if (fcxyVar instanceof dxoo) {
            dxooVar = (dxoo) fcxyVar;
            int i = dxooVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxooVar.c = i - Integer.MIN_VALUE;
            } else {
                dxooVar = new dxoo(this, fcxyVar);
            }
        }
        Object obj = dxooVar.a;
        int i2 = dxooVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (dxhaVar.a()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
                for (Object obj2 : list) {
                    linkedHashMap.put(obj2, new dxfx(fctx.a));
                }
                Set setE = fcwm.e(map.keySet(), fcva.av(list));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(setE, 10)), 16));
                for (Object obj3 : setE) {
                    linkedHashMap2.put(obj3, new dxfx(fctx.a));
                }
            }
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0021 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r12 == r0) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [dxoq] */
    /* JADX WARN: Type inference failed for: r8v0, types: [fdjx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fdjx fdjxVar, evjz evjzVar, boolean z, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxoj dxojVar;
        evjz evjzVar2;
        int i;
        fdjx fdjxVar2;
        feav feavVar;
        if (fcxyVar instanceof dxoj) {
            dxojVar = (dxoj) fcxyVar;
            int i2 = dxojVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dxojVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dxojVar = new dxoj(this, fcxyVar);
            }
        }
        dxoj dxojVar2 = dxojVar;
        Object objK = dxojVar2.c;
        fcyl fcylVar = fcyl.a;
        int i3 = dxojVar2.e;
        try {
            if (i3 == 0) {
                fctl.b(objK);
                feav feavVar2 = this.t;
                dxojVar2.a = fdjxVar;
                dxojVar2.f = evjzVar;
                dxojVar2.g = dxhaVar;
                dxojVar2.h = (feaz) feavVar2;
                dxojVar2.b = z;
                dxojVar2.e = 1;
                if (feavVar2.b(dxojVar2) != fcylVar) {
                    evjzVar2 = evjzVar;
                    i = 2;
                    fdjxVar2 = fdjxVar;
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feav feavVar3 = (feav) dxojVar2.a;
                fctl.b(objK);
                fdjxVar = feavVar3;
                fdjxVar.d();
                return objK;
            }
            z = dxojVar2.b;
            feaz feazVar = dxojVar2.h;
            dxhaVar = dxojVar2.g;
            evjz evjzVar3 = dxojVar2.f;
            fdjx fdjxVar3 = (fdjx) dxojVar2.a;
            fctl.b(objK);
            evjzVar2 = evjzVar3;
            i = 2;
            fdjxVar2 = fdjxVar3;
            feavVar = feazVar;
            boolean z2 = z;
            dxha dxhaVar2 = dxhaVar;
            dxojVar2.a = feavVar;
            dxojVar2.f = null;
            dxojVar2.g = null;
            dxojVar2.h = null;
            dxojVar2.e = i;
            objK = k(fdjxVar2, evjzVar2, z2, dxhaVar2, dxojVar2);
            fdjxVar = feavVar;
        } catch (Throwable th) {
            fdjxVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fdjx fdjxVar, evjz evjzVar, List list, Map map, boolean z, dxha dxhaVar, dxvv dxvvVar, fcxy fcxyVar) throws Throwable {
        dxoi dxoiVar;
        evjz evjzVar2;
        List list2;
        Map map2;
        dxha dxhaVar2;
        dxvv dxvvVar2;
        boolean z2;
        String str;
        int i;
        Map map3;
        dxha dxhaVar3;
        evjz evjzVar3;
        dxvv dxvvVar3;
        String str2;
        List list3;
        boolean z3;
        dxnj dxnjVarA;
        if (fcxyVar instanceof dxoi) {
            dxoiVar = (dxoi) fcxyVar;
            int i2 = dxoiVar.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dxoiVar.k = i2 - Integer.MIN_VALUE;
            } else {
                dxoiVar = new dxoi(this, fcxyVar);
            }
        }
        dxoi dxoiVar2 = dxoiVar;
        Object objA = dxoiVar2.i;
        Object obj = fcyl.a;
        int i3 = dxoiVar2.k;
        if (i3 == 0) {
            fctl.b(objA);
            dxpn dxpnVar = this.j;
            dxnj dxnjVarA2 = dxnk.a(dxvvVar);
            dxoiVar2.a = fdjxVar;
            evjzVar2 = evjzVar;
            dxoiVar2.b = evjzVar2;
            list2 = list;
            dxoiVar2.c = list2;
            map2 = map;
            dxoiVar2.d = map2;
            dxhaVar2 = dxhaVar;
            dxoiVar2.e = dxhaVar2;
            dxvvVar2 = dxvvVar;
            dxoiVar2.f = dxvvVar2;
            dxoiVar2.l = null;
            z2 = z;
            dxoiVar2.g = z2;
            dxoiVar2.k = 1;
            objA = dxpnVar.a(dxnjVarA2, dxoiVar2);
            if (objA != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return objA;
            }
            int i4 = dxoiVar2.h;
            boolean z4 = dxoiVar2.g;
            String str3 = dxoiVar2.l;
            String str4 = (String) dxoiVar2.f;
            dxvv dxvvVar4 = (dxvv) dxoiVar2.e;
            dxha dxhaVar4 = (dxha) dxoiVar2.d;
            Map map4 = (Map) dxoiVar2.c;
            List list4 = (List) dxoiVar2.b;
            evjz evjzVar4 = (evjz) dxoiVar2.a;
            fctl.b(objA);
            str = str4;
            dxvvVar3 = dxvvVar4;
            z3 = z4;
            list3 = list4;
            str2 = str3;
            i = i4;
            map3 = map4;
            dxhaVar3 = dxhaVar4;
            evjzVar3 = evjzVar4;
            dxft dxftVar = (dxft) objA;
            int iA = dxpq.a((evfy) dxftVar.c(), list3, map3);
            dxoiVar2.a = null;
            dxoiVar2.b = null;
            dxoiVar2.c = null;
            dxoiVar2.d = null;
            dxoiVar2.e = null;
            dxoiVar2.f = null;
            dxoiVar2.l = null;
            dxoiVar2.k = 3;
            Object objE = e(list3, map3, str, dxftVar, i, iA, dxvvVar3, z3, evjzVar3, dxhaVar3, str2, dxoiVar2);
            return objE != obj ? obj : objE;
        }
        boolean z5 = dxoiVar2.g;
        dxvv dxvvVar5 = (dxvv) dxoiVar2.f;
        dxha dxhaVar5 = (dxha) dxoiVar2.e;
        Map map5 = (Map) dxoiVar2.d;
        List list5 = (List) dxoiVar2.c;
        evjz evjzVar5 = (evjz) dxoiVar2.b;
        fctl.b(objA);
        dxhaVar2 = dxhaVar5;
        evjzVar2 = evjzVar5;
        map2 = map5;
        list2 = list5;
        z2 = z5;
        dxvvVar2 = dxvvVar5;
        dxft dxftVar2 = (dxft) objA;
        if (dxftVar2.g()) {
            dxftVar2.getClass();
            return (dxfo) dxftVar2;
        }
        String str5 = (String) dxftVar2.c();
        int i5 = 0;
        int i6 = ((SharedPreferences) m(dxhaVar2).a.b()).getInt("last_successful_registration_request_hash_code", 0);
        if (i6 != 0) {
            if ((dxnk.a(dxvvVar2) != dxnj.a && dxnk.a(dxvvVar2) != m(dxhaVar2).a()) || (!dxhaVar2.a() && m(dxhaVar2).a() == (dxnjVarA = dxnk.a(dxvvVar2)) && dxnjVarA == dxnj.c && !fdbq.f(str5, m(dxhaVar2).d()))) {
                if (dxhaVar2.b()) {
                    this.e.c();
                }
                if (dxhaVar2.a()) {
                    dxmz dxmzVar = this.n;
                    dxft dxfxVar = !fdbq.f(dxmzVar.b(), ((SharedPreferences) this.w.a.b()).getString("last_successful_fcm_registration_token", null)) ? new dxfx(fctx.a) : dxmzVar.a();
                    if ((dxfxVar instanceof dxnb) && !((dxnb) dxfxVar).a) {
                        return dxfxVar;
                    }
                }
            }
            i5 = i6;
        }
        String strB = m(dxhaVar2).b();
        dxpk dxpkVar = this.d;
        dxoiVar2.a = evjzVar2;
        dxoiVar2.b = list2;
        dxoiVar2.c = map2;
        dxoiVar2.d = dxhaVar2;
        dxoiVar2.e = dxvvVar2;
        dxoiVar2.f = str5;
        dxoiVar2.l = strB;
        dxoiVar2.g = z2;
        dxoiVar2.h = i5;
        dxoiVar2.k = 2;
        Map map6 = map2;
        dxha dxhaVar6 = dxhaVar2;
        Object objA2 = fdin.a(dxpkVar.k, new dxpi(dxpkVar, dxhaVar6, list2, evjzVar2, strB, map6, null), dxoiVar2);
        if (objA2 != obj) {
            str = str5;
            objA = objA2;
            i = i6;
            map3 = map6;
            dxhaVar3 = dxhaVar6;
            evjzVar3 = evjzVar2;
            dxvvVar3 = dxvvVar2;
            str2 = strB;
            list3 = list2;
            z3 = z2;
            dxft dxftVar3 = (dxft) objA;
            int iA2 = dxpq.a((evfy) dxftVar3.c(), list3, map3);
            dxoiVar2.a = null;
            dxoiVar2.b = null;
            dxoiVar2.c = null;
            dxoiVar2.d = null;
            dxoiVar2.e = null;
            dxoiVar2.f = null;
            dxoiVar2.l = null;
            dxoiVar2.k = 3;
            Object objE2 = e(list3, map3, str, dxftVar3, i, iA2, dxvvVar3, z3, evjzVar3, dxhaVar3, str2, dxoiVar2);
            if (objE2 != obj) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [dxoq] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fdjx fdjxVar, evjz evjzVar, boolean z, dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxoh dxohVar;
        boolean z2;
        dxvv dxvvVar;
        evjz evjzVar2;
        Object obj;
        fdjx fdjxVar2;
        dxft dxftVar;
        Map map;
        dxoq dxoqVar;
        dxft dxftVar2;
        if (fcxyVar instanceof dxoh) {
            dxohVar = (dxoh) fcxyVar;
            int i = dxohVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxohVar.g = i - Integer.MIN_VALUE;
            } else {
                dxohVar = new dxoh(this, fcxyVar);
            }
        }
        dxoh dxohVar2 = dxohVar;
        Object objA = dxohVar2.e;
        fcyl fcylVar = fcyl.a;
        int i2 = dxohVar2.g;
        if (i2 == 0) {
            fctl.b(objA);
            if (!dxhaVar.b() && !((Boolean) this.r.b()).booleanValue() && !((Boolean) this.s.b()).booleanValue()) {
                ((eksl) a.j()).q("Non fetch registrations shouldn't be made for non-push-flow clients.");
                return new dxfx(fctx.a);
            }
            if (evjzVar == evjz.REGISTRATION_REASON_UNSPECIFIED) {
                return new dxfp("Registration reason is unspecified.", 22);
            }
            if (new evsz(fbdf.a.get().a().c, dxln.a).contains(evjzVar)) {
                ((eksl) a.j()).t("Registration is disabled for %s.", evjzVar);
                l(this, evjzVar, dxhaVar, "DISABLED");
                Objects.toString(evjzVar);
                return new dxfp("Registration is disabled for registration reason ".concat(String.valueOf(evjzVar)), 23);
            }
            l(this, evjzVar, dxhaVar, "SUCCESS");
            dxvw dxvwVarA = dxpr.a(this.c, this.b, dxhaVar, this.r);
            dxohVar2.a = fdjxVar;
            dxohVar2.h = evjzVar;
            dxohVar2.i = dxhaVar;
            dxohVar2.d = z;
            dxohVar2.g = 1;
            objA = dxvwVarA.a(dxohVar2);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) dxohVar2.a;
                fctl.b(objA);
                dxoqVar = this;
                dxftVar2 = (dxft) objA;
                if (dxftVar2 instanceof dxfo) {
                    if (fbdf.b()) {
                        dxoqVar.q.a(dxftVar2, fcva.av(map.values()));
                        return dxftVar2;
                    }
                    dxoqVar.q.b(map, dxftVar2);
                }
                return dxftVar2;
            }
            boolean z3 = dxohVar2.d;
            obj = dxohVar2.c;
            ?? r13 = dxohVar2.b;
            dxhaVar = dxohVar2.i;
            evjzVar2 = dxohVar2.h;
            fdjxVar2 = (fdjx) dxohVar2.a;
            fctl.b(objA);
            z2 = z3;
            dxvvVar = r13;
            dxha dxhaVar2 = dxhaVar;
            dxftVar = (dxft) objA;
            if (dxftVar instanceof dxfx) {
                if (!(dxftVar instanceof dxfo)) {
                    throw new fctg();
                }
                dxfo dxfoVar = (dxfo) dxftVar;
                ((eksl) ((eksl) a.j()).g(dxfoVar.a())).q("Failed creating GNP accounts.");
                if (dxfoVar.a() instanceof SQLiteConstraintException) {
                    dxtx dxtxVar = this.p;
                    Context context = this.o;
                    ejxr ejxrVar = dxtxVar.y;
                    dxha dxhaVar3 = dxha.c;
                    ((ecoe) ejxrVar.get()).a(context.getPackageName(), dxhaVar2 == dxhaVar3 ? "IN_APP_FETCH" : "PUSH");
                }
                return dxfoVar;
            }
            Map map2 = (Map) ((dxfx) dxftVar).a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (((ekgp) dxvvVar.a()).keySet().contains((dxvi) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            dxohVar2.a = linkedHashMap;
            dxohVar2.h = null;
            dxohVar2.i = null;
            dxohVar2.b = null;
            dxohVar2.c = null;
            dxohVar2.g = 3;
            evjz evjzVar3 = evjzVar2;
            ?? r1 = this;
            objA = r1.j(fdjxVar2, evjzVar3, obj, map2, z2, dxhaVar2, dxvvVar, dxohVar2);
            if (objA != fcylVar) {
                map = linkedHashMap;
                dxoqVar = r1;
                dxftVar2 = (dxft) objA;
                if (dxftVar2 instanceof dxfo) {
                }
                return dxftVar2;
            }
            return fcylVar;
        }
        z = dxohVar2.d;
        dxhaVar = dxohVar2.i;
        evjzVar = dxohVar2.h;
        fdjxVar = (fdjx) dxohVar2.a;
        fctl.b(objA);
        dxvv dxvvVar2 = (dxvv) objA;
        Map mapA = dxvvVar2.a();
        List listAo = fcva.ao(((ekgp) mapA).keySet());
        dxohVar2.a = fdjxVar;
        dxohVar2.h = evjzVar;
        dxohVar2.i = dxhaVar;
        dxohVar2.b = dxvvVar2;
        dxohVar2.c = listAo;
        dxohVar2.d = z;
        dxohVar2.g = 2;
        Object objD = d(mapA, dxhaVar, dxohVar2);
        if (objD != fcylVar) {
            z2 = z;
            dxvvVar = dxvvVar2;
            objA = objD;
            evjzVar2 = evjzVar;
            obj = listAo;
            fdjxVar2 = fdjxVar;
            dxha dxhaVar22 = dxhaVar;
            dxftVar = (dxft) objA;
            if (dxftVar instanceof dxfx) {
            }
        }
        return fcylVar;
    }
}
