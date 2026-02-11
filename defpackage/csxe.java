package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csxe extends fcyz implements fdat {
    int a;
    final /* synthetic */ List b;
    final /* synthetic */ csxg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csxe(List list, csxg csxgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = list;
        this.c = csxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csxe) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r5 != r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (TimeoutException e) {
            ekrw ekrwVarE = csxg.a.e();
            ekrwVarE.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarE).g(e).h("com/google/android/apps/messaging/shared/video/BugleVideoCallingReachabilityUpdater$updateReachability$1", "invokeSuspend", 100, "BugleVideoCallingReachabilityUpdater.kt")).q("skipping reachability update");
        }
        if (i == 0) {
            fctl.b(obj);
            if (((Boolean) csym.g.e()).booleanValue()) {
                list = this.b;
                csxg csxgVar = this.c;
                list.getClass();
                this.a = 2;
                obj = csxgVar.a(list, this);
            } else {
                eiju eijuVarA = ((cszd) this.c.b.b()).a(this.b);
                eijuVarA.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarA, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i != 1) {
                fctl.b(obj);
                final List list2 = (List) obj;
                bsbs bsbsVarF = ParticipantsTable.f();
                bsbsVarF.ap("updateReachabilityOnlyForDuoKitAndViLTE");
                bsbsVarF.S(6);
                bsbsVarF.U(new Function() { // from class: csxd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        List list3 = list2;
                        bsbx bsbxVar = (bsbx) obj2;
                        ArrayList arrayList = new ArrayList(fcva.p(list3, 10));
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ParticipantsTable.BindData) it.next()).R());
                        }
                        bsbxVar.m(fcva.av(arrayList));
                        return bsbxVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsbsVarF.b().e();
                return fctx.a;
            }
            fctl.b(obj);
        }
        list = (List) obj;
        csxg csxgVar2 = this.c;
        list.getClass();
        this.a = 2;
        obj = csxgVar2.a(list, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csxe(this.b, this.c, fcxyVar);
    }
}
