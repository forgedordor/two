package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxnz implements dxni {
    private static final eksp d = eksp.c("GnpSdk");
    public final dxqr a;
    public final diep b;
    public final fcsu c;
    private final fcyh e;
    private final fcyh f;
    private final dxtx g;
    private final Context h;
    private final dxsc i;
    private final dxpd j;
    private final dxpd k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxnz(dxqr dxqrVar, dxsc dxscVar, dxpd dxpdVar, dxpd dxpdVar2, fcyh fcyhVar, fcyh fcyhVar2, dxtx dxtxVar, Context context, diep diepVar, fcsu fcsuVar) {
        dxqrVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        dxtxVar.getClass();
        context.getClass();
        diepVar.getClass();
        fcsuVar.getClass();
        this.a = dxqrVar;
        this.i = dxscVar;
        this.j = dxpdVar;
        this.k = dxpdVar2;
        this.e = fcyhVar;
        this.f = fcyhVar2;
        this.g = dxtxVar;
        this.h = context;
        this.b = diepVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean f(List list, dxhe dxheVar) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (fdbq.f(((evfx) it.next()).h, String.valueOf(dxheVar.e()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxni
    public final Object a(List list, Map map, dxnq dxnqVar, String str, int i, dxnj dxnjVar, dxha dxhaVar, evjz evjzVar, String str2, fcxy fcxyVar) {
        return fdin.a(this.f, new dxnv(this, list, map, dxnqVar, dxhaVar, evjzVar, i, dxnjVar, str, str2, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxni
    public final Object b(List list, Map map, String str, evfy evfyVar, fcxy fcxyVar) {
        return fdin.a(this.e, new dxnx(list, this, str, evfyVar, map, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r22v5. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x05a5, code lost:
    
        if (defpackage.fctx.a != r8) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01c9, code lost:
    
        ((defpackage.eksl) defpackage.dxnz.d.i()).q("Couldn't find registration result id match.");
        r29.g.d(r29.h.getPackageName(), "MISSING_ID");
        r4 = new defpackage.dxfp(new java.lang.IllegalArgumentException("Couldn't find registration result id match."), 27);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r29v0, types: [dxnz] */
    /* JADX WARN: Type inference failed for: r2v19, types: [dxft] */
    /* JADX WARN: Type inference failed for: r2v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v84 */
    /* JADX WARN: Type inference failed for: r6v85, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v89 */
    /* JADX WARN: Type inference failed for: r7v35, types: [dxps] */
    /* JADX WARN: Type inference failed for: r7v39, types: [dxpt] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, Map map, dxnq dxnqVar, dxha dxhaVar, long j, evjz evjzVar, fcxy fcxyVar) {
        dxnw dxnwVar;
        dxft dxfpVar;
        evgg evggVar;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        ArrayList arrayList2;
        Object dxfxVar;
        evjz evjzVar2;
        fcyl fcylVar;
        StringBuilder sb;
        Object obj;
        ArrayList arrayList3;
        dxha dxhaVar2;
        LinkedHashSet linkedHashSet2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        evfy evfyVar;
        ArrayList arrayList4;
        LinkedHashSet linkedHashSet3;
        dxhe dxheVarA;
        ArrayList arrayList5;
        evjz evjzVar3;
        dxha dxhaVar3;
        Object obj2;
        LinkedHashSet linkedHashSet4;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList6;
        dxha dxhaVar4;
        ?? r6;
        LinkedHashSet linkedHashSet5;
        LinkedHashMap linkedHashMap3;
        ArrayList arrayList7;
        dxnq dxnqVar2 = dxnqVar;
        if (fcxyVar instanceof dxnw) {
            dxnwVar = (dxnw) fcxyVar;
            int i = dxnwVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxnwVar.h = i - Integer.MIN_VALUE;
            } else {
                dxnwVar = new dxnw(this, fcxyVar);
            }
        }
        Object obj3 = dxnwVar.f;
        fcyl fcylVar2 = fcyl.a;
        int i2 = dxnwVar.h;
        if (i2 == 0) {
            fctl.b(obj3);
            if (fbdf.b()) {
                evfy evfyVar2 = dxnqVar2.a;
                int size = evfyVar2.f.size();
                evgg evggVar2 = dxnqVar2.b;
                dxfpVar = size != evggVar2.b.size() ? new dxfp(new IllegalArgumentException("Accounts to register in request list [size = " + evfyVar2.f.size() + "] must match registrations results list [size = " + evggVar2.b.size() + "] in size and order")) : new dxfx(fctx.a);
                if (!dxfpVar.g()) {
                    return (dxfo) dxfpVar;
                }
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList8 = new ArrayList();
                LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                ArrayList arrayList9 = new ArrayList();
                evfy evfyVar3 = dxnqVar2.a;
                evtg evtgVar = evfyVar3.f;
                evtgVar.getClass();
                evgg evggVar3 = dxnqVar2.b;
                dxnw dxnwVar2 = dxnwVar;
                evtg evtgVar2 = evggVar3.b;
                evtgVar2.getClass();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        evggVar = evggVar3;
                        arrayList = arrayList8;
                        linkedHashSet = linkedHashSet6;
                        arrayList2 = arrayList9;
                        this.g.d(this.h.getPackageName(), "SUCCESS");
                        dxfxVar = new dxfx(linkedHashMap6);
                        break;
                    }
                    arrayList = arrayList8;
                    dxvi dxviVar = (dxvi) it2.next();
                    linkedHashSet = linkedHashSet6;
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj4 : evtgVar2) {
                        ArrayList arrayList11 = arrayList9;
                        String str = ((evgf) obj4).g;
                        dxhe dxheVar = (dxhe) map.get(dxviVar);
                        evgg evggVar4 = evggVar3;
                        if (fdbq.f(str, String.valueOf(dxheVar != null ? Long.valueOf(dxheVar.e()) : null))) {
                            arrayList10.add(obj4);
                        }
                        arrayList9 = arrayList11;
                        evggVar3 = evggVar4;
                    }
                    evggVar = evggVar3;
                    arrayList2 = arrayList9;
                    if (arrayList10.isEmpty()) {
                        if (!fbdf.b() || !f(evtgVar, (dxhe) fcwa.e(map, dxviVar))) {
                            break;
                        }
                        linkedHashSet6 = linkedHashSet;
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        evggVar3 = evggVar;
                    } else {
                        if (arrayList10.size() > 1) {
                            ((eksl) d.i()).q("Multiple registration result id matches.");
                            this.g.d(this.h.getPackageName(), "MULTIPLE_MATCHING_IDS");
                            dxfxVar = new dxfp(new IllegalArgumentException("Multiple registration result id matches."), 28);
                            break;
                        }
                        linkedHashMap6.put(dxviVar, fcva.X(arrayList10));
                        linkedHashSet6 = linkedHashSet;
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        evggVar3 = evggVar;
                    }
                }
                if (!(dxfxVar instanceof dxfx)) {
                    if (dxfxVar instanceof dxfo) {
                        return (dxfo) dxfxVar;
                    }
                    throw new fctg();
                }
                Map map2 = (Map) ((dxfx) dxfxVar).a;
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    dxhe dxheVar2 = (dxhe) it3.next();
                    if (fbdf.b() && list.contains(dxheVar2.s())) {
                        evtg evtgVar3 = evfyVar3.f;
                        evtgVar3.getClass();
                        if (f(evtgVar3, dxheVar2)) {
                            linkedHashMap4.put(dxheVar2.s(), fcwa.e(dxnqVar2.c, dxheVar2.s()));
                            String str2 = "Account id " + dxheVar2.e() + " registration is not stored in GNP backend";
                            sb2.append(str2);
                            sb2.append('\n');
                            ((eksl) d.j()).t("%s", str2);
                            dxhd dxhdVarH = dxheVar2.h();
                            dxhdVarH.i(3);
                            dxheVarA = dxhdVarH.a();
                        }
                        it = it3;
                        evfyVar = evfyVar3;
                        linkedHashSet3 = linkedHashSet;
                        arrayList5 = arrayList;
                        arrayList4 = arrayList2;
                    } else if (map2.containsKey(dxheVar2.s())) {
                        evbp evbpVar = ((evgf) fcwa.e(map2, dxheVar2.s())).c;
                        if (evbpVar == null) {
                            evbpVar = evbp.a;
                        }
                        if (evbpVar.c == 0) {
                            dxfx dxfxVar2 = new dxfx(fctx.a);
                            if (fbdf.b()) {
                                boolean z = ((evgf) fcwa.e(map2, dxheVar2.s())).h;
                                it = it3;
                                ?? r2 = (dxft) fcwa.e(dxnqVar2.c, dxheVar2.s());
                                dxfx dxptVar = r2 instanceof dxfz ? new dxpt(((dxfz) r2).a(), z) : r2 instanceof dxfw ? new dxps(((dxfw) r2).a(), z) : r2;
                                linkedHashMap4.put(dxheVar2.s(), dxptVar);
                                if (z) {
                                    dxfxVar2 = dxptVar;
                                } else {
                                    String str3 = "Account id " + dxheVar2.e() + " registration removed by GNP backend";
                                    sb2.append(str3);
                                    sb2.append('\n');
                                    ((eksl) d.j()).t("%s", str3);
                                    dxhd dxhdVarH2 = dxheVar2.h();
                                    dxhdVarH2.i(3);
                                    dxheVarA = dxhdVarH2.a();
                                    evfyVar = evfyVar3;
                                    linkedHashSet3 = linkedHashSet;
                                    arrayList5 = arrayList;
                                    arrayList4 = arrayList2;
                                }
                            } else {
                                it = it3;
                            }
                            linkedHashMap4.put(dxheVar2.s(), dxfxVar2);
                            Object obj5 = map2.get(dxheVar2.s());
                            if (obj5 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            evgf evgfVar = (evgf) obj5;
                            evgg evggVar5 = evggVar;
                            String str4 = evggVar5.c;
                            str4.getClass();
                            evfyVar = evfyVar3;
                            long j2 = evggVar5.d;
                            boolean z2 = dxfxVar2 instanceof dxfx;
                            dxhd dxhdVarH3 = dxheVar2.h();
                            dxhdVarH3.i(1);
                            if (z2) {
                                dxhdVarH3.g(j);
                            }
                            evhj evhjVar = evgfVar.d;
                            if (evhjVar == null) {
                                evhjVar = evhj.a;
                            }
                            if ((evhjVar.b & 4) != 0) {
                                evhj evhjVar2 = evgfVar.d;
                                if (evhjVar2 == null) {
                                    evhjVar2 = evhj.a;
                                }
                                ((dxhb) dxhdVarH3).f = evhjVar2.e;
                            }
                            if (!TextUtils.isEmpty(str4)) {
                                ((dxhb) dxhdVarH3).g = str4;
                                ((SharedPreferences) d(dxhaVar).a.b()).edit().putString("internal_target_id", str4).apply();
                            }
                            if (!dxheVar2.t() && (evgfVar.b & 4) != 0) {
                                ((dxhb) dxhdVarH3).a = evgfVar.e;
                            }
                            String str5 = evgfVar.f;
                            str5.getClass();
                            if (str5.length() > 0) {
                                ((dxhb) dxhdVarH3).c = evgfVar.f;
                            }
                            if (j2 != 0 && dxheVar2.c() == 0) {
                                dxhdVarH3.c(j2);
                            }
                            dxhdVarH3.f(-1);
                            dxheVarA = dxhdVarH3.a();
                            arrayList4 = arrayList2;
                            if (z2) {
                                arrayList4.add(dxheVarA);
                            }
                            linkedHashSet3 = linkedHashSet;
                        } else {
                            it = it3;
                            evfyVar = evfyVar3;
                            arrayList4 = arrayList2;
                            Object obj6 = map2.get(dxheVar2.s());
                            if (obj6 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            evbp evbpVar2 = ((evgf) obj6).c;
                            if (evbpVar2 == null) {
                                evbpVar2 = evbp.a;
                            }
                            int i3 = evbpVar2.c;
                            int iQ = dxheVar2.q();
                            long jE = dxheVar2.e();
                            StringBuilder sb3 = new StringBuilder("Registration for account type ");
                            sb3.append((Object) (iQ != 1 ? iQ != 2 ? iQ != 3 ? iQ != 4 ? "FITBIT" : "DELEGATED_GAIA" : "YOUTUBE_VISITOR" : "ZWIEBACK" : "GAIA"));
                            sb3.append(" id ");
                            sb3.append(jE);
                            sb3.append(" failed with error ");
                            sb3.append(i3);
                            sb3.append(".");
                            String string = sb3.toString();
                            linkedHashMap4.put(dxheVar2.s(), new dxfp(new Exception(string), 25));
                            ((eksl) d.i()).t("%s", string);
                            sb2.append(string);
                            sb2.append('\n');
                            linkedHashSet3 = linkedHashSet;
                            linkedHashSet3.add(dxheVar2.s());
                            dxhd dxhdVarH4 = dxheVar2.h();
                            dxhdVarH4.i(3);
                            dxheVarA = dxhdVarH4.a();
                        }
                        arrayList5 = arrayList;
                    } else {
                        if (dxheVar2.b() == 5) {
                            linkedHashMap5.put(dxheVar2.s(), new dxfx(fctx.a));
                        }
                        dxhd dxhdVarH5 = dxheVar2.h();
                        dxhdVarH5.i(4);
                        ((dxhb) dxhdVarH5).d = null;
                        dxheVarA = dxhdVarH5.a();
                        it = it3;
                        evfyVar = evfyVar3;
                        linkedHashSet3 = linkedHashSet;
                        arrayList5 = arrayList;
                        arrayList4 = arrayList2;
                    }
                    arrayList5.add(dxheVarA);
                    dxnqVar2 = dxnqVar;
                    arrayList2 = arrayList4;
                    linkedHashSet = linkedHashSet3;
                    arrayList = arrayList5;
                    it3 = it;
                    evfyVar3 = evfyVar;
                }
                LinkedHashSet linkedHashSet7 = linkedHashSet;
                ArrayList arrayList12 = arrayList2;
                dxrk dxrkVarA = this.i.a(dxhaVar);
                dxnwVar = dxnwVar2;
                dxnwVar.a = list;
                dxnwVar.i = dxhaVar;
                evjzVar2 = evjzVar;
                dxnwVar.j = evjzVar2;
                dxnwVar.k = sb2;
                dxnwVar.b = linkedHashSet7;
                dxnwVar.c = linkedHashMap4;
                dxnwVar.d = linkedHashMap5;
                dxnwVar.e = arrayList12;
                dxnwVar.h = 1;
                Object objE = dxrkVarA.e(arrayList, dxnwVar);
                fcylVar = fcylVar2;
                if (objE != fcylVar) {
                    obj3 = objE;
                    sb = sb2;
                    obj = list;
                    arrayList3 = arrayList12;
                    dxhaVar2 = dxhaVar;
                    linkedHashSet2 = linkedHashSet7;
                    linkedHashMap = linkedHashMap4;
                }
                return fcylVar;
            }
            int size2 = list.size();
            evgg evggVar6 = dxnqVar2.b;
            if (size2 != evggVar6.b.size()) {
                dxfpVar = new dxfp(new IllegalArgumentException("Accounts to register list [size = " + list.size() + "] must match registrations results list [size = " + evggVar6.b.size() + "] in size and order"), 26);
            }
            if (!dxfpVar.g()) {
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ?? r1 = (List) dxnwVar.d;
                    ?? r22 = dxnwVar.c;
                    ?? r3 = dxnwVar.b;
                    sb = dxnwVar.k;
                    evjz evjzVar4 = dxnwVar.j;
                    dxhaVar3 = dxnwVar.i;
                    obj2 = dxnwVar.a;
                    fctl.b(obj3);
                    fcylVar = fcylVar2;
                    evjzVar3 = evjzVar4;
                    arrayList6 = r1;
                    linkedHashMap2 = r22;
                    linkedHashSet4 = r3;
                    if (!arrayList6.isEmpty()) {
                        dxnwVar.a = obj2;
                        dxnwVar.i = dxhaVar3;
                        dxnwVar.j = evjzVar3;
                        dxnwVar.k = sb;
                        dxnwVar.b = linkedHashSet4;
                        dxnwVar.c = linkedHashMap2;
                        dxnwVar.d = arrayList6;
                        dxnwVar.h = 3;
                        dxhaVar3.a();
                    }
                    dxhaVar4 = dxhaVar3;
                    r6 = obj2;
                    arrayList7 = arrayList6;
                    linkedHashMap3 = linkedHashMap2;
                    linkedHashSet5 = linkedHashSet4;
                    if (sb.length() == 0) {
                    }
                    if (!r6.isEmpty()) {
                    }
                    return new dxfx(linkedHashMap3);
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r12 = (List) dxnwVar.d;
                ?? r23 = dxnwVar.c;
                ?? r32 = dxnwVar.b;
                sb = dxnwVar.k;
                evjzVar3 = dxnwVar.j;
                dxhaVar4 = dxnwVar.i;
                Object obj7 = dxnwVar.a;
                fctl.b(obj3);
                arrayList7 = r12;
                linkedHashMap3 = r23;
                linkedHashSet5 = r32;
                r6 = obj7;
                if (sb.length() == 0) {
                    dxtx dxtxVar = this.g;
                    Context context = this.h;
                    dxtxVar.e(context.getPackageName(), "SUCCESS", evjzVar3.name(), dxhaVar4.name());
                    dxtxVar.f(r6.size(), context.getPackageName(), "SUCCESS");
                } else {
                    dxtx dxtxVar2 = this.g;
                    Context context2 = this.h;
                    dxtxVar2.e(context2.getPackageName(), "PARTIAL", evjzVar3.name(), dxhaVar4.name());
                    dxtxVar2.f(r6.size(), context2.getPackageName(), "PARTIAL");
                    if (!fbdf.b()) {
                        return new dxqq(new Exception(sb.toString()), linkedHashSet5);
                    }
                }
                if (!r6.isEmpty() || !arrayList7.isEmpty()) {
                    return new dxfx(linkedHashMap3);
                }
                if (!linkedHashMap3.isEmpty()) {
                    Iterator it4 = linkedHashMap3.entrySet().iterator();
                    while (it4.hasNext()) {
                        if (((dxft) ((Map.Entry) it4.next()).getValue()).h()) {
                            return new dxfp(new Exception("Failed registering accounts"), 25);
                        }
                    }
                }
                return new dxfq(new Exception("Failed registering accounts"), 25);
            }
            ?? r13 = dxnwVar.e;
            ?? r24 = dxnwVar.c;
            ?? r33 = dxnwVar.b;
            sb = dxnwVar.k;
            evjz evjzVar5 = dxnwVar.j;
            dxhaVar2 = dxnwVar.i;
            obj = dxnwVar.a;
            fctl.b(obj3);
            evjzVar2 = evjzVar5;
            fcylVar = fcylVar2;
            arrayList3 = r13;
            linkedHashMap = r24;
            linkedHashSet2 = r33;
        }
        dxft dxftVar = (dxft) obj3;
        if (dxftVar instanceof dxfo) {
            return dxftVar;
        }
        dxnwVar.a = obj;
        dxnwVar.i = dxhaVar2;
        dxnwVar.j = evjzVar2;
        dxnwVar.k = sb;
        dxnwVar.b = linkedHashSet2;
        dxnwVar.c = linkedHashMap;
        dxnwVar.d = arrayList3;
        dxnwVar.e = null;
        dxnwVar.h = 2;
        if (e(dxhaVar2, dxnwVar) != fcylVar) {
            evjzVar3 = evjzVar2;
            dxhaVar3 = dxhaVar2;
            obj2 = obj;
            arrayList6 = arrayList3;
            linkedHashMap2 = linkedHashMap;
            linkedHashSet4 = linkedHashSet2;
            if (!arrayList6.isEmpty()) {
            }
            dxhaVar4 = dxhaVar3;
            r6 = obj2;
            arrayList7 = arrayList6;
            linkedHashMap3 = linkedHashMap2;
            linkedHashSet5 = linkedHashSet4;
            if (sb.length() == 0) {
            }
            if (!r6.isEmpty()) {
            }
            return new dxfx(linkedHashMap3);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dxpd d(dxha dxhaVar) {
        if (dxhaVar.a()) {
            return this.j;
        }
        if (dxhaVar.b()) {
            return this.k;
        }
        throw new IllegalStateException("targetType is not supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dxha dxhaVar, fcxy fcxyVar) throws Throwable {
        dxny dxnyVar;
        if (fcxyVar instanceof dxny) {
            dxnyVar = (dxny) fcxyVar;
            int i = dxnyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxnyVar.c = i - Integer.MIN_VALUE;
            } else {
                dxnyVar = new dxny(this, fcxyVar);
            }
        }
        Object obj = dxnyVar.a;
        int i2 = dxnyVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dxhaVar.a();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                fctl.b(obj);
            } catch (Exception e) {
                ((eksl) ((eksl) d.j()).g(e)).q("Failed to report registration results");
            }
        }
        return fctx.a;
    }
}
