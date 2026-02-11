package defpackage;

import android.support.v7.widget.GridLayoutManager;
import com.google.android.apps.messaging.R;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doaa extends doad {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/gif/ui/screen/GifScreen");
    private doah aB;
    private GridLayoutManager aC;
    private List aD;
    private final dpxe aE;
    public fdjx ag;
    public doai b;
    public dqav c;
    public final AtomicBoolean d;
    public doam e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doaa() {
        super(new docs(dnzw.a), new dnzu(false, 1023));
        this.d = new AtomicBoolean();
        this.aE = dpxe.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method doad.a()V */
    /* JADX DEBUG: Possible override for method docj.a()Ldobn; */
    public final doam a() {
        doam doamVar = this.e;
        if (doamVar != null) {
            return doamVar;
        }
        fdbq.c("gifsStickersApi");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        dnzx dnzxVar;
        doaa doaaVar;
        doah doahVar;
        List list;
        GridLayoutManager gridLayoutManager;
        doah doahVar2;
        if (fcxyVar instanceof dnzx) {
            dnzxVar = (dnzx) fcxyVar;
            int i2 = dnzxVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dnzxVar.d = i2 - Integer.MIN_VALUE;
            } else {
                dnzxVar = new dnzx(this, fcxyVar);
            }
        }
        Object objD = dnzxVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = dnzxVar.d;
        if (i3 == 0) {
            fctl.b(objD);
            if (this.aD == null) {
                doam doamVarA = a();
                dnzxVar.e = this;
                dnzxVar.a = i;
                dnzxVar.d = 1;
                objD = doamVarA.d(dnzxVar);
                if (objD == fcylVar) {
                    return fcylVar;
                }
                doaaVar = this;
            }
            doah doahVar3 = null;
            if (this.aC == null) {
                dqav dqavVar = this.c;
                if (dqavVar == null) {
                    fdbq.c("gifCategoriesLayoutManagerFactory");
                    dqavVar = null;
                }
                this.aC = dqavVar.a(new dqay(new dqbg(A().getResources().getDimensionPixelSize(R.dimen.gifsticker_category_min_width), i)));
            }
            if (this.aB == null) {
                doai doaiVar = this.b;
                if (doaiVar == null) {
                    fdbq.c("gifCategoriesAdapterFactory");
                    doaiVar = null;
                }
                fdap fdapVar = new fdap() { // from class: dnzv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        this.a.bT().m(((doan) obj).b);
                        return fctx.a;
                    }
                };
                dngc dngcVar = (dngc) doaiVar.a.b();
                dngcVar.getClass();
                this.aB = new doah(dngcVar, fdapVar);
            }
            doahVar = this.aB;
            if (doahVar == null) {
                fdbq.c("gifCategoriesAdapter");
                doahVar = null;
            }
            list = this.aD;
            if (list == null) {
                fdbq.c("categories");
                list = null;
            }
            doahVar.e = fcva.ao(list);
            gridLayoutManager = this.aC;
            if (gridLayoutManager == null) {
                fdbq.c("gifCategoriesLayoutManager");
                gridLayoutManager = null;
            }
            doahVar2 = this.aB;
            if (doahVar2 != null) {
                fdbq.c("gifCategoriesAdapter");
            } else {
                doahVar3 = doahVar2;
            }
            bi(gridLayoutManager, doahVar3);
            return fctx.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = dnzxVar.a;
        doaaVar = dnzxVar.e;
        fctl.b(objD);
        List listAo = fcva.ao((Iterable) objD);
        int size = listAo.size() % i;
        if (size > 0) {
            listAo = fcva.ad(listAo, size);
        }
        doaaVar.aD = listAo;
        doah doahVar32 = null;
        if (this.aC == null) {
        }
        if (this.aB == null) {
        }
        doahVar = this.aB;
        if (doahVar == null) {
        }
        list = this.aD;
        if (list == null) {
        }
        doahVar.e = fcva.ao(list);
        gridLayoutManager = this.aC;
        if (gridLayoutManager == null) {
        }
        doahVar2 = this.aB;
        if (doahVar2 != null) {
        }
        bi(gridLayoutManager, doahVar32);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.docj
    public final /* bridge */ /* synthetic */ void e(doav doavVar, String str) {
        dnyz dnyzVar = (dnyz) doavVar;
        bh(new dobe(dnyzVar.a), str);
        fdjx fdjxVar = this.ag;
        if (fdjxVar == null) {
            fdbq.c("remoteIoScope");
            fdjxVar = null;
        }
        fdil.d(fdjxVar, null, null, new dnzy(this, dnyzVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.docj
    public final void f() {
        dpxz dpxzVar;
        Integer num = ((dnzu) bC()).a;
        if (num != null) {
            fdil.d(bH(), null, null, new dnzz(this, num.intValue(), null), 3);
            return;
        }
        dpyb dpybVarAV = aV();
        if (dpybVarAV == null || (dpxzVar = ((dode) dpybVarAV).k) == null) {
            return;
        }
        dpxzVar.c("");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpxo
    public final dpxe t() {
        return this.aE;
    }
}
