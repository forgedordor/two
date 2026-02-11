package defpackage;

import android.net.Uri;
import j$.time.Duration;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlya extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ dlyb e;
    final /* synthetic */ Uri f;
    final /* synthetic */ ebsu g;
    final /* synthetic */ Duration h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlya(dlyb dlybVar, Uri uri, ebsu ebsuVar, Duration duration, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = dlybVar;
        this.f = uri;
        this.g = ebsuVar;
        this.h = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlya) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fe A[PHI: r1 r3 r14
      0x00fe: PHI (r1v9 java.util.List) = (r1v8 java.util.List), (r1v22 java.util.List) binds: [B:29:0x00fc, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r3v4 dmao) = (r3v3 dmao), (r3v10 dmao) binds: [B:29:0x00fc, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r14v14 dlyn) = (r14v13 dlyn), (r14v21 dlyn) binds: [B:29:0x00fc, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0155  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dmao dmaoVarA;
        dmao dmaoVar;
        dlyj dlyjVar;
        dmao dmaoVar2;
        Object objE;
        List list;
        dmao dmaoVar3;
        dlyj dlyjVar2;
        dlyn dlynVar;
        dlyn dlynVar2;
        Throwable th;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            dlyb dlybVar = this.e;
            dmaoVarA = dlybVar.b.a(new dmap(this.f, this.g));
            this.a = dmaoVarA;
            this.d = 1;
            if (dmaoVarA.b(this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                dlyjVar = (dlyj) this.b;
                dmaoVar = (dmao) this.a;
                fctl.b(obj);
                this.a = dmaoVar;
                this.b = dlyjVar;
                this.d = 3;
                if (dmaoVar.d(this) != fcylVar) {
                    dmaoVar2 = dmaoVar;
                    ArrayList arrayList = new ArrayList();
                    dlxy dlxyVar = new dlxy(new fdtm(fdsc.c(dlyjVar.d, new dlxz(null)), new dlxv(arrayList, null)));
                    this.a = dmaoVar2;
                    this.b = dlyjVar;
                    this.c = arrayList;
                    this.d = 4;
                    objE = fdtc.e(dlxyVar, this);
                    if (objE != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                dlyjVar = (dlyj) this.b;
                dmaoVar2 = (dmao) this.a;
                fctl.b(obj);
                ArrayList arrayList2 = new ArrayList();
                dlxy dlxyVar2 = new dlxy(new fdtm(fdsc.c(dlyjVar.d, new dlxz(null)), new dlxv(arrayList2, null)));
                this.a = dmaoVar2;
                this.b = dlyjVar;
                this.c = arrayList2;
                this.d = 4;
                objE = fdtc.e(dlxyVar2, this);
                if (objE != fcylVar) {
                    dlyj dlyjVar3 = dlyjVar;
                    list = arrayList2;
                    obj = objE;
                    dmaoVar3 = dmaoVar2;
                    dlyjVar2 = dlyjVar3;
                    dlynVar = (dlyn) obj;
                    this.a = dmaoVar3;
                    this.b = list;
                    this.c = dlynVar;
                    this.d = 5;
                    if (dlyjVar2.c(this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 4) {
                list = (List) this.c;
                dlyj dlyjVar4 = (dlyj) this.b;
                dmao dmaoVar4 = (dmao) this.a;
                fctl.b(obj);
                dlyjVar2 = dlyjVar4;
                dmaoVar3 = dmaoVar4;
                dlynVar = (dlyn) obj;
                this.a = dmaoVar3;
                this.b = list;
                this.c = dlynVar;
                this.d = 5;
                if (dlyjVar2.c(this) != fcylVar) {
                    this.a = list;
                    this.b = dlynVar;
                    this.c = null;
                    this.d = 6;
                    if (dmaoVar3.c(this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 5) {
                dlyn dlynVar3 = (dlyn) this.c;
                List list2 = (List) this.b;
                dmaoVar3 = (dmao) this.a;
                fctl.b(obj);
                dlynVar = dlynVar3;
                list = list2;
                this.a = list;
                this.b = dlynVar;
                this.c = null;
                this.d = 6;
                if (dmaoVar3.c(this) != fcylVar) {
                    dlynVar2 = dlynVar;
                    th = dlynVar2.a;
                    if (th == null) {
                    }
                }
                return fcylVar;
            }
            dlynVar2 = (dlyn) this.b;
            list = (List) this.a;
            fctl.b(obj);
            th = dlynVar2.a;
            if (th == null) {
                throw new dlxu(th);
            }
            if (list.isEmpty()) {
                return null;
            }
            dqce dqceVar = (dqce) dqcf.a.createBuilder();
            dqceVar.getClass();
            DesugarCollections.unmodifiableList(((dqcf) dqceVar.instance).b).getClass();
            ArrayList arrayList3 = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(new Integer(((dqcd) it.next()).a));
            }
            dqcg.b(arrayList3, dqceVar);
            return dqcg.a(dqceVar);
        }
        dmaoVarA = (dmao) this.a;
        fctl.b(obj);
        dlww dlwwVar = dmaoVarA.h;
        if (dlwwVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        dlyb dlybVar2 = this.e;
        dlyj dlyjVarA = dlybVar2.c.a(new dlyk(dmaoVarA.g, dlwwVar.a, dlwwVar.b, this.h));
        this.a = dmaoVarA;
        this.b = dlyjVarA;
        this.d = 2;
        if (dlyjVarA.d(this) != fcylVar) {
            dmaoVar = dmaoVarA;
            dlyjVar = dlyjVarA;
            this.a = dmaoVar;
            this.b = dlyjVar;
            this.d = 3;
            if (dmaoVar.d(this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dlya(this.e, this.f, this.g, this.h, fcxyVar);
    }
}
