package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxhr implements dxhl {
    private static final eksp a = eksp.c("GnpSdk");
    private final Context b;
    private final dxrk c;
    private final dxga d;
    private final dxtz e;
    private final dxkt f;
    private final dxtx g;
    private final Set h;
    private final dxkw i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxhr(Context context, dxrk dxrkVar, dxga dxgaVar, dxtz dxtzVar, dxkt dxktVar, dxtx dxtxVar, dxkw dxkwVar, Set set) {
        context.getClass();
        dxrkVar.getClass();
        dxtzVar.getClass();
        dxktVar.getClass();
        dxtxVar.getClass();
        dxkwVar.getClass();
        set.getClass();
        this.b = context;
        this.c = dxrkVar;
        this.d = dxgaVar;
        this.e = dxtzVar;
        this.f = dxktVar;
        this.g = dxtxVar;
        this.i = dxkwVar;
        this.h = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(boolean z) {
        ((ecoe) this.g.w.get()).a(this.b.getPackageName(), Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final void a(Intent intent, dxfy dxfyVar, long j) {
        dxfyVar.getClass();
        fdim.a(fcyi.a, new dxho(this, intent, dxfyVar, j, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final boolean b(Intent intent) {
        return fdbq.f("android.accounts.LOGIN_ACCOUNTS_CHANGED", intent.getAction());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dxhe dxheVar, fcxy fcxyVar) throws Throwable {
        dxhm dxhmVar;
        if (fcxyVar instanceof dxhm) {
            dxhmVar = (dxhm) fcxyVar;
            int i = dxhmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxhmVar.c = i - Integer.MIN_VALUE;
            } else {
                dxhmVar = new dxhm(this, fcxyVar);
            }
        }
        Object objA = dxhmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxhmVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            dxga dxgaVar = this.d;
            dxvi dxviVarS = dxheVar.s();
            dxhmVar.c = 1;
            dxge dxgeVar = (dxge) dxgaVar;
            objA = fdin.a(dxgeVar.c, new dxgc(dxgeVar, dxviVarS, null), dxhmVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        ((ecoe) this.g.x.get()).a(this.b.getPackageName(), Boolean.valueOf(((dxft) objA).g()));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dxhe dxheVar, Set set, fcxy fcxyVar) throws Throwable {
        dxhn dxhnVar;
        if (fcxyVar instanceof dxhn) {
            dxhnVar = (dxhn) fcxyVar;
            int i = dxhnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxhnVar.c = i - Integer.MIN_VALUE;
            } else {
                dxhnVar = new dxhn(this, fcxyVar);
            }
        }
        Object obj = dxhnVar.a;
        int i2 = dxhnVar.c;
        boolean zAz = true;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            throw null;
        }
        fctl.b(obj);
        dxvi dxviVarS = dxheVar.s();
        if (dxviVarS instanceof dxvp) {
            zAz = set.contains(((dxvp) dxheVar.s()).a);
        } else if (dxviVarS instanceof dxvl) {
            zAz = fcva.az(set, dxheVar.k());
        } else if (!(dxviVarS instanceof dxvn) && !(dxviVarS instanceof dxwh) && !(dxviVarS instanceof dxwf)) {
            throw new fctg();
        }
        return Boolean.valueOf(zAz);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0137, code lost:
    
        if (r14 != r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00bf -> B:24:0x00c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0137 -> B:43:0x0139). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dxhe dxheVar, dxhe dxheVar2, fcxy fcxyVar) throws Throwable {
        dxhq dxhqVar;
        ekqg ekqgVarListIterator;
        dxhe dxheVar3;
        fdce fdceVar;
        dxhq dxhqVar2;
        ArrayList arrayList;
        dxhe dxheVar4;
        List list;
        Object obj;
        dxft dxftVar;
        fdce fdceVar2;
        Iterator it;
        if (fcxyVar instanceof dxhq) {
            dxhqVar = (dxhq) fcxyVar;
            int i = dxhqVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxhqVar.g = i - Integer.MIN_VALUE;
            } else {
                dxhqVar = new dxhq(this, fcxyVar);
            }
        }
        Object objA = dxhqVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = dxhqVar.g;
        if (i2 == 0) {
            fctl.b(objA);
            a.o().q("Username change event detected.");
            this.f.a(this.i.b(55));
            ArrayList arrayList2 = new ArrayList();
            fdce fdceVar3 = new fdce();
            ekqgVarListIterator = ((ekon) this.h).listIterator();
            dxheVar3 = dxheVar;
            fdceVar = fdceVar3;
            dxhqVar2 = dxhqVar;
            arrayList = arrayList2;
            dxheVar4 = dxheVar2;
            if (ekqgVarListIterator.hasNext()) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj2 = dxhqVar.d;
            ekfx ekfxVar = dxhqVar.i;
            fdce fdceVar4 = dxhqVar.h;
            ?? r6 = (List) dxhqVar.c;
            dxhe dxheVar5 = (dxhe) dxhqVar.b;
            ?? r8 = dxhqVar.a;
            fctl.b(objA);
            ekqg ekqgVar = ekfxVar;
            dxheVar3 = r8;
            dxhq dxhqVar3 = dxhqVar;
            arrayList = r6;
            dxft dxftVar2 = (dxft) objA;
            if (dxftVar2 instanceof dxfx) {
                arrayList.add(obj2);
            } else {
                if (!(dxftVar2 instanceof dxfo)) {
                    throw new fctg();
                }
                ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar2).a())).q("Username change error - failed pre-account-update actions");
                fdceVar4.a = true;
            }
            fdceVar = fdceVar4;
            dxhqVar2 = dxhqVar3;
            dxheVar4 = dxheVar5;
            ekqgVarListIterator = ekqgVar;
            if (ekqgVarListIterator.hasNext()) {
                dxhs dxhsVar = (dxhs) ekqgVarListIterator.next();
                dxhqVar2.a = dxheVar3;
                dxhqVar2.b = dxheVar4;
                dxhqVar2.c = arrayList;
                dxhqVar2.h = fdceVar;
                dxhqVar2.i = (ekfx) ekqgVarListIterator;
                dxhqVar2.d = dxhsVar;
                dxhqVar2.g = 1;
                Object objB = dxhsVar.b();
                if (objB != fcylVar) {
                    dxhq dxhqVar4 = dxhqVar2;
                    fdceVar4 = fdceVar;
                    obj2 = dxhsVar;
                    dxheVar5 = dxheVar4;
                    objA = objB;
                    ekqgVar = ekqgVarListIterator;
                    dxhqVar3 = dxhqVar4;
                    dxft dxftVar22 = (dxft) objA;
                    if (dxftVar22 instanceof dxfx) {
                    }
                    fdceVar = fdceVar4;
                    dxhqVar2 = dxhqVar3;
                    dxheVar4 = dxheVar5;
                    ekqgVarListIterator = ekqgVar;
                    if (ekqgVarListIterator.hasNext()) {
                        dxrk dxrkVar = this.c;
                        List listB = fcva.b(dxheVar4);
                        dxhqVar2.a = dxheVar4;
                        dxhqVar2.b = arrayList;
                        dxhqVar2.c = fdceVar;
                        dxhqVar2.h = null;
                        dxhqVar2.i = null;
                        dxhqVar2.d = null;
                        dxhqVar2.g = 2;
                        Object objE = dxrkVar.e(listB, dxhqVar2);
                        if (objE != fcylVar) {
                            dxhe dxheVar6 = dxheVar4;
                            objA = objE;
                            list = arrayList;
                            dxhqVar = dxhqVar2;
                            obj = dxheVar6;
                            dxftVar = (dxft) objA;
                            if (!(dxftVar instanceof dxfo)) {
                            }
                        }
                    }
                }
            }
            return fcylVar;
        }
        if (i2 == 2) {
            fdceVar = (fdce) dxhqVar.c;
            list = (List) dxhqVar.b;
            obj = dxhqVar.a;
            fctl.b(objA);
            dxftVar = (dxft) objA;
            if (!(dxftVar instanceof dxfo)) {
                ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar).a())).q("Username change error - failed to update account");
                g(true);
                return fctx.a;
            }
            Iterator it2 = list.iterator();
            fdceVar2 = fdceVar;
            it = it2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) dxhqVar.c;
            fdceVar2 = (fdce) dxhqVar.b;
            obj = dxhqVar.a;
            fctl.b(objA);
            dxft dxftVar3 = (dxft) objA;
            if (dxftVar3 instanceof dxfo) {
                ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar3).a())).q("Username change error - failed post-account-update actions");
                fdceVar2.a = true;
            }
            if (it.hasNext()) {
                g(fdceVar2.a);
                return fctx.a;
            }
            dxhs dxhsVar2 = (dxhs) it.next();
            dxhqVar.a = obj;
            dxhqVar.b = fdceVar2;
            dxhqVar.c = it;
            dxhqVar.g = 3;
            objA = dxhsVar2.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r20v0, types: [dxhr] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0102 -> B:38:0x0108). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        dxhp dxhpVar;
        Set setKeySet;
        Object obj;
        Object obj2;
        Iterator it;
        Set set;
        ArrayList arrayList;
        Iterator it2;
        ?? r7;
        String strK;
        String str;
        Object objE;
        dxhe dxheVarA;
        Object next;
        if (fcxyVar instanceof dxhp) {
            dxhpVar = (dxhp) fcxyVar;
            int i = dxhpVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxhpVar.h = i - Integer.MIN_VALUE;
            } else {
                dxhpVar = new dxhp(this, fcxyVar);
            }
        }
        Object obj3 = dxhpVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = dxhpVar.h;
        if (i2 == 0) {
            fctl.b(obj3);
            eksp ekspVar = a;
            ekspVar.o().q("Account changed event received.");
            dxkt dxktVar = this.f;
            dxkw dxkwVar = this.i;
            dxktVar.a(new dxkx(dxkwVar.a, 0, 0, 2, dxkwVar.b, dxkwVar.c, dxkwVar.d, dxkwVar.e));
            dxft dxftVarA = this.e.a();
            if (!(dxftVarA instanceof dxfx)) {
                if (!(dxftVarA instanceof dxfo)) {
                    throw new fctg();
                }
                Throwable thA = ((dxfo) dxftVarA).a();
                dxktVar.a(dxkwVar.a(37));
                ((eksl) ((eksl) ekspVar.j()).g(thA)).q("Account change event handling skipped due to error getting device accounts");
                return fctx.a;
            }
            Map map = (Map) ((dxfx) dxftVarA).a;
            setKeySet = map.keySet();
            dxrk dxrkVar = this.c;
            dxhpVar.a = map;
            dxhpVar.b = setKeySet;
            dxhpVar.h = 1;
            Object objC = dxrkVar.c(dxhpVar);
            if (objC != fcylVar) {
                obj = map;
                obj3 = objC;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            setKeySet = (Set) dxhpVar.b;
            obj = dxhpVar.a;
            fctl.b(obj3);
        } else {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj4 = dxhpVar.b;
                it2 = (Iterator) obj4;
                Object obj5 = dxhpVar.a;
                fctl.b(obj3);
                r7 = obj5;
                while (it2.hasNext()) {
                    dxhe dxheVar = (dxhe) it2.next();
                    dxvi dxviVarS = dxheVar.s();
                    if (dxviVarS instanceof dxvp) {
                        strK = ((dxvp) dxheVar.s()).a;
                    } else if (dxviVarS instanceof dxvl) {
                        strK = dxheVar.k();
                    } else {
                        if (!(dxviVarS instanceof dxvn) && !(dxviVarS instanceof dxwh) && !(dxviVarS instanceof dxwf)) {
                            throw new fctg();
                        }
                        if (str == null) {
                            dxhpVar.a = r7;
                            dxhpVar.b = it2;
                            dxhpVar.c = null;
                            dxhpVar.d = null;
                            dxhpVar.e = null;
                            dxhpVar.h = 3;
                            dxvi dxviVarS2 = dxheVar.s();
                            if (dxviVarS2 instanceof dxvp) {
                                dxhd dxhdVarH = dxheVar.h();
                                dxhdVarH.l(new dxvp(str));
                                dxheVarA = dxhdVarH.a();
                            } else if (dxviVarS2 instanceof dxvl) {
                                dxhd dxhdVarH2 = dxheVar.h();
                                ((dxhb) dxhdVarH2).b = str;
                                dxheVarA = dxhdVarH2.a();
                            } else {
                                if (!(dxviVarS2 instanceof dxvn) && !(dxviVarS2 instanceof dxwh) && !(dxviVarS2 instanceof dxwf)) {
                                    throw new fctg();
                                }
                                ((eksl) a.i()).q("Invalid account type encountered when handling username change.");
                                objE = fctx.a;
                                if (objE != fcylVar) {
                                    return fcylVar;
                                }
                            }
                            objE = e(dxheVar, dxheVarA, dxhpVar);
                            if (objE != fcylVar) {
                                objE = fctx.a;
                            }
                            if (objE != fcylVar) {
                            }
                        } else {
                            dxhpVar.a = r7;
                            dxhpVar.b = it2;
                            dxhpVar.c = null;
                            dxhpVar.d = null;
                            dxhpVar.e = null;
                            dxhpVar.h = 4;
                            if (c(dxheVar, dxhpVar) == fcylVar) {
                                return fcylVar;
                            }
                        }
                    }
                    Iterator it3 = r7.entrySet().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        if (fdbq.f(((Map.Entry) next).getValue(), strK)) {
                            break;
                        }
                    }
                    Map.Entry entry = (Map.Entry) next;
                    str = entry != null ? (String) entry.getKey() : null;
                    if (str == null) {
                    }
                }
                return fctx.a;
            }
            Object next2 = dxhpVar.e;
            ?? r8 = dxhpVar.d;
            ?? r9 = dxhpVar.c;
            set = (Set) dxhpVar.b;
            Object obj6 = dxhpVar.a;
            fctl.b(obj3);
            Iterator it4 = r8;
            ArrayList arrayList2 = r9;
            if (!((Boolean) obj3).booleanValue()) {
                arrayList2.add(next2);
            }
            it = it4;
            obj = obj6;
            arrayList = arrayList2;
            if (it.hasNext()) {
                next2 = it.next();
                dxhpVar.a = obj;
                dxhpVar.b = set;
                dxhpVar.c = arrayList;
                dxhpVar.d = it;
                dxhpVar.e = next2;
                dxhpVar.h = 2;
                Object objD = d((dxhe) next2, set, dxhpVar);
                if (objD != fcylVar) {
                    Object obj7 = obj;
                    it4 = it;
                    obj3 = objD;
                    obj6 = obj7;
                    arrayList2 = arrayList;
                    if (!((Boolean) obj3).booleanValue()) {
                    }
                    it = it4;
                    obj = obj6;
                    arrayList = arrayList2;
                    if (it.hasNext()) {
                        it2 = arrayList.iterator();
                        r7 = obj;
                        while (it2.hasNext()) {
                        }
                        return fctx.a;
                    }
                }
                return fcylVar;
            }
        }
        dxft dxftVar = (dxft) obj3;
        if (dxftVar instanceof dxfx) {
            obj2 = ((dxfx) dxftVar).a;
        } else {
            if (!(dxftVar instanceof dxfo)) {
                throw new fctg();
            }
            ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar).a())).q("Failed to fetch accounts from storage.");
            obj2 = fcvo.a;
        }
        ArrayList arrayList3 = new ArrayList();
        it = ((Iterable) obj2).iterator();
        set = setKeySet;
        arrayList = arrayList3;
        if (it.hasNext()) {
        }
    }
}
