package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chrm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final chrh b(chpt chptVar) {
        chrg chrgVar = (chrg) chrh.a.createBuilder();
        chrgVar.getClass();
        chsg chsgVar = (chsg) chsh.a.createBuilder();
        chsgVar.getClass();
        chri.b(3, chrgVar);
        chsgVar.copyOnWrite();
        ((chsh) chsgVar.instance).c = chptVar.d;
        chsgVar.copyOnWrite();
        ((chsh) chsgVar.instance).d = chptVar.e;
        chsgVar.copyOnWrite();
        chsh chshVar = (chsh) chsgVar.instance;
        chshVar.e = chptVar.g;
        chshVar.b |= 1;
        evsn evsnVarBuild = chsgVar.build();
        evsnVarBuild.getClass();
        chrgVar.copyOnWrite();
        chrh chrhVar = (chrh) chrgVar.instance;
        chrhVar.c = (chsh) evsnVarBuild;
        chrhVar.b = 1;
        return chri.a(chrgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ResolvedRecipient resolvedRecipient, chnc chncVar, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        chrl chrlVar;
        aoer aoerVar2;
        ResolvedRecipient resolvedRecipient2;
        Object obj;
        anyy anyyVar;
        if (fcxyVar instanceof chrl) {
            chrlVar = (chrl) fcxyVar;
            int i = chrlVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrlVar.f = i - Integer.MIN_VALUE;
            } else {
                chrlVar = new chrl(this, fcxyVar);
            }
        }
        Object objC = chrlVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = chrlVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = resolvedRecipient.E(2).b();
            eijuVarB.getClass();
            chrlVar.a = resolvedRecipient;
            chrlVar.b = chncVar;
            chrlVar.c = aoerVar;
            chrlVar.f = 1;
            objC = fdxs.c(eijuVarB, chrlVar);
            resolvedRecipient2 = resolvedRecipient;
            aoerVar2 = aoerVar;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anyyVar = (anyy) chrlVar.b;
            obj = chrlVar.a;
            fctl.b(objC);
            if (((antw) objC) != antw.d) {
                return new fcti(obj, anyyVar);
            }
            return null;
        }
        Object obj2 = chrlVar.c;
        chncVar = (chnc) chrlVar.b;
        Object obj3 = chrlVar.a;
        fctl.b(objC);
        resolvedRecipient2 = obj3;
        aoerVar2 = obj2;
        anyy anyyVar2 = (anyy) objC;
        antr antrVarK = resolvedRecipient2.k();
        SelfIdentityId selfIdentityIdH = aoerVar2.h();
        anyyVar2.getClass();
        chrlVar.a = resolvedRecipient2;
        chrlVar.b = anyyVar2;
        chrlVar.c = null;
        chrlVar.f = 2;
        Object objD = antrVarK.d(selfIdentityIdH, chncVar, anyyVar2);
        if (objD != fcylVar) {
            obj = resolvedRecipient2;
            anyyVar = anyyVar2;
            objC = objD;
            if (((antw) objC) != antw.d) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:41:0x00f3) to fix multi-entry loop: BACK_EDGE: B:41:0x00f3 -> B:42:0x0100 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0100 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v15, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ba -> B:34:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ekgb ekgbVar, aoer aoerVar, chnc chncVar, int i, fcxy fcxyVar) throws Throwable {
        chrk chrkVar;
        ArrayList arrayList;
        Iterator it;
        int i2;
        chnc chncVar2;
        aoer aoerVar2;
        int i3;
        chrk chrkVar2;
        Iterator it2;
        ArrayList arrayList2;
        fcti fctiVar;
        if (fcxyVar instanceof chrk) {
            chrkVar = (chrk) fcxyVar;
            int i4 = chrkVar.g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                chrkVar.g = i4 - Integer.MIN_VALUE;
            } else {
                chrkVar = new chrk(this, fcxyVar);
            }
        }
        Object obj = chrkVar.e;
        fcyl fcylVar = fcyl.a;
        int i5 = chrkVar.g;
        if (i5 == 0) {
            fctl.b(obj);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : ekgbVar) {
                int iE = ((ResolvedRecipient) obj2).k().e(aoerVar.h());
                if (iE == 5 || iE == 6) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = new ArrayList();
            it = arrayList3.iterator();
            i2 = i;
            chncVar2 = chncVar;
            aoerVar2 = aoerVar;
            if (it.hasNext()) {
            }
        } else if (i5 == 1) {
            Object obj3 = chrkVar.d;
            Object obj4 = chrkVar.c;
            Object obj5 = chrkVar.b;
            int i6 = chrkVar.i;
            chnc chncVar3 = chrkVar.h;
            Object obj6 = chrkVar.a;
            fctl.b(obj);
            fcti fctiVar2 = new fcti(obj3, obj);
            chrk chrkVar3 = chrkVar;
            i3 = i6;
            chncVar2 = chncVar3;
            chrkVar2 = chrkVar3;
            it2 = obj4;
            arrayList2 = obj5;
            aoerVar2 = obj6;
            fctiVar = fctiVar2;
            if (fctiVar != null) {
            }
            i2 = i3;
            chrkVar = chrkVar2;
            it = it2;
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj7 = chrkVar.c;
            Object obj8 = chrkVar.b;
            int i7 = chrkVar.i;
            chncVar2 = chrkVar.h;
            Object obj9 = chrkVar.a;
            fctl.b(obj);
            aoer aoerVar3 = obj9;
            it2 = obj7;
            arrayList2 = obj8;
            fctiVar = (fcti) obj;
            chrk chrkVar4 = chrkVar;
            i3 = i7;
            aoerVar2 = aoerVar3;
            chrkVar2 = chrkVar4;
            if (fctiVar != null) {
                arrayList2.add(fctiVar);
            }
            i2 = i3;
            chrkVar = chrkVar2;
            it = it2;
            arrayList = arrayList2;
            if (it.hasNext()) {
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) it.next();
                int i8 = i2 - 1;
                if (i2 == 0) {
                    throw null;
                }
                if (i8 == 0) {
                    eiju eijuVarB = resolvedRecipient.E(2).b();
                    eijuVarB.getClass();
                    chrkVar.a = aoerVar2;
                    chrkVar.h = chncVar2;
                    chrkVar.i = i2;
                    chrkVar.b = arrayList;
                    chrkVar.c = it;
                    chrkVar.d = resolvedRecipient;
                    chrkVar.g = 1;
                    Object objC = fdxs.c(eijuVarB, chrkVar);
                    if (objC != fcylVar) {
                        ArrayList arrayList4 = arrayList;
                        Iterator it3 = it;
                        chnc chncVar4 = chncVar2;
                        int i9 = i2;
                        aoer aoerVar4 = aoerVar2;
                        fcti fctiVar3 = new fcti(resolvedRecipient, objC);
                        chrk chrkVar5 = chrkVar;
                        i3 = i9;
                        chncVar2 = chncVar4;
                        chrkVar2 = chrkVar5;
                        it2 = it3;
                        arrayList2 = arrayList4;
                        aoerVar2 = aoerVar4;
                        fctiVar = fctiVar3;
                        if (fctiVar != null) {
                        }
                        i2 = i3;
                        chrkVar = chrkVar2;
                        it = it2;
                        arrayList = arrayList2;
                        if (it.hasNext()) {
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj10 : arrayList) {
                                anyy anyyVar = (anyy) ((fcti) obj10).b;
                                anyyVar.getClass();
                                if (anyyVar.j() && anyyVar.q()) {
                                    arrayList5.add(obj10);
                                }
                            }
                            return arrayList5;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new fctg();
                    }
                    chrm chrmVar = chrw.a;
                    resolvedRecipient.getClass();
                    chrkVar.a = aoerVar2;
                    chrkVar.h = chncVar2;
                    chrkVar.i = i2;
                    chrkVar.b = arrayList;
                    chrkVar.c = it;
                    chrkVar.d = null;
                    chrkVar.g = 2;
                    Object objA = chrmVar.a(resolvedRecipient, chncVar2, aoerVar2, chrkVar);
                    if (objA != fcylVar) {
                        aoerVar3 = aoerVar2;
                        i7 = i2;
                        obj = objA;
                        it2 = it;
                        arrayList2 = arrayList;
                        fctiVar = (fcti) obj;
                        chrk chrkVar42 = chrkVar;
                        i3 = i7;
                        aoerVar2 = aoerVar3;
                        chrkVar2 = chrkVar42;
                        if (fctiVar != null) {
                        }
                        i2 = i3;
                        chrkVar = chrkVar2;
                        it = it2;
                        arrayList = arrayList2;
                        if (it.hasNext()) {
                        }
                    }
                }
                return fcylVar;
            }
        }
    }
}
