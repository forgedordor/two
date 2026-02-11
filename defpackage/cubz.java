package defpackage;

import com.google.android.apps.messaging.startchat.chip.ChipData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cubz extends fcyz implements fdav {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    final /* synthetic */ cucd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cubz(cucd cucdVar, fcxy fcxyVar) {
        super(4, fcxyVar);
        this.d = cucdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdav
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        cubz cubzVar = new cubz(this.d, (fcxy) obj4);
        cubzVar.a = (cudx) obj;
        cubzVar.b = (ctye) obj2;
        cubzVar.c = (Set) obj3;
        return cubzVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Set] */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        List listAo;
        fctl.b(obj);
        final cudx cudxVar = (cudx) this.a;
        cueh cuehVar = cudxVar.d;
        Object obj2 = this.b;
        ?? r4 = this.c;
        boolean zD = cuehVar.d();
        final cucd cucdVar = this.d;
        if (zD) {
            listAo = fcvo.a;
        } else {
            List<ChipData> list = cudxVar.a;
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            for (final ChipData chipData : list) {
                String str = chipData.b;
                int i = 1;
                boolean z = !chipData.e;
                dkpi dkpiVarA = ((uds) cucdVar.e.b()).a(chipData);
                if (cucdVar.h.a() && r4.contains(chipData.a)) {
                    i = 2;
                }
                arrayList.add(new dizu(str, dkpiVarA, z, i, new fdae() { // from class: cubu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cucdVar.b.c(chipData);
                        return fctx.a;
                    }
                }, new dizv(cucdVar.f.a())));
            }
            listAo = fcva.ao(arrayList);
        }
        cucf cucfVar = cucdVar.a;
        final ctye ctyeVar = (ctye) obj2;
        return new cuce(new djkj(listAo, new cuby(cucfVar), new fdae() { // from class: cubx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cucd cucdVar2 = cucdVar;
                if (((String) cucdVar2.a.a().a()).length() == 0) {
                    List list2 = cudxVar.e;
                    if (!list2.isEmpty()) {
                        cucdVar2.b.c((ChipData) fcva.S(list2));
                    }
                }
                return fctx.a;
            }
        }, new fdae() { // from class: cubv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:6:0x002d  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() {
                Object next;
                cucd cucdVar2 = cucdVar;
                if (cudxVar.d == cueh.a) {
                    String str2 = (String) cucdVar2.a.a().a();
                    cxum cxumVar = (cxum) cucdVar2.d.b();
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (!cxumVar.a(lowerCase)) {
                        Iterator it = ctyeVar.b.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            cubn cubnVar = (cubn) next;
                            if ((cubnVar.a().a instanceof djyl) || (cubnVar.a().a instanceof djys) || (cucdVar2.h.a() && (cubnVar.a().a instanceof djym))) {
                                break;
                            }
                        }
                        cubn cubnVar2 = (cubn) next;
                        if (cubnVar2 != null) {
                            djyu djyuVar = cubnVar2.a().a;
                            if (djyuVar instanceof djyl) {
                                ((djyl) djyuVar).e.invoke();
                                cucdVar2.c.e();
                            } else if (djyuVar instanceof djys) {
                                djys djysVar = (djys) djyuVar;
                                if (!djysVar.d) {
                                    djysVar.f.invoke();
                                }
                                cucdVar2.c.e();
                            } else {
                                if (!(djyuVar instanceof djym)) {
                                    throw new IllegalArgumentException("Unexpected ListItemUiData when clicking on Done button");
                                }
                                djym djymVar = (djym) djyuVar;
                                if (!djymVar.f) {
                                    djymVar.i.invoke();
                                }
                                cucdVar2.c.e();
                            }
                        }
                    }
                }
                return fctx.a;
            }
        }, cucfVar.a(), new djki(cucdVar.f.a(), ((aqiu) cucdVar.g.b()).a(), ((asdx) cucdVar.j.b()).a())), ctyeVar);
    }
}
