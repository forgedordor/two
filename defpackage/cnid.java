package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnid extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cnie d;
    final /* synthetic */ cnib e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnid(cnie cnieVar, cnib cnibVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cnieVar;
        this.e = cnibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cnid) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        if (r13 != r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0127, code lost:
    
        if (r13 != r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010c A[LOOP:0: B:39:0x0106->B:41:0x010c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cnas cnasVar;
        Object obj2;
        cnaz cnazVarA;
        cnib cnibVar;
        Object obj3;
        cnar cnarVar;
        Iterator it;
        int iOrdinal;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            cnie cnieVar = this.d;
            axfx axfxVar = this.e.c;
            if (axfxVar == null) {
                axfxVar = axfx.a;
            }
            awxo awxoVar = cnieVar.d;
            axfxVar.getClass();
            axcm axcmVarA = awzn.a(axfxVar);
            this.c = 1;
            obj = awxoVar.c(axcmVarA, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                cnasVar = (cnas) this.b;
                obj2 = this.a;
                fctl.b(obj);
                cnazVarA = cnasVar.a((eqfb) obj);
                cnibVar = this.e;
                if (cnibVar.d.isEmpty()) {
                    cnie cnieVar2 = this.d;
                    evtg<awso> evtgVar = cnibVar.d;
                    evtgVar.getClass();
                    ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
                    for (awso awsoVar : evtgVar) {
                        awsoVar.getClass();
                        arrayList.add(awou.a(awsoVar));
                    }
                    awnf awnfVar = cnieVar2.e;
                    this.a = obj2;
                    this.b = cnazVarA;
                    this.c = 4;
                    obj = awnd.b(awnfVar, arrayList, this);
                    if (obj != fcylVar) {
                        obj3 = obj2;
                        Iterable iterable = (Iterable) obj;
                        ArrayList arrayList2 = new ArrayList(fcva.p(iterable, 10));
                        it = iterable.iterator();
                        while (it.hasNext()) {
                        }
                        this.a = null;
                        this.b = null;
                        this.c = 5;
                        obj = cnazVarA.e((aubq) obj3, arrayList2, this);
                    }
                } else {
                    this.a = null;
                    this.b = null;
                    this.c = 3;
                    obj = cnazVarA.c((aubq) obj2, this);
                }
                return fcylVar;
            }
            if (i == 3) {
                fctl.b(obj);
                cnarVar = (cnar) obj;
                iOrdinal = cnarVar.ordinal();
                if (iOrdinal != 0) {
                }
            } else {
                if (i != 4) {
                    fctl.b(obj);
                    cnarVar = (cnar) obj;
                    iOrdinal = cnarVar.ordinal();
                    if (iOrdinal != 0) {
                        return cbcw.i();
                    }
                    if (iOrdinal == 1) {
                        return cbcw.m();
                    }
                    if (iOrdinal == 2) {
                        return cbcw.k();
                    }
                    throw new fctg();
                }
                cnazVarA = (cnaz) this.b;
                obj3 = this.a;
                fctl.b(obj);
                Iterable iterable2 = (Iterable) obj;
                ArrayList arrayList22 = new ArrayList(fcva.p(iterable2, 10));
                it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList22.add(awsm.a((awmp) it.next()));
                }
                this.a = null;
                this.b = null;
                this.c = 5;
                obj = cnazVarA.e((aubq) obj3, arrayList22, this);
            }
        }
        aubq aubqVar = (aubq) obj;
        if (aubqVar == null) {
            ekrw ekrwVarJ = cnie.a.j();
            ekrwVarJ.X(eksq.a, "BugleCME");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/tachygram/chat/groupsync/SyncRcsGroupsWorkHandler$processPendingWorkItemAsync$1", "invokeSuspend", 74, "SyncRcsGroupsWorkHandler.kt")).q("MyIdentity has no phone number.");
            return cbcw.k();
        }
        cnie cnieVar3 = this.d;
        cnlh cnlhVar = (cnlh) cnieVar3.c.b();
        this.a = aubqVar;
        cnasVar = cnieVar3.b;
        this.b = cnasVar;
        this.c = 2;
        Object objE = cnlhVar.e(aubqVar, null, this);
        if (objE != fcylVar) {
            obj2 = aubqVar;
            obj = objE;
            cnazVarA = cnasVar.a((eqfb) obj);
            cnibVar = this.e;
            if (cnibVar.d.isEmpty()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cnid(this.d, this.e, fcxyVar);
    }
}
