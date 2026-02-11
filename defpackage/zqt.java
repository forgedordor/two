package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zqt implements zqm {
    public final fduf a;
    private final apwf b;
    private final fdjx c;
    private final efwo d;
    private final fcsu e;
    private Boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zqt(apwf apwfVar, fdjx fdjxVar, fcyh fcyhVar, efwo efwoVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        efwoVar.getClass();
        fcsuVar.getClass();
        this.b = apwfVar;
        this.c = fdjxVar;
        this.d = efwoVar;
        this.e = fcsuVar;
        this.a = fdvf.a(new zqw(fcvo.a, 14));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ekgb g(List list, List list2, boolean z) {
        List listAq = fcva.aq(list);
        final ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ajlt) it.next()).b());
        }
        boolean zX = fcva.x(listAq, new fdap() { // from class: zqp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ajlt ajltVar = (ajlt) obj;
                ajltVar.getClass();
                return Boolean.valueOf(arrayList.contains(ajltVar.b()));
            }
        });
        boolean z2 = true;
        if ((!z || listAq.isEmpty()) && zX) {
            z2 = false;
        }
        if (z) {
            listAq.clear();
        }
        if (z2) {
            listAq.addAll(list2);
        }
        return ekfv.a(listAq);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqm
    public final /* synthetic */ fdpl a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqm
    public final void b() {
        this.a.f(new zqw(fcvo.a, 14));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqm
    public final void c(List list) {
        List list2 = ((zqw) this.a.c()).a;
        auvw.k(this.c, null, null, new zqr(this, g(list2, list, false), list2.isEmpty(), null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqm
    public final void d(final ajlt ajltVar, boolean z, zqy zqyVar) {
        ekgb ekgbVarA;
        ajltVar.getClass();
        List list = ((zqw) this.a.c()).a;
        boolean z2 = z || list.isEmpty();
        if (this.b.a()) {
            ekgbVarA = g(list, ajltVar instanceof ytm ? ((ytm) ajltVar).a : fcva.b(ajltVar), z);
        } else {
            List listAq = fcva.aq(list);
            final fdap fdapVar = new fdap() { // from class: zqn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ajlt ajltVar2 = (ajlt) obj;
                    ajltVar2.getClass();
                    return Boolean.valueOf(fdbq.f(ajltVar2.b(), ajltVar.b()));
                }
            };
            boolean z3 = (z && !listAq.isEmpty()) || !Collection.EL.removeIf(listAq, new Predicate() { // from class: zqo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((Boolean) fdapVar.invoke(obj)).booleanValue();
                }
            });
            if (z) {
                listAq.clear();
            }
            if (z3) {
                listAq.add(ajltVar);
            }
            ekgbVarA = ekfv.a(listAq);
        }
        auvw.k(this.c, null, null, new zqs(this, ekgbVarA, z, zqyVar, z2, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.zqm
    public final boolean e() {
        return !((zqw) this.a.c()).a.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) {
        zqq zqqVar;
        zqt zqtVar;
        if (fcxyVar instanceof zqq) {
            zqqVar = (zqq) fcxyVar;
            int i = zqqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zqqVar.c = i - Integer.MIN_VALUE;
            } else {
                zqqVar = new zqq(this, fcxyVar);
            }
        }
        Object objC = zqqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zqqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (this.f == null) {
                csmf csmfVar = (csmf) this.e.b();
                efwo efwoVar = this.d;
                zqqVar.d = this;
                zqqVar.c = 1;
                objC = csmfVar.c(efwoVar, zqqVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                zqtVar = this;
            }
            return this.f;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zqtVar = zqqVar.d;
        fctl.b(objC);
        zqtVar.f = Boolean.valueOf(((csmb) objC).a);
        return this.f;
    }
}
