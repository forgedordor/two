package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chly extends fcyz implements fdat {
    int a;
    final /* synthetic */ ekgb b;
    final /* synthetic */ chlz c;
    final /* synthetic */ ajlh d;
    final /* synthetic */ Map e;
    Object f;
    Object g;
    Object h;
    Object i;
    Object j;
    private /* synthetic */ Object k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chly(fcxy fcxyVar, ekgb ekgbVar, chlz chlzVar, ajlh ajlhVar, Map map) {
        super(2, fcxyVar);
        this.b = ekgbVar;
        this.c = chlzVar;
        this.d = ajlhVar;
        this.e = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chly) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r2v28. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0114, code lost:
    
        if (r1 != r6) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x019c, code lost:
    
        if (r0 != r6) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x020f, code lost:
    
        if (r4 != r6) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0278 A[EDGE_INSN: B:153:0x0278->B:105:0x0278 BREAK  A[LOOP:2: B:122:0x02db->B:154:?]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e3  */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x019c -> B:58:0x019e). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        aoer aoerVarG;
        Object objA;
        chnc chncVarB;
        Object objC;
        Iterator it;
        aoer aoerVar;
        ArrayList arrayList;
        chnc chncVar;
        Optional optional;
        Object objA2;
        Optional optional2;
        List list;
        aoer aoerVar2;
        chpr chprVar;
        String strO;
        Object objB;
        ajna ajnaVarE;
        boolean z;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        int i2 = 3;
        if (i == 0) {
            fctl.b(obj);
            long size = this.b.size();
            chlz chlzVar = this.c;
            if (size > ((Number) chlzVar.f.b()).longValue()) {
                return new chps(chpr.o, null);
            }
            ajlh ajlhVar = this.d;
            if (ajlhVar.g() == null) {
                return new chps(chpr.d, null);
            }
            aoerVarG = ajlhVar.g();
            if (aoerVarG == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (ajlhVar.d() != ajli.NONE) {
                return new chps(chpr.m, null);
            }
            chna chnaVar = (chna) chlzVar.e.b();
            this.k = aoerVarG;
            this.a = 1;
            objA = chnaVar.a(this);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            aoer aoerVar3 = (aoer) this.k;
            fctl.b(obj);
            aoerVarG = aoerVar3;
            objA = obj;
        } else {
            if (i == 2) {
                chncVarB = (chnc) this.f;
                aoer aoerVar4 = (aoer) this.k;
                fctl.b(obj);
                aoerVarG = aoerVar4;
                objC = obj;
                Optional optional3 = (Optional) objC;
                optional3.getClass();
                if (!optional3.isEmpty()) {
                    aofd aofdVar = (aofd) optional3.get();
                    if (aofdVar.b().isPresent() || aofdVar.c().isPresent()) {
                        ekgb ekgbVar = this.b;
                        ArrayList arrayList2 = new ArrayList();
                        it = ekgbVar.iterator();
                        aoerVar = aoerVarG;
                        arrayList = arrayList2;
                        chncVar = chncVarB;
                        optional = optional3;
                        if (it.hasNext()) {
                        }
                        return fcylVar;
                    }
                }
                return new chps(chpr.k, null);
            }
            if (i == 3) {
                Object obj2 = this.j;
                ?? r1 = this.i;
                ?? r2 = (Collection) this.h;
                chnc chncVar2 = (chnc) this.g;
                aoer aoerVar5 = (aoer) this.f;
                Optional optional4 = (Optional) this.k;
                fctl.b(obj);
                Object obj3 = obj2;
                arrayList = r2;
                chncVar = chncVar2;
                aoerVar = aoerVar5;
                Optional optional5 = optional4;
                Object objB2 = obj;
                it = r1;
                if (((Boolean) objB2).booleanValue()) {
                    arrayList.add(obj3);
                }
                optional = optional5;
                i2 = 3;
                if (it.hasNext()) {
                    Optional optional6 = optional;
                    ArrayList arrayList3 = arrayList;
                    if (arrayList3.isEmpty()) {
                        return new chps(chpr.j, null);
                    }
                    chlx chlxVar = chlz.a;
                    this.k = optional6;
                    this.f = aoerVar;
                    this.g = arrayList3;
                    this.h = null;
                    this.i = null;
                    this.j = null;
                    this.a = 4;
                    objA2 = chlxVar.a(aoerVar, this);
                    if (objA2 != fcylVar) {
                        optional2 = optional6;
                        list = arrayList3;
                        aoerVar2 = aoerVar;
                        chprVar = (chpr) objA2;
                        if (chprVar == chpr.b) {
                        }
                    }
                } else {
                    Object next = it.next();
                    ResolvedRecipient resolvedRecipient = (ResolvedRecipient) next;
                    antr antrVarK = resolvedRecipient.k();
                    SelfIdentityId selfIdentityIdH = aoerVar.h();
                    Map map = this.e;
                    anyy anyyVar = map != null ? (anyy) map.get(resolvedRecipient.F()) : null;
                    evvp evvpVarA = ((aofd) optional.get()).a();
                    this.k = optional;
                    this.f = aoerVar;
                    this.g = chncVar;
                    this.h = arrayList;
                    this.i = it;
                    this.j = next;
                    this.a = i2;
                    optional5 = optional;
                    obj3 = next;
                    objB2 = antrVarK.b(selfIdentityIdH, chncVar, anyyVar, evvpVarA, this);
                }
                return fcylVar;
            }
            if (i != 4) {
                strO = (String) this.h;
                list = (List) this.g;
                aoerVar2 = (aoer) this.f;
                optional2 = (Optional) this.k;
                fctl.b(obj);
                objB = obj;
                aoer aoerVar6 = aoerVar2;
                chmc chmcVar = (chmc) objB;
                chnf chnfVar = (chnf) DesugarCollections.unmodifiableMap(chmcVar.e).get(strO);
                String str = chnfVar != null ? chnfVar.c : null;
                if (str == null || str.length() == 0) {
                    return new chps(chpr.g, null);
                }
                String str2 = chmcVar.c;
                str2.getClass();
                if (str2.length() == 0) {
                    return new chps(chpr.i, null);
                }
                ekgb ekgbVar2 = this.b;
                if (ekgbVar2.size() <= 1) {
                    ajna ajnaVarE2 = this.d.e();
                    if (!ajnaVarE2.g) {
                        return new chps(chpr.q, null);
                    }
                    if (!ajnaVarE2.h) {
                        return new chps(chpr.p, null);
                    }
                }
                ajlh ajlhVar2 = this.d;
                if (ekgbVar2.size() <= 1) {
                    z = false;
                } else {
                    ajlhVar2.f();
                    if (ekgbVar2.size() != list.size()) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : ekgbVar2) {
                            ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) obj4;
                            ArrayList arrayList5 = new ArrayList(fcva.p(list, 10));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                arrayList5.add(((ResolvedRecipient) it2.next()).F());
                            }
                            if (!arrayList5.contains(resolvedRecipient2.F())) {
                                arrayList4.add(obj4);
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            ajnaVarE = ajlhVar2.e();
                            if (!ajnaVarE.g && ajnaVarE.h) {
                                z = true;
                            }
                        } else {
                            Iterator it3 = arrayList4.iterator();
                            while (it3.hasNext()) {
                                if (((ResolvedRecipient) it3.next()).k().e(aoerVar6.h()) != 5) {
                                    break;
                                }
                            }
                            ajnaVarE = ajlhVar2.e();
                            if (!ajnaVarE.g) {
                                z = false;
                            }
                        }
                    }
                }
                if (z || list.size() <= ((Number) this.c.d.b()).longValue()) {
                    return new chps(chpr.b, new chpt(ajlhVar2.f(), list, aoerVar6, str, str2, (aofd) optional2.get(), ((aofd) optional2.get()).a(), z));
                }
                return new chps(chpr.l, null);
            }
            List list2 = (List) this.g;
            aoer aoerVar7 = (aoer) this.f;
            Optional optional7 = (Optional) this.k;
            fctl.b(obj);
            optional2 = optional7;
            aoerVar2 = aoerVar7;
            list = list2;
            objA2 = obj;
            chprVar = (chpr) objA2;
            if (chprVar == chpr.b) {
                return new chps(chprVar, null);
            }
            alqm alqmVar = (alqm) fdct.b(aoerVar2.o());
            strO = alqmVar != null ? alqmVar.o() : null;
            if (strO == null) {
                throw new IllegalStateException("Required value was null.");
            }
            chmd chmdVar = (chmd) this.c.b.b();
            this.k = optional2;
            this.f = aoerVar2;
            this.g = list;
            this.h = strO;
            this.a = 5;
            objB = chmdVar.b(this);
        }
        chncVarB = chnc.b(((chmw) objA).c);
        if (chncVarB == null) {
            chncVarB = chnc.SHARE_TO_UNKNOWN;
        }
        chncVarB.getClass();
        if (chncVarB == chnc.SHARE_TO_NO_ONE) {
            return new chps(chpr.n, null);
        }
        eiju eijuVarA = aoerVarG.A(3, Optional.of(this.c.c));
        this.k = aoerVarG;
        this.f = chncVarB;
        this.a = 2;
        objC = fdxs.c(eijuVarA, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        chly chlyVar = new chly(fcxyVar, this.b, this.c, this.d, this.e);
        chlyVar.k = obj;
        return chlyVar;
    }
}
