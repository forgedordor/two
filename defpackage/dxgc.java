package defpackage;

import android.content.Context;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxgc extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dxge d;
    final /* synthetic */ dxvi e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxgc(dxge dxgeVar, dxvi dxviVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dxgeVar;
        this.e = dxviVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxgc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v26, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r5 != r0) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ekqg ekqgVarListIterator;
        Object objValueOf;
        Object objA;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            dxge dxgeVar = this.d;
            eksp ekspVar = dxge.a;
            dxvi dxviVar = this.e;
            this.c = 1;
            obj = dxgeVar.b.b(dxviVar, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    fctl.b(obj);
                    return obj;
                }
                Object obj3 = this.b;
                obj2 = this.a;
                try {
                    fctl.b(obj);
                    ekqgVarListIterator = obj3;
                    while (true) {
                        if (ekqgVarListIterator.hasNext()) {
                            dxge dxgeVar2 = this.d;
                            eksp ekspVar2 = dxge.a;
                            Context context = dxgeVar2.d;
                            if (obj2 != null) {
                                try {
                                    objValueOf = Long.valueOf(((dxhe) obj2).e());
                                } catch (Throwable th) {
                                    objA = fctl.a(th);
                                }
                            } else {
                                objValueOf = "device_level";
                            }
                            Objects.toString(objValueOf);
                            objA = Boolean.valueOf(context.deleteDatabase(objValueOf.toString().concat("_per_account_gnp_room.db")));
                            dxft dxftVarC = dxfv.c(dxfv.b(objA), new fdap() { // from class: dxfu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj4) {
                                    return fctx.a;
                                }
                            });
                            if (dxftVarC instanceof dxfo) {
                                ((eksl) ((eksl) dxge.a.j()).g(((dxfo) dxftVarC).a())).q("Failed to delete per account Room database.");
                            }
                            dxge dxgeVar3 = this.d;
                            this.a = null;
                            this.b = null;
                            this.c = 3;
                            eksp ekspVar3 = dxge.a;
                            Object objA2 = dxgeVar3.a((dxhe) obj2, this);
                            if (objA2 == fcylVar) {
                                break;
                            }
                            return objA2;
                        }
                        dxgb dxgbVar = (dxgb) ekqgVarListIterator.next();
                        this.a = obj2;
                        this.b = ekqgVarListIterator;
                        this.c = 2;
                        if (dxgbVar.a() == fcylVar) {
                            break;
                        }
                    }
                    return fcylVar;
                } catch (Exception e) {
                    return new dxfp(e);
                }
            }
            fctl.b(obj);
        }
        dxft dxftVar = (dxft) obj;
        if (dxftVar instanceof dxfo) {
            ((eksl) ((eksl) dxge.a.j()).g(((dxfo) dxftVar).a())).q("Failed to fetch account from storage.");
            return dxftVar;
        }
        obj2 = (dxhe) dxftVar.c();
        if (obj2 == null) {
            ((eksl) dxge.a.j()).q("Account not in storage.");
            return new dxfp(new dxgz());
        }
        dxge dxgeVar4 = this.d;
        eksp ekspVar4 = dxge.a;
        ekqgVarListIterator = ((ekon) dxgeVar4.e).listIterator();
        while (true) {
            if (ekqgVarListIterator.hasNext()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxgc(this.d, this.e, fcxyVar);
    }
}
